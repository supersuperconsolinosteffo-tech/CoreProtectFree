# Database end-to-end world evidence

Run: 46990081246  Commit: 89288072f059d99c0125a165bb197934b2f4f5c9
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7052ms)
[PASS] T02-block-break-capture (2710ms)
[PASS] T03-blockstate-fidelity (4495ms)
[PASS] T04-rollback-basic (10599ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11277ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19721ms)
[PASS] T08-container-transactions (5927ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17097ms)
[PASS] T11-sign-text (4601ms)
[PASS] T12-multiblock-door (3566ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15909ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3578ms)
[PASS] T19-inventory-restore (2153ms)
[PASS] T21-multi-click-no-double-count (5173ms)
[PASS] T22-worldedit-integration (17914ms)
[PASS] T24-hash-chain-tamper-detection (10621ms)
[PASS] T25-overwrite-permission-gate (3777ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (55922ms)
[PASS] T29-recovery-after-crash (17145ms)
[PASS] T32-undo-inventory-owner-not-requester (28198ms)
[PASS] T31-version-subcommand (1568ms)
[PASS] T30-multiblock-partner-capture (15208ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (79895ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 95, 'ok': True}}
[PASS] T34-payload-format-coexistence (29ms)
[PASS] T35-burst-no-loss-and-ordering (35672ms)
[PASS] T36-concurrent-actors-attribution (32389ms)
[PASS] T37-perf-counters-reconcile (502ms)
       queue depth at stop=0 peak=3456 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55461ms)
       [we] region holds None of 1024 after attempt 1; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 2; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 3; completing the fixture before asserting: ['Counted: 1024']
[FAIL] T39-db-unavailable-spill-and-replay (134303ms)
       the WorldEdit fixture could not create the full 1024-block volume at 29000,1000 after 3 attempts: ['Operation completed (1024 blocks affected).']
       [we] region holds None of 576 after attempt 1; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 2; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 3; completing the fixture before asserting: ['Counted: 576']
[FAIL] T40-worker-exception-spill-and-replay (133969ms)
       the WorldEdit fixture could not create the full 576-block volume at 30000,1000 after 3 attempts: ['Operation completed (576 blocks affected).']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256']
[FAIL] T41-disk-full-fails-visibly (133920ms)
       the WorldEdit fixture could not create the full 256-block volume at 31000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256', 'TestBot joined the game']
       [we] //set gave no completion reply (attempt 2/3): ['TestBot joined the game', 'TestBotB joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBot joined the game']
[FAIL] T42-sequence-monotonic-across-spill-replay (115556ms)
       the WorldEdit fixture could not create the full 256-block volume at 32000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBotB left the game', 'TestBotB joined the game']
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32508, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['TestBotB left the game', 'Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game', 'TestBotB joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (134321ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
[PASS] T50-resume-idempotent (20082ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87804 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (113688ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (83929ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57264ms)
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4608', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [we] region holds None of 4608 after attempt 2; completing the fixture before asserting: ['Counted: 4608']
       [we] region holds None of 4608 after attempt 3; completing the fixture before asserting: ['Counted: 4608']
[FAIL] T55-api-flood-backpressure (133965ms)
       the WorldEdit fixture could not create the full 4608-block volume at 66000,66000 after 3 attempts: ['Operation completed (4608 blocks affected).', 'TestBotB joined the game', 'TestBot joined the game']
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5902 seq=5902 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103198 seq=98711 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5902 seq=5902 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103198 seq=98711 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5902 seq=5902 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103198 seq=98711 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 8 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=5 skipped=9 plan=14
[PASS] T56-unsupported-recovery-is-refused (96330ms)
------------------------------------------------------------------------
45/51 passed, 6 failed, 0 not run in 1646.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T33 T39 T40 T41 T42 T55
Chronicle real-server suite: 6 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57806ms)
       [we] region holds None of 1024 after attempt 1; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 2; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 3; completing the fixture before asserting: ['Counted: 1024']
[FAIL] T39-db-unavailable-spill-and-replay (133879ms)
       the WorldEdit fixture could not create the full 1024-block volume at 29000,1000 after 3 attempts: ['Operation completed (1024 blocks affected).', 'TestBotB was slain by Slime', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 576 after attempt 1; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 2; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 3; completing the fixture before asserting: ['Counted: 576']
[FAIL] T40-worker-exception-spill-and-replay (133928ms)
       the WorldEdit fixture could not create the full 576-block volume at 30000,1000 after 3 attempts: ['Operation completed (576 blocks affected).', 'TestBotB joined the game', 'TestBot joined the game']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256']
[FAIL] T41-disk-full-fails-visibly (133914ms)
       the WorldEdit fixture could not create the full 256-block volume at 31000,1000 after 3 attempts: ['Operation completed (256 blocks affected).']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256', 'TestBot joined the game']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[FAIL] T42-sequence-monotonic-across-spill-replay (133877ms)
       the WorldEdit fixture could not create the full 256-block volume at 32000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4608', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
       [we] region holds None of 4608 after attempt 2; completing the fixture before asserting: ['Counted: 4608', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot was slain by Zombie', 'TestBot joined the game', 'TestBotB was blown up by Creeper', 'TestBotB left the game', 'TestBotB joined the game']
       [we] //set gave no completion reply (attempt 3/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
[FAIL] T55-api-flood-backpressure (115551ms)
       the WorldEdit fixture could not create the full 4608-block volume at 66000,66000 after 3 attempts: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
------------------------------------------------------------------------
1/6 passed, 5 failed, 0 not run in 709.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[22:58:30 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:58:31 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1682ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:58:37 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:58:39 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@77aed733]
[22:58:39 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:58:39 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:58:39 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:58:44 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:58:44 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[22:58:44 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:58:44 INFO]: [Chronicle] WorldEdit integration attached.
[22:58:44 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 507ms (backend=mysql, server-id=server-1, locale=en_US)
[23:01:06 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[23:01:09 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[23:02:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:17:34] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:17:52] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[23:18:15] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[23:19:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:20:08] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:15:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:15:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:15:48] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:15:53] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:15:53] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:15:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:15:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:17:32] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[23:17:32] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[23:17:32] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[23:17:32] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[23:17:34] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:17:57] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5138ms or 102 ticks behind
[23:18:20] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5264ms or 105 ticks behind
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:09] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:17] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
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
-rw-r--r-- 1 runner runner 49049109 Dec  2 22:58 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7052ms)
[PASS] T02-block-break-capture (2710ms)
[PASS] T03-blockstate-fidelity (4495ms)
[PASS] T04-rollback-basic (10599ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11277ms)
[PASS] T52-conflict-skip-is-reported (19721ms)
[PASS] T08-container-transactions (5927ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17097ms)
[PASS] T11-sign-text (4601ms)
[PASS] T12-multiblock-door (3566ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15909ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3578ms)
[PASS] T19-inventory-restore (2153ms)
[PASS] T21-multi-click-no-double-count (5173ms)
[PASS] T22-worldedit-integration (17914ms)
[PASS] T24-hash-chain-tamper-detection (10621ms)
[PASS] T25-overwrite-permission-gate (3777ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (55922ms)
[PASS] T29-recovery-after-crash (17145ms)
[PASS] T32-undo-inventory-owner-not-requester (28198ms)
[PASS] T31-version-subcommand (1568ms)
[PASS] T30-multiblock-partner-capture (15208ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (79895ms)
[PASS] T34-payload-format-coexistence (29ms)
[PASS] T35-burst-no-loss-and-ordering (35672ms)
[PASS] T36-concurrent-actors-attribution (32389ms)
[PASS] T37-perf-counters-reconcile (502ms)
[PASS] T38-shutdown-under-load-durability (55461ms)
[FAIL] T39-db-unavailable-spill-and-replay (134303ms)
[FAIL] T40-worker-exception-spill-and-replay (133969ms)
[FAIL] T41-disk-full-fails-visibly (133920ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (115556ms)
[PASS] T49-resume-after-crash (134321ms)
[PASS] T50-resume-idempotent (20082ms)
[PASS] T51-resume-refuses-conflict (113688ms)
[PASS] T53-unloaded-chunks-during-operation (83929ms)
[PASS] T54-concurrent-rollback-requests (57264ms)
[FAIL] T55-api-flood-backpressure (133965ms)
[PASS] T56-unsupported-recovery-is-refused (96330ms)
retrying failed tests: T33 T39 T40 T41 T42 T55
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57806ms)
[FAIL] T39-db-unavailable-spill-and-replay (133879ms)
[FAIL] T40-worker-exception-spill-and-replay (133928ms)
[FAIL] T41-disk-full-fails-visibly (133914ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (133877ms)
[FAIL] T55-api-flood-backpressure (115551ms)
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
