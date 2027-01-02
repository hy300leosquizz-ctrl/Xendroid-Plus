<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/assets/xendroid-plus-logo-dark.png">
    <img src="docs/assets/xendroid-plus-logo.png" alt="Xendroid+" width="300">
  </picture>
</p>

<p align="center"><strong>Emulação de Xbox 360 no Android, ajustada para Snapdragon e Adreno.</strong></p>

<p align="center">
  <a href="https://github.com/phforner0/Xendroid-Plus/releases/latest"><img alt="Release" src="https://img.shields.io/github/v/release/phforner0/Xendroid-Plus?label=Release&color=1E88E5"></a>
  <img alt="Android 10+" src="https://img.shields.io/badge/Android-10%2B-3DBB2E?logo=android&logoColor=white">
  <img alt="arm64-v8a" src="https://img.shields.io/badge/ABI-arm64--v8a-2B2D31">
  <img alt="Vulkan" src="https://img.shields.io/badge/Vulkan-Adreno%20%7C%20Turnip-AC162C?logo=vulkan&logoColor=white">
  <a href="LICENSE"><img alt="Licença AGPL-3.0" src="https://img.shields.io/badge/Licen%C3%A7a-AGPL--3.0-blue"></a>
  <a href="https://phforner0.github.io/Xendroid-Plus/pt-BR/"><img alt="Site" src="https://img.shields.io/badge/Site-docs-0A66C2"></a>
  <a href="https://discord.gg/uVxMcTxvQ8"><img alt="Discord" src="https://img.shields.io/badge/Discord-comunidade-5865F2?logo=discord&logoColor=white"></a>
  <a href="https://buymeacoffee.com/phforner0"><img alt="Buy Me a Coffee" src="https://img.shields.io/badge/Buy%20Me%20a%20Coffee-apoie-FFDD00?logo=buymeacoffee&logoColor=black"></a>
</p>

<p align="center"><a href="README.md">English</a> · <b>Português (Brasil)</b></p>

---

O **Xendroid+** é um emulador de Xbox 360 para Android, criado e mantido por
**[phforner0](https://github.com/phforner0)**. Ele dá continuidade ao projeto XenDroid
e se apoia no [Xenia](https://github.com/xenia-project/xenia). Traz uma interface
redesenhada para celulares, tablets e controles, ajustes por jogo aplicados
automaticamente e um trabalho de desempenho e precisão medido quadro a quadro em
aparelhos reais.

> [!NOTE]
> O Xendroid+ é experimental. Como cada jogo roda depende do jogo, do aparelho e do
> driver da GPU: alguns títulos rodam bem, outros ainda têm falhas ou não iniciam.

## Destaques

### Interface e controles
- **Biblioteca** com busca por nome ou Title ID, favoritos, ordenação, tempo de jogo,
  *Jogados recentemente*, pastas de jogos editáveis, atalhos `.xendroid` para XBLA e
  suporte a múltiplos discos, toda navegável pelo controle.
- **Experiência Xbox 360** (opcional, em **Configurações → Interface → Estilo da interface**):
  a biblioteca como o painel do console de 2012, com canais, blocos e navegação pelo
  controle, e todas as outras telas no mesmo visual de 2012
  ([docs/x360-experience.md](docs/x360-experience.md)).
- **Menu durante o jogo** com 5 abas (`Imagem`, `Desempenho`, `HUD`, `Controles` e
  `Sessão`), aberto pela alça na tela, Back/Guide ou pelos botões de ombro (`LB`/`RB`).
- **Save States visuais**: painel no jogo estilo PPSSPP com miniaturas WebP,
  *Desfazer último carregamento*, navegação 2D por controle e carregamento entre
  reinícios do app (`XSAV v3` + `'ARLC'` V2).
- **Assistente de primeira execução**, perfis de jogador, login offline do Xbox Live
  para DLCs, backup e restauração de saves (com histórico de recuperação e lixeira, além
  do backup completo por jogo: saves, ajustes, seus patches e layout de toque num
  arquivo) e instalação de atualizações e DLC.
- **Controles na tela e físicos**: editor de layout, botões Macro de toque
  configuráveis, presets rápidos de toque, analógicos adaptativos, câmera por toque,
  deslize entre botões e analógicos, gatilhos analógicos de curso completo,
  remapeamento de botões, auto-remap Sony HID com glyphs PlayStation e envelope de
  vibração dual-motor, suporte a jogadores P2–P4, fallback de vibração para portáteis
  via `VibratorManager` com teste de controle e saída em tela externa.
- **Multiplayer Online & P2P Sem Relay** (aba **Multiplayer** na barra de navegação):
  - **Xbox Live (Netplay)** com **login pronto para uso (out-of-the-box)** para
    perfis locais já existentes e recém-criados (XUID online determinístico,
    assinatura Gold e `XPROPERTY_GAMER_PUID` em memória — sem precisar editar o
    `.toml`, preservando arquivos `Account` em disco, o XUID offline dos saves e o
    login local nos modos Offline e System Link), integrado ao `Xenia-WebServices`
    (URLs editáveis para servidores comunitários), **Lobby Browser** com contagem
    de jogadores/sessões por Title ID e convites por deep-link (`xendroid://join`).
  - **System Link P2P (sem relay)** com ICE dual-stack IPv6+IPv4 (`libjuice`),
    mapeamento UPnP IGD automático, **diagnóstico STUN/NAT** em 1 toque, sinalização
    opcional via Cloudflare Worker, overlay P2P em jogo, guarda de desync e **Port
    Offset**.
  - **LAN / Hotspot / VPN** zero-config e **Relay `XDR1` opcional** por código de
    sala como fallback avançado para CGNAT.

### Desempenho, medido no aparelho
- **Ajustes por jogo** aplicados ao abrir o título, para os jogos que precisam deles:
  Forza Horizon, Forza Horizon 2, Gears of War 3, Crysis 3, FIFA Street, Need for
  Speed: Most Wanted, Rise of the Tomb Raider, Dante's Inferno, Marvel: Ultimate
  Alliance 2 e outros.
- **Menos transferências de EDRAM** na GPU: transferências que um draw sobrescreve são
  puladas e, nos jogos que permitem, a profundidade desenhada em 4× MSAA vai direto para
  a superfície 1× e as faixas do tiling predicado são desenhadas uma vez só.
- **Atalhos exatos nos shaders e pós-processamento** (decodificação do sinal das
  texturas, cargas de textura direto nas imagens, resolves diretos no host, ajuste do
  compilador do Turnip para muitos draws pequenos e pós-processamento CAS/SGSR em
  **FP16** por padrão).
- **Threads de comandos e áudio mais leves**: resolves copiados de volta para a memória
  do jogo só quando o jogo os lê, relatórios ZPD indexados por slot, envios no meio
  do quadro em lotes, constant buffers com offsets dinâmicos e descriptor sets
  reaproveitados no Turnip, **Xenolith v0.2-beta** (Smart Frame Pacer v3 e
  descompressão LDI LZX), decodificação XMA unificada por padrão, dreno de backlog
  no AAudio e ADPF quadro a quadro.
- **JIT ARM64**: JIT W^X, promoção de contexto, tratamento de NaN exato e barato,
  reservas do guest protegidas contra ABA, denormais do VMX zerados como no console,
  guarda LSE para ARMv8.0 e correções de TLSDESC / migração de fibras na CPU ARM64.
- **Economia de bateria nas esperas da CPU** (opcional).
- **Compilação de shaders assíncrona** com `VkPipelineCache` limitado com segurança e
  orçamento LRU de 4 GiB para cache de shaders (além de 46 perfis validados).

### Precisão, estabilidade e suporte a GPUs
- **Correções de renderização** verificadas no aparelho: iluminação HDR e texturas no
  Crysis 3, sombras no Forza Motorsport 4, artefatos do DiRT 3 no Turnip, Dante's
  Inferno, Marvel: Ultimate Alliance 2, Forza Horizon, menu principal e primeira fase
  do Rise of the Tomb Raider, cores do Gears of War 3, rostos nas cinemáticas de
  Halo: Reach e detecção nativa de profundidade `D24_UNORM_S8` no Turnip.
- **Estabilidade e recuperação**: rollback automático de configuração por jogo em caso
  de falha (`ProfileBootGuard`), correção nas montagens `Mount MU` e `cache:`, fim dos
  congelamentos em apresentação FIFO, atenuação suave em falhas de áudio no AAudio e
  OpenSL ES, suporte às permissões de armazenamento no Android 10 e suporte refinado ao
  Android 16/17.
- **Além do Adreno**: fallback de memória compartilhada host-coherent em **Mali / PanVK**
  e fallbacks seguros de textura em **PowerVR**.
- **Experimentais e desligados por padrão**: cache por pipeline e driver Mesa direto
  no Mali, que não foi testado em nenhum aparelho Mali.

### Ferramentas
- **Patches e cheats** que podem ser ligados com o jogo rodando.
- **Notificações do emulador** dentro do app.
- **HUD de desempenho configurável** (métricas selecionáveis: FPS, tempo de quadro,
  envios Vulkan, CPU, GPU, RAM, potência, temperaturas; além do modo compacto) e limite
  de FPS por jogo (ilimitado, ou **15, 20, 30, 40 a 120 FPS**).
- **Escala e nitidez da imagem**: FSR, CAS, SGSR1 e **SGSR1 Edge Direction** (em FP16
  por padrão).
- **ZeroFG 1.4** (experimental, desligado por padrão): motor único **RZ+** de geração
  de quadros (`Motion M.E.D.I.C.`, `HUD S.H.I.E.L.D. 2.0`, `Scene C.U.T.`, `Engine D.I.E.T.`
  e o `Pacer S.N.A.P.` do presenter) com chave **Ligado / Desligado** e multiplicadores **`x2` /
  `x3` / `x4`** (limitado à taxa de atualização da tela; exige caminho Vulkan 1.3
  qualificado — veja as [notas de integração e validação](docs/ZEROFG.md)). Também
  suporta Win-FG e LSFG (com o seu próprio `Lossless.dll`).
- **Plugins & Trainers**: `PluginLoader` Android com proteção contra path
  traversal/Zip Slip e validação de hash de módulo XEX (`plugins.toml`), chave
  global nas Configurações e gerenciamento por jogo.
- **Gerenciador de drivers** Adreno/Turnip, global ou por jogo, com verificação SHA-256.
- **Histórico de jogo** com percentis do tempo de quadro, pacote de diagnóstico em um
  toque (incluindo histórico de falhas anonimizado `exit-info.txt`), notas de
  compatibilidade locais e perfis de ajustes da comunidade.

## Desempenho

Medido num **POCO F7** (Snapdragon 8s Gen 4, Adreno 825) com Turnip (atualizado até a
v0.5.0–v0.5.1). Seu aparelho, driver e versão do jogo vão mudar estes números.

| Jogo | Testado em | Taxa de quadros | Observações |
|---|---|---|---|
| Forza Horizon | Corrida | 30 fps (limite do jogo) | ~18 ms de GPU por quadro; override que causava cintilação sob o carro removido na v0.5.1 |
| Forza Horizon 2 | Corrida | 27–30 fps | Aplicados os ajustes do Forza Horizon |
| Gears of War 3 | Campanha, Versus | 30 fps (limite do jogo) | GPU de 40 → 28 ms por quadro na cena mais pesada; cores lavadas corrigidas |
| Crysis 3 | Primeiro checkpoint | 30 fps (limite do jogo) | Eram ~22 fps; iluminação HDR e texturas corrigidas (~31 fps em regime estacionário com clocks máximos na v0.5.1) |
| Dante's Inferno | Gameplay | ~59 fps | Correções de GPU e áudio da v0.5.0 |
| Halo: Reach | Campanha, primeira missão | ~30 fps | Eram 17 fps; rostos em cinemáticas e barreiras de memexport corrigidos |
| Halo 4 | Campanha | ~26–30 fps | Cutscenes em vídeo corrigidas; resta um leve tremor de sombra |
| Need for Speed: Most Wanted | Corrida | ~21 fps | Sem forçar o clock da GPU (eram ~12 fps); travamentos na abertura e na gameplay corrigidos |
| Rise of the Tomb Raider | Menu principal, primeira fase | ~20 fps | Agora renderiza: o menu era uma tela azul chapada |
| Sonic Unleashed | Gameplay | 50–52 fps | |
| Grand Theft Auto IV | Menus, abertura | ~22 fps | Limitado pela thread de comandos da GPU |
| Red Dead Redemption | Menus, abertura | ~25 fps | Limitado pela thread de comandos da GPU |

As medições, os métodos e os planos de otimização estão em
[`performance-tests/`](performance-tests); os ajustes por jogo são explicados no
[GAME_COMPAT.md](GAME_COMPAT.md).

## Requisitos

- Android 10 ou mais novo, ARM de 64 bits (`arm64-v8a`).
- GPU com Vulkan. Adreno 7xx e 8xx com o driver Turnip são o foco principal;
  recomenda-se um Snapdragon 8 Gen 2 ou mais novo. Mali/PanVK e PowerVR contam com
  suporte experimental e fallbacks dedicados.
- Seus próprios jogos de Xbox 360, extraídos de discos ou consoles seus: imagens de
  disco (ISO), arquivos ZAR ou pacotes Games on Demand (GOD), incluindo jogos de
  múltiplos discos, atualizações e DLCs.

## Primeiros passos

1. Baixe e instale o APK pela
   [última release](https://github.com/phforner0/Xendroid-Plus/releases/latest) (as
   versões **Estáveis** são recomendadas; as **Preview** acompanham o ramo `main`).
2. Abra e siga o assistente de primeira execução: escolha sua pasta de jogos (você pode
   editá-la depois nas Configurações), junto com as pastas de atualizações e DLC.
3. Escolha um jogo na biblioteca. Durante o jogo, abra o menu pela alça na tela, ou com
   Back/Guide no controle.
4. *(Opcional)* Abra a aba **Multiplayer** para jogar online pronto para uso via
   **Xbox Live (Netplay)**, **System Link P2P** (sem relay) ou **LAN / Hotspot / VPN**,
   e use **Testar Rede & NAT** para diagnóstico STUN/UPnP em 1 toque.

## Compilando

O Xendroid+ compila com o JDK 21, o Android SDK e NDK e as ferramentas de shaders
SPIR-V. O passo a passo para Linux e Windows está no [BUILD.md](BUILD.md):

```sh
./gradlew :app:assembleRelease
```

## Documentação

- [Site oficial](https://phforner0.github.io/Xendroid-Plus/pt-BR/): documentação,
  tabela de compatibilidade e simulador interativo da interface.
- [BUILD.md](BUILD.md): compilar, testar e instalar.
- [GAME_COMPAT.md](GAME_COMPAT.md): ajustes por jogo e como são carregados.
- [docs/ZEROFG.md](docs/ZEROFG.md): notas de integração e validação do ZeroFG.
- [`performance-tests/`](performance-tests): medições no aparelho e os planos de
  otimização por trás de cada mudança.
- [docs/ui-redesign](docs/ui-redesign): o redesenho da interface;
  [docs/experiencia-em-jogo-status.md](docs/experiencia-em-jogo-status.md): situação dos
  recursos e validações pendentes.

## Créditos

- **Xendroid+**: criado e mantido por **[phforner0](https://github.com/phforner0)**.
- **XenDroid**, o port original para Android, por **[rfandango](https://github.com/rfandango)**.
- **[Xenia](https://github.com/xenia-project/xenia)** e Xenia Canary, o projeto de
  pesquisa em emulação de Xbox 360 de onde vem o núcleo de emulação.
- Geração de quadros, fontes, escala de imagem e os demais componentes de terceiros
  mantêm suas próprias licenças, listadas no [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).

## Releases

As releases seguem versionamento [SemVer](https://semver.org):

- Releases **Estáveis** (`1.2.0`) são publicadas manualmente a partir da `main`: Actions →
  Xendroid+ → Run workflow, escolhendo `patch` (correções), `minor` (novos recursos) ou
  `major` (mudança grande). O canal Stable do app acompanha essas versões, e suas notas
  reúnem tudo desde a versão estável anterior.
- Cada mudança integrada à `main` publica uma **preview** da próxima versão minor
  (`1.3.0-preview.88`, sendo 88 o número do build), oferecida no canal Preview do app.

As tags de release mantêm o formato `XenDroid-v<build>-<commit>` lido pelo atualizador
do app; releases estáveis também recebem uma tag `v1.2.0`.

## Licença

O código próprio do Xendroid+ é Copyright (C) 2026 phforner0 e colaboradores do
Xendroid+, licenciado sob a [GNU Affero General Public License v3.0 or later](LICENSE).
Qualquer pessoa que distribuir uma versão modificada, ou permitir seu uso pela rede, deve
disponibilizar o código-fonte sob a mesma licença. O código vindo do Xenia, do XenDroid e
dos componentes de terceiros mantém suas respectivas licenças; veja o
[THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).

## Aviso legal

O Xendroid+ é um projeto de código aberto, sem fins comerciais, para pesquisa,
desenvolvimento de software e testes de desempenho. Não tem vínculo com a Microsoft nem
é endossado por ela; Xbox e Xbox 360 são marcas da Microsoft Corporation.

O projeto não apoia a pirataria. Nenhum jogo, imagem de disco, firmware, arquivo de
sistema ou chave é incluído ou distribuído. Use apenas cópias de jogos que você possui,
extraídas de hardware que você possui.

## Comunidade

Participe da conversa no [Discord](https://discord.gg/uVxMcTxvQ8).

O Xendroid+ é gratuito. Se quiser ajudar a pagar servidores de compilação e aparelhos de
teste, você pode apoiar o projeto no [Buy Me a Coffee](https://buymeacoffee.com/phforner0).
É voluntário e não libera nenhum recurso.
