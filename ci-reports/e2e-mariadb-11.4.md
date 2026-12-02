# Database end-to-end world evidence

Run: 46956329553  Commit: df1c561155146343c9bdb81b2158f5b0d1158444
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
```

## Plugin attachment

```
[19:51:09 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[19:51:11 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1636ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:51:16 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[19:51:17 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@33857853]
[19:51:17 INFO]: [WorldEdit] Default configuration file written: config.yml
[19:51:17 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:51:17 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[19:51:23 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:51:23 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[19:51:23 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[19:51:24 INFO]: [Chronicle] WorldEdit integration attached.
[19:51:24 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 636ms (backend=mysql, server-id=server-1, locale=en_US)
[19:53:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[19:54:00 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[19:55:27] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Errors and warnings (SEVERE / WARN / exception)

```
[19:51:16] [Server thread/WARN]: [Configurations] The global config file didn't have a version set, assuming latest
[19:51:19] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:51:19] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:51:19] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:51:19] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:55:24] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:55:24] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:55:24] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:55:24] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:55:27] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:00:36] [RCON Client /127.0.0.1 #190/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[20:00:54] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:00:54] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:00:54] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:00:54] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:01:40] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: Lock wait timeout exceeded; try restarting transaction
Caused by: java.sql.BatchUpdateException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: com.mysql.cj.jdbc.exceptions.MySQLTransactionRollbackException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:115) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 19:50 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
```

## Machine-readable results

```json
no results file
```
