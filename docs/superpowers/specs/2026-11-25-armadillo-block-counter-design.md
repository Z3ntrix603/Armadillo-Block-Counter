# Armadillo Block Counter Design

## Intent

Provide a tiny Fabric 26.2 client mod that makes dense armadillo farms easier to inspect without requiring a server-side installation.

## Behavior

When the crosshair points at an armadillo, the HUD shows `Armadillos auf diesem Block: N`. `N` is the number of loaded armadillos whose feet occupy the exact same Minecraft block coordinates as the targeted armadillo. The line is centered just below the crosshair and disappears when no armadillo is targeted.

## Constraints

- Minecraft 26.2, Fabric Loader 0.20.1, Fabric API 0.161.0+26.2, Java 25.
- Client-only; no server installation or network packets.
- German display text and no configuration screen for this first version.
- Only loaded client-side entities can be counted.

## Approaches

- Chosen: a contextual HUD line when targeting an armadillo. This is small, clear, compatible with the 26.2 extraction-based rendering pipeline, and avoids clutter.
- Considered: floating labels over every occupied block. This is more glanceable, but substantially more rendering code and visual clutter.
- Considered: chat command output. This is easiest technically, but slower to use while building a farm.

## Non-goals

No server-wide counts, historical tracking, configuration UI, keybind, or support for other entity types.
