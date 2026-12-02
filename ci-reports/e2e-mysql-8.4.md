# Database end-to-end world evidence

Run: 46956329553  Commit: df1c561155146343c9bdb81b2158f5b0d1158444
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
```

## Plugin attachment

```
[19:51:49 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[19:51:51 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1868ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:51:57 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[19:52:00 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[19:52:00 INFO]: [WorldEdit] Default configuration file written: config.yml
[19:52:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:52:00 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[19:52:06 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:52:11 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[19:52:11 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[19:52:11 INFO]: [Chronicle] WorldEdit integration attached.
[19:52:11 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 5326ms (backend=mysql, server-id=server-1, locale=en_US)
[19:54:35 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[19:54:37 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[19:56:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Errors and warnings (SEVERE / WARN / exception)

```
[19:51:57] [Server thread/WARN]: [Configurations] The global config file didn't have a version set, assuming latest
[19:52:01] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:52:01] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:52:01] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:52:01] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:56:03] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:56:03] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:56:03] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:56:03] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:56:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 19:51 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
```

## Machine-readable results

```json
no results file
```
