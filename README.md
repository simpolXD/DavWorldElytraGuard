# DavWorldElytraGuard

<img src="assets/dav-worldelytraguard-icon.webp" width="96" height="96" alt="DavWorldElytraGuard icon">

Restrict Elytra equipment and flight in named worlds without changing the rules elsewhere.

| Build detail | Value |
| --- | --- |
| Release version | `1.0.1` |
| Compile target | Paper / Minecraft Java 26.2 (Paper API build 135), Java 25 |
| Bukkit plugin ID | `AbyssaldominionWorldElytraGuard` |

**DavWorldElytraGuard** is the public display name. The Bukkit plugin ID, data directory, commands, and permission nodes keep their existing names. The compile target is not a claim of runtime coverage on other Paper versions or Folia.

## Install or upgrade

1. Download [`DavWorldElytraGuard-1.0.1.jar`](https://github.com/simpolXD/WorldElytraGuard/releases/latest), or build this source with Maven on JDK 25: `mvn clean verify`. The source build outputs `target/abyssaldominion-worldelytraguard-1.0.1.jar`.
2. Stop the server, back up the previous JAR and `plugins/AbyssaldominionWorldElytraGuard/`, and replace the old JAR in `plugins/`. Leave the data directory in place; do not leave two copies of the plugin JAR installed.
3. Start Paper, check that the plugin enables, and edit the generated files in `plugins/AbyssaldominionWorldElytraGuard/`. Test in staging before replacing a production copy.

## Restrict one world

In `config.yml`, set `settings.blocked-worlds` to your exact world folder names. For example:

```yaml
settings:
  enabled: true
  blocked-worlds:
    - world_creative
  prevent-equipping: true
  prevent-gliding: true
  force-unequip-on-entry: true
```

An empty list disables restrictions in all worlds. Restore normal behavior in a single world by removing its name. Edit `messages` for player feedback. Test with a normal player walking into a blocked world while wearing Elytra, then try equipping and gliding both inside and outside the world. When the player has no inventory space, the plugin prompts them to make room rather than discarding Elytra.

The commands are `/elytraguard reload` and `/elytraguard version`. Reload requires `elytraguard.reload` or its legacy alias `worldelytraguard.reload`. The version command does not require a reload grant. There are no external plugin dependencies.

## Roll back

Stop Paper and restore the previous JAR and matching data-folder backup, then restart and check the console. Keep separate world and economy backups if your test changes those systems.

See [CHANGELOG.md](CHANGELOG.md) for the source-version notes.
