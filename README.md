# Bonsai Trees Legacy - source assembly alpha

Target: Minecraft 1.7.10, Forge 10.13.4.1614, Java 8.

This is a **source-only, uncompiled development scaffold**, not a playable mod jar. Do not install as a mod.

Included: Forge entry point, Bonsai Pot registration, 12-slot NBT inventory, six vanilla sapling variants, basic growth/drop logic, a simple GUI, and an experimental full-tree renderer using vanilla blocks.

Not yet completed: faithful JSON miniature models, pot geometry/texture, validated Cut Tree packet, full drop probabilities, shift-click, upgrades, bonemeal, dyes, redstone, automation, and build verification.

The original PNG assets were not accessible as binary files and are not bundled. The original 1.18 Gradle wrapper cannot be reused. Use a compatible Java 8 / ForgeGradle 1.2 setup such as the anatawa12 ForgeGradle example.

The current source may contain API or runtime issues. This is a development checkpoint, not a successful port.

## Gradle files added
- `build.gradle`, `settings.gradle`, `gradle.properties`
- `gradle/wrapper/gradle-wrapper.properties` selecting Gradle 5.6.4
- `gradlew`, `gradlew.bat` launchers

**The Gradle wrapper JAR is not included**, because no verified official binary was available locally. The launchers will explain this rather than silently fail. To finish wrapper setup, use a trusted ForgeGradle 1.2 template or run `gradle wrapper --gradle-version 5.6.4` with a compatible installed Gradle. Java 8 is recommended for the legacy build. This package has not been compiled.
