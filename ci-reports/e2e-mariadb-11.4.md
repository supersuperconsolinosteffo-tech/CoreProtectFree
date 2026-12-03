# Database end-to-end world evidence

Run: 47006207928  Commit: 6fde61f2801ad6c32b24008d85e16740cbc55c1b
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13085ms)
[PASS] T02-block-break-capture (6761ms)
[PASS] T03-blockstate-fidelity (4551ms)
[PASS] T04-rollback-basic (10625ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11322ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19246ms)
[PASS] T08-container-transactions (5980ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17082ms)
[PASS] T11-sign-text (4641ms)
[PASS] T12-multiblock-door (3602ms)
[PASS] T13-integrity-verify (3082ms)
[PASS] T14-checkpoint-roundtrip (15970ms)
[PASS] T15-permission-separation (3292ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3608ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5204ms)
[PASS] T22-worldedit-integration (16202ms)
[PASS] T24-hash-chain-tamper-detection (9628ms)
[PASS] T25-overwrite-permission-gate (3790ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64027ms)
[PASS] T29-recovery-after-crash (17279ms)
[PASS] T32-undo-inventory-owner-not-requester (27729ms)
[PASS] T31-version-subcommand (84ms)
[FAIL] T30-multiblock-partner-capture (114681ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 78, 'ok': True}}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58289ms)
[PASS] T34-payload-format-coexistence (38ms)
[PASS] T35-burst-no-loss-and-ordering (35875ms)
[PASS] T36-concurrent-actors-attribution (32553ms)
[PASS] T37-perf-counters-reconcile (533ms)
       queue depth at stop=0 peak=3029 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62250ms)
[PASS] T39-db-unavailable-spill-and-replay (161794ms)
[PASS] T40-worker-exception-spill-and-replay (86565ms)
[PASS] T41-disk-full-fails-visibly (91142ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91569ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (148402ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17103ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (177445ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (83472ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57854ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4538 overflow=0 in_flight=0
       [we] region holds 1920 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 1920', 'TestBot joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4538 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot was slain by Zombie', 'TestBot joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4538 overflow=0 in_flight=0
       [flood] 13824 blocks in 209.0s; peak=4538 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.799 us/event over 28367 samples
[PASS] T55-api-flood-backpressure (216804ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=6755 seq=6755 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121623 seq=117449 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=6755 seq=6755 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121623 seq=117449 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=6755 seq=6755 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121623 seq=117449 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 6 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=11 skipped=14 plan=25
[PASS] T56-unsupported-recovery-is-refused (98624ms)
------------------------------------------------------------------------
50/51 passed, 1 failed, 0 not run in 1818.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T30
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (15007ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 15.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[00:49:17 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:49:20 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2286ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:49:27 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[00:49:30 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[00:49:30 INFO]: [WorldEdit] Default configuration file written: config.yml
[00:49:30 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:49:30 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[00:49:39 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:49:40 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[00:49:40 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[00:49:40 INFO]: [Chronicle] WorldEdit integration attached.
[00:49:40 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1175ms (backend=mysql, server-id=server-1, locale=en_US)
[00:52:13 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[00:52:16 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[00:53:53] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:08:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:09:15] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[01:09:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[01:11:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:12:32] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:06:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:06:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:06:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:06:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:06:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:06:22] [RCON Client /127.0.0.1 #34/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[01:06:44] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:06:44] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:06:44] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:06:44] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:06:46] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 08415e50-59d8-40d1-aebb-5b94d8208635, mapped to Pig['Pig'/80, uuid='08415e50-59d8-40d1-aebb-5b94d8208635', l='ServerLevel[world]', x=376.83, y=-60.00, z=337.77, cpos=[23, 21], tl=8716, v=true], can't add Pig['Pig'/84, uuid='08415e50-59d8-40d1-aebb-5b94d8208635', l='ServerLevel[world]', x=384.00, y=-60.00, z=334.93, cpos=[24, 20], tl=8828, v=false]
[01:06:46] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 09fdb5c4-703a-4173-83ce-d5a9eb642c84, mapped to Sheep['Sheep'/85, uuid='09fdb5c4-703a-4173-83ce-d5a9eb642c84', l='ServerLevel[world]', x=26029.82, y=-60.00, z=1051.82, cpos=[1626, 65], tl=4316, v=true], can't add Sheep['Sheep'/98, uuid='09fdb5c4-703a-4173-83ce-d5a9eb642c84', l='ServerLevel[world]', x=26034.08, y=-60.00, z=1056.08, cpos=[1627, 66], tl=4410, v=false]
[01:06:46] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 657dd8ab-a7a1-410d-ad8d-4b775acc19eb, mapped to Slime['Slime'/144, uuid='657dd8ab-a7a1-410d-ad8d-4b775acc19eb', l='ServerLevel[world]', x=27024.61, y=-60.00, z=1069.69, cpos=[1689, 66], tl=1231, v=true], can't add Slime['Slime'/150, uuid='657dd8ab-a7a1-410d-ad8d-4b775acc19eb', l='ServerLevel[world]', x=27022.45, y=-58.98, z=1070.26, cpos=[1688, 66], tl=214, v=false]
[01:06:48] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 5f2a36c3-b8a7-42ee-ace2-4a857f1a69af, mapped to Slime['Slime'/146, uuid='5f2a36c3-b8a7-42ee-ace2-4a857f1a69af', l='ServerLevel[world]', x=27029.18, y=-60.00, z=1067.83, cpos=[1689, 66], tl=1374, v=true], can't add Slime['Slime'/168, uuid='5f2a36c3-b8a7-42ee-ace2-4a857f1a69af', l='ServerLevel[world]', x=27022.27, y=-60.00, z=1075.19, cpos=[1688, 67], tl=361, v=false]
[01:06:48] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 1cbbb64b-8b9b-4b46-aab2-b757bcb94be8, mapped to Slime['Slime'/164, uuid='1cbbb64b-8b9b-4b46-aab2-b757bcb94be8', l='ServerLevel[world]', x=27021.50, y=-60.00, z=1077.49, cpos=[1688, 67], tl=145, v=true], can't add Slime['Slime'/171, uuid='1cbbb64b-8b9b-4b46-aab2-b757bcb94be8', l='ServerLevel[world]', x=27027.50, y=-60.00, z=1075.32, cpos=[1689, 67], tl=1158, v=false]
[01:06:48] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: a6fa28b1-c81e-4f90-a5c9-a57c3756a743, mapped to Slime['Slime'/167, uuid='a6fa28b1-c81e-4f90-a5c9-a57c3756a743', l='ServerLevel[world]', x=27012.57, y=-60.00, z=1073.02, cpos=[1688, 67], tl=69, v=true], can't add Slime['Slime'/173, uuid='a6fa28b1-c81e-4f90-a5c9-a57c3756a743', l='ServerLevel[world]', x=27007.24, y=-59.20, z=1073.88, cpos=[1687, 67], tl=3200, v=false]
[01:06:54] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 281b86db-cc2d-471d-a930-b5477eca8a65, mapped to Slime['Slime'/157, uuid='281b86db-cc2d-471d-a930-b5477eca8a65', l='ServerLevel[world]', x=27023.96, y=-60.00, z=1083.23, cpos=[1688, 67], tl=465, v=true], can't add Slime['Slime'/228, uuid='281b86db-cc2d-471d-a930-b5477eca8a65', l='ServerLevel[world]', x=27024.21, y=-60.00, z=1091.18, cpos=[1689, 68], tl=1478, v=false]
[01:08:10] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:08:10] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:08:10] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:08:10] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:08:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:09:24] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8837ms or 176 ticks behind
[01:09:44] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5037ms or 100 ticks behind
[01:10:57] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:10:57] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:10:57] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:10:57] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:11:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:12:42] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8975ms or 179 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 00:49 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13085ms)
[PASS] T02-block-break-capture (6761ms)
[PASS] T03-blockstate-fidelity (4551ms)
[PASS] T04-rollback-basic (10625ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11322ms)
[PASS] T52-conflict-skip-is-reported (19246ms)
[PASS] T08-container-transactions (5980ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17082ms)
[PASS] T11-sign-text (4641ms)
[PASS] T12-multiblock-door (3602ms)
[PASS] T13-integrity-verify (3082ms)
[PASS] T14-checkpoint-roundtrip (15970ms)
[PASS] T15-permission-separation (3292ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3608ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5204ms)
[PASS] T22-worldedit-integration (16202ms)
[PASS] T24-hash-chain-tamper-detection (9628ms)
[PASS] T25-overwrite-permission-gate (3790ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64027ms)
[PASS] T29-recovery-after-crash (17279ms)
[PASS] T32-undo-inventory-owner-not-requester (27729ms)
[PASS] T31-version-subcommand (84ms)
[FAIL] T30-multiblock-partner-capture (114681ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58289ms)
[PASS] T34-payload-format-coexistence (38ms)
[PASS] T35-burst-no-loss-and-ordering (35875ms)
[PASS] T36-concurrent-actors-attribution (32553ms)
[PASS] T37-perf-counters-reconcile (533ms)
[PASS] T38-shutdown-under-load-durability (62250ms)
[PASS] T39-db-unavailable-spill-and-replay (161794ms)
[PASS] T40-worker-exception-spill-and-replay (86565ms)
[PASS] T41-disk-full-fails-visibly (91142ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91569ms)
[PASS] T49-resume-after-crash (148402ms)
[PASS] T50-resume-idempotent (17103ms)
[PASS] T51-resume-refuses-conflict (177445ms)
[PASS] T53-unloaded-chunks-during-operation (83472ms)
[PASS] T54-concurrent-rollback-requests (57854ms)
[PASS] T55-api-flood-backpressure (216804ms)
[PASS] T56-unsupported-recovery-is-refused (98624ms)
retrying failed tests: T30
[PASS] T30-multiblock-partner-capture (15007ms)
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
