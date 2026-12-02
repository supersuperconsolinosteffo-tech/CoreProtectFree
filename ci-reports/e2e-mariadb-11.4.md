# Database end-to-end world evidence

Run: 46929537554  Commit: 48c299a3e025fd5d5411df9c9ef8d1c5815e9ec3
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (8759ms)
[PASS] T02-block-break-capture (2726ms)
[PASS] T03-blockstate-fidelity (4535ms)
[PASS] T04-rollback-basic (10584ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (11281ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19263ms)
[PASS] T08-container-transactions (5984ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17123ms)
[PASS] T11-sign-text (4631ms)
[PASS] T12-multiblock-door (3577ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15941ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3616ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5170ms)
[PASS] T22-worldedit-integration (16206ms)
[PASS] T24-hash-chain-tamper-detection (9629ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (63953ms)
[PASS] T29-recovery-after-crash (17296ms)
[PASS] T32-undo-inventory-owner-not-requester (27783ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (14975ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (148888ms)
[PASS] T34-payload-format-coexistence (42ms)
[PASS] T35-burst-no-loss-and-ordering (35905ms)
[PASS] T36-concurrent-actors-attribution (32637ms)
[PASS] T37-perf-counters-reconcile (535ms)
       queue depth at stop=0 peak=2955 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62235ms)
[PASS] T39-db-unavailable-spill-and-replay (162257ms)
[PASS] T40-worker-exception-spill-and-replay (64435ms)
[PASS] T41-disk-full-fails-visibly (68987ms)
[PASS] T42-sequence-monotonic-across-spill-replay (74205ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (214057ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17108ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (181871ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
[FAIL] T53-unloaded-chunks-during-operation (57313ms)
       the rollback must create an operation; reply: [Chronicle] Planning rollback...
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
[FAIL] T54-concurrent-rollback-requests (38828ms)
       at least one operation must be journalled
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=4422 overflow=0 in_flight=0
       [we-b] //set gave no completion reply (attempt 1/3): ['TestBotB joined the game', 'TestBotB joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBotB joined the game']
       [flood] round 3: queue=0 peak=4422 overflow=0 in_flight=0
       [flood] 13824 blocks in 125.1s; peak=4422 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.071 us/event over 26081 samples
[PASS] T55-api-flood-backpressure (128576ms)
[FAIL] T56-unsupported-recovery-is-refused (24637ms)
       bot B could not open the chest: {'id': 51, 'ok': False, 'error': 'Event windowOpen did not fire within timeout of 20000ms'}
------------------------------------------------------------------------
47/50 passed, 3 failed, 0 not run in 1602.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T53 T54 T56
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [unload] rollback reply: [Chronicle] Planning rollback...
[FAIL] T53-unloaded-chunks-during-operation (53340ms)
       the rollback must create an operation; reply: [Chronicle] Planning rollback...
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
[FAIL] T54-concurrent-rollback-requests (41293ms)
       at least one operation must be journalled
[FAIL] T56-unsupported-recovery-is-refused (22785ms)
       repeating the same recovery must not invent a second copy of the items: expected 4, got 8
------------------------------------------------------------------------
0/3 passed, 3 failed, 0 not run in 117.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Plugin attachment

```
[16:54:18 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:54:20 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2163ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:54:29 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:54:31 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[16:54:31 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:54:31 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:54:31 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:54:39 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:54:39 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:54:39 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:54:40 INFO]: [Chronicle] WorldEdit integration attached.
[16:54:40 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 604ms (backend=mysql, server-id=server-1, locale=en_US)
[16:57:04 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:57:07 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:58:43] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:11:56] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:14:01] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[17:14:21] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[17:15:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:17:23] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:09:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:09:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:09:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:09:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:09:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:09:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:10:00] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[17:10:21] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:10:21] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:10:21] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:10:21] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:10:23] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 794a815d-678e-4cbb-b860-5f7ed534b100, mapped to Sheep['Sheep'/11, uuid='794a815d-678e-4cbb-b860-5f7ed534b100', l='ServerLevel[world]', x=27008.79, y=-60.00, z=995.21, cpos=[1688, 62], tl=4817, v=true], can't add Sheep['Sheep'/19, uuid='794a815d-678e-4cbb-b860-5f7ed534b100', l='ServerLevel[world]', x=27017.83, y=-60.00, z=986.17, cpos=[1688, 61], tl=4198, v=false]
[17:11:53] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:11:53] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:11:53] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:11:53] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:11:56] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:14:10] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8997ms or 179 ticks behind
[17:14:30] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4882ms or 97 ticks behind
[17:15:41] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:15:41] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:15:41] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:15:41] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:15:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:17:32] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8825ms or 176 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 16:54 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (8759ms)
[PASS] T02-block-break-capture (2726ms)
[PASS] T03-blockstate-fidelity (4535ms)
[PASS] T04-rollback-basic (10584ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (11281ms)
[PASS] T52-conflict-skip-is-reported (19263ms)
[PASS] T08-container-transactions (5984ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17123ms)
[PASS] T11-sign-text (4631ms)
[PASS] T12-multiblock-door (3577ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15941ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3616ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5170ms)
[PASS] T22-worldedit-integration (16206ms)
[PASS] T24-hash-chain-tamper-detection (9629ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (63953ms)
[PASS] T29-recovery-after-crash (17296ms)
[PASS] T32-undo-inventory-owner-not-requester (27783ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (14975ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (148888ms)
[PASS] T34-payload-format-coexistence (42ms)
[PASS] T35-burst-no-loss-and-ordering (35905ms)
[PASS] T36-concurrent-actors-attribution (32637ms)
[PASS] T37-perf-counters-reconcile (535ms)
[PASS] T38-shutdown-under-load-durability (62235ms)
[PASS] T39-db-unavailable-spill-and-replay (162257ms)
[PASS] T40-worker-exception-spill-and-replay (64435ms)
[PASS] T41-disk-full-fails-visibly (68987ms)
[PASS] T42-sequence-monotonic-across-spill-replay (74205ms)
[PASS] T49-resume-after-crash (214057ms)
[PASS] T50-resume-idempotent (17108ms)
[PASS] T51-resume-refuses-conflict (181871ms)
[FAIL] T53-unloaded-chunks-during-operation (57313ms)
[FAIL] T54-concurrent-rollback-requests (38828ms)
[PASS] T55-api-flood-backpressure (128576ms)
[FAIL] T56-unsupported-recovery-is-refused (24637ms)
retrying failed tests: T53 T54 T56
[FAIL] T53-unloaded-chunks-during-operation (53340ms)
[FAIL] T54-concurrent-rollback-requests (41293ms)
[FAIL] T56-unsupported-recovery-is-refused (22785ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 44,
  "failed": [
    "T53-unloaded-chunks-during-operation",
    "T54-concurrent-rollback-requests",
    "T56-unsupported-recovery-is-refused"
  ],
  "jar_sha256": [
    "39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525"
  ]
}
```
