# Instalar e renovar o CineDrink no iPhone

O CineDrink iOS é distribuído como IPA sem assinatura. Você assina com seu Apple ID gratuito.
A assinatura gratuita da Apple vale **7 dias**. Depois disso o app para de abrir até ser reassinado.
Os dados (addons, favoritos, perfis) continuam se você reassinar com o mesmo bundle ID `com.cinedrink.app`.

## Opção rápida: Sideloadly (PC + cabo)

1. Instale o iTunes oficial no Windows (versão do site da Apple, não a da Microsoft Store).
2. Instale o Sideloadly.
3. Conecte o iPhone, toque em **Confiar** e ative o **Modo Desenvolvedor** em Ajustes > Privacidade e Segurança.
4. Arraste o `.ipa` do CineDrink para o Sideloadly, informe seu Apple ID e clique em Start.
5. Se pedir, digite o código de 2FA.
6. No iPhone: Ajustes > Geral > VPN e Gerenciamento de Dispositivos > confie no seu Apple ID.
7. Abra o app e aceite a permissão de **Rede Local**.

Repita a instalação a cada 7 dias. Instalar por cima mantém os dados.

## Opção automática: SideStore

O SideStore renova no próprio iPhone, sem PC ligado.

1. Instale o SideStore pelo Sideloadly uma vez.
2. Gere o pairing file no PC com o `jitterbugpair` e importe no SideStore.
3. Instale o app **LocalDevVPN** pela App Store e mantenha a VPN ligada.
4. Em SideStore, ative a renovação em segundo plano.
5. Instale o CineDrink pelo SideStore.
6. Em Atalhos > Automação, crie uma automação diária ou a cada 2 dias com a ação **Renew All Apps**.

Limites da conta grátis:

- 7 dias por assinatura.
- 3 apps instalados ao mesmo tempo (o SideStore conta como um).
- 10 App IDs por semana.

## Descoberta de TV (DLNA)

- O iPhone e a TV precisam estar no mesmo Wi-Fi.
- Aceite a permissão de Rede Local. Se negar, a busca não encontra nada.
- Assinatura gratuita não tem o entitlement de multicast da Apple. Por isso o app usa Bonjour e varredura TCP.
- Se a TV não aparecer, use **Buscar pelo IP da TV** no diálogo de transmissão. O IP está nas configurações de rede da TV.

## Problemas comuns

| Sintoma | Solução |
| --- | --- |
| App fecha ao abrir após alguns dias | Assinatura venceu. Reassine com Sideloadly ou SideStore. |
| "Não foi possível conectar ao LocalDevVPN" | Mantenha a VPN ligada e abra o SideStore em primeiro plano. |
| Nenhuma TV encontrada | Confirme o mesmo Wi-Fi, a permissão de Rede Local e tente o IP manual. |
| Sideloadly não vê o iPhone | Use cabo de dados, outra porta USB e confirme o Modo Desenvolvedor. |
