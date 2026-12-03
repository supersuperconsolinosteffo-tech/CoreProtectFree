# Database end-to-end world evidence

Run: 46999513190  Commit: d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12744ms)
[PASS] T02-block-break-capture (2731ms)
[PASS] T03-blockstate-fidelity (4565ms)
[PASS] T04-rollback-basic (10621ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (11314ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19281ms)
[PASS] T08-container-transactions (5965ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17136ms)
[PASS] T11-sign-text (4639ms)
[PASS] T12-multiblock-door (3614ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (35ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2172ms)
[PASS] T21-multi-click-no-double-count (5169ms)
[PASS] T22-worldedit-integration (16213ms)
[PASS] T24-hash-chain-tamper-detection (9666ms)
[PASS] T25-overwrite-permission-gate (3797ms)
[PASS] T26-purge-safety (6064ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (63770ms)
[PASS] T29-recovery-after-crash (17314ms)
[PASS] T32-undo-inventory-owner-not-requester (29532ms)
[PASS] T31-version-subcommand (2600ms)
[PASS] T30-multiblock-partner-capture (45425ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (66331ms)
[PASS] T34-payload-format-coexistence (38ms)
[PASS] T35-burst-no-loss-and-ordering (35881ms)
[PASS] T36-concurrent-actors-attribution (32571ms)
[PASS] T37-perf-counters-reconcile (537ms)
       queue depth at stop=0 peak=2956 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62354ms)
[PASS] T39-db-unavailable-spill-and-replay (159822ms)
[PASS] T40-worker-exception-spill-and-replay (84324ms)
[PASS] T41-disk-full-fails-visibly (88474ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92673ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (120795ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T50-resume-idempotent (17101ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (178406ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (78924ms)
       [concurrent] first: []
       [concurrent] second: []
[FAIL] T54-concurrent-rollback-requests (134336ms)
       at least one operation must be journalled
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4053 overflow=0 in_flight=0
       [we] region holds 10752 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 10752', 'TestBot joined the game', 'TestBotB joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=5099 overflow=0 in_flight=0
       [we] region holds 10752 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 10752', 'TestBot joined the game']
       [we] region holds 10752 of 4608 after attempt 2; completing the fixture before asserting: ['Counted: 10752', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=5957 overflow=0 in_flight=0
       [flood] 13824 blocks in 270.3s; peak=5957 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.465 us/event over 29479 samples
[PASS] T55-api-flood-backpressure (272263ms)
[FAIL] T56-unsupported-recovery-is-refused (2541ms)
       bot B could not open the chest: {'id': 30, 'ok': False, 'error': 'no block'}
------------------------------------------------------------------------
48/50 passed, 2 failed, 0 not run in 1756.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T54 T56
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58532ms)
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5700 seq=5700 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 0}] claim=[]
         id=124938 seq=120435 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5700 seq=5700 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 0}] claim=[]
         id=124938 seq=120435 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5700 seq=5700 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 0}] claim=[]
         id=124938 seq=120435 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (106146ms)
       bot B could not reopen the chest: {'id': 55, 'ok': False, 'error': 'Event windowOpen did not fire within timeout of 20000ms'}
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 164.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Plugin attachment

```
[00:00:54 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:00:57 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2306ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:01:04 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[00:01:07 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7821aaef]
[00:01:07 INFO]: [WorldEdit] Default configuration file written: config.yml
[00:01:07 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:01:07 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[00:01:16 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:01:17 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[00:01:17 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[00:01:17 INFO]: [Chronicle] WorldEdit integration attached.
[00:01:17 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1714ms (backend=mysql, server-id=server-1, locale=en_US)
[00:03:46 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[00:03:48 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[00:05:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:18:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:19:17] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[00:19:37] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[00:20:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:22:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:40] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:42] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:49] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:49] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:51] [RCON Client /127.0.0.1 #34/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[00:17:12] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:17:12] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:17:12] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:17:12] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:18:38] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:18:38] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:18:38] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:18:38] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:18:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:19:26] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9216ms or 184 ticks behind
[00:19:46] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4614ms or 92 ticks behind
[00:20:55] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:20:55] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:20:55] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:20:55] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:20:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:22:45] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8960ms or 179 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 00:00 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12744ms)
[PASS] T02-block-break-capture (2731ms)
[PASS] T03-blockstate-fidelity (4565ms)
[PASS] T04-rollback-basic (10621ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (11314ms)
[PASS] T52-conflict-skip-is-reported (19281ms)
[PASS] T08-container-transactions (5965ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17136ms)
[PASS] T11-sign-text (4639ms)
[PASS] T12-multiblock-door (3614ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (35ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2172ms)
[PASS] T21-multi-click-no-double-count (5169ms)
[PASS] T22-worldedit-integration (16213ms)
[PASS] T24-hash-chain-tamper-detection (9666ms)
[PASS] T25-overwrite-permission-gate (3797ms)
[PASS] T26-purge-safety (6064ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (63770ms)
[PASS] T29-recovery-after-crash (17314ms)
[PASS] T32-undo-inventory-owner-not-requester (29532ms)
[PASS] T31-version-subcommand (2600ms)
[PASS] T30-multiblock-partner-capture (45425ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (66331ms)
[PASS] T34-payload-format-coexistence (38ms)
[PASS] T35-burst-no-loss-and-ordering (35881ms)
[PASS] T36-concurrent-actors-attribution (32571ms)
[PASS] T37-perf-counters-reconcile (537ms)
[PASS] T38-shutdown-under-load-durability (62354ms)
[PASS] T39-db-unavailable-spill-and-replay (159822ms)
[PASS] T40-worker-exception-spill-and-replay (84324ms)
[PASS] T41-disk-full-fails-visibly (88474ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92673ms)
[PASS] T49-resume-after-crash (120795ms)
[PASS] T50-resume-idempotent (17101ms)
[PASS] T51-resume-refuses-conflict (178406ms)
[PASS] T53-unloaded-chunks-during-operation (78924ms)
[FAIL] T54-concurrent-rollback-requests (134336ms)
[PASS] T55-api-flood-backpressure (272263ms)
[FAIL] T56-unsupported-recovery-is-refused (2541ms)
retrying failed tests: T54 T56
[PASS] T54-concurrent-rollback-requests (58532ms)
[FAIL] T56-unsupported-recovery-is-refused (106146ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 46,
  "failed": [
    "T56-unsupported-recovery-is-refused"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
