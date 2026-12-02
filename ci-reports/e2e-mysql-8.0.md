# Database end-to-end world evidence

Run: 46933689919  Commit: a5478bacb4f53e7d7b5ce76d6001e524c4518fed
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6789ms)
[PASS] T02-block-break-capture (2693ms)
[PASS] T03-blockstate-fidelity (4529ms)
[PASS] T04-rollback-basic (10631ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11315ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19296ms)
[PASS] T08-container-transactions (5942ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (17129ms)
[PASS] T11-sign-text (4656ms)
[PASS] T12-multiblock-door (3532ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3286ms)
[PASS] T16-dashboard-security (26ms)
[PASS] T17-i18n-completeness (33ms)
[PASS] T18-italian-locale-live (3627ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (5206ms)
[PASS] T22-worldedit-integration (16967ms)
[PASS] T24-hash-chain-tamper-detection (9663ms)
[PASS] T25-overwrite-permission-gate (3802ms)
[PASS] T26-purge-safety (6065ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64362ms)
[PASS] T29-recovery-after-crash (10980ms)
[PASS] T32-undo-inventory-owner-not-requester (24044ms)
[PASS] T31-version-subcommand (90ms)
[PASS] T30-multiblock-partner-capture (16536ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (66974ms)
[PASS] T34-payload-format-coexistence (44ms)
[PASS] T35-burst-no-loss-and-ordering (36014ms)
[PASS] T36-concurrent-actors-attribution (32915ms)
[PASS] T37-perf-counters-reconcile (539ms)
       queue depth at stop=0 peak=2957 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62504ms)
[PASS] T39-db-unavailable-spill-and-replay (162066ms)
[PASS] T40-worker-exception-spill-and-replay (66913ms)
[PASS] T41-disk-full-fails-visibly (75231ms)
[PASS] T42-sequence-monotonic-across-spill-replay (73180ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (209975ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17118ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (172364ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0'}
[FAIL] T53-unloaded-chunks-during-operation (184833ms)
       the whole region must really be rolled back in the world
       [concurrent] first: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (58553ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
       [flood] round 1: queue=0 peak=4039 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=4308 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=4308 overflow=0 in_flight=0
       [flood] 13824 blocks in 94.5s; peak=4308 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.687 us/event over 25709 samples
[PASS] T55-api-flood-backpressure (95955ms)
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 4 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=14 skipped=12 plan=26
[PASS] T56-unsupported-recovery-is-refused (35398ms)
------------------------------------------------------------------------
49/51 passed, 2 failed, 0 not run in 1631.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T53 T54
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=23 {'id': 23, 'state': 'COMPLETED', 'applied': 13824, 'skipped': 6656, 'conflicts': 0, 'summary': 'rollback applied=13824 skipped=6656 conflicts=0 (4608 excluded at plan time)'}
[FAIL] T53-unloaded-chunks-during-operation (79067ms)
       every record must be applied after its chunk is loaded on demand: expected 2048, got 13824
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=24 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=25 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (58376ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
------------------------------------------------------------------------
0/2 passed, 2 failed, 0 not run in 137.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[17:33:58 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:34:01 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2224ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:34:09 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[17:34:11 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@2e5d66cb]
[17:34:11 INFO]: [WorldEdit] Default configuration file written: config.yml
[17:34:11 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:34:11 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[17:34:20 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:34:20 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[17:34:20 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[17:34:20 INFO]: [Chronicle] WorldEdit integration attached.
[17:34:20 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 760ms (backend=mysql, server-id=server-1, locale=en_US)
[17:36:42 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:36:45 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[17:38:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:50:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:52:13] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[17:52:23] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:322)
[17:52:23] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:299)
[17:52:34] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[17:54:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:55:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[17:55:36] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:322)
[17:55:36] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:299)
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:48:18] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[17:48:40] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:48:40] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:48:40] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:48:40] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:48:42] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: a58288ac-975b-47d3-aea4-d4b7d0db9bba, mapped to Cow['Cow'/57, uuid='a58288ac-975b-47d3-aea4-d4b7d0db9bba', l='ServerLevel[world]', x=29039.82, y=-60.00, z=1027.47, cpos=[1814, 64], tl=3831, v=true], can't add Cow['Cow'/58, uuid='a58288ac-975b-47d3-aea4-d4b7d0db9bba', l='ServerLevel[world]', x=29040.01, y=-60.00, z=1027.20, cpos=[1815, 64], tl=3887, v=false]
[17:48:42] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: cde3ee37-b147-448c-af71-393a1b9b1181, mapped to Chicken['Chicken'/143, uuid='cde3ee37-b147-448c-af71-393a1b9b1181', l='ServerLevel[world]', x=26974.15, y=-60.00, z=1070.92, cpos=[1685, 66], tl=1648, v=true], can't add Chicken['Chicken'/144, uuid='cde3ee37-b147-448c-af71-393a1b9b1181', l='ServerLevel[world]', x=26969.50, y=-60.00, z=1077.50, cpos=[1685, 67], tl=824, v=false]
[17:48:51] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 7a599ab1-4b2c-4805-8704-bd94af86b1d9, mapped to Chicken['Chicken'/145, uuid='7a599ab1-4b2c-4805-8704-bd94af86b1d9', l='ServerLevel[world]', x=26971.50, y=-60.00, z=1081.50, cpos=[1685, 67], tl=824, v=true], can't add Chicken['Chicken'/248, uuid='7a599ab1-4b2c-4805-8704-bd94af86b1d9', l='ServerLevel[world]', x=26978.08, y=-60.00, z=1088.08, cpos=[1686, 68], tl=1648, v=false]
[17:50:11] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:50:11] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:50:11] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:50:11] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:50:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:52:20] [spark-async-sampler-worker-thread/WARN]: [spark] Timed out waiting for world statistics
[17:52:24] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10224ms or 204 ticks behind
[17:52:44] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5350ms or 107 ticks behind
[17:53:57] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:53:57] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:53:57] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:53:57] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:54:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:55:37] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10041ms or 200 ticks behind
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
[PASS] T01-block-place-capture (6789ms)
[PASS] T02-block-break-capture (2693ms)
[PASS] T03-blockstate-fidelity (4529ms)
[PASS] T04-rollback-basic (10631ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11315ms)
[PASS] T52-conflict-skip-is-reported (19296ms)
[PASS] T08-container-transactions (5942ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (17129ms)
[PASS] T11-sign-text (4656ms)
[PASS] T12-multiblock-door (3532ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3286ms)
[PASS] T16-dashboard-security (26ms)
[PASS] T17-i18n-completeness (33ms)
[PASS] T18-italian-locale-live (3627ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (5206ms)
[PASS] T22-worldedit-integration (16967ms)
[PASS] T24-hash-chain-tamper-detection (9663ms)
[PASS] T25-overwrite-permission-gate (3802ms)
[PASS] T26-purge-safety (6065ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64362ms)
[PASS] T29-recovery-after-crash (10980ms)
[PASS] T32-undo-inventory-owner-not-requester (24044ms)
[PASS] T31-version-subcommand (90ms)
[PASS] T30-multiblock-partner-capture (16536ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (66974ms)
[PASS] T34-payload-format-coexistence (44ms)
[PASS] T35-burst-no-loss-and-ordering (36014ms)
[PASS] T36-concurrent-actors-attribution (32915ms)
[PASS] T37-perf-counters-reconcile (539ms)
[PASS] T38-shutdown-under-load-durability (62504ms)
[PASS] T39-db-unavailable-spill-and-replay (162066ms)
[PASS] T40-worker-exception-spill-and-replay (66913ms)
[PASS] T41-disk-full-fails-visibly (75231ms)
[PASS] T42-sequence-monotonic-across-spill-replay (73180ms)
[PASS] T49-resume-after-crash (209975ms)
[PASS] T50-resume-idempotent (17118ms)
[PASS] T51-resume-refuses-conflict (172364ms)
[FAIL] T53-unloaded-chunks-during-operation (184833ms)
[FAIL] T54-concurrent-rollback-requests (58553ms)
[PASS] T55-api-flood-backpressure (95955ms)
[PASS] T56-unsupported-recovery-is-refused (35398ms)
retrying failed tests: T53 T54
[FAIL] T53-unloaded-chunks-during-operation (79067ms)
[FAIL] T54-concurrent-rollback-requests (58376ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 45,
  "failed": [
    "T53-unloaded-chunks-during-operation",
    "T54-concurrent-rollback-requests"
  ],
  "jar_sha256": [
    "0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a"
  ]
}
```
