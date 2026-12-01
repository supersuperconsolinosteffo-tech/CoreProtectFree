# Database end-to-end world evidence

Run: 46748157863  Commit: 8f6f0e831b48bef21be528a06124052627488177
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7288ms)
[PASS] T02-block-break-capture (2744ms)
[PASS] T03-blockstate-fidelity (4607ms)
[PASS] T04-rollback-basic (10616ms)
[PASS] T05-restore-basic (6537ms)
[PASS] T07-conflict-skip-policy (11389ms)
[PASS] T08-container-transactions (7995ms)
[PASS] T09-lookup-filters (42ms)
[PASS] T10-undo-journal (17154ms)
[PASS] T11-sign-text (4746ms)
[PASS] T12-multiblock-door (3624ms)
[PASS] T13-integrity-verify (3086ms)
[PASS] T14-checkpoint-roundtrip (15987ms)
[PASS] T15-permission-separation (3350ms)
[PASS] T16-dashboard-security (35ms)
[PASS] T17-i18n-completeness (45ms)
[PASS] T18-italian-locale-live (3672ms)
[PASS] T19-inventory-restore (2222ms)
[PASS] T21-multi-click-no-double-count (5232ms)
[PASS] T22-worldedit-integration (18557ms)
[PASS] T24-hash-chain-tamper-detection (10699ms)
[PASS] T25-overwrite-permission-gate (3833ms)
[PASS] T26-purge-safety (6089ms)
[PASS] T27-unbounded-query-refusal (2035ms)
[PASS] T28-crash-recovery (82816ms)
[PASS] T29-recovery-after-crash (11243ms)
[PASS] T32-undo-inventory-owner-not-requester (21581ms)
[PASS] T31-version-subcommand (116ms)
[PASS] T30-multiblock-partner-capture (14945ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (100805ms)
       dig failed at 346,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 194, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T34-payload-format-coexistence (60ms)
[PASS] T35-burst-no-loss-and-ordering (35943ms)
[PASS] T36-concurrent-actors-attribution (32572ms)
[PASS] T37-perf-counters-reconcile (541ms)
       queue depth at stop=0 peak=2693 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (80476ms)
[PASS] T39-db-unavailable-spill-and-replay (178445ms)
[PASS] T40-worker-exception-spill-and-replay (82717ms)
[PASS] T41-disk-full-fails-visibly (92965ms)
[PASS] T42-sequence-monotonic-across-spill-replay (95427ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #11 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #11 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [resume] op=12 plan=27647 applied=512 pending=27135
       [coverage] region events=27648 plan rows=27647 uncovered=1 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 45195, 'seq': 41132, 'time': 1796161316786, 'x': 730, 'y': -59, 'z': 731, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
[FAIL] T49-resume-after-crash (109275ms)
       the rollback plan must cover every logged edit in the region; uncovered rows: [{'id': 45195, 'seq': 41132, 'time': 1796161316786, 'x': 730, 'y': -59, 'z': 731, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}]: expected 0, got 1
[FAIL] T50-resume-idempotent (50ms)
       T49 must have completed a resume for this test to mean anything
[FAIL] T51-resume-refuses-conflict (20994ms)
       need a large edit to interrupt, got 0 logged blocks
------------------------------------------------------------------------
41/45 passed, 4 failed, 0 not run in 1112.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T33 T49 T50 T51
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (60725ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27647 applied=512 pending=27135
       [coverage] region events=27648 plan rows=27647 uncovered=1 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 45195, 'seq': 41132, 'time': 1796161316786, 'x': 730, 'y': -59, 'z': 731, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
[FAIL] T49-resume-after-crash (108066ms)
       the rollback plan must cover every logged edit in the region; uncovered rows: [{'id': 45195, 'seq': 41132, 'time': 1796161316786, 'x': 730, 'y': -59, 'z': 731, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}]: expected 0, got 1
[FAIL] T50-resume-idempotent (61ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #14 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #14 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #15 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27646 uncovered=2 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 72279, 'seq': 68216, 'time': 1796161615359, 'x': 1282, 'y': -59, 'z': 1288, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 72686, 'seq': 68623, 'time': 1796161615381, 'x': 1294, 'y': -58, 'z': 1281, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (156093ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159833289 w:world r:104 a:[block]'; #14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159726692 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796161310800 w:world r:24 a:[block]'; #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159534248 w:world r:104 a:[block]'; #11 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796160545131 w:world r:12 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'
------------------------------------------------------------------------
2/5 passed, 3 failed, 0 not run in 324.9s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Plugin attachment

```
[21:24:25 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:24:29 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3787ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:24:42 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:24:45 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1f1150b2]
[21:24:45 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:24:45 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:24:45 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:25:00 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:25:00 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[21:25:00 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:25:01 INFO]: [Chronicle] WorldEdit integration attached.
[21:25:01 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1401ms (backend=mysql, server-id=server-1, locale=en_US)
[21:27:07 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:27:10 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:29:09] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:43:18] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:46:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:48:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:48:41] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[21:48:52] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:48:52] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
[21:48:56] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[21:49:06] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:49:06] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
[21:49:11] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[21:49:21] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:49:21] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
```

## Errors and warnings (SEVERE / WARN / exception)

```
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:40:40] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:40:41] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:40:41] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:40:42] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:40:43] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:41:14] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:41:14] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:41:14] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:41:14] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:41:17] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: fb7107a7-6d58-4cc5-8141-c29853217a25, mapped to Slime['Slime'/33, uuid='fb7107a7-6d58-4cc5-8141-c29853217a25', l='ServerLevel[world]', x=26977.51, y=-60.00, z=1023.60, cpos=[1686, 63], tl=1747, v=true], can't add Slime['Slime'/52, uuid='fb7107a7-6d58-4cc5-8141-c29853217a25', l='ServerLevel[world]', x=26972.86, y=-60.00, z=1028.31, cpos=[1685, 64], tl=917, v=false]
[21:41:17] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 4671a98e-6cc6-4349-91db-b8df2a314b72, mapped to Sheep['Sheep'/40, uuid='4671a98e-6cc6-4349-91db-b8df2a314b72', l='ServerLevel[world]', x=26984.56, y=-60.00, z=976.46, cpos=[1686, 61], tl=3135, v=true], can't add Sheep['Sheep'/56, uuid='4671a98e-6cc6-4349-91db-b8df2a314b72', l='ServerLevel[world]', x=26986.79, y=-60.00, z=974.86, cpos=[1686, 60], tl=1046, v=false]
[21:41:17] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: fdc5a43e-421b-4a22-bdf8-439eee8226b4, mapped to Sheep['Sheep'/41, uuid='fdc5a43e-421b-4a22-bdf8-439eee8226b4', l='ServerLevel[world]', x=26988.27, y=-60.00, z=983.21, cpos=[1686, 61], tl=1868, v=true], can't add Sheep['Sheep'/57, uuid='fdc5a43e-421b-4a22-bdf8-439eee8226b4', l='ServerLevel[world]', x=26987.76, y=-60.00, z=975.91, cpos=[1686, 60], tl=1046, v=false]
[21:41:18] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 4922728d-d7c9-4f00-bde1-91ef7aede2e9, mapped to Chicken['Chicken'/62, uuid='4922728d-d7c9-4f00-bde1-91ef7aede2e9', l='ServerLevel[world]', x=29036.50, y=-60.00, z=1003.50, cpos=[1814, 62], tl=701, v=true], can't add Chicken['Chicken'/65, uuid='4922728d-d7c9-4f00-bde1-91ef7aede2e9', l='ServerLevel[world]', x=29040.04, y=-60.00, z=1010.91, cpos=[1815, 63], tl=815, v=false]
[21:41:18] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: fd53c8d1-aa13-4eaa-bd04-d6d1a4151f63, mapped to Cow['Cow'/66, uuid='fd53c8d1-aa13-4eaa-bd04-d6d1a4151f63', l='ServerLevel[world]', x=29039.50, y=-60.00, z=1029.50, cpos=[1814, 64], tl=701, v=true], can't add Cow['Cow'/68, uuid='fd53c8d1-aa13-4eaa-bd04-d6d1a4151f63', l='ServerLevel[world]', x=29040.04, y=-60.00, z=1028.96, cpos=[1815, 64], tl=780, v=false]
[21:41:18] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: cdd216da-b1ea-4a16-8407-d47411aa1275, mapped to Pig['Pig'/86, uuid='cdd216da-b1ea-4a16-8407-d47411aa1275', l='ServerLevel[world]', x=27977.74, y=-60.00, z=984.28, cpos=[1748, 61], tl=636, v=true], can't add Pig['Pig'/90, uuid='cdd216da-b1ea-4a16-8407-d47411aa1275', l='ServerLevel[world]', x=27987.24, y=-60.00, z=983.27, cpos=[1749, 61], tl=246, v=false]
[21:41:22] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 4fde6fa4-0250-4130-a1d5-e61a71db7fa3, mapped to Slime['Slime'/162, uuid='4fde6fa4-0250-4130-a1d5-e61a71db7fa3', l='ServerLevel[world]', x=27053.58, y=-60.00, z=1076.38, cpos=[1690, 67], tl=150, v=true], can't add Slime['Slime'/171, uuid='4fde6fa4-0250-4130-a1d5-e61a71db7fa3', l='ServerLevel[world]', x=27056.69, y=-60.00, z=1079.97, cpos=[1691, 67], tl=803, v=false]
[21:41:32] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 012f7f1a-45d0-477a-8cbe-df47d8a58820, mapped to Slime['Slime'/50, uuid='012f7f1a-45d0-477a-8cbe-df47d8a58820', l='ServerLevel[world]', x=26960.09, y=-60.00, z=1036.44, cpos=[1685, 64], tl=866, v=true], can't add Slime['Slime'/211, uuid='012f7f1a-45d0-477a-8cbe-df47d8a58820', l='ServerLevel[world]', x=26960.00, y=-60.00, z=1036.21, cpos=[1684, 64], tl=992, v=false]
[21:41:57] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 2809ms or 56 ticks behind
[21:43:12] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:43:12] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:43:12] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:43:12] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:43:18] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:46:26] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:46:26] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:46:26] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:46:26] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:46:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:46:57] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3934ms or 78 ticks behind
[21:48:15] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:48:15] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:48:15] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:48:15] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:48:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:48:55] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 13131ms or 262 ticks behind
[21:49:23] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 11349ms or 226 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 21:23 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7288ms)
[PASS] T02-block-break-capture (2744ms)
[PASS] T03-blockstate-fidelity (4607ms)
[PASS] T04-rollback-basic (10616ms)
[PASS] T05-restore-basic (6537ms)
[PASS] T07-conflict-skip-policy (11389ms)
[PASS] T08-container-transactions (7995ms)
[PASS] T09-lookup-filters (42ms)
[PASS] T10-undo-journal (17154ms)
[PASS] T11-sign-text (4746ms)
[PASS] T12-multiblock-door (3624ms)
[PASS] T13-integrity-verify (3086ms)
[PASS] T14-checkpoint-roundtrip (15987ms)
[PASS] T15-permission-separation (3350ms)
[PASS] T16-dashboard-security (35ms)
[PASS] T17-i18n-completeness (45ms)
[PASS] T18-italian-locale-live (3672ms)
[PASS] T19-inventory-restore (2222ms)
[PASS] T21-multi-click-no-double-count (5232ms)
[PASS] T22-worldedit-integration (18557ms)
[PASS] T24-hash-chain-tamper-detection (10699ms)
[PASS] T25-overwrite-permission-gate (3833ms)
[PASS] T26-purge-safety (6089ms)
[PASS] T27-unbounded-query-refusal (2035ms)
[PASS] T28-crash-recovery (82816ms)
[PASS] T29-recovery-after-crash (11243ms)
[PASS] T32-undo-inventory-owner-not-requester (21581ms)
[PASS] T31-version-subcommand (116ms)
[PASS] T30-multiblock-partner-capture (14945ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (100805ms)
[PASS] T34-payload-format-coexistence (60ms)
[PASS] T35-burst-no-loss-and-ordering (35943ms)
[PASS] T36-concurrent-actors-attribution (32572ms)
[PASS] T37-perf-counters-reconcile (541ms)
[PASS] T38-shutdown-under-load-durability (80476ms)
[PASS] T39-db-unavailable-spill-and-replay (178445ms)
[PASS] T40-worker-exception-spill-and-replay (82717ms)
[PASS] T41-disk-full-fails-visibly (92965ms)
[PASS] T42-sequence-monotonic-across-spill-replay (95427ms)
[FAIL] T49-resume-after-crash (109275ms)
[FAIL] T50-resume-idempotent (50ms)
[FAIL] T51-resume-refuses-conflict (20994ms)
retrying failed tests: T33 T49 T50 T51
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (60725ms)
[FAIL] T49-resume-after-crash (108066ms)
[FAIL] T50-resume-idempotent (61ms)
[FAIL] T51-resume-refuses-conflict (156093ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 39,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict"
  ],
  "jar_sha256": [
    "6cd352aa7c4f24cc532b65d06fd0642a6a68f2c0df1ac4b51028e497abb7ef06"
  ]
}
```
