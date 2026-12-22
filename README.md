# Soulmaster

**Soulmaster** is an add-on for [Forcemaster](https://modrinth.com/mod/forcemaster-rpg-class) that moves its Arcane scaling to Soul spell power. It is made for the Prominence II - Hasturian Era modpack.

Supports Fabric on Minecraft 1.20.1. Requires Fabric Loader 0.18+, [Fabric API](https://modrinth.com/mod/fabric-api), [Forcemaster](https://modrinth.com/mod/forcemaster-rpg-class) 1.x (3.x is not supported), [Spell Engine](https://modrinth.com/mod/spell-engine), [Spell Power](https://modrinth.com/mod/spell-power) and [S-Lib](https://github.com/Stalemated/s-lib).

---

## Features

- **Soul Fuse:** a player attribute that starts at 100. Every point above it adds 1% of your Soul spell power to your melee hits as Soul damage, so at 115 a hit deals an extra 15% of it.
- **Soul Overflow:** a buff that raises Soul Fuse and Soul spell power.
- **Flames of Baraqijal:** a debuff that lowers the target's attack damage and makes it take more Soul spell damage, with a higher critical chance and critical damage.
- **Textures:** recolors Forcemaster's assets to match the Soul theme.

## Config

The config file is `config/soulmaster/soulmaster.json`. Every value applies per effect level, and 0.15 means 15%.

| Option                                     | Default | Range  | Effect                                                      |
|--------------------------------------------|---------|--------|-------------------------------------------------------------|
| `soul_overflow_soul_fuse_multiply`         | 0.15    | 0 to 2 | Soul Fuse gained with Soul Overflow                         |
| `soul_overflow_soul_power_multiply`        | 0.05    | 0 to 2 | Soul spell power gained with Soul Overflow                  |
| `soul_barq_esna_soul_damage_vulnerability` | 0.2     | 0 to 2 | Extra Soul spell damage taken with Flames of Baraqijal      |
| `soul_barq_esna_attack_damage_reduction`   | 0.15    | 0 to 1 | Attack damage lost with Flames of Baraqijal                 |
| `soul_barq_esna_critical_chance_bonus`     | 0.05    | 0 to 1 | Extra critical chance of Soul spells against the target     |
| `soul_barq_esna_critical_damage_bonus`     | 0.1     | 0 to 2 | Extra critical damage of Soul spells against the target     |

The server's values are synced to every client.

With [YACL](https://modrinth.com/mod/yacl) and [Mod Menu](https://modrinth.com/mod/modmenu) installed, the config can be edited in-game without a restart. On a server only OPs can change it, in singleplayer and LAN the host can.

## Building

Building needs JDK 25. S-Lib comes from Modrinth's Maven, or from your mavenLocal with `-PslibLocal=true`.

```bash
./gradlew build
```

```bash
./gradlew :1.20.1-fabric:runClient
```

- The jar is written to `versions/1.20.1-fabric/build/libs`.
- Runs happen in `run/1.20.1-fabric` and include Forcemaster with its dependencies, S-Lib, YACL and Mod Menu. `-PnoYacl` leaves out YACL and Mod Menu.

## Credits

Full credits to [Fichte](https://modrinth.com/user/Fichte), who made Forcemaster and gave permission to recolor its assets for this project.

## License

MIT, see [LICENSE](LICENSE).
