# Hord Boss Mod Workspace (Fabric 1.20.1)

This workspace is for moving from datapack logic to real AI modding.

## What this gives you

- Fabric mod project scaffold for Minecraft `1.20.1`
- Entry mod class + client initializer
- Mixin config and a zombie mixin placeholder where AI goals can be changed
- Gradle wrapper (`gradlew`, `gradlew.bat`, wrapper jar/properties)
- Standard assets and datapack-style data folders for content work

## Next steps

1. Open `mod-workspace` as your project root in your IDE.
2. Run `./gradlew genSources` then `./gradlew runClient`.
3. Implement AI behavior in:
   - `src/main/java/com/example/hordboss/mixin/ZombieEntityMixin.java`
4. Add your content files under:
   - `src/main/resources/assets/hordboss/*`
   - `src/main/resources/data/hordboss/*`
5. Build jar with:
   - `./gradlew build`
6. Drop built jar into your instance `mods` folder.

## Notes

- Datapacks cannot truly overwrite zombie goal AI in `1.20.1`.
- This mod workspace is the correct route for that feature.
