# Database end-to-end world evidence

Run: 46952336524  Commit: 476adb5d61e74daec935777c10b005998eb5efcf
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
```

## Plugin attachment

```
[19:31:21 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[19:31:23 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2223ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:31:31 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[19:31:34 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7821aaef]
[19:31:34 INFO]: [WorldEdit] Default configuration file written: config.yml
[19:31:34 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:31:34 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[19:31:43 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:31:43 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[19:31:43 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[19:31:44 INFO]: [Chronicle] WorldEdit integration attached.
[19:31:44 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 848ms (backend=mysql, server-id=server-1, locale=en_US)
[19:34:10 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[19:34:13 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[19:35:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Errors and warnings (SEVERE / WARN / exception)

```
[19:31:30] [Server thread/WARN]: [Configurations] The global config file didn't have a version set, assuming latest
[19:31:36] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:31:36] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:31:36] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:31:36] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:35:45] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:35:45] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:35:45] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:35:45] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:35:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 19:31 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
```

## Machine-readable results

```json
no results file
```
