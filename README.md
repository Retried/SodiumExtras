# Sodium Extras

Small, switchable client tweaks for Sodium and Embeddium: an FPS counter, borderless fullscreen, fog and font shadow
toggles, cloud height, entity and block entity distance culling, and True Darkness. On 1.19.2 (Forge) also zoom, a
"Details" page (switches for animated textures, particles, sky, sun, moon, stars, rain and snow, beacon beams) and an
option that hides the JEI and EMI item lists until something is searched.

For Minecraft 26.4.1, 26.1.2, 1.21.1 (Fabric, NeoForge), 1.20.1 (Fabric, Forge) and 1.19.2 (Forge). Needs no other
mod. The tweaks get pages in the video settings through Embeddium's own options API on Forge, and with
[Sodium Options API](https://modrinth.com/mod/sodium-options-api) installed on the other loaders.
Settings are stored in `config/sodiumextras-client.toml`; a pack coming from Rubidium Extra keeps its settings, which are
read once from `config/rubidium_extras.toml`.

Build every target with `./gradlew dist`. See `CHANGELOG.md` for changes. A new `mod.version` on `main` is released
for 1.19.2 by CI (`.github/workflows/auto-release.yml`).
