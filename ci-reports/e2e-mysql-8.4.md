# Database end-to-end world evidence

Run: 46933689919  Commit: a5478bacb4f53e7d7b5ce76d6001e524c4518fed
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6812ms)
[PASS] T02-block-break-capture (2717ms)
[PASS] T03-blockstate-fidelity (4563ms)
[PASS] T04-rollback-basic (10625ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11308ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19302ms)
[PASS] T08-container-transactions (5974ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17136ms)
[PASS] T11-sign-text (4687ms)
[PASS] T12-multiblock-door (3544ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15953ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3619ms)
[PASS] T19-inventory-restore (2175ms)
[PASS] T21-multi-click-no-double-count (5178ms)
[PASS] T22-worldedit-integration (16216ms)
[PASS] T24-hash-chain-tamper-detection (9678ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6067ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64051ms)
[PASS] T29-recovery-after-crash (17334ms)
[PASS] T32-undo-inventory-owner-not-requester (30259ms)
[PASS] T31-version-subcommand (88ms)
[PASS] T30-multiblock-partner-capture (15508ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (82108ms)
       dig failed at 342,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 91, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (29548ms)
[PASS] T36-concurrent-actors-attribution (32542ms)
[PASS] T37-perf-counters-reconcile (538ms)
       queue depth at stop=0 peak=3423 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62374ms)
[PASS] T39-db-unavailable-spill-and-replay (160247ms)
[PASS] T40-worker-exception-spill-and-replay (64752ms)
[PASS] T41-disk-full-fails-visibly (70300ms)
[PASS] T42-sequence-monotonic-across-spill-replay (72531ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32508, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12544/27648 processed, 12544 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (184385ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17110ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87804 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (182862ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0'}
[FAIL] T53-unloaded-chunks-during-operation (185697ms)
       the whole region must really be rolled back in the world
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (59694ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
       [flood] round 1: queue=0 peak=4234 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=4234 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=5490 overflow=0 in_flight=0
       [flood] 13824 blocks in 94.5s; peak=5490 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (102095ms)
       T55 flood round 3: every acknowledged block must be durable: expected 4608, got 192
[FAIL] T56-unsupported-recovery-is-refused (15484ms)
       one recovery must restore exactly the recorded amount: expected 4, got 0
------------------------------------------------------------------------
45/50 passed, 5 failed, 0 not run in 1613.9s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T33 T53 T54 T55 T56
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (183935ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 143, 'ok': False, 'error': 'no block'}}
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=20 {'id': 20, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0'}
[FAIL] T53-unloaded-chunks-during-operation (185408ms)
       the whole region must really be rolled back in the world
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=21 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=22 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (57219ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
       [flood] round 1: queue=0 peak=5490 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=5490 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=5490 overflow=0 in_flight=0
       [flood] 13824 blocks in 94.4s; peak=5490 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.775 us/event over 46210 samples
[PASS] T55-api-flood-backpressure (101305ms)
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 46 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=25 applied=65 skipped=17 plan=82
[PASS] T56-unsupported-recovery-is-refused (34865ms)
------------------------------------------------------------------------
3/6 passed, 3 failed, 0 not run in 562.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[17:33:56 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:33:58 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2189ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:34:06 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[17:34:08 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@5c7945e5]
[17:34:08 INFO]: [WorldEdit] Default configuration file written: config.yml
[17:34:08 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:34:08 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[17:34:17 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:34:17 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[17:34:17 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[17:34:18 INFO]: [Chronicle] WorldEdit integration attached.
[17:34:18 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 764ms (backend=mysql, server-id=server-1, locale=en_US)
[17:36:40 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:36:43 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[17:38:19] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:50:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:51:55] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[17:52:15] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[17:53:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:55:18] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:26] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[17:48:47] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:48:47] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:48:47] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:48:47] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:48:51] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 60b99410-421d-47a9-8713-3d77d276a4f0, mapped to Horse['Horse'/112, uuid='60b99410-421d-47a9-8713-3d77d276a4f0', l='ServerLevel[world]', x=31022.23, y=-60.00, z=998.73, cpos=[1938, 62], tl=446, v=true], can't add Horse['Horse'/116, uuid='60b99410-421d-47a9-8713-3d77d276a4f0', l='ServerLevel[world]', x=31030.85, y=-60.00, z=1006.24, cpos=[1939, 62], tl=918, v=false]
[17:48:51] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 5ee6e4e4-816b-435b-8e23-da8c4b84d4ca, mapped to Sheep['Sheep'/119, uuid='5ee6e4e4-816b-435b-8e23-da8c4b84d4ca', l='ServerLevel[world]', x=30043.78, y=-60.00, z=1022.22, cpos=[1877, 63], tl=432, v=true], can't add Sheep['Sheep'/125, uuid='5ee6e4e4-816b-435b-8e23-da8c4b84d4ca', l='ServerLevel[world]', x=30034.75, y=-60.00, z=1028.19, cpos=[1877, 64], tl=746, v=false]
[17:50:13] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:50:13] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:50:13] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:50:13] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:50:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:52:05] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9239ms or 184 ticks behind
[17:52:21] [spark-async-sampler-worker-thread/WARN]: [spark] Timed out waiting for world statistics
[17:52:25] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4920ms or 98 ticks behind
[17:53:37] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:53:37] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:53:37] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:53:37] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:53:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:55:28] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9148ms or 182 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 17:33 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6812ms)
[PASS] T02-block-break-capture (2717ms)
[PASS] T03-blockstate-fidelity (4563ms)
[PASS] T04-rollback-basic (10625ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11308ms)
[PASS] T52-conflict-skip-is-reported (19302ms)
[PASS] T08-container-transactions (5974ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17136ms)
[PASS] T11-sign-text (4687ms)
[PASS] T12-multiblock-door (3544ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15953ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3619ms)
[PASS] T19-inventory-restore (2175ms)
[PASS] T21-multi-click-no-double-count (5178ms)
[PASS] T22-worldedit-integration (16216ms)
[PASS] T24-hash-chain-tamper-detection (9678ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6067ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64051ms)
[PASS] T29-recovery-after-crash (17334ms)
[PASS] T32-undo-inventory-owner-not-requester (30259ms)
[PASS] T31-version-subcommand (88ms)
[PASS] T30-multiblock-partner-capture (15508ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (82108ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (29548ms)
[PASS] T36-concurrent-actors-attribution (32542ms)
[PASS] T37-perf-counters-reconcile (538ms)
[PASS] T38-shutdown-under-load-durability (62374ms)
[PASS] T39-db-unavailable-spill-and-replay (160247ms)
[PASS] T40-worker-exception-spill-and-replay (64752ms)
[PASS] T41-disk-full-fails-visibly (70300ms)
[PASS] T42-sequence-monotonic-across-spill-replay (72531ms)
[PASS] T49-resume-after-crash (184385ms)
[PASS] T50-resume-idempotent (17110ms)
[PASS] T51-resume-refuses-conflict (182862ms)
[FAIL] T53-unloaded-chunks-during-operation (185697ms)
[FAIL] T54-concurrent-rollback-requests (59694ms)
[FAIL] T55-api-flood-backpressure (102095ms)
[FAIL] T56-unsupported-recovery-is-refused (15484ms)
retrying failed tests: T33 T53 T54 T55 T56
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (183935ms)
[FAIL] T53-unloaded-chunks-during-operation (185408ms)
[FAIL] T54-concurrent-rollback-requests (57219ms)
[PASS] T55-api-flood-backpressure (101305ms)
[PASS] T56-unsupported-recovery-is-refused (34865ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 44,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T53-unloaded-chunks-during-operation",
    "T54-concurrent-rollback-requests"
  ],
  "jar_sha256": [
    "0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a"
  ]
}
```
