# Database end-to-end world evidence

Run: 46924347864  Commit: 0387bebee39615bb6e8400ce3fa7e0378af5270a
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6639ms)
[PASS] T02-block-break-capture (2699ms)
[PASS] T03-blockstate-fidelity (4523ms)
[PASS] T04-rollback-basic (10591ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11273ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19217ms)
[PASS] T08-container-transactions (6683ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (17090ms)
[PASS] T11-sign-text (4651ms)
[PASS] T12-multiblock-door (3512ms)
[PASS] T13-integrity-verify (3054ms)
[PASS] T14-checkpoint-roundtrip (15918ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3589ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5162ms)
[PASS] T22-worldedit-integration (16412ms)
[PASS] T24-hash-chain-tamper-detection (9633ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6053ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (58330ms)
[PASS] T29-recovery-after-crash (10872ms)
[PASS] T32-undo-inventory-owner-not-requester (21337ms)
[PASS] T31-version-subcommand (73ms)
[FAIL] T30-multiblock-partner-capture (51950ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 116, 'ok': False, 'error': 'no block'}}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (44666ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 179, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35739ms)
[PASS] T36-concurrent-actors-attribution (32647ms)
[PASS] T37-perf-counters-reconcile (513ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57706ms)
[PASS] T39-db-unavailable-spill-and-replay (155276ms)
[PASS] T40-worker-exception-spill-and-replay (59912ms)
[PASS] T41-disk-full-fails-visibly (64959ms)
[PASS] T42-sequence-monotonic-across-spill-replay (67510ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #11 UNDO COMPLETED plan=1 applied=1 centre=True
       [crash] newest op #12 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32505, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (146757ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (17083ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87801 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.']
[PASS] T51-resume-refuses-conflict (181969ms)
------------------------------------------------------------------------
44/46 passed, 2 failed, 0 not run in 1171.9s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T30 T33
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (15011ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (129777ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 222, 'ok': True}}
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 144.8s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[16:20:01 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:20:03 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1887ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:20:09 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:20:11 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[16:20:11 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:20:11 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:20:11 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:20:18 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:20:18 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:20:18 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:20:18 INFO]: [Chronicle] WorldEdit integration attached.
[16:20:18 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 649ms (backend=mysql, server-id=server-1, locale=en_US)
[16:22:41 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:22:43 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:24:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:35:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:36:38] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[16:36:58] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[16:38:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:40:00] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:33:39] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:33:41] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:33:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:33:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:33:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:33:49] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:33:51] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[16:34:08] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:34:08] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:34:08] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:34:08] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:35:24] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:35:24] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:35:24] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:35:24] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:35:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:36:44] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5875ms or 117 ticks behind
[16:37:03] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4651ms or 93 ticks behind
[16:38:10] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:38:10] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:38:10] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:38:10] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:38:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:40:06] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5710ms or 114 ticks behind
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
[PASS] T01-block-place-capture (6639ms)
[PASS] T02-block-break-capture (2699ms)
[PASS] T03-blockstate-fidelity (4523ms)
[PASS] T04-rollback-basic (10591ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11273ms)
[PASS] T52-conflict-skip-is-reported (19217ms)
[PASS] T08-container-transactions (6683ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (17090ms)
[PASS] T11-sign-text (4651ms)
[PASS] T12-multiblock-door (3512ms)
[PASS] T13-integrity-verify (3054ms)
[PASS] T14-checkpoint-roundtrip (15918ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3589ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5162ms)
[PASS] T22-worldedit-integration (16412ms)
[PASS] T24-hash-chain-tamper-detection (9633ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6053ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (58330ms)
[PASS] T29-recovery-after-crash (10872ms)
[PASS] T32-undo-inventory-owner-not-requester (21337ms)
[PASS] T31-version-subcommand (73ms)
[FAIL] T30-multiblock-partner-capture (51950ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (44666ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35739ms)
[PASS] T36-concurrent-actors-attribution (32647ms)
[PASS] T37-perf-counters-reconcile (513ms)
[PASS] T38-shutdown-under-load-durability (57706ms)
[PASS] T39-db-unavailable-spill-and-replay (155276ms)
[PASS] T40-worker-exception-spill-and-replay (59912ms)
[PASS] T41-disk-full-fails-visibly (64959ms)
[PASS] T42-sequence-monotonic-across-spill-replay (67510ms)
[PASS] T49-resume-after-crash (146757ms)
[PASS] T50-resume-idempotent (17083ms)
[PASS] T51-resume-refuses-conflict (181969ms)
retrying failed tests: T30 T33
[PASS] T30-multiblock-partner-capture (15011ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (129777ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 42,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback"
  ],
  "jar_sha256": [
    "39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525"
  ]
}
```
