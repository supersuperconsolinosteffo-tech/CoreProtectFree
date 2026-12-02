# Database end-to-end world evidence

Run: 46924347864  Commit: 0387bebee39615bb6e8400ce3fa7e0378af5270a
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6744ms)
[PASS] T02-block-break-capture (3464ms)
[PASS] T03-blockstate-fidelity (4515ms)
[PASS] T04-rollback-basic (10621ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11322ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19545ms)
[PASS] T08-container-transactions (6005ms)
[PASS] T09-lookup-filters (36ms)
[PASS] T10-undo-journal (17123ms)
[PASS] T11-sign-text (4664ms)
[PASS] T12-multiblock-door (3578ms)
[PASS] T13-integrity-verify (3072ms)
[PASS] T14-checkpoint-roundtrip (15953ms)
[PASS] T15-permission-separation (3294ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3616ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5166ms)
[PASS] T22-worldedit-integration (16728ms)
[PASS] T24-hash-chain-tamper-detection (9668ms)
[PASS] T25-overwrite-permission-gate (3795ms)
[PASS] T26-purge-safety (6083ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (62163ms)
[PASS] T29-recovery-after-crash (17530ms)
[PASS] T32-undo-inventory-owner-not-requester (21424ms)
[PASS] T31-version-subcommand (91ms)
[FAIL] T30-multiblock-partner-capture (41038ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 61, 'ok': True}}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58138ms)
[PASS] T34-payload-format-coexistence (2049ms)
[PASS] T35-burst-no-loss-and-ordering (35936ms)
[PASS] T36-concurrent-actors-attribution (32588ms)
[PASS] T37-perf-counters-reconcile (545ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62552ms)
[PASS] T39-db-unavailable-spill-and-replay (159921ms)
[PASS] T40-worker-exception-spill-and-replay (65088ms)
[PASS] T41-disk-full-fails-visibly (70727ms)
[PASS] T42-sequence-monotonic-across-spill-replay (73272ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12544/27648 processed, 12544 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (162361ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17116ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87808 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (175961ms)
------------------------------------------------------------------------
45/46 passed, 1 failed, 0 not run in 1224.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T30
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (15390ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 15.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[16:20:18 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:20:20 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2491ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:20:28 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:20:30 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[16:20:30 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:20:30 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:20:30 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:20:38 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:20:39 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[16:20:39 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:20:39 INFO]: [Chronicle] WorldEdit integration attached.
[16:20:39 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 835ms (backend=mysql, server-id=server-1, locale=en_US)
[16:23:03 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:23:05 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:24:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:36:39] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:37:57] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[16:38:17] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[16:39:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:41:13] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:43] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:43] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:48] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:49] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[16:35:11] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:35:11] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:35:11] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:35:11] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:35:13] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: f2863568-593e-4ae9-a84d-ffbcad3c01a3, mapped to Sheep['Sheep'/132, uuid='f2863568-593e-4ae9-a84d-ffbcad3c01a3', l='ServerLevel[world]', x=27026.61, y=-60.00, z=1070.56, cpos=[1689, 66], tl=4645, v=true], can't add Sheep['Sheep'/146, uuid='f2863568-593e-4ae9-a84d-ffbcad3c01a3', l='ServerLevel[world]', x=27023.71, y=-60.00, z=1067.50, cpos=[1688, 66], tl=4018, v=false]
[16:36:36] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:36:36] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:36:36] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:36:36] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:36:39] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:38:06] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8472ms or 169 ticks behind
[16:38:26] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5200ms or 104 ticks behind
[16:39:39] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:39:39] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:39:39] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:39:39] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:39:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:41:22] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8452ms or 169 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 16:19 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6744ms)
[PASS] T02-block-break-capture (3464ms)
[PASS] T03-blockstate-fidelity (4515ms)
[PASS] T04-rollback-basic (10621ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11322ms)
[PASS] T52-conflict-skip-is-reported (19545ms)
[PASS] T08-container-transactions (6005ms)
[PASS] T09-lookup-filters (36ms)
[PASS] T10-undo-journal (17123ms)
[PASS] T11-sign-text (4664ms)
[PASS] T12-multiblock-door (3578ms)
[PASS] T13-integrity-verify (3072ms)
[PASS] T14-checkpoint-roundtrip (15953ms)
[PASS] T15-permission-separation (3294ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3616ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5166ms)
[PASS] T22-worldedit-integration (16728ms)
[PASS] T24-hash-chain-tamper-detection (9668ms)
[PASS] T25-overwrite-permission-gate (3795ms)
[PASS] T26-purge-safety (6083ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (62163ms)
[PASS] T29-recovery-after-crash (17530ms)
[PASS] T32-undo-inventory-owner-not-requester (21424ms)
[PASS] T31-version-subcommand (91ms)
[FAIL] T30-multiblock-partner-capture (41038ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58138ms)
[PASS] T34-payload-format-coexistence (2049ms)
[PASS] T35-burst-no-loss-and-ordering (35936ms)
[PASS] T36-concurrent-actors-attribution (32588ms)
[PASS] T37-perf-counters-reconcile (545ms)
[PASS] T38-shutdown-under-load-durability (62552ms)
[PASS] T39-db-unavailable-spill-and-replay (159921ms)
[PASS] T40-worker-exception-spill-and-replay (65088ms)
[PASS] T41-disk-full-fails-visibly (70727ms)
[PASS] T42-sequence-monotonic-across-spill-replay (73272ms)
[PASS] T49-resume-after-crash (162361ms)
[PASS] T50-resume-idempotent (17116ms)
[PASS] T51-resume-refuses-conflict (175961ms)
retrying failed tests: T30
[PASS] T30-multiblock-partner-capture (15390ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 43,
  "failed": [],
  "jar_sha256": [
    "39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525"
  ]
}
```
