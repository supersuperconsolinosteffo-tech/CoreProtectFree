# Database end-to-end world evidence

Run: 46958646765  Commit: e7b1382a9fba44cc0f2ee60152df8e5902fcab40
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
```

## Plugin attachment

```
[20:04:12 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:04:13 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1826ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:04:20 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[20:04:22 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1ff5a714]
[20:04:22 INFO]: [WorldEdit] Default configuration file written: config.yml
[20:04:22 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:04:22 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[20:04:29 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:04:33 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:04:33 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[20:04:34 INFO]: [Chronicle] WorldEdit integration attached.
[20:04:34 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 4962ms (backend=mysql, server-id=server-1, locale=en_US)
[20:07:01 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:07:03 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[20:08:39] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Errors and warnings (SEVERE / WARN / exception)

```
[20:04:20] [Server thread/WARN]: [Configurations] The global config file didn't have a version set, assuming latest
[20:04:24] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:04:24] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:04:24] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:04:24] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:08:34] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:08:34] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:08:34] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:08:34] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:08:39] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:14:58] [RCON Client /127.0.0.1 #192/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[20:15:19] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:15:19] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:15:19] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:15:19] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 20:03 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
```

## Machine-readable results

```json
no results file
```
