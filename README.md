# COMod — Crystal Optimizer (experimental)

Source code for **COMod 0.1.0**, an experimental client-side Fabric mod intended for **Minecraft 1.21.11**, Java 21.

## What is in this repository?

- `src/main/java/com/comod/CrystalMixin.java`: original experimental mixin, attempting to reset the client item-use cooldown when holding an end crystal.
- `src/main/resources/fabric.mod.json`: Fabric mod metadata.
- `src/main/resources/comod.mixins.json`: mixin configuration.
- `COMod-source.zip`: original source archive including temporary compile stubs.
- `COMod-0.1.0-fabric-1.21.11.jar`: previously generated **unverified** JAR.

## Important limitations

**This is not a verified working Fabric build.** The earlier JAR was assembled with placeholder Mixin classes rather than the genuine Fabric/Minecraft build classpath. Neither its runtime compatibility nor its performance is confirmed. The mixin uses intermediary names and reflection which may fail at runtime.

- 15 successful crystal placements/explosions per second are a goal, not a measured result.
- 60–80 ms ping does not guarantee any fixed throughput; server TPS and rules still apply.
- No automatic attacks, targeting, or verified instant detonation functionality exists.
- A proper reproducible Fabric Loom Gradle build has not yet been prepared.

## Building

This repository publishes the original Java source and resource files. It does **not yet** include a validated Fabric Loom Gradle configuration, so there is no verified build command. A proper build must be configured and tested against Minecraft 1.21.11 and its real Fabric/Mixin dependencies.

## Licensing

No open-source license has been assigned by the repository owner. Source visibility alone does not grant permission to reuse or redistribute it.
