# Stowcraft 0.1.1 → Minecraft 1.21.1 NeoForge

## Mission
Complete as much of the actual end-to-end port as the environment permits in one sustained task. Deliver a working implementation and a build artifact, not just a migration outline. The original baseline is Forge 1.19.2, Java 17, ForgeGradle 6, Forge 43.5.0, with optional JEI 11 integration. The source at 79775f8c5514e341f38bc512e8ecf8f0fb1fedad is the reference for parity.

## 1. Baseline inventory
Before converting, inspect the complete tracked source tree, registration classes, resources, recipes, model layers, renderers, networking, block entities, menus, config, optional integrations and test scripts. Record a machine-generated inventory of registered block/item IDs and corresponding assets/recipes (including variants); do not guess counts. Capture behavior expectations from code and existing documentation. Inspect custom models and Blockbench artwork without regenerating or discarding them.

## 2. Toolchain
Use the official NeoForge 1.21.1 MDK/ModDevGradle or another documented compatible official build setup. Select a real stable 21.1.x NeoForge dependency and a supported Gradle wrapper; pin exact versions. Configure Java 21, proper repositories, client/server run tasks and correct META-INF/neoforge.mods.toml and pack metadata. Preserve modid stowcraft, authorship, package identity, license. Distinguish test builds from the released Forge 0.1.1 (e.g. 0.1.1-neoforge.1), without publishing. Keep a distinct output artifact and optional -PwithJei development launch. Use the official NeoForge 1.21.1 docs and actual mapped sources: https://docs.neoforged.net/docs/1.21.1/ .

## 3. Migrate all source and resources
- Registrations: blocks/items, creative tabs, block entity types, menu types, sounds, model layers, renderer and event registration; separate client-only code from common/server initialization.
- Replace Forge-specific item handlers/capability registration and invalidation with actual 1.21.1 NeoForge equivalents; retain sided insert/extract restrictions, transfer-port logic and safe simulation.
- Migrate packet registration to the supported custom payload/codec system. Preserve server-authoritative validation, menu/position/distance checks, client sync, and permissions. Avoid trusting arbitrary client-provided inventory/label data.
- Adapt item stack and block entity persistence to registry-aware 1.21.1 APIs, including data components where necessary. Preserve labels, contents, color/configuration and other custom state through save/reload, drops and replacement where the existing behavior promises it. Do not promise old-world migration without testing a disposable copied world; never modify a real save.
- Update interaction callbacks, blockstate/property logic, shape/render methods, menu constructors, screen rendering and tooltip signatures.
- Migrate recipes, loot tables, tags, data pack paths and JSON schemas to 1.21.1. Check singular recipe/loot_table/tags/item/tags/block paths and current recipe result syntax. Verify resource locations, item model overrides, render layers and textures. Do not blanket-convert client asset paths.
- Keep JEI recipe/menu integration optional, using a verified 1.21.1 NeoForge JEI API/runtime version. Game must load with and without JEI.

## 4. Feature parity
Use source-derived inventory to confirm every existing collection and variant remains available. Check all themed containers, industrial (11 containers per README), aquatic/coral, husbandry, hostility, fortress, reliquary, mineral, apiary, aquarium and display cases, plus any others discovered in the actual registry. Preserve custom models, opening/closing and idle animations, sounds, particles, editable nameplates, item transfer ports, display case presentation, dye/variant behavior, aquarium fish selector and lighting, adjustable container UI and all existing slot capacities. Preserve Aryia's artwork credits. Match existing inexpensive survival recipes, no new diamonds/emeralds or Silk Touch restrictions. Do not replace custom renderers with vanilla chest models. Verify these expectations against source and note any discrepancy rather than creating new features.

## 5. Verification gates
1. Run Gradle wrapper --version and verify Java 21.
2. Run clean build (including tests where available), iteratively fix compile/resource problems. Inspect final JAR contents, loader metadata, registry coverage, assets, recipe/loot/tag paths and absence of old Forge-only dependencies.
3. Run automated tests or GameTests where practical, targeting inventory persistence, transfer sides, menu synchronization, recipe loading and ID parity. Add small focused tests if feasible.
4. Attempt a dedicated server smoke test (fresh disposable world, no JEI), ensuring server classloading works. Stop it cleanly; record the actual log evidence. If sandbox/runtime limits prevent this, record them.
5. Attempt client launch with and without JEI if the environment supports it. Record exact commands and what happened; do not fake GUI interaction or screenshots. Provide manual acceptance checklist for Topher: every creative-tab item, JEI recipes, representative container from every collection, opening/closing/idle animations, colors, sounds, lights, labels, hopper/item transfer, shift-click, UI sizes, aquarium, display cases, save/reload and dedicated server.
6. Run final clean build and identify the exact JAR relative path. Save a concise status report with completed milestones, commands/results, file/registry coverage, remaining risks, and any blocked manual verification.

If dependencies/network/Java are unavailable, do not assume success. Continue safe source work using available verified documentation, record the exact blocker and the minimal local command needed to resume. Do not remove features or introduce invented APIs. Do not merge or publish. Aim for the strongest testable milestone rather than a large unverified patch.
