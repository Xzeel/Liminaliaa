<p align="center">
  <img src=".github/assets/liminalia.png" width="256" alt="Liminalia Logo">
</p>

<h1 align="center">Liminalia</h1>
<p align="center"><em>Cinematic location titles when crossing biomes and dimensions.</em></p>

<p align="center">
  <a href="https://github.com/Xzeel/Liminaliaa/releases"><img src="https://shieldcn.dev/github/Xzeel/Liminaliaa/release.svg?label=Release&color=AC92FB" alt="Releases"></a>
  <a href="https://github.com/Xzeel/Liminaliaa/releases"><img src="https://shieldcn.dev/github/Xzeel/Liminaliaa/downloads.svg?label=Downloads&color=AC92FB" alt="Downloads"></a>
  <a href="https://github.com/Xzeel/Liminaliaa"><img src="https://shieldcn.dev/github/Xzeel/Liminaliaa/stars.svg?label=Stars&color=AC92FB" alt="Stars"></a>
  <img src="https://shieldcn.dev/github/Xzeel/Liminaliaa/license.svg?label=License&color=AC92FB" alt="License">
  <img src="https://shieldcn.dev/badge/Loader-Fabric.svg?color=AC92FB" alt="Loader">
</p>

<div align="center">

**Liminalia** is a **client-side Fabric mod** that turns every biome and dimension transition into a short, RPG-style title sequence. When you enter a new biome or cross into another dimension, a polished title banner appears with configurable animation, color, sound, and optional cinematic effects, without changing gameplay or requiring a server install.

Inspired by [**Traveler's Titles**](https://modrinth.com/mod/travelers-titles), Liminalia focuses on deeper visual control, modern Fabric support (Minecraft **26.1–26.4**), and an in-game settings experience built for immersion rather than defaults alone.

</div>

## Features

### Core titles
- **Biome title banners** with smooth fade-in, hold, and fade-out
- **Dimension title banners** with larger scale and stronger presence
- Full control over **scale, color, screen position, duration, shadow**, and more
- Works with **vanilla and modded** biomes and dimensions via the language system
- **Blacklists** for biomes and dimensions you prefer to skip
- **Preview and debug commands** to test titles without traveling

### Visual depth
- **Adaptive color** : title color can follow biome fog, sky, or grass palette
- **Gradient title text** : optional two-color gradients
- **Subtitle / flavor text** : a secondary line under the main title
- **Reveal styles** : fade or typewriter
- **Directional slide entrance** : titles can enter from the edges of the screen
- **Cinematic letterbox** on dimension changes
- **Impact flash** : a brief adaptive-color screen flash when entering a dimension
- **Accent particles** : lightweight bursts timed with the title
- **Title echo / afterimage** : a soft ghost trail during fade-out

### Exploration and comfort
- **Discovery mode** : first visits can use distinct styling and a “Discovered” badge
- **Exploration progress counter** : client-side count of biomes you have found
- **Smart suppression** : hold titles during combat, low health, or open GUIs
- **Replay last title** : keybind or command to show the most recent title again

### Audio
- **Built-in sounds** shipped inside the mod JAR (`biome` and `dimension`)
- Optional **resource pack override** under the `liminalia` namespace if you want custom audio
- Volume, pitch, and per-type enable/disable in settings

### Configuration
- Dedicated **Custom Settings UI** (sidebar + categories), not a bare default config screen
- Categories for General, Biome Title, Dimension Title, Visual FX, Discovery, Suppression, Blacklist, Keybinds, and Help & Support
- **Help & Support** panel with credits, copyright, donate link, community links, bug reporting, and copy-debug-info
- Config file on disk for advanced users; Mod Menu opens the custom UI when available

---

## Compatibility

| Requirement | Details |
|-------------|---------|
| **Loader** | Fabric only |
| **Minecraft** | 26.1 – 26.4 (recommended : 26.3) |
| **Side** | Client-side only |
| **Server** | Not required |

Liminalia does not alter gameplay rules. Other clients on a multiplayer server do not need the mod installed. It is designed to stay lightweight: titles, optional particles, and short-lived effects only when a transition occurs.

---

## Installation

1. Install [**Fabric Loader**](https://fabricmc.net/) for your Minecraft version.
2. Install [**Fabric API**](https://modrinth.com/mod/fabric-api).
3. Place the Liminalia JAR into your `mods` folder.
4. (Optional) Install [**Mod Menu**](https://modrinth.com/mod/modmenu) to open settings from the Mods list.

Default title sounds are already included. No separate resource pack is required unless you want to replace them.

---

## Commands (client)

Useful for tuning and content creation (permissions / singleplayer as applicable) :

- `/liminalia biomepreview <biome_id>`
- `/liminalia dimensionpreview <dimension_id>`
- `/liminalia replay`
- `/liminalia reload`
- `/liminalia settings` (opens the custom settings screen, if enabled)

---

## Customization via language / resource packs

You can override display names, colors, and subtitles through language entries (including resource packs), for example :

- `liminalia.biome.<namespace>.<path>`
- `liminalia.biome.<namespace>.<path>.color`
- `liminalia.biome.<namespace>.<path>.subtitle`
- `liminalia.dimension.<namespace>.<path>`
- `liminalia.dimension.<namespace>.<path>.color`
- `liminalia.dimension.<namespace>.<path>.subtitle`

Sound overrides use the `liminalia` namespace (`biome.ogg`, `dimension.ogg`) in a resource pack if you prefer custom audio over the built-in files.

---

## Credits

- Developer : **XzeelArcadia** and **Lumistra Labs**  
- Inspiration : [**Traveler's Titles**](https://modrinth.com/mod/travelers-titles) **by YUNG-GANG**
- License : [**GNU General Public License v3.0 (GPL-3.0)**](LICENSE)  

---

## Support

Issues, feedback, and compatibility reports are welcome through the project’s issue tracker or community channels linked on the project page. When reporting a problem, include Minecraft version, Fabric Loader version, Fabric API version, and a short description of what you expected versus what happened. The in-game **Copy debug info** action (Help & Support) can help gather that context quickly.
