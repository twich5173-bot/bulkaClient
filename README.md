# bulkaClient

A small client-side Minecraft 1.8.9 Forge mod with a menu on Right Shift and configurable Fast Place / Auto Place helpers.

## Features
- Right Shift opens the menu.
- Fast Place reduces the vanilla right-click cooldown to a configurable 1–4 ticks while right mouse is held.
- Auto Place keeps the vanilla cooldown at one tick while right mouse is held. It does not inject packets or bypass server checks.

The settings currently reset to defaults when Minecraft restarts. Scaffold/Telly is not included in this initial implementation.

## Build

Use JDK 8 and Gradle 2.7 (the ForgeGradle 2.1 toolchain used by Forge 1.8.9):

```bash
gradle setupDecompWorkspace
 gradle build
```

The mod JAR will be in `build/libs/`.

This repository contains source code, not a prebuilt JAR. A build requires network access to the Forge/Maven dependency repositories.
