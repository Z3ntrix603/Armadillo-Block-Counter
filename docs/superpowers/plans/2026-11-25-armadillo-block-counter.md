# Armadillo Block Counter Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a client-only Fabric 26.2 mod that displays the number of loaded armadillos occupying the targeted armadillo's block.

**Architecture:** A pure counter groups entity foot positions by exact block coordinates. A Fabric client initializer registers one HUD element that detects a targeted armadillo, obtains loaded armadillos in render range, calls the counter, and centers the German status line below the crosshair.

**Tech Stack:** Java 25, Gradle 9.8.2, Fabric Loom 1.19-SNAPSHOT, Fabric Loader 0.20.1, Fabric API 0.161.0+26.2, JUnit 5.

**Spec:** `docs/superpowers/specs/2026-11-25-armadillo-block-counter-design.md`

## Global Constraints

- Minecraft 26.2 and Java 25.
- Client-only entrypoint; no packets or server component.
- Display text is `Armadillos auf diesem Block: N`.
- Count only currently loaded client-side armadillos at the exact target `BlockPos`.

## Review Focus

- Armadillos in adjacent X, Y, or Z positions must not be counted.
- Multiple armadillos on the exact target position must all be counted.
- A non-armadillo or missed crosshair target must render nothing.
- Missing player or level during loading must render nothing.
- The HUD text must remain centered across GUI scales.

---

### Task 1: Fabric project and block counter

**Files:**
- Create: `settings.gradle`, `build.gradle`, `gradle.properties`, Gradle wrapper, `LICENSE`
- Create: `src/main/resources/fabric.mod.json`
- Create: `src/client/java/de/zentrix/armadillocounter/ArmadilloBlockCounter.java`
- Test: `src/test/java/de/zentrix/armadillocounter/ArmadilloBlockCounterTest.java`

**Interfaces:**
- Produces: `ArmadilloBlockCounter.countAt(Iterable<BlockPos>, BlockPos): int`

- [ ] Write JUnit tests proving exact-position inclusion, adjacent-coordinate exclusion, and zero for an empty collection.
- [ ] Run the focused tests and verify they fail because `ArmadilloBlockCounter` does not exist.
- [ ] Implement the minimal counter and Fabric build metadata.
- [ ] Run the focused tests and verify all pass.
- [ ] Commit the task.

### Task 2: Contextual HUD

**Files:**
- Create: `src/client/java/de/zentrix/armadillocounter/ArmadilloCounterClient.java`
- Modify: `src/main/resources/fabric.mod.json`

**Interfaces:**
- Consumes: `ArmadilloBlockCounter.countAt(Iterable<BlockPos>, BlockPos): int`
- Produces: Fabric `ClientModInitializer` registration for a centered contextual HUD line.

- [ ] Add a compile-level smoke test by running `compileClientJava` before the initializer exists and confirm the declared entrypoint is missing.
- [ ] Register a `HudElementRegistry` element, guard null/non-armadillo targets, count loaded armadillos at the targeted `BlockPos`, and center the German label using the measured text width.
- [ ] Run the full `test` and `build` tasks and verify both pass.
- [ ] Commit the task.
