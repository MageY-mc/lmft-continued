# Changelog

## 1.2.0+26.3
- Unofficial community continuation ported to **Minecraft 26.3** (Java 25, unobfuscated) for **Fabric** and **NeoForge**.
- Migrated build system to modern MultiLoader Gradle (`fabric-loom` + `ModDevGradle`).
- Verified Mixin targets against Minecraft 26.3 unobfuscated bytecode.
- Fixed inverted `showToOnlyPrivileged` permission check in `LMFTCommon.sendMessage`.
- Ensured config parent directories are created before writing `lmft.json`.
