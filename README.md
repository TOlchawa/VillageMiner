# VillageMiner

A Spigot plugin prototype that turns villagers into player-owned miners. It includes commands for spawning and removing a miner and for making it follow or stop following its owner.

**Status:** early prototype. Packaged prereleases are available from [GitHub Releases](https://github.com/TOlchawa/VillageMiner/releases).

## Commands

| Command | Action |
|---|---|
| `/spawnminer` | replace your previous miner with a new one |
| `/killminer` | remove your miner |
| `/follow` | make your miner follow you |
| `/unfollow` | stop your miner following you |

## Build

Requirements: JDK 17 and Maven 3.8+.

```bash
git clone https://github.com/TOlchawa/VillageMiner.git
cd VillageMiner
mvn clean package
```

The build is configured to create `target/VillageMinerPlugin.jar`.

## Install

Download `VillageMinerPlugin.jar` from the newest prerelease or build it from source. Copy the JAR into the `plugins/` directory of a compatible Spigot server and restart the server. The project targets Spigot `1.20.4-R0.1-SNAPSHOT`; compatibility with other server versions has not been documented.

There is currently no automated test suite. Test the plugin on a local or disposable server before using it with an existing world.
