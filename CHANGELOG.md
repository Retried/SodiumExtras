# Changelog

## Unreleased

- Minecraft 1.19.2 (Forge), for Embeddium 0.3 packs such as Valhelsia 5
- On Forge the settings pages come from Embeddium's own options API: Sodium Options API is not needed there
- Settings from Rubidium Extra's `rubidium_extras.toml` are taken over the first time, when there is no
  `sodiumextras-client.toml` yet (the zoom overlay, chunk fade-in and the JEI option are not part of this mod)
- Zoom on Forge, as in Rubidium Extra: a key (C by default; hold, toggle or persistent), the mouse wheel changes the
  level, off/linear/smooth transition, lower mouse sensitivity and an optional cinematic camera. Its settings are on the
  Quality page and are taken over from Rubidium Extra
- Fixed a crash on start in big packs (Valhelsia 5): the darker Nether/End fog no longer needs one exact call in
  the fog code that other mods change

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
