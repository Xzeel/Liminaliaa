# Changelog

All notable changes to **Liminalia** will be documented in this file.

---

## [1.3.2] - 2026-12-23

### Added

- Supports the latest version of Minecraft 26.4.

---

## [1.3.1] - 2026-12-19

### Added

- Added an update checker feature via Modrinth. You can check for updates in the Help & Support settings or via the mod menu.

### Changed

- Adjusting the line spacing between sentences in the settings.

---

## [1.3.0] - 2026-12-13

First public release of Liminalia, a client-side Fabric mod that adds cinematic biome and dimension title banners.

### Added

#### Core
- Biome title banners on biome change (fade-in, hold, fade-out)
- Dimension title banners on dimension change
- Configurable scale, color, position, duration, shadow, and related display options
- Support for vanilla and modded biomes and dimensions via the language system
- Biome and dimension blacklists
- Client preview and utility commands (`biomepreview`, `dimensionpreview`, `replay`, `reload`, `settings`)

#### Visual
- Adaptive title color from biome palette (fog / sky / grass)
- Optional gradient title text
- Subtitle / flavor text under the main title
- Reveal styles : fade and typewriter
- Directional slide entrance (left, right, top, bottom, random)
- Cinematic letterbox for dimension titles
- Impact flash on dimension entry
- Accent particles timed with titles
- Title echo / afterimage on fade-out

#### Exploration and UX
- Discovery mode with first-visit styling and “Discovered” badge
- Client-side exploration progress counter
- Smart suppression (combat, low health, open GUI)
- Replay last title (keybind and command)

#### Audio
- Built-in `biome` and `dimension` sounds packaged in the JAR
- Optional resource-pack overrides under the `liminalia` namespace
- Per-type sound enable, volume, and pitch controls

#### Settings
- Custom in-game Settings UI (sidebar categories)
- Categories for General, Biome Title, Dimension Title, Visual FX, Discovery, Suppression, Blacklist, Keybinds, and Help & Support
- Help & Support panel : credits, copyright, donate, links, and copy debug info
- Mod Menu integration to open the custom settings screen

#### Platform
- Fabric only
- Minecraft **26.1 – 26.3** (recommended : 26.3)
- Client-side only; no server install required

### Notes
- Default language for player-facing strings : English
- No separate resource pack is required for default sounds
