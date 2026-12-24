# Changelog

## Unreleased

- Minecraft 1.19.2 (Forge), for Embeddium 0.3 packs such as Valhelsia 5
- On Forge the settings pages come from Embeddium's own options API: Sodium Options API is not needed there
- Settings from Rubidium Extra's `rubidium_extras.toml` are taken over the first time, when there is no
  `sodiumextras-client.toml` yet (the zoom overlay and chunk fade-in are not part of this mod; Embeddium has the fade-in)
- Zoom on Forge, as in Rubidium Extra: a key (C by default; hold, toggle or persistent), the mouse wheel changes the
  level, off/linear/smooth transition, lower mouse sensitivity and an optional cinematic camera. Its settings are on the
  Quality page and are taken over from Rubidium Extra
- 1.19.2: a "Details" page, as in Sodium Extra: switches for animated textures (all, water, lava, fire, portals, other
  blocks), particles (all, rain splashes, block breaking, block mining), the sky, stars, sun and moon, falling rain and
  snow, and beacon beams
- 1.19.2: "Hide JEI and EMI Until Searching" (Details page, shown when JEI or EMI is installed): the item lists of JEI
  and EMI stay empty until something is typed into their search; a space shows everything. Taken over from Rubidium
  Extra's "Hide JEI Until Searching"
- 1.19.2: fixed water, lava, portals, sea lanterns and other animated textures (also items) showing the missing
  texture in the real game with 2.1.0: the animation switch no longer uses a mixin into the game's private animation
  class, whose field names differ outside the development environment
- Fixed the build of compile-time stubs for optional mods (dev/stubs)
- Fixed a crash on start in big packs (Valhelsia 5): the darker Nether/End fog no longer needs one exact call in
  the fog code that other mods change
- Forge: the mod's logo is shown in the video settings and the mod list again, without an error in the log

## 2.0.1

- Updated to 26.4.1
- Borderless fullscreen has no title bar and stays on its monitor
- F11 keeps your fullscreen style and switches in one press
- Beacon and end gateway beams are no longer hidden by block entity culling

## 2.0.0

- Modernize on new template
- Update to 26.4
- Fog, font shadow and True Darkness toggles work on every version again
- No other mods needed
- Mod id is now `sodium_extras`
