# Database end-to-end world evidence

Run: 47006207928  Commit: 6fde61f2801ad6c32b24008d85e16740cbc55c1b
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12697ms)
[PASS] T02-block-break-capture (2719ms)
[PASS] T03-blockstate-fidelity (4465ms)
[PASS] T04-rollback-basic (10553ms)
[PASS] T05-restore-basic (6537ms)
[PASS] T07-conflict-skip-policy (11249ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19242ms)
[PASS] T08-container-transactions (6433ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (17053ms)
[PASS] T11-sign-text (4591ms)
[PASS] T12-multiblock-door (3534ms)
[PASS] T13-integrity-verify (3044ms)
[PASS] T14-checkpoint-roundtrip (15907ms)
[PASS] T15-permission-separation (3267ms)
[PASS] T16-dashboard-security (19ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5176ms)
[PASS] T22-worldedit-integration (16899ms)
[PASS] T24-hash-chain-tamper-detection (9631ms)
[PASS] T25-overwrite-permission-gate (3766ms)
[PASS] T26-purge-safety (6051ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (53472ms)
[PASS] T29-recovery-after-crash (10758ms)
[PASS] T32-undo-inventory-owner-not-requester (21350ms)
[PASS] T31-version-subcommand (56ms)
[PASS] T30-multiblock-partner-capture (14776ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57749ms)
[PASS] T34-payload-format-coexistence (25ms)
[PASS] T35-burst-no-loss-and-ordering (35623ms)
[PASS] T36-concurrent-actors-attribution (32354ms)
[PASS] T37-perf-counters-reconcile (498ms)
       queue depth at stop=0 peak=2920 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55432ms)
[PASS] T39-db-unavailable-spill-and-replay (150690ms)
[PASS] T40-worker-exception-spill-and-replay (77839ms)
[PASS] T41-disk-full-fails-visibly (81458ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86034ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (139966ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17075ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (170309ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75705ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (56929ms)
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4214 overflow=0 in_flight=0
       [we] region holds 1920 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 1920', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4214 overflow=0 in_flight=0
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4297 overflow=0 in_flight=0
       [flood] 13824 blocks in 269.9s; peak=4297 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.540 us/event over 28733 samples
[PASS] T55-api-flood-backpressure (272441ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5530 seq=5530 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119193 seq=115008 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5530 seq=5530 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119193 seq=115008 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: []
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5530 seq=5530 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119193 seq=115008 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (92401ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
------------------------------------------------------------------------
49/50 passed, 1 failed, 0 not run in 1673.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T56
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5530 seq=5530 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119193 seq=115008 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=119327 seq=115142 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=1 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5530 seq=5530 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119193 seq=115008 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=119327 seq=115142 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=1 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=5530 seq=5530 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119193 seq=115008 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=119327 seq=115142 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=1 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 6 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=24 applied=7 skipped=7 plan=14
[PASS] T56-unsupported-recovery-is-refused (95307ms)
------------------------------------------------------------------------
2/2 passed, 0 failed, 0 not run in 95.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[00:49:06 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:49:07 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1394ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:49:13 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[00:49:14 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[00:49:14 INFO]: [WorldEdit] Default configuration file written: config.yml
[00:49:14 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:49:14 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[00:49:18 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:49:19 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[00:49:19 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[00:49:19 INFO]: [Chronicle] WorldEdit integration attached.
[00:49:19 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 696ms (backend=mysql, server-id=server-1, locale=en_US)
[00:51:47 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[00:51:50 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[00:53:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:04:43] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:05:55] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[01:06:15] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[01:07:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:09:05] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:03:06] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:03:06] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:03:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:03:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:03:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:03:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:03:16] [RCON Client /127.0.0.1 #34/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[01:03:31] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:03:31] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:03:31] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:03:31] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:04:41] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:04:41] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:04:41] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:04:41] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:04:43] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:05:59] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3769ms or 75 ticks behind
[01:06:19] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3825ms or 76 ticks behind
[01:07:18] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:07:18] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:07:18] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:07:18] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:07:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:09:09] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3927ms or 78 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 00:48 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12697ms)
[PASS] T02-block-break-capture (2719ms)
[PASS] T03-blockstate-fidelity (4465ms)
[PASS] T04-rollback-basic (10553ms)
[PASS] T05-restore-basic (6537ms)
[PASS] T07-conflict-skip-policy (11249ms)
[PASS] T52-conflict-skip-is-reported (19242ms)
[PASS] T08-container-transactions (6433ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (17053ms)
[PASS] T11-sign-text (4591ms)
[PASS] T12-multiblock-door (3534ms)
[PASS] T13-integrity-verify (3044ms)
[PASS] T14-checkpoint-roundtrip (15907ms)
[PASS] T15-permission-separation (3267ms)
[PASS] T16-dashboard-security (19ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5176ms)
[PASS] T22-worldedit-integration (16899ms)
[PASS] T24-hash-chain-tamper-detection (9631ms)
[PASS] T25-overwrite-permission-gate (3766ms)
[PASS] T26-purge-safety (6051ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (53472ms)
[PASS] T29-recovery-after-crash (10758ms)
[PASS] T32-undo-inventory-owner-not-requester (21350ms)
[PASS] T31-version-subcommand (56ms)
[PASS] T30-multiblock-partner-capture (14776ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57749ms)
[PASS] T34-payload-format-coexistence (25ms)
[PASS] T35-burst-no-loss-and-ordering (35623ms)
[PASS] T36-concurrent-actors-attribution (32354ms)
[PASS] T37-perf-counters-reconcile (498ms)
[PASS] T38-shutdown-under-load-durability (55432ms)
[PASS] T39-db-unavailable-spill-and-replay (150690ms)
[PASS] T40-worker-exception-spill-and-replay (77839ms)
[PASS] T41-disk-full-fails-visibly (81458ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86034ms)
[PASS] T49-resume-after-crash (139966ms)
[PASS] T50-resume-idempotent (17075ms)
[PASS] T51-resume-refuses-conflict (170309ms)
[PASS] T53-unloaded-chunks-during-operation (75705ms)
[PASS] T54-concurrent-rollback-requests (56929ms)
[PASS] T55-api-flood-backpressure (272441ms)
[FAIL] T56-unsupported-recovery-is-refused (92401ms)
retrying failed tests: T56
[PASS] T56-unsupported-recovery-is-refused (95307ms)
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
