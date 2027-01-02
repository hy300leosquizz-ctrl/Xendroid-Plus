<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/assets/xendroid-plus-logo-dark.png">
    <img src="docs/assets/xendroid-plus-logo.png" alt="Xendroid+" width="300">
  </picture>
</p>

<p align="center"><strong>Xbox 360 emulation on Android, tuned for Snapdragon and Adreno.</strong></p>

<p align="center">
  <a href="https://github.com/phforner0/Xendroid-Plus/releases/latest"><img alt="Release" src="https://img.shields.io/github/v/release/phforner0/Xendroid-Plus?label=Release&color=1E88E5"></a>
  <img alt="Android 10+" src="https://img.shields.io/badge/Android-10%2B-3DBB2E?logo=android&logoColor=white">
  <img alt="arm64-v8a" src="https://img.shields.io/badge/ABI-arm64--v8a-2B2D31">
  <img alt="Vulkan" src="https://img.shields.io/badge/Vulkan-Adreno%20%7C%20Turnip-AC162C?logo=vulkan&logoColor=white">
  <a href="LICENSE"><img alt="License AGPL-3.0" src="https://img.shields.io/badge/License-AGPL--3.0-blue"></a>
  <a href="https://phforner0.github.io/Xendroid-Plus/"><img alt="Website" src="https://img.shields.io/badge/Website-docs-0A66C2"></a>
  <a href="https://discord.gg/uVxMcTxvQ8"><img alt="Discord" src="https://img.shields.io/badge/Discord-community-5865F2?logo=discord&logoColor=white"></a>
  <a href="https://buymeacoffee.com/phforner0"><img alt="Buy Me a Coffee" src="https://img.shields.io/badge/Buy%20Me%20a%20Coffee-support-FFDD00?logo=buymeacoffee&logoColor=black"></a>
</p>

<p align="center"><b>English</b> · <a href="README.pt-BR.md">Português (Brasil)</a></p>

---

**Xendroid+** is an Xbox 360 emulator for Android, created and maintained by
**[phforner0](https://github.com/phforner0)**. It continues the XenDroid project and
builds on [Xenia](https://github.com/xenia-project/xenia), with an interface
redesigned for phones, tablets and controllers, per-game tuning applied automatically,
and performance and accuracy work measured frame by frame on real hardware.

> [!NOTE]
> Xendroid+ is experimental. How a game runs depends on the game, the device and the
> GPU driver: some titles run well, others still show glitches or do not boot.

## Highlights

### Interface and controls
- **Library** with search by name or Title ID, favorites, sorting, play time,
  *Recently played*, editable game folders, `.xendroid` XBLA shortcuts, and
  multi-disc support, fully usable with a controller.
- **Xbox 360 Experience** (optional, under **Settings → Interface → Interface style**):
  the library as the 2012 console dashboard, with channels, tiles and controller
  navigation, and every other screen in the same 2012 look
  ([docs/x360-experience.md](docs/x360-experience.md)).
- **In-game menu** with 5 pages (`Image`, `Performance`, `HUD`, `Controls`, and
  `Session`), opened from the touch handle, Back/Guide, or shoulder buttons (`LB`/`RB`).
- **Visual Save States**: PPSSPP-style in-game overlay with WebP thumbnails,
  *Undo Last Load*, 2D controller navigation, and cross-restart loading (`XSAV v3`
  + `'ARLC'` V2).
- **First-run assistant**, gamer profiles, offline Xbox Live sign-in for DLCs, save
  backup and restore (with a recovery journal and a trash, plus a full per-game
  backup of saves, settings, your patches and touch layout in one file), and title
  update / DLC installation.
- **Touch and physical controls**: layout editor, customizable touch macro
  buttons, quick touch presets, adaptive sticks, touch camera, button/stick slide,
  full-range analog triggers, button remapping, Sony HID auto-remap with
  PlayStation glyphs and dual-motor rumble envelope, P2–P4 controller slots,
  handheld vibration fallback via Android `VibratorManager` with controller
  testing, and external display output.
- **Online Multiplayer & Zero-Relay P2P** (**Multiplayer** hub in the navigation
  bar):
  - **Xbox Live (Netplay)** with **out-of-the-box sign-in** for existing and newly
    created local profiles (automatic in-memory online XUID, Gold tier, and
    `XPROPERTY_GAMER_PUID` — no `.toml` edits needed, preserving on-disk `Account`
    files, offline save XUIDs, and pure local sign-in in Offline / System Link
    modes), powered by `Xenia-WebServices` (configurable server URLs), live
    **Lobby Browser** with active session/player counts per Title ID, and clickable
    `xendroid://join` invite deep-links.
  - **System Link P2P (no relay required)** using dual-stack IPv6+IPv4 ICE
    (`libjuice`), automatic UPnP IGD port mapping, 1-tap **STUN/NAT diagnostics**,
    optional Cloudflare Worker signaling, in-game P2P overlay, compatibility/desync
    guard, and configurable **Port Offset**.
  - **LAN / Hotspot / VPN** zero-config discovery plus optional **`XDR1` room-code
    relay** as an advanced CGNAT fallback.

### Performance, measured on device
- **Per-game settings** applied when a title starts, for the games that need them:
  Forza Horizon, Forza Horizon 2, Gears of War 3, Crysis 3, FIFA Street, Need for
  Speed: Most Wanted, Rise of the Tomb Raider, Dante's Inferno, Marvel: Ultimate
  Alliance 2 and more.
- **Fewer EDRAM transfers** on the host GPU: transfers a draw overwrites are skipped,
  and in the games that allow it, depth drawn at 4× MSAA lands straight in its 1×
  surface and predicated tiling bands are drawn once.
- **Exact shader and post-processing fast paths** (texture sign decoding, direct
  image loads, direct host resolves, Turnip shader compiler tuning for small draws,
  and default **FP16** CAS/SGSR post-processing).
- **Lighter command and audio threads**: on-demand resolve readbacks, ZPD
  slot-indexed pending reports, mid-frame batching, dynamic UBO offsets and
  descriptor-set reuse on Turnip, **Xenolith v0.2-beta** Smart Frame Pacer v3 and
  LDI LZX decompression, unified XMA audio decoding by default, AAudio backlog
  drain, and per-frame ADPF.
- **ARM64 JIT**: W^X JIT, context promotion, cheap exact NaN handling, ABA-safe guest
  reservations, VMX denormal flushing, ARMv8.0 LSE guards, and ARM64 TLSDESC /
  fiber CPU-migration fixes.
- **Battery saver for CPU waits** (optional).
- **Asynchronous shader compilation** with a capped persistent `VkPipelineCache`
  and 4 GiB LRU shader cache budget (plus 46 validated game profiles).

### Accuracy, stability and GPU support
- **Rendering fixes** verified on device: Crysis 3 HDR lighting and textures, Forza
  Motorsport 4 shadows, DiRT 3 Turnip artifacts, Dante's Inferno, Marvel: Ultimate
  Alliance 2, Forza Horizon, Rise of the Tomb Raider main menu and first level, Gears
  of War 3 colors, Halo: Reach cutscene faces, and native `D24_UNORM_S8` depth
  probing on Turnip.
- **Stability and recovery**: automatic per-game config rollback on crash
  (`ProfileBootGuard`), fixed `Mount MU` and `cache:` mounts, FIFO presentation stall
  fix, smooth AAudio and OpenSL ES underrun fade, Android 10 storage permissions
  support, and Android 16/17 polish.
- **Beyond Adreno**: direct host-coherent shared memory fallback on **Mali / PanVK**
  and safe texture fallbacks on **PowerVR**.
- **Experimental and off by default**: per-pipeline cache, and a direct Mesa driver
  on Mali that has not been tested on any Mali device.

### Tools
- **Patches and cheats** that can be turned on while the game runs.
- **In-app emulator notifications**.
- **Configurable Performance HUD** (selectable metrics: FPS, frame time, Vulkan
  submits, CPU, GPU, RAM, power, temperatures; plus compact mode) and per-game
  frame-rate limits (unlimited, or **15, 20, 30, 40 to 120 FPS**).
- **Output scaling and sharpening**: FSR, CAS, SGSR1 and **SGSR1 Edge Direction**
  (FP16 by default).
- **ZeroFG 1.4** (experimental, off by default): unified **RZ+** frame-generation
  engine (`Motion M.E.D.I.C.`, `HUD S.H.I.E.L.D. 2.0`, `Scene C.U.T.`,
  `Engine D.I.E.T.` and the presenter's `Pacer S.N.A.P.`) with an **On / Off** toggle and **`x2` / `x3` / `x4`**
  multipliers (capped by display refresh rate; requires a qualified Vulkan 1.3 path
  — see [integration and validation notes](docs/ZEROFG.md)). Also supports Win-FG
  and LSFG (with your own `Lossless.dll`).
- **Plugins & Trainers**: Android `PluginLoader` with path-traversal/Zip-Slip
  hardening and XEX module-hash validation (`plugins.toml`), global toggle in
  Settings and per-game management UI.
- **Driver manager** for Adreno/Turnip drivers, global or per game, with SHA-256
  checks.
- **Play history** with frame-time percentiles, one-tap diagnostics bundle (including
  redacted crash history `exit-info.txt`), local compatibility notes and community
  settings profiles.

## Performance snapshot

Measured on a **POCO F7** (Snapdragon 8s Gen 4, Adreno 825) with Turnip (updated
through v0.5.0–v0.5.1). Your device, driver and game version will change these
numbers.

| Game | Tested in | Frame rate | Notes |
|---|---|---|---|
| Forza Horizon | Racing | 30 fps (game cap) | ~18 ms GPU time per frame; under-car flicker quirk override removed in v0.5.1 |
| Forza Horizon 2 | Racing | 27–30 fps | Forza Horizon's settings applied |
| Gears of War 3 | Campaign, Versus | 30 fps (game cap) | GPU 40 → 28 ms per frame in its heaviest scene; washed-out colors fixed |
| Crysis 3 | First checkpoint | 30 fps (game cap) | Up from ~22 fps; HDR lighting and textures fixed (~31 fps steady state with max clocks in v0.5.1) |
| Dante's Inferno | Gameplay | ~59 fps | v0.5.0 GPU and audio fixes |
| Halo: Reach | Campaign, first mission | ~30 fps | Up from 17 fps; cutscene faces and memexport barriers fixed |
| Halo 4 | Campaign | ~26–30 fps | Video cutscenes fixed; a small shadow flicker remains |
| Need for Speed: Most Wanted | Racing | ~21 fps | Without forcing the GPU clock (was ~12 fps); boot and gameplay crashes fixed |
| Rise of the Tomb Raider | Main menu, first level | ~20 fps | Renders now: the menu was a flat blue screen |
| Sonic Unleashed | Gameplay | 50–52 fps | |
| Grand Theft Auto IV | Menus, intro | ~22 fps | Limited by the GPU command thread |
| Red Dead Redemption | Menus, intro | ~25 fps | Limited by the GPU command thread |

The measurements, methods and optimization plans are in
[`performance-tests/`](performance-tests); per-game settings are explained in
[GAME_COMPAT.md](GAME_COMPAT.md).

## Requirements

- Android 10 or newer on 64-bit ARM (`arm64-v8a`).
- A Vulkan GPU. Adreno 7xx and 8xx with the Turnip driver are the main target; a
  Snapdragon 8 Gen 2 or newer is recommended. Mali/PanVK and PowerVR have
  experimental support with dedicated fallbacks.
- Your own Xbox 360 games, dumped from discs or consoles you own: disc images (ISO),
  ZAR archives or Games on Demand (GOD) packages (including multi-disc titles, title
  updates and DLCs).

## Getting started

1. Download and install the APK from the
   [latest release](https://github.com/phforner0/Xendroid-Plus/releases/latest)
   (**Stable** releases are recommended; **Preview** builds track `main` updates).
2. Open it and follow the first-run assistant: pick your games folder (you can edit
   folders later in Settings), along with folders for title updates and DLC.
3. Choose a game in the library. While playing, open the in-game menu from the touch
   handle, or with Back/Guide on a controller.
4. *(Optional)* Open the **Multiplayer** tab to play online out-of-the-box via
   **Xbox Live (Netplay)**, **System Link P2P** (no relay), or **LAN / Hotspot / VPN**,
   and use **Test Network & NAT** for 1-tap STUN/UPnP diagnostics.

## Building from source

Xendroid+ builds with JDK 21, the Android SDK and NDK, and the SPIR-V shader
toolchain. The full setup for Linux and Windows hosts is in [BUILD.md](BUILD.md):

```sh
./gradlew :app:assembleRelease
```

## Documentation

- [Official website](https://phforner0.github.io/Xendroid-Plus/): documentation,
  compatibility overview and interactive UI simulator.
- [BUILD.md](BUILD.md): building, testing and installing.
- [GAME_COMPAT.md](GAME_COMPAT.md): per-game settings and how they are loaded.
- [docs/ZEROFG.md](docs/ZEROFG.md): ZeroFG integration and validation notes.
- [`performance-tests/`](performance-tests): device measurements and the optimization
  plans behind each change.
- [docs/ui-redesign](docs/ui-redesign): the interface redesign;
  [docs/experiencia-em-jogo-status.md](docs/experiencia-em-jogo-status.md): feature
  status and pending validation.

## Credits

- **Xendroid+**: created and maintained by **[phforner0](https://github.com/phforner0)**.
- **XenDroid**, the original Android port, by **[rfandango](https://github.com/rfandango)**.
- **[Xenia](https://github.com/xenia-project/xenia)** and Xenia Canary, the Xbox 360
  emulator research project the emulation core comes from.
- Frame generation, fonts, upscaling and the other third-party components keep their
  own licenses, listed in [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).

## Releases

Releases carry a [SemVer](https://semver.org) version:

- **Stable** releases (`1.2.0`) are published by hand from `main`: Actions → Xendroid+ →
  Run workflow, with `release` set to `patch` (fixes), `minor` (new features) or `major`
  (a big change). The app's Stable update channel follows them, and their notes gather
  everything since the previous stable release.
- Every change merged into `main` publishes a **preview** of the next minor version
  (`1.3.0-preview.88`, 88 being the build number), offered by the app's Preview channel.

Release tags keep the `XenDroid-v<build>-<commit>` form the app's updater reads; stable
releases also get a `v1.2.0` tag.

## License

Xendroid+'s own code is Copyright (C) 2026 phforner0 and the Xendroid+ contributors,
licensed under the [GNU Affero General Public License v3.0 or later](LICENSE). Anyone
who distributes a modified version, or lets people use one over a network, has to
publish its source code under the same license. Code that came from Xenia, XenDroid and
the third-party components keeps its own license; see
[THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).

## Legal

Xendroid+ is a non-commercial, open-source project for research, software development
and performance testing. It is not affiliated with or endorsed by Microsoft; Xbox and
Xbox 360 are trademarks of Microsoft Corporation.

The project does not condone piracy. No games, disc images, firmware, system files or
keys are included or distributed. Use only backups of games you own, dumped from
hardware you own.

## Community

Join the discussion on [Discord](https://discord.gg/uVxMcTxvQ8).

Xendroid+ is free. If you'd like to help pay for its build servers and test devices, you
can support it on [Buy Me a Coffee](https://buymeacoffee.com/phforner0). It's voluntary
and doesn't unlock any features.
