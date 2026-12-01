# Database end-to-end world evidence

Run: 46759990356  Commit: 307bdf6c369a0dde4579ba4bf35925ae1ef1fe32
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13345ms)
[PASS] T02-block-break-capture (2718ms)
[PASS] T03-blockstate-fidelity (4565ms)
[PASS] T04-rollback-basic (10622ms)
[PASS] T05-restore-basic (6541ms)
[PASS] T07-conflict-skip-policy (11377ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
[FAIL] T52-conflict-skip-is-reported (17034ms)
       the rollback must be journalled
[PASS] T08-container-transactions (6503ms)
[PASS] T09-lookup-filters (36ms)
[PASS] T10-undo-journal (17117ms)
[PASS] T11-sign-text (5462ms)
[PASS] T12-multiblock-door (3596ms)
[PASS] T13-integrity-verify (3079ms)
[PASS] T14-checkpoint-roundtrip (15994ms)
[PASS] T15-permission-separation (3329ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3653ms)
[PASS] T19-inventory-restore (2175ms)
[PASS] T21-multi-click-no-double-count (5220ms)
[PASS] T22-worldedit-integration (17812ms)
[PASS] T24-hash-chain-tamper-detection (9698ms)
[PASS] T25-overwrite-permission-gate (3816ms)
[PASS] T26-purge-safety (6079ms)
[PASS] T27-unbounded-query-refusal (2033ms)
[PASS] T28-crash-recovery (74781ms)
[PASS] T29-recovery-after-crash (17516ms)
[PASS] T32-undo-inventory-owner-not-requester (21488ms)
[PASS] T31-version-subcommand (114ms)
[PASS] T30-multiblock-partner-capture (14840ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (69790ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 164, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (67ms)
[PASS] T35-burst-no-loss-and-ordering (36124ms)
[PASS] T36-concurrent-actors-attribution (32683ms)
[PASS] T37-perf-counters-reconcile (563ms)
       queue depth at stop=0 peak=2954 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (72431ms)
[PASS] T39-db-unavailable-spill-and-replay (168863ms)
[PASS] T40-worker-exception-spill-and-replay (73175ms)
[PASS] T41-disk-full-fails-visibly (81214ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87208ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #12 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=12 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32506, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['TestBot joined the game']
[FAIL] T49-resume-after-crash (226449ms)
       the resume never reached a terminal state. operations: #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796163376279 w:world r:104 a:[block]'; #11 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796164461480 w:world r:12 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796164377002 w:world a:[inventory]'; #8 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796164425105 w:world r:12 a:[block]'; #7 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796164235094 a:[block]'
[FAIL] T50-resume-idempotent (38ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27648 applied=512 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 13 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 60154 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 13.', 'TestBot joined the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (110705ms)
------------------------------------------------------------------------
42/46 passed, 4 failed, 0 not run in 1259.9s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T33 T49 T50 T52
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
[FAIL] T52-conflict-skip-is-reported (19391ms)
       the rollback must be journalled
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58868ms)
       [crash] //set gave no completion reply (attempt 1/3): ['Make a region selection first.', 'TestBot joined the game']
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] No records matched; nothing to do.']
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK COMPLETED plan=6 applied=6 centre=True
[FAIL] T49-resume-after-crash (182325ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #14 ROLLBACK COMPLETED applied=6 skipped=1 conflicts=1 params='u:TestBot since:1796165373642 w:world r:24 a:[block]'; #13 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796163597590 w:world r:104 a:[block]'; #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796163376279 w:world r:104 a:[block]'; #11 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796164461480 w:world r:12 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796164377002 w:world a:[inventory]'
[FAIL] T50-resume-idempotent (1555ms)
       T49 must have completed a resume for this test to mean anything
------------------------------------------------------------------------
1/4 passed, 3 failed, 0 not run in 262.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[22:29:27 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:29:30 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3518ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:29:41 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:29:45 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1a054672]
[22:29:45 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:29:45 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:29:45 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:29:57 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:29:58 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[22:29:58 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[22:29:59 INFO]: [Chronicle] WorldEdit integration attached.
[22:29:59 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1201ms (backend=mysql, server-id=server-1, locale=en_US)
[22:32:27 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:32:30 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:34:19] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:47:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:50:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:51:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:44:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:44:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:44:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:44:48] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:44:48] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:44:49] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:45:16] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:45:16] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:45:16] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:45:16] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:45:19] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: c8093dba-1658-49b1-815b-feb04164911c, mapped to Sheep['Sheep'/10, uuid='c8093dba-1658-49b1-815b-feb04164911c', l='ServerLevel[world]', x=27009.80, y=-60.00, z=996.26, cpos=[1688, 62], tl=3490, v=true], can't add Sheep['Sheep'/29, uuid='c8093dba-1658-49b1-815b-feb04164911c', l='ServerLevel[world]', x=27017.78, y=-60.00, z=991.73, cpos=[1688, 61], tl=959, v=false]
[22:45:19] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 75cf5299-0669-4d0b-b5c2-0fab21f94141, mapped to Slime['Slime'/21, uuid='75cf5299-0669-4d0b-b5c2-0fab21f94141', l='ServerLevel[world]', x=27070.50, y=-60.00, z=1016.07, cpos=[1691, 63], tl=533, v=true], can't add Slime['Slime'/33, uuid='75cf5299-0669-4d0b-b5c2-0fab21f94141', l='ServerLevel[world]', x=27072.82, y=-60.00, z=1018.73, cpos=[1692, 63], tl=1291, v=false]
[22:45:20] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: f0e1ad2e-dbc1-4d2b-a521-51ac5ecc9968, mapped to Slime['Slime'/67, uuid='f0e1ad2e-dbc1-4d2b-a521-51ac5ecc9968', l='ServerLevel[world]', x=27984.43, y=-60.00, z=1007.69, cpos=[1749, 62], tl=386, v=true], can't add Slime['Slime'/107, uuid='f0e1ad2e-dbc1-4d2b-a521-51ac5ecc9968', l='ServerLevel[world]', x=27984.00, y=-60.00, z=1007.47, cpos=[1748, 62], tl=425, v=false]
[22:45:20] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: b7f7d0db-c99c-45bb-a148-a8fe7501f5b6, mapped to Slime['Slime'/66, uuid='b7f7d0db-c99c-45bb-a148-a8fe7501f5b6', l='ServerLevel[world]', x=27986.66, y=-60.00, z=1000.64, cpos=[1749, 62], tl=27, v=true], can't add Slime['Slime'/108, uuid='b7f7d0db-c99c-45bb-a148-a8fe7501f5b6', l='ServerLevel[world]', x=27983.94, y=-58.75, z=1000.77, cpos=[1748, 62], tl=86, v=false]
[22:45:20] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 0864e661-b9d0-4d11-bd75-0a8cd52fa8c6, mapped to Sheep['Sheep'/65, uuid='0864e661-b9d0-4d11-bd75-0a8cd52fa8c6', l='ServerLevel[world]', x=27985.83, y=-60.00, z=996.03, cpos=[1749, 62], tl=159, v=true], can't add Sheep['Sheep'/109, uuid='0864e661-b9d0-4d11-bd75-0a8cd52fa8c6', l='ServerLevel[world]', x=27983.99, y=-60.00, z=996.51, cpos=[1748, 62], tl=235, v=false]
[22:45:23] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: a93eb97d-3098-4ee8-a5b0-a529d62156bc, mapped to Slime['Slime'/185, uuid='a93eb97d-3098-4ee8-a5b0-a529d62156bc', l='ServerLevel[world]', x=27070.04, y=-60.00, z=1076.78, cpos=[1691, 67], tl=1547, v=true], can't add Slime['Slime'/189, uuid='a93eb97d-3098-4ee8-a5b0-a529d62156bc', l='ServerLevel[world]', x=27072.50, y=-60.00, z=1078.66, cpos=[1692, 67], tl=934, v=false]
[22:45:32] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 4a33405f-b3c0-48ed-9e1d-83e7559c9b1a, mapped to Slime['Slime'/36, uuid='4a33405f-b3c0-48ed-9e1d-83e7559c9b1a', l='ServerLevel[world]', x=26960.14, y=-60.00, z=1026.12, cpos=[1685, 64], tl=938, v=true], can't add Slime['Slime'/238, uuid='4a33405f-b3c0-48ed-9e1d-83e7559c9b1a', l='ServerLevel[world]', x=26959.99, y=-58.83, z=1025.95, cpos=[1684, 64], tl=944, v=false]
[22:47:03] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:47:03] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:47:03] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:47:03] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:47:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:50:44] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:50:44] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:50:44] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:50:44] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:50:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:51:15] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5769ms or 115 ticks behind
[22:55:17] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:55:17] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:55:17] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:55:17] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 22:29 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13345ms)
[PASS] T02-block-break-capture (2718ms)
[PASS] T03-blockstate-fidelity (4565ms)
[PASS] T04-rollback-basic (10622ms)
[PASS] T05-restore-basic (6541ms)
[PASS] T07-conflict-skip-policy (11377ms)
[FAIL] T52-conflict-skip-is-reported (17034ms)
[PASS] T08-container-transactions (6503ms)
[PASS] T09-lookup-filters (36ms)
[PASS] T10-undo-journal (17117ms)
[PASS] T11-sign-text (5462ms)
[PASS] T12-multiblock-door (3596ms)
[PASS] T13-integrity-verify (3079ms)
[PASS] T14-checkpoint-roundtrip (15994ms)
[PASS] T15-permission-separation (3329ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3653ms)
[PASS] T19-inventory-restore (2175ms)
[PASS] T21-multi-click-no-double-count (5220ms)
[PASS] T22-worldedit-integration (17812ms)
[PASS] T24-hash-chain-tamper-detection (9698ms)
[PASS] T25-overwrite-permission-gate (3816ms)
[PASS] T26-purge-safety (6079ms)
[PASS] T27-unbounded-query-refusal (2033ms)
[PASS] T28-crash-recovery (74781ms)
[PASS] T29-recovery-after-crash (17516ms)
[PASS] T32-undo-inventory-owner-not-requester (21488ms)
[PASS] T31-version-subcommand (114ms)
[PASS] T30-multiblock-partner-capture (14840ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (69790ms)
[PASS] T34-payload-format-coexistence (67ms)
[PASS] T35-burst-no-loss-and-ordering (36124ms)
[PASS] T36-concurrent-actors-attribution (32683ms)
[PASS] T37-perf-counters-reconcile (563ms)
[PASS] T38-shutdown-under-load-durability (72431ms)
[PASS] T39-db-unavailable-spill-and-replay (168863ms)
[PASS] T40-worker-exception-spill-and-replay (73175ms)
[PASS] T41-disk-full-fails-visibly (81214ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87208ms)
[FAIL] T49-resume-after-crash (226449ms)
[FAIL] T50-resume-idempotent (38ms)
[PASS] T51-resume-refuses-conflict (110705ms)
retrying failed tests: T33 T49 T50 T52
[FAIL] T52-conflict-skip-is-reported (19391ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58868ms)
[FAIL] T49-resume-after-crash (182325ms)
[FAIL] T50-resume-idempotent (1555ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 40,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T52-conflict-skip-is-reported"
  ],
  "jar_sha256": [
    "c0393b57f5481a35d04bd9efe6e779feaebfd821d6bf12ce26c134b89c1f39b7"
  ]
}
```
