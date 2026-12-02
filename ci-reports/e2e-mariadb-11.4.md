# Database end-to-end world evidence

Run: 46954222586  Commit: 9a0545d26f0dd3447ecb6adaae17c2d5a65687e6
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
```

## Plugin attachment

```
[19:40:17 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[19:40:19 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2157ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:40:27 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[19:40:30 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@58143276]
[19:40:30 INFO]: [WorldEdit] Default configuration file written: config.yml
[19:40:30 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:40:30 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[19:40:39 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:40:39 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[19:40:39 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[19:40:40 INFO]: [Chronicle] WorldEdit integration attached.
[19:40:40 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 756ms (backend=mysql, server-id=server-1, locale=en_US)
[19:43:02 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[19:43:05 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[19:44:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Errors and warnings (SEVERE / WARN / exception)

```
[19:40:26] [Server thread/WARN]: [Configurations] The global config file didn't have a version set, assuming latest
[19:40:32] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:40:32] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:40:32] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:40:32] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:44:35] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:44:35] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:44:35] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:44:35] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:44:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[19:48:26] [RCON Client /127.0.0.1 #132/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[19:48:51] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:48:51] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:48:51] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:48:51] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 19:39 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
```

## Machine-readable results

```json
no results file
```
