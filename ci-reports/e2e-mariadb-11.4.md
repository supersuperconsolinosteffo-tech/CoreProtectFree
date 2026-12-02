# Database end-to-end world evidence

Run: 46961271306  Commit: 62e1602d8c54edf57760af18d3146dd8013efac0
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
```

## Plugin attachment

```
[20:17:58 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:18:01 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2494ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:18:09 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[20:18:11 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@45286b6f]
[20:18:11 INFO]: [WorldEdit] Default configuration file written: config.yml
[20:18:11 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:18:11 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[20:18:20 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:18:20 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[20:18:20 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[20:18:20 INFO]: [Chronicle] WorldEdit integration attached.
[20:18:20 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 738ms (backend=mysql, server-id=server-1, locale=en_US)
[20:20:43 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:20:46 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[20:22:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Errors and warnings (SEVERE / WARN / exception)

```
[20:18:08] [Server thread/WARN]: [Configurations] The global config file didn't have a version set, assuming latest
[20:18:14] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:18:14] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:18:14] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:18:14] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:22:16] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:22:16] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:22:16] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:22:16] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:22:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 20:17 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
```

## Machine-readable results

```json
no results file
```
