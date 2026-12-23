# Liminalia 1.3.2

Client-side cinematic biome and dimension title banners for Minecraft 26.1 to 26.4 (Fabric). Minimum 26.1 (includes 26.1.1 and 26.1.2), latest 26.4 / 26.4.1, Stonecutter active version 26.3. Sounds are bundled in the jar.

## Changes in 1.3.2

Minecraft 26.4 and 26.4.1 support. No gameplay or config changes.

| Item | Value |
|---|---|
| Stonecutter versions | 26.1, 26.2, 26.3, 26.4 (`stonecutter active "26.3"` unchanged) |
| 26.4 target | compiled against Minecraft 26.4.1, Fabric API `0.170.0+26.4.1`, Fabric Loader 0.20.1, Mod Menu `22.0.0-rc.3`; the jar declares `>=26.4 <26.5` |
| Fabric API 26.4.1 | version string confirmed in the Fabric API Maven metadata and on Modrinth (`0.170.0+26.4.1`, game versions 26.4 and 26.4.1) |
| Mod Menu 26.4 | `22.0.0-rc.3` is the newest Modrinth build listing 26.4 and 26.4.1; it is a release candidate, bump it when a stable 22.x is published |
| Loom / Gradle | Loom 1.20.2 (1.19.4 fails on 26.4.1 with `NumberFormatException: "3-mojang"` because Mojang renamed LWJGL to `3.4.3-mojang`; fixed since Loom 1.19.7, fabric-loom #1683), wrapper Gradle 9.9.2; the minimum Gradle of Loom 1.20 was not read from its release notes |
| GUI/HUD/command changes in 26.4 | `Screen#extractRenderState(GuiGraphicsExtractor)` and `HudElement#extractRenderState(GuiGraphicsExtractor)` lose their mouse, delta and `DeltaTracker` parameters; mouse and partial tick come from `graphics.mouseX()`, `graphics.mouseY()`, `graphics.partialTicks()` (names taken from third-party 26.4 port pages, not from the jar). `SharedSuggestionProvider` is removed, `FabricClientCommandSource#registryAccess()` is gone, and `SimpleSoundInstance#forUI` takes a `Holder<SoundEvent>`. Handled by `compat/<version>/java` (`CompatScreen`, `CompatHudElement`, `GameCompat#uiSound/clickSound`) and the version-independent `ResourceSuggestions` (plain Brigadier suggestions) |
| New property | `compat_version` in each `versions/<mc>/gradle.properties` selects the `compat/<version>` source folder (26.4 builds against Minecraft 26.4.1 but uses `compat/26.4`) |
| Not verified for 26.4 | `GuiGraphicsExtractor#mouseX/mouseY/partialTicks` return types, `Holder.direct`, `Gui#setScreen`/`Gui#screen()` (seen only in a third-party port), `GuiGraphicsExtractor#enableScissor/fill/text`, Mod Menu 22 API (checked only against an older cached copy of the 26.4 branch) |

## Verification status

| Check | Result |
|---|---|
| `javac --release 25 -Xlint:all` against hand-written stubs of Minecraft, Fabric and Mod Menu, compiled once per version variant (26.1, 26.2, 26.3, 26.4 compat sources; the 26.4 stub follows the documented `extractRenderState(GuiGraphicsExtractor)`) | no warnings |
| 114 unit tests (settings model plus update checker: version ordering, Modrinth JSON parsing, selection by channel/game version/loader, service states and caching, HTTP source against a local server incl. 404/410/429, oversized and malformed bodies), run with a minimal local runner | passed |
| `./gradlew build` against real Minecraft 26.3 | **not run** (Fabric Maven and Mojang servers were unreachable) |
| In-game test | **not run** |
| Stonecutter DSL (`create`, `versions`, `vcsVersion`, `stonecutter active`) | checked against the Stonecutter 0.9 plugin source; plugin 0.10.1 itself and Gradle resolution **not run** (plugin portal and Kikugie Maven unreachable) |
| Fabric API symbols used by the mod | present in the 26.1.2, 26.2 and 26.3 branch sources; vanilla differences between 26.1, 26.2 and 26.3 are unknown, so no version conditionals are used |
| Fabric API, Fabric Loader, Mod Menu per version | taken from the PRD matrix; coordinates not resolved against Maven |
| Screen, Button, EditBox, `Screen#extractBackground`, `mouseClicked(MouseButtonEvent, boolean)`, `mouseScrolled(double, double, double, double)`, `MouseButtonEvent#button()`, `Minecraft#setScreen` (26.1) vs `Gui#setScreen` (26.2, 26.3) | signatures seen in Fabric API 26.1.2, 26.2 and 26.3 sources (mixins, test mods); real vanilla jars not checked |
| Mod Menu `ModMenuApi#getUpdateChecker`, `UpdateChecker#checkForUpdates`, `UpdateInfo`, `UpdateChannel#getUserPreference` | read from the Mod Menu `26.3` and `26.1` branch sources (identical); Mod Menu `18.0.0-alpha.8` / `21.0.2` jars not resolved |
| Modrinth `GET /v2/project/{slug}/version` (`loaders`, `game_versions`, `include_changelog`), User-Agent rule, 300 req/min | read from docs.modrinth.com; live request **not run** (network blocked) |
| `Util.getPlatform().openUri(URI)`, `Minecraft#keyboardHandler#setClipboard(String)`, `EditBox#getValue/setTextColor`, `MouseButtonEvent` record being the click event type | **unverified**; first places to look if compilation fails |

Checked against the Fabric API `26.3` branch source: `KeyMappingHelper#registerKeyMapping`, `KeyMapping.Category#register`, `AttackEntityCallback`, `GuiGraphicsExtractor#enableScissor/disableScissor`, `Component#withColor(int)`, `MutableComponent#withStyle(ChatFormatting...)`, HUD elements, client commands, lifecycle and tick events, permission API, `EnvironmentAttributes` and `EnvironmentAttributeMap#contains/applyModifier`, `ARGB#colorFromFloat`, `ClientLevel#getBlockTint` with `BiomeColors.GRASS_COLOR_RESOLVER`, `Registry#getValue(Identifier)`.

Not verified against real 26.3 jars; check these first if compilation fails: `SimpleSoundInstance#forUI` parameter order (pitch, volume), `Language#has`, `Component#getString`, `SharedSuggestionProvider#levels`, `ChunkSource#hasChunk`, `GuiGraphicsExtractor#pose()/fill/text`, `LocalPlayer#getHealth/getMaxHealth/sendSystemMessage`, `Component#empty`, `InputConstants.KEY_R`, scissor rectangles being independent of the current pose (vertical gradient) and the coordinates of Mod Menu 21.0.2 and 18.0.0-alpha.8.

## Build

Requires JDK 25 and Gradle 9.8 or newer for 26.4 (9.6 for the others) (the wrapper is included). Build strategy: Stonecutter with `versions/26.1`, `versions/26.2`, `versions/26.3`, `versions/26.4`; each directory holds the Minecraft, Fabric API and Mod Menu versions of that target. API differences between the versions live in `compat/<version>/java` (`GameCompat`, `CompatScreen`).

```
./gradlew :26.1:build
./gradlew :26.2:build
./gradlew :26.3:build
./gradlew :26.4:build
./gradlew build
```

Output: `versions/<mc>/build/libs/Liminalia-1.3.2+<mc>.jar`. The 26.1 jar declares `>=26.1 <26.2` (covers 26.1.1 and 26.1.2), the 26.2 jar `>=26.2 <26.3`, the 26.3 jar `>=26.3 <26.4`, the 26.4 jar `>=26.4 <26.5` (file name ends in `+26.4.1`). Switch the version the IDE works on by changing `stonecutter active` in `stonecutter.gradle.kts`. Development client: `./gradlew :26.3:runClient`. `.github/workflows/build.yml` builds all four versions and uploads each jar.

## Install

Place the jar and Fabric API in `mods/`. Mod Menu is optional; without it open the settings with `/liminalia settings` or the Open Liminalia Settings keybind (unbound by default).

## Changes in 1.3.1

Modrinth Update Checker (PRD section 2.23). Notification and link only; nothing is downloaded or installed.

| Part | Behaviour |
|---|---|
| Mod Menu present | `LiminaliaModMenu#getUpdateChecker` supplies an `UpdateChecker`, so Mod Menu shows "An update is available: vX on Modrinth" with the link in the detail panel. It follows the Mod Menu update channel preference and its own on/off switch |
| Mod Menu absent | Fallback: one background query to the Modrinth API after the client starts; the result shows under Help & Support > Updates (version, View Update button) |
| Query | `GET https://api.modrinth.com/v2/project/<slug>/version` filtered to `fabric` and the running Minecraft version, identifying `User-Agent`, 10 s connect / 15 s request timeout, 1 MiB response cap |
| Selection | Highest semver newer than the installed version on an allowed channel (release only in fallback); build metadata such as `+26.3` is ignored |
| Failure | Offline, 404, 410 (API v2 removed), 429, bad JSON: silent (debug log only), retried on the next check |
| Config | `general.update_checker_enabled` (default true), toggle under General |
| Metadata | `modrinth_slug` in `gradle.properties` (currently `liminalia`) is written to `fabric.mod.json` (`custom.liminalia.modrinth`, `contact.homepage`) |

Set `modrinth_slug` to the real Modrinth project slug or id before publishing; a wrong slug yields 404 and no notification.

## Changes in 1.3.0

Custom Settings UI (PRD section 2.22). Cloth Config is no longer used at all (no screen, no dependency); settings are stored with Gson as before.

| Part | Behaviour |
|---|---|
| Layout | Dark panel, left sidebar with logo, DONE, ten categories and Reset Category; scrollable content with label, short description and a control per row |
| Categories | General, Biome Title, Dimension Title, Visual FX, Discovery, Suppression, Blacklist, Keybinds, Profiles, Help & Support |
| Controls | ON/OFF toggles, cycle buttons for enums, `-` / `+` steppers with a clickable value bar (click sets the value), text fields with hex validation and a color swatch, add/remove list editor for the blacklist |
| Saving | Changes apply to the live config immediately; DONE, Esc or closing writes `liminalia.json` |
| Reset | Reset Category asks for a second click; Profiles has Reset Everything |
| Profiles | Three slots stored in `config/liminalia-profiles/slot1..3.json` |
| Help & Support | Donate, Discord, Wiki, Report a bug (fixed links defined in `SupportLinks`, not editable by the user), Copy debug info, credits, copyright, version line |
| Access | Mod Menu Config button, `/liminalia settings` (alias `/liminalia config`), optional unbound keybind |

Differences from the PRD sketch: numeric options use steppers and a click-to-set bar instead of draggable sliders, and the replay keybind is rebound in Options > Controls (the Keybinds page explains where). Donate, Discord, Wiki and bug URLs have no defaults because no real URLs were provided.

## Changes in 1.2.1

Multi-version support for Minecraft 26.1, 26.2 and 26.3 through Stonecutter. No gameplay or config changes.

## Features in 1.2.0

| Feature | Behaviour |
|---|---|
| Directional slide | `slide_direction`: `none`, `left`, `right`, `top`, `bottom`, `random`. The title moves in from that side while fading. `slide_distance` is a fraction of the screen (1.0 starts off-screen), `slide_ticks` the duration, `slide_easing` is `linear`, `ease_out` or `ease_in_out`. With `typewriter`, the slide finishes first and typing starts afterwards. The particle burst waits until the slide ends. Dimension default: `bottom`. |
| Gradient text | `gradient_enabled`, `gradient_color_start` (empty = the resolved title color, so adaptive color works as the start), `gradient_color_end`, `gradient_direction` (`horizontal` per character, `vertical` in horizontal bands). Applies to the title line only. Dimension default: gold to orange. |
| Impact flash | Dimension titles only. Full-screen flash in the title color, `impact_flash_intensity` (0.35), `impact_flash_ticks` (4-12, default 8), decays quickly. |
| Exploration counter | Biome titles only. `counter_format` supports `{count}` (biomes discovered, including the current first visit) and `{total}` (biomes in the client registry). Needs discovery mode on. |
| Smart suppression | Holds titles while in combat (damage taken or an attack on a living entity within `combat_cooldown_ticks`), below `low_health_threshold` of max health, or with a screen open. `action` is `queue` (shown when the condition ends, dropped after `queue_timeout_ticks`) or `skip`. Every condition has its own switch. |
| Title echo | 1-3 fading ghost copies of title and subtitle that rise and grow slightly during fade-out. |
| Replay last title | Keybind (default `R`, change it under Controls > Liminalia) and `/liminalia replay`. Replays title, subtitle, sound, particles, flash and letterbox. Does not count as a discovery and ignores suppression. |
| Chat prefix | Every command message starts with a bold violet gradient `Liminalia`, a dark gray `»`, gray body text and white highlighted values. |

Not implemented: suppression for "other cinematics", because vanilla offers no reliable signal for it. The cooldown between titles is the existing `biome_cooldown_ticks`.

## Features in 1.1.0

| Feature | Behaviour |
|---|---|
| Adaptive color | Title color follows the biome: fog color, then sky color, then grass tint, then the configured color. The result is lifted to a readable brightness and saturation. A color key in a language file always wins. On by default for biomes, off for dimensions. A dimension title uses the biome at the player's position and waits up to 2 seconds for the chunk to load. |
| Discovery mode | First visit to a biome or dimension uses `scale_multiplier`, shows a badge above the title and plays the sound at a higher pitch. Visits are stored in `config/liminalia-discovery.json`, written on a background thread. Stored per client, not per world. |
| Cinematic letterbox | Dimension titles only. Black bars at the top and bottom fade with the title. Biome titles stay clean. |
| Subtitle | Second line from the key `liminalia.biome.<ns>.<path>.subtitle` or `liminalia.dimension.<ns>.<path>.subtitle`. Nothing is shown when the key is missing. English text for all vanilla biomes and dimensions is included. |
| Accent particles | A short burst around the title, drawn on the HUD. Styles: `sparkle`, `dot`, `ember`. Count is capped at 64. |
| Reveal style | `fade`, or `typewriter` (title first, then subtitle, optional blinking caret). The hold time starts after typing finishes. |

Accent particles are screen-space sprites, not vanilla world particles, so they work without registry lookups and stay aligned with the title at any GUI scale. `particle_style` therefore takes the three styles above, not vanilla particle type names.

## Commands

| Command | Effect |
|---|---|
| `/liminalia biomepreview <id> [discovery]` | Show a biome title; `discovery` previews the first-visit style |
| `/liminalia dimensionpreview <id> [discovery]` | Show a dimension title |
| `/liminalia reload` | Reload `config/liminalia.json` |
| `/liminalia replay` | Replay the last title (no permission needed, same as the keybind) |
| `/liminalia discovery reset` | Clear discovery data |

Allowed in singleplayer, or on servers with game master permission. Previews ignore `enabled`, the blacklist and discovery tracking. A biome preview uses the previewed biome's fog or sky color.

## Configuration

`config/liminalia.json` is created on first start. JSON is used instead of TOML to avoid an extra dependency. Missing keys use defaults; invalid values are clamped or replaced.

| Section | Keys |
|---|---|
| `general` | `enabled`, `show_on_world_join`, `biome_stability_ticks` (10), `biome_cooldown_ticks` (60), `biome_repeat_cooldown_ticks` (200) |
| `biome_title`, `dimension_title` | `enabled`, `scale`, `color`, `adaptive_color`, `fade_in_ticks`, `display_ticks`, `fade_out_ticks`, `reveal_style` (`fade`/`typewriter`), `typewriter_chars_per_tick` (1.0), `typewriter_caret`, `x_position`, `y_position`, `shadow`, `outline`, `outline_color`, `background`, `background_color`, `background_opacity`, `subtitle_enabled`, `subtitle_scale` (0.55), `accent_particles`, `particle_style`, `particle_count` (16), `slide_direction`, `slide_distance` (0.25), `slide_ticks` (14), `slide_easing`, `gradient_enabled`, `gradient_color_start`, `gradient_color_end`, `gradient_direction`, `title_echo`, `echo_layers` (2, max 3), `echo_offset` (4), `play_sound`, `sound_volume` (0-1), `sound_pitch` (0.5-2) |
| `dimension_title` only | `letterbox_enabled`, `letterbox_height` (0.10, max 0.3), `letterbox_opacity` (0.9), `impact_flash`, `impact_flash_intensity` (0.35), `impact_flash_ticks` (8) |
| `discovery` | `enabled`, `badge_text`, `scale_multiplier` (1.15), `color_override` (empty = none), `sound_pitch_multiplier` (1.15), `exploration_counter`, `counter_format` |
| `smart_suppression` | `enabled`, `suppress_in_combat`, `combat_cooldown_ticks` (40), `suppress_low_health`, `low_health_threshold` (0.3), `suppress_when_gui_open`, `action` (`queue`/`skip`), `queue_timeout_ticks` (600) |
| `blacklist` | `biomes`, `dimensions` (lists of ids) |

Changes from 1.0.x: `hide_with_hud` was removed because vanilla already hides every HUD layer with F1. Old files that still contain it load without error.

## Sounds

`biome.ogg` and `dimension.ogg` are bundled (`assets/liminalia/sounds/`, registered in `sounds.json`). A resource pack with the same paths overrides them. `play_sound`, `sound_volume` and `sound_pitch` are set per title type.

`pack.mcmeta` for such a pack (97.1 is the value announced for 26.3 Pre-Release 1; raise it if the game reports the pack as outdated):

```json
{
  "pack": {
    "description": "Liminalia sounds",
    "min_format": [97, 1],
    "max_format": 97
  }
}
```

## Names, colors and subtitles

Resource pack language keys (`/` in an id path becomes `.`):

```json
{
  "liminalia.biome.minecraft.plains": "Golden Fields",
  "liminalia.biome.minecraft.plains.color": "a1b2c3",
  "liminalia.biome.minecraft.plains.subtitle": "Wind over open grass",
  "liminalia.dimension.minecraft.the_nether.color": "ff4444"
}
```

Name order: Liminalia key, then `biome.*` / `dimension.*`, then a formatted id.

## Project layout

| Path | Purpose |
|---|---|
| `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties` | Build setup and versions |
| `gradle/`, `gradlew`, `gradlew.bat` | Gradle wrapper |
| `.github/workflows/build.yml` | CI build |
| `LiminaliaClient.java` | Entrypoint and wiring |
| `config/LiminaliaConfig.java` | Config root |
| `config/GeneralSettings.java`, `TitleSettings.java`, `DimensionTitleSettings.java`, `DiscoverySettings.java`, `BlacklistSettings.java` | Config sections and limits |
| `config/SuppressionSettings.java` | Smart suppression settings |
| `config/RevealStyle.java`, `ParticleStyle.java`, `SlideDirection.java`, `SlideEasing.java`, `GradientDirection.java`, `SuppressionAction.java` | Config enums |
| `config/ConfigManager.java` | Load, merge, save, reload |
| `discovery/DiscoveryTracker.java` | Visited biomes and dimensions, async save |
| `title/TitleCoordinator.java` | Client tick flow |
| `title/BiomeTitleHandler.java`, `BiomeChangeTracker.java` | Biome detection, stability and cooldown |
| `title/DimensionTitleHandler.java` | Dimension detection |
| `title/TitleFactory.java` | Name, subtitle, color and discovery resolution |
| `title/AdaptivePalette.java` | Biome fog, sky and grass colors |
| `title/TitleManager.java` | Active and queued title |
| `title/TitleRenderer.java`, `TitleLayout.java` | HUD drawing and line placement |
| `title/TitleAnimation.java`, `TitleReveal.java` | Fade and typewriter timing |
| `title/Title.java`, `TitleEffects.java`, `Slide.java`, `Gradient.java`, `Flash.java`, `TitleEcho.java`, `Letterbox.java`, `TitleType.java` | Models and pure effect math |
| `title/TextPainter.java` | Plain, outlined, gradient and echo text drawing |
| `suppression/SmartSuppression.java` | Combat, low health and screen checks |
| `input/LiminaliaKeybinds.java` | Replay keybind |
| `command/ChatPrefix.java` | Chat prefix and colors |
| `effect/ImpactFlashRenderer.java` | Dimension flash |
| `effect/LetterboxRenderer.java` | Cinematic bars |
| `effect/AccentParticleHandler.java` | Particle simulation |
| `sound/CustomSoundManager.java` | Sound playback |
| `command/LiminaliaCommands.java` | Client commands |
| `integration/LiminaliaModMenu.java` | Mod Menu entry that opens the settings screen |
| `ui/LiminaliaSettingsScreen.java`, `SettingsPainter.java`, `SettingsSession.java`, `SettingsLauncher.java`, `MinecraftActions.java`, `UiPalette.java` | Custom Settings UI (Minecraft-bound) |
| `ui/model/*` | Minecraft-free settings model: rows, catalog, number and text rules, layout, debug info |
| `compat/<version>/java/.../GameCompat.java` | Per-version vanilla differences |
| `util/ColorUtil.java`, `TextUtil.java` | Color and text helpers |
| `src/main/resources/` | Mod metadata, language and subtitle text, `sounds.json`, bundled sounds |
| `src/test/java/` | Unit tests |

## Acceptance test in game

1. `/liminalia dimensionpreview minecraft:the_nether`: letterbox bars, gold title, subtitle, sparkles, sound.
2. `/liminalia biomepreview minecraft:snowy_plains discovery`: larger title, `DISCOVERED` badge, higher pitch.
3. Set `reveal_style` to `typewriter`, run `/liminalia reload`, repeat step 2: letters appear one by one.
4. Walk into a new biome: color follows the biome; a second visit has no badge. Check `config/liminalia-discovery.json`.
5. Cross a biome border repeatedly: no spam.
6. Enter the Nether through a portal: dimension title, then biome title.
7. Turn off each feature in the config and confirm it disappears. F1 hides everything.
8. Open the settings through Mod Menu, `/liminalia settings` or the keybind; change values in each category, press DONE and confirm they persist after restart.
9. Dimension preview: title slides in from the bottom with a gold to orange gradient, a short flash, and a ghost trail while fading out.
10. Press `R`: the last title plays again. With no title yet, the chat shows `Liminalia » No previous title to replay.`
11. Take damage, or open the inventory, while crossing a biome border: the title waits and shows afterwards (or never with `action: skip`).
12. Discover a new biome: the counter line shows `Discovered N`.
13. Settings screen: scroll with the mouse wheel, type an invalid hex color (field turns red, value is not applied), add `plains` to the biome blacklist, save and load a profile, press Reset Category twice, click a link button after setting an HTTPS URL, press Copy under Help & Support and paste.