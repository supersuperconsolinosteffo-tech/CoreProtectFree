# Database end-to-end world evidence

Run: 46963905051  Commit: 9ff6b1cbb0e312f067c11a86f4ed218570dd56bd
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6769ms)
[PASS] T02-block-break-capture (2738ms)
[PASS] T03-blockstate-fidelity (4526ms)
[PASS] T04-rollback-basic (10628ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (12075ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19558ms)
[PASS] T08-container-transactions (5983ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17131ms)
[PASS] T11-sign-text (4678ms)
[PASS] T12-multiblock-door (3651ms)
[PASS] T13-integrity-verify (3070ms)
[PASS] T14-checkpoint-roundtrip (15954ms)
[PASS] T15-permission-separation (3292ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3612ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5207ms)
[PASS] T22-worldedit-integration (17713ms)
[PASS] T24-hash-chain-tamper-detection (9889ms)
[PASS] T25-overwrite-permission-gate (3798ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (61936ms)
[PASS] T29-recovery-after-crash (10981ms)
[PASS] T32-undo-inventory-owner-not-requester (22250ms)
[PASS] T31-version-subcommand (86ms)
[PASS] T30-multiblock-partner-capture (15942ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (104091ms)
[PASS] T34-payload-format-coexistence (41ms)
[PASS] T35-burst-no-loss-and-ordering (35924ms)
[PASS] T36-concurrent-actors-attribution (32572ms)
[PASS] T37-perf-counters-reconcile (546ms)
       queue depth at stop=0 peak=3380 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62304ms)
[PASS] T39-db-unavailable-spill-and-replay (159542ms)
[PASS] T40-worker-exception-spill-and-replay (64801ms)
[PASS] T41-disk-full-fails-visibly (70016ms)
[PASS] T42-sequence-monotonic-across-spill-replay (75527ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (120903ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T50-resume-idempotent (17108ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87808 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (180712ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (83361ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58061ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 1920 blocks
       [flood] round 2: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] 11136 blocks in 79.5s; peak=4108 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (87040ms)
       T55 flood round 2: every acknowledged block must be durable: expected 1920, got 192
[FAIL] T56-unsupported-recovery-is-refused (80378ms)
       the first inventory recovery must create an operation; nothing was journalled
------------------------------------------------------------------------
48/50 passed, 2 failed, 0 not run in 1511.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T55 T56
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4479 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 1920 blocks
       [flood] round 2: queue=0 peak=4479 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4479 overflow=0 in_flight=0
       [flood] 11136 blocks in 79.4s; peak=4479 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (80764ms)
       T55 flood round 2: every acknowledged block must be durable: expected 1920, got 192
[FAIL] T56-unsupported-recovery-is-refused (2926ms)
       bot B could not open the chest: {'id': 36, 'ok': False, 'error': 'no block'}
------------------------------------------------------------------------
0/2 passed, 2 failed, 0 not run in 83.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Plugin attachment

```
[20:31:50 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:31:52 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2334ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:32:00 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[20:32:02 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7821aaef]
[20:32:02 INFO]: [WorldEdit] Default configuration file written: config.yml
[20:32:02 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:32:02 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[20:32:10 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:32:10 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[20:32:10 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[20:32:10 INFO]: [Chronicle] WorldEdit integration attached.
[20:32:10 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 687ms (backend=mysql, server-id=server-1, locale=en_US)
[20:34:35 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:34:37 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[20:36:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:48:30] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:49:02] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[20:49:23] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[20:50:45] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:52:23] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:46:34] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[20:46:55] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:46:55] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:46:55] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:46:55] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:46:57] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 38389e8c-754d-45ba-a084-55fe2f1e85e2, mapped to Chicken['Chicken'/64, uuid='38389e8c-754d-45ba-a084-55fe2f1e85e2', l='ServerLevel[world]', x=373.13, y=-60.00, z=318.81, cpos=[23, 19], tl=5500, v=true], can't add Chicken['Chicken'/66, uuid='38389e8c-754d-45ba-a084-55fe2f1e85e2', l='ServerLevel[world]', x=365.10, y=-60.00, z=325.80, cpos=[22, 20], tl=4722, v=false]
[20:48:27] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:48:27] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:48:27] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:48:27] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:48:30] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:49:11] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8019ms or 160 ticks behind
[20:49:30] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4655ms or 93 ticks behind
[20:50:42] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:50:42] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:50:42] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:50:42] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:50:45] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:52:31] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7640ms or 152 ticks behind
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
[PASS] T01-block-place-capture (6769ms)
[PASS] T02-block-break-capture (2738ms)
[PASS] T03-blockstate-fidelity (4526ms)
[PASS] T04-rollback-basic (10628ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (12075ms)
[PASS] T52-conflict-skip-is-reported (19558ms)
[PASS] T08-container-transactions (5983ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17131ms)
[PASS] T11-sign-text (4678ms)
[PASS] T12-multiblock-door (3651ms)
[PASS] T13-integrity-verify (3070ms)
[PASS] T14-checkpoint-roundtrip (15954ms)
[PASS] T15-permission-separation (3292ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3612ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5207ms)
[PASS] T22-worldedit-integration (17713ms)
[PASS] T24-hash-chain-tamper-detection (9889ms)
[PASS] T25-overwrite-permission-gate (3798ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (61936ms)
[PASS] T29-recovery-after-crash (10981ms)
[PASS] T32-undo-inventory-owner-not-requester (22250ms)
[PASS] T31-version-subcommand (86ms)
[PASS] T30-multiblock-partner-capture (15942ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (104091ms)
[PASS] T34-payload-format-coexistence (41ms)
[PASS] T35-burst-no-loss-and-ordering (35924ms)
[PASS] T36-concurrent-actors-attribution (32572ms)
[PASS] T37-perf-counters-reconcile (546ms)
[PASS] T38-shutdown-under-load-durability (62304ms)
[PASS] T39-db-unavailable-spill-and-replay (159542ms)
[PASS] T40-worker-exception-spill-and-replay (64801ms)
[PASS] T41-disk-full-fails-visibly (70016ms)
[PASS] T42-sequence-monotonic-across-spill-replay (75527ms)
[PASS] T49-resume-after-crash (120903ms)
[PASS] T50-resume-idempotent (17108ms)
[PASS] T51-resume-refuses-conflict (180712ms)
[PASS] T53-unloaded-chunks-during-operation (83361ms)
[PASS] T54-concurrent-rollback-requests (58061ms)
[FAIL] T55-api-flood-backpressure (87040ms)
[FAIL] T56-unsupported-recovery-is-refused (80378ms)
retrying failed tests: T55 T56
[FAIL] T55-api-flood-backpressure (80764ms)
[FAIL] T56-unsupported-recovery-is-refused (2926ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 45,
  "failed": [
    "T55-api-flood-backpressure",
    "T56-unsupported-recovery-is-refused"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
