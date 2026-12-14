# Celestial → Moonlight port notes

## What the supplied archive actually contains
- `Celestial-Sources/build.gradle` applies `java` and `application`, not Fabric Loom.
- The original launcher targets the standalone Celestial 1.16.5 runtime.
- Original source compiles against `libs/celestial-client-remapped.jar` and a `libraries/` directory.
- UI/HUD source files include `ClickGuiScreen.java`, `ClickGuiTheme.java`, `Hud.java`, `ArrayListHud.java`, `TargetHud.java`, `HudWidget.java`, `FontManager.java`, `ShaderManager.java`, `ThemeManager.java`, and `AnimValue.java`.
- A large portion of the source refers to obfuscated runtime symbols supplied by the remapped client JAR. Those runtime classes are not a Fabric 1.21.11 API and cannot be carried over by renaming packages.

## Stage 1 implemented here
- New Fabric 1.21.11 client entrypoint and Right Shift keybind.
- Reconstructed Moonlight ClickGUI shell with the original category concept.
- Functional module toggles and persistent config.
- Watermark, ArrayList, FPS, coordinates, and a simple crosshair-target name panel.
- Included original Montserrat font asset and key translations.

## Not ported yet
- Original Celestial panel/widget drawing implementation and shader pipeline.
- Original full module set and module-specific settings.
- Original target HUD layout and player render.
- Original combat automation and rotation logic.
- Several GUI categories intentionally show “not migrated yet”; no fake toggles are exposed for them.
