# Database end-to-end world evidence

Run: 46963905051  Commit: 9ff6b1cbb0e312f067c11a86f4ed218570dd56bd
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13024ms)
[PASS] T02-block-break-capture (2771ms)
[PASS] T03-blockstate-fidelity (4549ms)
[PASS] T04-rollback-basic (10622ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11312ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19289ms)
[PASS] T08-container-transactions (5942ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17375ms)
[PASS] T11-sign-text (4648ms)
[PASS] T12-multiblock-door (3594ms)
[PASS] T13-integrity-verify (3068ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3292ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3614ms)
[PASS] T19-inventory-restore (2168ms)
[PASS] T21-multi-click-no-double-count (5198ms)
[PASS] T22-worldedit-integration (16209ms)
[PASS] T24-hash-chain-tamper-detection (9677ms)
[PASS] T25-overwrite-permission-gate (3788ms)
[PASS] T26-purge-safety (6067ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (61650ms)
[PASS] T29-recovery-after-crash (10959ms)
[PASS] T32-undo-inventory-owner-not-requester (22213ms)
[PASS] T31-version-subcommand (86ms)
[PASS] T30-multiblock-partner-capture (62763ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (66367ms)
[PASS] T34-payload-format-coexistence (1544ms)
[PASS] T35-burst-no-loss-and-ordering (35908ms)
[PASS] T36-concurrent-actors-attribution (32614ms)
[PASS] T37-perf-counters-reconcile (538ms)
       queue depth at stop=0 peak=3250 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62257ms)
[PASS] T39-db-unavailable-spill-and-replay (160134ms)
[PASS] T40-worker-exception-spill-and-replay (63711ms)
[PASS] T41-disk-full-fails-visibly (66517ms)
[PASS] T42-sequence-monotonic-across-spill-replay (74822ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (207288ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17101ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (181856ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77879ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58982ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4145 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4145 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 1920 blocks
       [flood] round 3: queue=0 peak=4145 overflow=0 in_flight=0
       [flood] 11136 blocks in 105.2s; peak=4145 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (112737ms)
       T55 flood round 3: every acknowledged block must be durable: expected 1920, got 192
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (25816ms)
       one recovery must restore exactly the recorded amount: expected 4, got 0
------------------------------------------------------------------------
48/50 passed, 2 failed, 0 not run in 1574.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T55 T56
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [flood] round 1: WorldEdit affected 8064 blocks
       [flood] round 1: queue=0 peak=4145 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4145 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [we] //set gave no completion reply (attempt 2/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4145 overflow=0 in_flight=0
       [flood] 17280 blocks in 130.6s; peak=4145 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (131848ms)
       T55 flood round 1: every acknowledged block must be durable: expected 8064, got 192
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 5 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=24 applied=27 skipped=18 plan=45
[PASS] T56-unsupported-recovery-is-refused (99592ms)
------------------------------------------------------------------------
2/3 passed, 1 failed, 0 not run in 231.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[20:31:47 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:31:50 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2469ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:31:57 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[20:32:00 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[20:32:00 INFO]: [WorldEdit] Default configuration file written: config.yml
[20:32:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:32:00 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[20:32:07 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:32:08 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:32:08 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[20:32:08 INFO]: [Chronicle] WorldEdit integration attached.
[20:32:08 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 882ms (backend=mysql, server-id=server-1, locale=en_US)
[20:34:37 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:34:40 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[20:36:16] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:48:30] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:50:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[20:50:56] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[20:52:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:53:57] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:37] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:38] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:38] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:39] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:39] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:41] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[20:47:02] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:47:02] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:47:02] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:47:02] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:47:04] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 8b33bfef-15b9-432f-bba1-1d38c68277f5, mapped to Sheep['Sheep'/51, uuid='8b33bfef-15b9-432f-bba1-1d38c68277f5', l='ServerLevel[world]', x=371.60, y=-60.00, z=353.88, cpos=[23, 22], tl=9233, v=true], can't add Sheep['Sheep'/53, uuid='8b33bfef-15b9-432f-bba1-1d38c68277f5', l='ServerLevel[world]', x=367.79, y=-60.00, z=355.26, cpos=[22, 22], tl=10078, v=false]
[20:48:27] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:48:27] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:48:27] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:48:27] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:48:30] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:50:43] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7250ms or 145 ticks behind
[20:51:03] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4802ms or 96 ticks behind
[20:52:10] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:52:10] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:52:10] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:52:10] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:52:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:54:05] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7190ms or 143 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 20:31 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13024ms)
[PASS] T02-block-break-capture (2771ms)
[PASS] T03-blockstate-fidelity (4549ms)
[PASS] T04-rollback-basic (10622ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11312ms)
[PASS] T52-conflict-skip-is-reported (19289ms)
[PASS] T08-container-transactions (5942ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17375ms)
[PASS] T11-sign-text (4648ms)
[PASS] T12-multiblock-door (3594ms)
[PASS] T13-integrity-verify (3068ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3292ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3614ms)
[PASS] T19-inventory-restore (2168ms)
[PASS] T21-multi-click-no-double-count (5198ms)
[PASS] T22-worldedit-integration (16209ms)
[PASS] T24-hash-chain-tamper-detection (9677ms)
[PASS] T25-overwrite-permission-gate (3788ms)
[PASS] T26-purge-safety (6067ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (61650ms)
[PASS] T29-recovery-after-crash (10959ms)
[PASS] T32-undo-inventory-owner-not-requester (22213ms)
[PASS] T31-version-subcommand (86ms)
[PASS] T30-multiblock-partner-capture (62763ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (66367ms)
[PASS] T34-payload-format-coexistence (1544ms)
[PASS] T35-burst-no-loss-and-ordering (35908ms)
[PASS] T36-concurrent-actors-attribution (32614ms)
[PASS] T37-perf-counters-reconcile (538ms)
[PASS] T38-shutdown-under-load-durability (62257ms)
[PASS] T39-db-unavailable-spill-and-replay (160134ms)
[PASS] T40-worker-exception-spill-and-replay (63711ms)
[PASS] T41-disk-full-fails-visibly (66517ms)
[PASS] T42-sequence-monotonic-across-spill-replay (74822ms)
[PASS] T49-resume-after-crash (207288ms)
[PASS] T50-resume-idempotent (17101ms)
[PASS] T51-resume-refuses-conflict (181856ms)
[PASS] T53-unloaded-chunks-during-operation (77879ms)
[PASS] T54-concurrent-rollback-requests (58982ms)
[FAIL] T55-api-flood-backpressure (112737ms)
[FAIL] T56-unsupported-recovery-is-refused (25816ms)
retrying failed tests: T55 T56
[FAIL] T55-api-flood-backpressure (131848ms)
[PASS] T56-unsupported-recovery-is-refused (99592ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 46,
  "failed": [
    "T55-api-flood-backpressure"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
