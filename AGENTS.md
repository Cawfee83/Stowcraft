# Stowcraft — NeoForge 1.21.1 port

## Scope and guardrails
- This is a permanent version-specific branch, `neoforge-1.21.1`, forked from the existing Forge 1.19.2 Stowcraft 0.1.1 source at 79775f8c5514e341f38bc512e8ecf8f0fb1fedad. The original main branch is the maintained 1.19.2 edition.
- Work only in this branch or a task branch based on it. Do not change, merge into, or push to main. Never force-push or publish a release. Do not touch the existing Forge profile, source checkout, or saved worlds.
- Target Minecraft Java Edition 1.21.1, NeoForge 21.1.x and Java 21. No intermediate version or Fabric port. Use real documented 1.21.1 APIs and verified compatible dependency coordinates. Do not use a newer Minecraft version just to make code compile.
- Goal is a feature-complete, buildable port, not a rewrite or a minimal demo. Preserve behavior, visuals, assets, registry IDs, storage capacities, recipe costs, inventory and UI semantics, existing artwork/credits and license. Do not delete or stub features to get a green build.
- JEI is optional at runtime; retain integration when present. No new mandatory dependencies without approval.
- Work autonomously in meaningful milestones; inspect, edit, compile, fix and repeat. Do not stop at a proposed plan or first compile failure. Do not hide build failures or disable checks to manufacture success. Ask only if an essential decision or access blocker cannot be resolved.
- Treat original source, not an approximate feature count, as authoritative. See docs/NEOFORGE_PORT.md for acceptance criteria.
- Do not launch the user's real Minecraft saves or use their CurseForge mods folder for testing. Use disposable test instances inside the port checkout. No destructive Git operations, secret access, publishing or unrelated system changes.
- Record actual commands and outcomes in docs/NEOFORGE_PORT_STATUS.md, including untested features, environment blockers and any unavoidable behavior differences. Do not claim manual gameplay or GUI verification unless performed.
- Keep changes reviewable. Local milestone commits on the migration branch are welcome; if the Codex environment uses a task branch, return the diff/PR against neoforge-1.21.1 only. Human approval is required for a release.
