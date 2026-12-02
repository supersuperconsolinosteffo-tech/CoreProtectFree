# Database end-to-end world evidence

Run: 46972415405  Commit: 7229530d9575fd5afdd7e656c40ad5e780f8d975
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (9767ms)
[PASS] T02-block-break-capture (2767ms)
[PASS] T03-blockstate-fidelity (4552ms)
[PASS] T04-rollback-basic (10573ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11321ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19312ms)
[PASS] T08-container-transactions (5983ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17131ms)
[PASS] T11-sign-text (4645ms)
[PASS] T12-multiblock-door (3616ms)
[PASS] T13-integrity-verify (3068ms)
[PASS] T14-checkpoint-roundtrip (15945ms)
[PASS] T15-permission-separation (3287ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5175ms)
[PASS] T22-worldedit-integration (18987ms)
[PASS] T24-hash-chain-tamper-detection (9659ms)
[PASS] T25-overwrite-permission-gate (3790ms)
[PASS] T26-purge-safety (6067ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64236ms)
[PASS] T29-recovery-after-crash (17307ms)
[PASS] T32-undo-inventory-owner-not-requester (21449ms)
[PASS] T31-version-subcommand (98ms)
[FAIL] T30-multiblock-partner-capture (60948ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 93, 'ok': False, 'error': 'no block'}}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58390ms)
[PASS] T34-payload-format-coexistence (2557ms)
[PASS] T35-burst-no-loss-and-ordering (35978ms)
[PASS] T36-concurrent-actors-attribution (32609ms)
[PASS] T37-perf-counters-reconcile (541ms)
       queue depth at stop=0 peak=2955 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62364ms)
[PASS] T39-db-unavailable-spill-and-replay (162349ms)
[PASS] T40-worker-exception-spill-and-replay (84738ms)
[PASS] T41-disk-full-fails-visibly (90113ms)
[PASS] T42-sequence-monotonic-across-spill-replay (97795ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (154007ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17121ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (183471ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (79243ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58677ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4141 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4141 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 1920 blocks
       [flood] round 3: queue=0 peak=4141 overflow=0 in_flight=0
       [flood] 11136 blocks in 140.0s; peak=4141 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (141671ms)
       T55 flood round 3: every acknowledged block must be durable: expected 1920, got 192
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (109759ms)
       bot B could not reopen the chest: {'id': 39, 'ok': False, 'error': 'Event windowOpen did not fire within timeout of 20000ms'}
------------------------------------------------------------------------
47/50 passed, 3 failed, 0 not run in 1705.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T30 T55 T56
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (15194ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4141 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4141 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4141 overflow=0 in_flight=0
       [flood] 13824 blocks in 165.6s; peak=4141 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.897 us/event over 37800 samples
[PASS] T55-api-flood-backpressure (173450ms)
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 7 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=24 applied=7 skipped=10 plan=17
[PASS] T56-unsupported-recovery-is-refused (98115ms)
------------------------------------------------------------------------
4/4 passed, 0 failed, 0 not run in 286.8s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[21:17:09 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:17:12 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2133ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:17:20 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:17:22 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@5c7945e5]
[21:17:22 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:17:22 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:17:22 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:17:31 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:17:31 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[21:17:31 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[21:17:32 INFO]: [Chronicle] WorldEdit integration attached.
[21:17:32 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 889ms (backend=mysql, server-id=server-1, locale=en_US)
[21:19:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:20:00 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:21:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:35:07] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:36:14] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:36:24] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[21:36:24] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
[21:36:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:38:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:39:38] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:33:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:33:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:33:05] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:33:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:33:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:33:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:33:11] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:33:31] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:33:31] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:33:31] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:33:31] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:33:33] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 7ee7b204-2c06-47cd-84ac-5c4c2c6c0155, mapped to Slime['Slime'/21, uuid='7ee7b204-2c06-47cd-84ac-5c4c2c6c0155', l='ServerLevel[world]', x=27070.82, y=-60.00, z=1051.06, cpos=[1691, 65], tl=1022, v=true], can't add Slime['Slime'/44, uuid='7ee7b204-2c06-47cd-84ac-5c4c2c6c0155', l='ServerLevel[world]', x=27075.04, y=-60.00, z=1052.55, cpos=[1692, 65], tl=2173, v=false]
[21:33:34] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 55419d61-ae33-463d-961e-aa6e28014e97, mapped to Pig['Pig'/61, uuid='55419d61-ae33-463d-961e-aa6e28014e97', l='ServerLevel[world]', x=371.25, y=-60.00, z=318.72, cpos=[23, 19], tl=9945, v=true], can't add Pig['Pig'/64, uuid='55419d61-ae33-463d-961e-aa6e28014e97', l='ServerLevel[world]', x=362.26, y=-60.00, z=322.23, cpos=[22, 20], tl=4880, v=false]
[21:35:04] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:35:04] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:35:04] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:35:04] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:35:07] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:36:24] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10177ms or 203 ticks behind
[21:36:45] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5310ms or 106 ticks behind
[21:37:57] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:37:57] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:37:57] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:37:57] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:38:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:39:48] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9910ms or 198 ticks behind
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
[PASS] T01-block-place-capture (9767ms)
[PASS] T02-block-break-capture (2767ms)
[PASS] T03-blockstate-fidelity (4552ms)
[PASS] T04-rollback-basic (10573ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11321ms)
[PASS] T52-conflict-skip-is-reported (19312ms)
[PASS] T08-container-transactions (5983ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17131ms)
[PASS] T11-sign-text (4645ms)
[PASS] T12-multiblock-door (3616ms)
[PASS] T13-integrity-verify (3068ms)
[PASS] T14-checkpoint-roundtrip (15945ms)
[PASS] T15-permission-separation (3287ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5175ms)
[PASS] T22-worldedit-integration (18987ms)
[PASS] T24-hash-chain-tamper-detection (9659ms)
[PASS] T25-overwrite-permission-gate (3790ms)
[PASS] T26-purge-safety (6067ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64236ms)
[PASS] T29-recovery-after-crash (17307ms)
[PASS] T32-undo-inventory-owner-not-requester (21449ms)
[PASS] T31-version-subcommand (98ms)
[FAIL] T30-multiblock-partner-capture (60948ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58390ms)
[PASS] T34-payload-format-coexistence (2557ms)
[PASS] T35-burst-no-loss-and-ordering (35978ms)
[PASS] T36-concurrent-actors-attribution (32609ms)
[PASS] T37-perf-counters-reconcile (541ms)
[PASS] T38-shutdown-under-load-durability (62364ms)
[PASS] T39-db-unavailable-spill-and-replay (162349ms)
[PASS] T40-worker-exception-spill-and-replay (84738ms)
[PASS] T41-disk-full-fails-visibly (90113ms)
[PASS] T42-sequence-monotonic-across-spill-replay (97795ms)
[PASS] T49-resume-after-crash (154007ms)
[PASS] T50-resume-idempotent (17121ms)
[PASS] T51-resume-refuses-conflict (183471ms)
[PASS] T53-unloaded-chunks-during-operation (79243ms)
[PASS] T54-concurrent-rollback-requests (58677ms)
[FAIL] T55-api-flood-backpressure (141671ms)
[FAIL] T56-unsupported-recovery-is-refused (109759ms)
retrying failed tests: T30 T55 T56
[PASS] T30-multiblock-partner-capture (15194ms)
[PASS] T55-api-flood-backpressure (173450ms)
[PASS] T56-unsupported-recovery-is-refused (98115ms)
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
