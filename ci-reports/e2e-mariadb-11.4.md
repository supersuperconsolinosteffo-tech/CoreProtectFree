# Database end-to-end world evidence

Run: 46948117718  Commit: 8bfd154fda2dfe7f61264cf761bb76390287d800
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
```

## Plugin attachment

```
[19:10:35 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[19:10:38 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2479ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:10:45 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[19:10:48 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@6bbc9ba1]
[19:10:48 INFO]: [WorldEdit] Default configuration file written: config.yml
[19:10:48 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:10:48 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[19:10:55 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:10:56 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[19:10:56 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[19:10:56 INFO]: [Chronicle] WorldEdit integration attached.
[19:10:56 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 736ms (backend=mysql, server-id=server-1, locale=en_US)
[19:13:26 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[19:13:29 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[19:15:05] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[19:27:06] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[19:28:40] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[19:29:00] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[19:25:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[19:25:09] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[19:25:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[19:25:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[19:25:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[19:25:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[19:25:15] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[19:25:36] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:25:36] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:25:36] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:25:36] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:25:37] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: eda3f485-1464-46e6-a0c2-7a358758e80a, mapped to Chicken['Chicken'/1, uuid='eda3f485-1464-46e6-a0c2-7a358758e80a', l='ServerLevel[world]', x=25.15, y=-60.00, z=-2.07, cpos=[1, -1], tl=6666, v=true], can't add Chicken['Chicken'/2, uuid='eda3f485-1464-46e6-a0c2-7a358758e80a', l='ServerLevel[world]', x=19.50, y=-60.00, z=5.18, cpos=[1, 0], tl=5879, v=false]
[19:25:38] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 53aef972-f5b3-4ca1-a369-678b0210104d, mapped to Sheep['Sheep'/77, uuid='53aef972-f5b3-4ca1-a369-678b0210104d', l='ServerLevel[world]', x=28031.73, y=-60.00, z=996.79, cpos=[1751, 62], tl=4397, v=true], can't add Sheep['Sheep'/78, uuid='53aef972-f5b3-4ca1-a369-678b0210104d', l='ServerLevel[world]', x=28039.23, y=-60.00, z=1003.26, cpos=[1752, 62], tl=5302, v=false]
[19:25:38] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: b96e9b0f-ccac-4f37-a062-2dab0399559b, mapped to Slime['Slime'/39, uuid='b96e9b0f-ccac-4f37-a062-2dab0399559b', l='ServerLevel[world]', x=27048.08, y=-60.00, z=1055.58, cpos=[1690, 65], tl=2540, v=true], can't add Slime['Slime'/153, uuid='b96e9b0f-ccac-4f37-a062-2dab0399559b', l='ServerLevel[world]', x=27044.62, y=-60.00, z=1065.81, cpos=[1690, 66], tl=1801, v=false]
[19:25:38] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 5093f5b6-1dcc-4972-b016-d4d0942ac70d, mapped to Slime['Slime'/42, uuid='5093f5b6-1dcc-4972-b016-d4d0942ac70d', l='ServerLevel[world]', x=27056.49, y=-60.00, z=1048.40, cpos=[1691, 65], tl=1411, v=true], can't add Slime['Slime'/155, uuid='5093f5b6-1dcc-4972-b016-d4d0942ac70d', l='ServerLevel[world]', x=27046.31, y=-60.00, z=1069.98, cpos=[1690, 66], tl=672, v=false]
[19:25:38] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 34a66cfb-23f4-4364-8f53-dff1d0406418, mapped to Slime['Slime'/40, uuid='34a66cfb-23f4-4364-8f53-dff1d0406418', l='ServerLevel[world]', x=27066.66, y=-60.00, z=1053.57, cpos=[1691, 65], tl=2040, v=true], can't add Slime['Slime'/167, uuid='34a66cfb-23f4-4364-8f53-dff1d0406418', l='ServerLevel[world]', x=27065.26, y=-60.00, z=1058.76, cpos=[1691, 66], tl=1302, v=false]
[19:25:38] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 2bf02306-884f-424b-8311-6bf6e47cf2bd, mapped to Slime['Slime'/177, uuid='2bf02306-884f-424b-8311-6bf6e47cf2bd', l='ServerLevel[world]', x=27005.10, y=-60.00, z=1070.75, cpos=[1687, 66], tl=1982, v=true], can't add Slime['Slime'/180, uuid='2bf02306-884f-424b-8311-6bf6e47cf2bd', l='ServerLevel[world]', x=27009.74, y=-60.00, z=1059.58, cpos=[1688, 66], tl=1243, v=false]
[19:27:04] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[19:27:04] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[19:27:04] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[19:27:04] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[19:27:06] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[19:28:48] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7684ms or 153 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 19:10 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
```

## Machine-readable results

```json
no results file
```
