# Moonlight Client — Fabric 1.21.11

## Target
- Minecraft 1.21.11
- Fabric Loader 0.19.2
- Fabric API 0.141.4+1.21.11
- Yarn 1.21.11+build.6
- Java 21
- Fabric Loom 1.14.6 / Gradle 9.2.1

## Stage 1 features
- Right Shift opens the Moonlight ClickGUI.
- Clickable categories and functional HUD module toggles.
- Module state persists in `config/moonlight.properties`.
- Watermark, ArrayList, FPS, coordinates and crosshair-target name HUD elements.
- Original supplied Montserrat TTF asset and key translations are included.

The original Celestial project is a standalone 1.16.5 launcher/client compiled against an embedded remapped runtime JAR, not a Fabric mod. Many Java files reference obfuscated runtime classes. This project is a clean Fabric reconstruction milestone, not a complete port of all Celestial modules. See `PORTING_NOTES.md` for exact scope.

## GitHub Actions build
Upload the contents of this folder to the root of your GitHub repository. Open Actions → Build Moonlight Client → Run workflow. The JAR is uploaded as `moonlight-client-fabric-1.21.11`.

## Install in FCL
Use Minecraft 1.21.11 with Fabric Loader 0.19.2 and matching Fabric API. Put `moonlight-client-1.0.0.jar` in that profile's `mods` folder.
