<p align="center">
  <img src="brand/banner.jpg" alt="KaosCine" width="100%">
</p>

<h1 align="center">KaosCine</h1>

<p align="center">
  Filmes, séries e TV ao vivo no PC e no iPhone.<br>
  Fork do <a href="https://github.com/NuvioMedia/NuvioDesktop">Nuvio Desktop</a>, com identidade própria, interface em português e TV ao vivo.
</p>

<p align="center">
  <a href="https://github.com/DriNGK-777/KaosCine/releases/latest">Baixar</a> ·
  <a href="#windows">Windows</a> ·
  <a href="#iphone">iPhone</a> ·
  <a href="#addons">Addons</a> ·
  <a href="#compilar">Compilar</a>
</p>

---

## O que tem

- Catálogo de filmes, séries e animes pelos addons que você instala.
- **Aba TV** com canais ao vivo, EPG, categorias, busca e favoritos.
- **Mini-player** inline: o canal abre em miniatura e você troca de canal sem sair da tela.
- **Transmitir para TV** por DLNA na mesma rede Wi-Fi.
- Perfis, biblioteca, continuar assistindo, downloads e legendas.
- Tema escuro com destaque vermelho KaosCine.
- Interface em português do Brasil, com vários idiomas extras.

## Windows

Requisitos: Windows 10 ou 11, 64 bits.

1. Baixe o `.msi` mais recente em [Releases](https://github.com/DriNGK-777/KaosCine/releases/latest).
2. Execute o instalador. O Windows pode mostrar "Aplicativo não reconhecido" por não haver assinatura digital.
   Clique em **Mais informações** e depois em **Executar assim mesmo**.
3. Abra o KaosCine, instale seus addons e comece a usar.

Também existe a versão **portable** em `.zip`: extraia e rode `KaosCine.exe` sem instalar.

## iPhone

O app iOS ainda usa a identidade CineDrink nesta fase. O IPA **sem assinatura** da versão `v0.1.43-alpha` continua disponível. Você assina com seu Apple ID grátis.

1. Baixe o `.ipa` em [Releases](https://github.com/DriNGK-777/KaosCine/releases/tag/v0.1.43-alpha).
2. Instale com Sideloadly, AltStore ou SideStore.
3. Aceite a permissão de **Rede Local** no primeiro uso. Sem ela a busca de TV não funciona.
4. Em Ajustes > Geral > VPN e Gerenciamento de Dispositivos, confie no desenvolvedor.

Limite da conta grátis da Apple: o app precisa ser reassinado a cada 7 dias. O guia de renovação automática está em [docs/ios.md](docs/ios.md) quando disponível.

## Addons

O KaosCine não inclui addons pagos e não fornece conteúdo. Você adiciona as URLs de addons que já usa, do mesmo jeito que no Nuvio ou no Stremio.

- A aba TV só mostra canais se houver um addon com catálogo de TV instalado.
- Addons de terceiros são de responsabilidade dos autores.

## Compilar

Requisitos: JDK 17+ e as dependências do Compose Multiplatform.

```bash
# Desktop (Windows, macOS, Linux)
./gradlew :composeApp:run

# Instalador MSI no Windows
./gradlew :composeApp:packageReleaseMsi

# iOS: abra iosApp/iosApp.xcodeproj no Xcode
```

Builds de iOS sem assinatura são gerados pelo workflow `.github/workflows/ios-unsigned.yml`.

## Estrutura

```
composeApp/        app Compose Multiplatform (comum, desktop, iOS, Android)
iosApp/            casca SwiftUI e projeto Xcode
brand/             logo, banner e social preview
scripts/           scripts de build e empacotamento
```

## Licença

GPL-3.0. Veja [LICENSE](LICENSE).

Este projeto é um fork não oficial do Nuvio Desktop. Todo o crédito pela base original vai para os autores do Nuvio. KaosCine não é afiliado ao Nuvio, Stremio ou a qualquer provedor de conteúdo.
