# Database end-to-end world evidence

Run: 46983455397  Commit: 7b4959a98bfa0956d7dc6f38105d1d04e8ffff8c
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13087ms)
[PASS] T02-block-break-capture (9071ms)
[PASS] T03-blockstate-fidelity (7527ms)
[PASS] T04-rollback-basic (10618ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11317ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19293ms)
[PASS] T08-container-transactions (5947ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17081ms)
[PASS] T11-sign-text (4649ms)
[PASS] T12-multiblock-door (3611ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15938ms)
[PASS] T15-permission-separation (3283ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3605ms)
[PASS] T19-inventory-restore (2163ms)
[PASS] T21-multi-click-no-double-count (5166ms)
[PASS] T22-worldedit-integration (16452ms)
[PASS] T24-hash-chain-tamper-detection (10628ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6063ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (64211ms)
[PASS] T29-recovery-after-crash (17197ms)
[PASS] T32-undo-inventory-owner-not-requester (21359ms)
[PASS] T31-version-subcommand (79ms)
[FAIL] T30-multiblock-partner-capture (60716ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 93, 'ok': False, 'error': 'no block'}}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58264ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35893ms)
[PASS] T36-concurrent-actors-attribution (32611ms)
[PASS] T37-perf-counters-reconcile (541ms)
       queue depth at stop=1 peak=3087 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62372ms)
[FAIL] T39-db-unavailable-spill-and-replay (60662ms)
       timed out after 60s waiting for the flood region at 29000,1000 to be loaded and reset before the edit
[FAIL] T40-worker-exception-spill-and-replay (60357ms)
       timed out after 60s waiting for the flood region at 30000,1000 to be loaded and reset before the edit
[FAIL] T41-disk-full-fails-visibly (60254ms)
       timed out after 60s waiting for the flood region at 31000,1000 to be loaded and reset before the edit
[FAIL] T42-sequence-monotonic-across-spill-replay (60734ms)
       timed out after 60s waiting for the flood region at 32000,1000 to be loaded and reset before the edit
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32509, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (142916ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17102ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 ROLLBACK PENDING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87805 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (178827ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (78847ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: []
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57099ms)
[FAIL] T55-api-flood-backpressure (61917ms)
       timed out after 60s waiting for the flood region at 66000,66000 to be loaded and reset before the edit
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=6023 seq=6023 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=96619 seq=95959 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=13 ROLLBACK COMPLETED applied=27392 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=6023 seq=6023 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=96619 seq=95959 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=None client=4
[FAIL] T56-unsupported-recovery-is-refused (16735ms)
       the SERVER must hold exactly the four recorded items after one recovery: expected 4, got None
------------------------------------------------------------------------
43/50 passed, 7 failed, 0 not run in 1329.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T30 T39 T40 T41 T42 T55 T56
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (15871ms)
[FAIL] T39-db-unavailable-spill-and-replay (60169ms)
       timed out after 60s waiting for the flood region at 29000,1000 to be loaded and reset before the edit
[FAIL] T40-worker-exception-spill-and-replay (61183ms)
       timed out after 60s waiting for the flood region at 30000,1000 to be loaded and reset before the edit
[FAIL] T41-disk-full-fails-visibly (60212ms)
       timed out after 60s waiting for the flood region at 31000,1000 to be loaded and reset before the edit
[FAIL] T42-sequence-monotonic-across-spill-replay (60312ms)
       timed out after 60s waiting for the flood region at 32000,1000 to be loaded and reset before the edit
[FAIL] T55-api-flood-backpressure (60263ms)
       timed out after 60s waiting for the flood region at 66000,66000 to be loaded and reset before the edit
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=6023 seq=6023 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=96619 seq=95959 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=96868 seq=96223 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=6023 seq=6023 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=96619 seq=95959 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=96868 seq=96223 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=6023 seq=6023 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=96619 seq=95959 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=96868 seq=96223 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 21 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=23 applied=23 skipped=17 plan=40
[PASS] T56-unsupported-recovery-is-refused (233124ms)
------------------------------------------------------------------------
3/8 passed, 5 failed, 0 not run in 551.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[22:18:52 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:18:55 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2237ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:19:03 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:19:06 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[22:19:06 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:19:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:19:06 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:19:14 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:19:16 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[22:19:16 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:19:16 INFO]: [Chronicle] WorldEdit integration attached.
[22:19:16 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 2103ms (backend=mysql, server-id=server-1, locale=en_US)
[22:21:55 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:21:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:23:36] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:34:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:34:42] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[22:35:03] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[22:36:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:38:01] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:32:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:32:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:32:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:32:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:32:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:32:38] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:32:38] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:34:22] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:34:22] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:34:22] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:34:22] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:34:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:34:53] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9828ms or 196 ticks behind
[22:35:12] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4666ms or 93 ticks behind
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 4 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:09] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:09] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 22:18 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13087ms)
[PASS] T02-block-break-capture (9071ms)
[PASS] T03-blockstate-fidelity (7527ms)
[PASS] T04-rollback-basic (10618ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11317ms)
[PASS] T52-conflict-skip-is-reported (19293ms)
[PASS] T08-container-transactions (5947ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17081ms)
[PASS] T11-sign-text (4649ms)
[PASS] T12-multiblock-door (3611ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15938ms)
[PASS] T15-permission-separation (3283ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3605ms)
[PASS] T19-inventory-restore (2163ms)
[PASS] T21-multi-click-no-double-count (5166ms)
[PASS] T22-worldedit-integration (16452ms)
[PASS] T24-hash-chain-tamper-detection (10628ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6063ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (64211ms)
[PASS] T29-recovery-after-crash (17197ms)
[PASS] T32-undo-inventory-owner-not-requester (21359ms)
[PASS] T31-version-subcommand (79ms)
[FAIL] T30-multiblock-partner-capture (60716ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58264ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35893ms)
[PASS] T36-concurrent-actors-attribution (32611ms)
[PASS] T37-perf-counters-reconcile (541ms)
[PASS] T38-shutdown-under-load-durability (62372ms)
[FAIL] T39-db-unavailable-spill-and-replay (60662ms)
[FAIL] T40-worker-exception-spill-and-replay (60357ms)
[FAIL] T41-disk-full-fails-visibly (60254ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (60734ms)
[PASS] T49-resume-after-crash (142916ms)
[PASS] T50-resume-idempotent (17102ms)
[PASS] T51-resume-refuses-conflict (178827ms)
[PASS] T53-unloaded-chunks-during-operation (78847ms)
[PASS] T54-concurrent-rollback-requests (57099ms)
[FAIL] T55-api-flood-backpressure (61917ms)
[FAIL] T56-unsupported-recovery-is-refused (16735ms)
retrying failed tests: T30 T39 T40 T41 T42 T55 T56
[PASS] T30-multiblock-partner-capture (15871ms)
[FAIL] T39-db-unavailable-spill-and-replay (60169ms)
[FAIL] T40-worker-exception-spill-and-replay (61183ms)
[FAIL] T41-disk-full-fails-visibly (60212ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (60312ms)
[FAIL] T55-api-flood-backpressure (60263ms)
[PASS] T56-unsupported-recovery-is-refused (233124ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 42,
  "failed": [
    "T39-db-unavailable-spill-and-replay",
    "T40-worker-exception-spill-and-replay",
    "T41-disk-full-fails-visibly",
    "T42-sequence-monotonic-across-spill-replay",
    "T55-api-flood-backpressure"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
