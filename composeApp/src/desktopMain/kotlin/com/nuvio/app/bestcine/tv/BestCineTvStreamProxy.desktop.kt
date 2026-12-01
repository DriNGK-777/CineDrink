package com.nuvio.app.bestcine.tv

import co.touchlab.kermit.Logger
import com.sun.net.httpserver.HttpExchange
import com.sun.net.httpserver.HttpServer
import java.io.InputStream
import java.net.InetSocketAddress
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration
import java.util.Base64
import java.util.concurrent.Executors

internal actual object BestCineTvStreamProxy {
    private val log = Logger.withTag("BestCineTvProxy")
    private const val USER_AGENT =
        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) " +
            "Chrome/131.0.0.0 Safari/537.36"
    private const val LOCAL_PREFIX = "http://127.0.0.1:"

    private val client: HttpClient by lazy {
        HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .connectTimeout(Duration.ofSeconds(15))
            .build()
    }

    private val port: Int by lazy { startServer() }

    actual fun proxyPlaybackUrl(url: String): String {
        val clean = url.trim()
        if (clean.isEmpty()) return url
        if (clean.startsWith(LOCAL_PREFIX)) return clean
        if (!clean.startsWith("http://") && !clean.startsWith("https://")) return clean
        return runCatching { localUrl(clean) }.getOrDefault(clean)
    }

    private fun localUrl(target: String): String =
        "$LOCAL_PREFIX$port/stream/${encodeTarget(target)}"

    private fun encodeTarget(target: String): String =
        Base64.getUrlEncoder().withoutPadding().encodeToString(target.toByteArray(Charsets.UTF_8))

    private fun decodeTarget(token: String): String =
        String(Base64.getUrlDecoder().decode(token), Charsets.UTF_8)

    private fun startServer(): Int {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.executor = Executors.newFixedThreadPool(4) { runnable ->
            Thread(runnable, "cinedrink-tv-relay").apply { isDaemon = true }
        }
        server.createContext("/stream/") { exchange -> handle(exchange) }
        server.start()
        val bound = server.address.port
        log.i { "Relay de TV ao vivo escutando em 127.0.0.1:$bound" }
        return bound
    }

    private fun handle(exchange: HttpExchange) {
        val target = runCatching {
            exchange.requestURI.path.removePrefix("/stream/").let(::decodeTarget)
        }.getOrNull()
        if (target.isNullOrBlank()) {
            respondText(exchange, 400, "Alvo inválido")
            return
        }
        runCatching { forward(exchange, target) }.onFailure { error ->
            log.e(error) { "Falha ao encaminhar $target" }
            runCatching { respondText(exchange, 502, "Falha ao acessar a fonte") }
        }
    }

    private fun forward(exchange: HttpExchange, target: String) {
        val builder = HttpRequest.newBuilder(URI.create(target))
            .timeout(Duration.ofSeconds(30))
            .header("User-Agent", USER_AGENT)
            .header("Accept", "*/*")
        exchange.requestHeaders.getFirst("Range")?.let { builder.header("Range", it) }
        val response = client.send(builder.GET().build(), HttpResponse.BodyHandlers.ofInputStream())
        val status = response.statusCode()
        val contentType = response.headers().firstValue("content-type").orElse("")
        val isPlaylist = contentType.contains("mpegurl", ignoreCase = true) ||
            target.substringBefore('?').endsWith(".m3u8", ignoreCase = true)

        if (status !in 200..299) {
            response.body().use { it.copyTo(java.io.ByteArrayOutputStream()) }
            respondText(exchange, status, "Fonte respondeu $status")
            return
        }

        if (isPlaylist) {
            val bytes = response.body().use(InputStream::readBytes)
            val playlist = String(bytes, Charsets.UTF_8)
            val rewritten = rewritePlaylist(playlist, response.uri())
            val body = rewritten.toByteArray(Charsets.UTF_8)
            exchange.responseHeaders.add("Content-Type", "application/vnd.apple.mpegurl")
            exchange.responseHeaders.add("Cache-Control", "no-store")
            exchange.sendResponseHeaders(200, body.size.toLong())
            exchange.responseBody.use { it.write(body) }
            return
        }

        exchange.responseHeaders.add("Content-Type", contentType.ifBlank { "application/octet-stream" })
        response.headers().firstValue("Content-Range").ifPresent { value ->
            exchange.responseHeaders.add("Content-Range", value)
        }
        response.headers().firstValue("Accept-Ranges").ifPresent { value ->
            exchange.responseHeaders.add("Accept-Ranges", value)
        }
        response.headers().firstValue("Content-Length").ifPresent { value ->
            exchange.responseHeaders.add("Content-Length", value)
        }
        val declaredLength = response.headers().firstValueAsLong("Content-Length").orElse(-1L)
        exchange.sendResponseHeaders(status, if (declaredLength > 0) declaredLength else 0L)
        exchange.responseBody.use { output ->
            response.body().use { input -> input.copyTo(output) }
        }
    }

    private fun rewritePlaylist(playlist: String, baseUri: URI): String =
        playlist.lineSequence()
            .joinToString("\n") { line ->
                val trimmed = line.trim()
                when {
                    trimmed.isEmpty() -> line
                    trimmed.startsWith("#") -> rewriteTagUris(trimmed, baseUri)
                    else -> localUrl(resolveUri(baseUri, trimmed))
                }
            }

    private fun rewriteTagUris(line: String, baseUri: URI): String {
        val regex = Regex("URI=\"([^\"]+)\"")
        return regex.replace(line) { match ->
            val resolved = resolveUri(baseUri, match.groupValues[1])
            "URI=\"${localUrl(resolved)}\""
        }
    }

    private fun resolveUri(baseUri: URI, value: String): String =
        runCatching { baseUri.resolve(value).toString() }.getOrDefault(value)

    private fun respondText(exchange: HttpExchange, status: Int, message: String) {
        val body = message.toByteArray(Charsets.UTF_8)
        exchange.responseHeaders.add("Content-Type", "text/plain; charset=utf-8")
        exchange.sendResponseHeaders(status, body.size.toLong())
        exchange.responseBody.use { it.write(body) }
    }
}
