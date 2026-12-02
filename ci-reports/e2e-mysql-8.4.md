# Database end-to-end world evidence

Run: 46972415405  Commit: 7229530d9575fd5afdd7e656c40ad5e780f8d975
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12838ms)
[PASS] T02-block-break-capture (9022ms)
[PASS] T03-blockstate-fidelity (4540ms)
[PASS] T04-rollback-basic (10582ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11265ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19226ms)
[PASS] T08-container-transactions (5915ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (17091ms)
[PASS] T11-sign-text (4592ms)
[PASS] T12-multiblock-door (3584ms)
[PASS] T13-integrity-verify (3054ms)
[PASS] T14-checkpoint-roundtrip (15924ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (5164ms)
[PASS] T22-worldedit-integration (16662ms)
[PASS] T24-hash-chain-tamper-detection (9624ms)
[PASS] T25-overwrite-permission-gate (3782ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (58786ms)
[PASS] T29-recovery-after-crash (13385ms)
[PASS] T32-undo-inventory-owner-not-requester (21393ms)
[PASS] T31-version-subcommand (67ms)
[PASS] T30-multiblock-partner-capture (14732ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57952ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (25951ms)
[PASS] T36-concurrent-actors-attribution (32458ms)
[PASS] T37-perf-counters-reconcile (515ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57730ms)
[PASS] T39-db-unavailable-spill-and-replay (155180ms)
[PASS] T40-worker-exception-spill-and-replay (82510ms)
[PASS] T41-disk-full-fails-visibly (84026ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (86409ms)
       post-replay place failed: {'id': 15, 'ok': False, 'error': 'item not in inventory: purpur_block'}
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (122282ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17086ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (177041ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76918ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57637ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4608 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4608 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 1920 blocks
       [flood] round 3: queue=0 peak=4608 overflow=0 in_flight=0
       [flood] 11136 blocks in 140.9s; peak=4608 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (142665ms)
       T55 flood round 3: every acknowledged block must be durable: expected 1920, got 192
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (85207ms)
       repeating the same recovery must not invent a second copy of the items: expected 4, got 0
------------------------------------------------------------------------
47/50 passed, 3 failed, 0 not run in 1546.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T42 T55 T56
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T42-sequence-monotonic-across-spill-replay (96234ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4326 overflow=0 in_flight=1
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4371 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4434 overflow=0 in_flight=0
       [flood] 13824 blocks in 165.0s; peak=4434 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.980 us/event over 14721 samples
[PASS] T55-api-flood-backpressure (166669ms)
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 16 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=24 applied=16 skipped=9 plan=25
[PASS] T56-unsupported-recovery-is-refused (97960ms)
------------------------------------------------------------------------
4/4 passed, 0 failed, 0 not run in 360.9s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[21:17:04 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:17:06 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1961ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:17:13 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:17:15 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@60d478ca]
[21:17:15 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:17:15 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:17:15 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:17:21 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:17:22 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[21:17:22 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[21:17:22 INFO]: [Chronicle] WorldEdit integration attached.
[21:17:22 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 983ms (backend=mysql, server-id=server-1, locale=en_US)
[21:19:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:20:00 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:21:32] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:33:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:34:00] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:34:20] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:35:35] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:37:17] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:02] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:17] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:44:26] [RCON Client /127.0.0.1 #94/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:44:43] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:44:43] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:44:43] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:44:43] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:44:44] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: c9c7cfab-897a-4239-8588-efc94616824c, mapped to Pig['Pig'/8, uuid='c9c7cfab-897a-4239-8588-efc94616824c', l='ServerLevel[world]', x=-8.23, y=-60.00, z=-6.17, cpos=[-1, -1], tl=5256, v=true], can't add Pig['Pig'/18, uuid='c9c7cfab-897a-4239-8588-efc94616824c', l='ServerLevel[world]', x=-7.37, y=-60.00, z=-20.85, cpos=[-1, -2], tl=9724, v=false]
[21:44:45] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: e48ec669-c80b-4230-82c4-5ec92c42c8aa, mapped to Pig['Pig'/92, uuid='e48ec669-c80b-4230-82c4-5ec92c42c8aa', l='ServerLevel[world]', x=31979.24, y=-60.00, z=986.80, cpos=[1998, 61], tl=1318, v=true], can't add Pig['Pig'/94, uuid='e48ec669-c80b-4230-82c4-5ec92c42c8aa', l='ServerLevel[world]', x=31987.25, y=-60.00, z=978.75, cpos=[1999, 61], tl=2202, v=false]
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 21:16 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12838ms)
[PASS] T02-block-break-capture (9022ms)
[PASS] T03-blockstate-fidelity (4540ms)
[PASS] T04-rollback-basic (10582ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11265ms)
[PASS] T52-conflict-skip-is-reported (19226ms)
[PASS] T08-container-transactions (5915ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (17091ms)
[PASS] T11-sign-text (4592ms)
[PASS] T12-multiblock-door (3584ms)
[PASS] T13-integrity-verify (3054ms)
[PASS] T14-checkpoint-roundtrip (15924ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (5164ms)
[PASS] T22-worldedit-integration (16662ms)
[PASS] T24-hash-chain-tamper-detection (9624ms)
[PASS] T25-overwrite-permission-gate (3782ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (58786ms)
[PASS] T29-recovery-after-crash (13385ms)
[PASS] T32-undo-inventory-owner-not-requester (21393ms)
[PASS] T31-version-subcommand (67ms)
[PASS] T30-multiblock-partner-capture (14732ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57952ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (25951ms)
[PASS] T36-concurrent-actors-attribution (32458ms)
[PASS] T37-perf-counters-reconcile (515ms)
[PASS] T38-shutdown-under-load-durability (57730ms)
[PASS] T39-db-unavailable-spill-and-replay (155180ms)
[PASS] T40-worker-exception-spill-and-replay (82510ms)
[PASS] T41-disk-full-fails-visibly (84026ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (86409ms)
[PASS] T49-resume-after-crash (122282ms)
[PASS] T50-resume-idempotent (17086ms)
[PASS] T51-resume-refuses-conflict (177041ms)
[PASS] T53-unloaded-chunks-during-operation (76918ms)
[PASS] T54-concurrent-rollback-requests (57637ms)
[FAIL] T55-api-flood-backpressure (142665ms)
[FAIL] T56-unsupported-recovery-is-refused (85207ms)
retrying failed tests: T42 T55 T56
[PASS] T42-sequence-monotonic-across-spill-replay (96234ms)
[PASS] T55-api-flood-backpressure (166669ms)
[PASS] T56-unsupported-recovery-is-refused (97960ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 47,
  "failed": [],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
