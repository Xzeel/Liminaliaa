# Changelog

All notable changes to **Liminalia** will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

---

## [1.3.3] - 2026-12-27

### Changed
- Changed the sound effects in the latest .ogg file.
- Changed the text in Discord links, Donate links, and others. and bump version from v1.3.2 to v1.3.3.

## [1.3.2] - 2026-12-23

### Added
- Support for Minecraft **26.4** and **26.4.1** (latest).

### Changed
- Minecraft support range is now **26.1 – 26.4** (Stonecutter active version remains **26.3**).

## [1.3.1] - 2026-12-19

### Added
- Modrinth update checker via Mod Menu (and Help & Support where applicable).
- Shows an update available notice with a link to the latest version on Modrinth when a newer release exists.

### Changed
- Adjusted line spacing between sentences in the settings UI.

## [1.3.0] - 2026-12-13

### Added
- Custom in-game Settings UI (sidebar categories, not a generic default config screen).
- Categories for General, Biome Title, Dimension Title, Visual FX, Discovery, Suppression, Blacklist, Keybinds, Profiles, and Help & Support.
- Help & Support panel : credits, copyright, donate, community links, bug report entry, and copy debug info.
- Mod Menu integration to open the custom settings screen.

### Changed
- Configuration is exposed through the custom Settings UI as the primary user-facing interface.

## [1.2.1] - 2026-12-10

### Added
- Multi-version support for Minecraft **26.1**, **26.2**, and **26.3**.
- Stonecutter-based multi-version build layout (Fabric only), aligned with modern Fabric multi-version practice.

### Changed
- Target environment documentation and dependency matrix updated per Minecraft line (26.1 / 26.2 / 26.3).

## [1.2.0] - 2026-12-08

### Added
- Directional slide entrance (none, left, right, top, bottom, random).
- Gradient title text (optional two-color gradient).
- Impact flash on dimension entry.
- Exploration progress counter (client-side discovery count).
- Smart suppression (combat, low health, open GUI).
- Title echo / afterimage on fade-out.
- Replay last title (keybind and `/liminalia replay`).
- Chat prefix system for command feedback : `Liminalia »` (bold gradient name, dark gray separator, gray body, bright highlight for important values).

### Changed
- Command feedback in chat always uses the Liminalia prefix style.

## [1.1.0] - 2026-12-07

### Added
- Adaptive title color from biome palette (fog / sky / grass).
- Discovery mode with first-visit styling and a “Discovered” badge.
- Cinematic letterbox for dimension titles.
- Subtitle / flavor text under the main title.
- Accent particles timed with titles.
- Reveal styles : fade and typewriter.

### Changed
- Title presentation expanded beyond basic fade-only banners.

## [1.0.1] - 2026-12-05

### Added
- Built-in `biome` and `dimension` sounds packaged inside the mod JAR.
- Optional resource-pack overrides under the `liminalia` namespace (same paths replace built-in audio).

### Changed
- Default sounds no longer require a separate resource pack to play.
- Document status set to Release.

## [1.0.0] - 2026-12-01

First public baseline of Liminalia, a client-side Fabric mod that adds cinematic biome and dimension title banners.

### Added

#### Core
- Biome title banners on biome change (fade-in, hold, fade-out)
- Dimension title banners on dimension change
- Configurable scale, color, position, duration, shadow, and related display options
- Support for vanilla and modded biomes and dimensions via the language system
- Biome and dimension blacklists
- Client preview and utility commands (`biomepreview`, `dimensionpreview`, `reload`)

#### Platform
- Fabric only
- Minecraft **26.3**
- Client-side only; no server install required

### Notes
- Default language for player-facing strings : English
- Inspired by Traveler's Titles

---

Developed with ❤️ by XzeelArcadia.  
GitHub : https://github.com/Xzeel  
Instagram : @xzeelarcadia.id
