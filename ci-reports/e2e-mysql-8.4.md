# Database end-to-end world evidence

Run: 46983455397  Commit: 7b4959a98bfa0956d7dc6f38105d1d04e8ffff8c
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6730ms)
[PASS] T02-block-break-capture (2760ms)
[PASS] T03-blockstate-fidelity (4557ms)
[PASS] T04-rollback-basic (10624ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11316ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19273ms)
[PASS] T08-container-transactions (6977ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17086ms)
[PASS] T11-sign-text (4648ms)
[PASS] T12-multiblock-door (3604ms)
[PASS] T13-integrity-verify (3064ms)
[PASS] T14-checkpoint-roundtrip (15939ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3608ms)
[PASS] T19-inventory-restore (2418ms)
[PASS] T21-multi-click-no-double-count (5150ms)
[PASS] T22-worldedit-integration (16448ms)
[PASS] T24-hash-chain-tamper-detection (9645ms)
[PASS] T25-overwrite-permission-gate (3783ms)
[PASS] T26-purge-safety (6072ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61767ms)
[PASS] T29-recovery-after-crash (17288ms)
[PASS] T32-undo-inventory-owner-not-requester (21414ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (15556ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58289ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35988ms)
[PASS] T36-concurrent-actors-attribution (32574ms)
[PASS] T37-perf-counters-reconcile (538ms)
       queue depth at stop=0 peak=2941 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62474ms)
[FAIL] T39-db-unavailable-spill-and-replay (60939ms)
       timed out after 60s waiting for the flood region at 29000,1000 to be loaded and reset before the edit
[FAIL] T40-worker-exception-spill-and-replay (60348ms)
       timed out after 60s waiting for the flood region at 30000,1000 to be loaded and reset before the edit
[FAIL] T41-disk-full-fails-visibly (60796ms)
       timed out after 60s waiting for the flood region at 31000,1000 to be loaded and reset before the edit
[FAIL] T42-sequence-monotonic-across-spill-replay (60356ms)
       timed out after 60s waiting for the flood region at 32000,1000 to be loaded and reset before the edit
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] No records matched; nothing to do.', 'TestBotB was slain by Slime', 'TestBotB left the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
[FAIL] T49-resume-after-crash (281837ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796250138450 w:world r:24 a:[block]'; #12 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796250205760 w:world r:12 a:[block]'; #11 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:10'; #10 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796250120598 w:world a:[inventory]'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796250168789 w:world r:12 a:[block]'; #8 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796249991891 a:[block]'
[FAIL] T50-resume-idempotent (2036ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 32513 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (143499ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (85836ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (53275ms)
[FAIL] T55-api-flood-backpressure (60442ms)
       timed out after 60s waiting for the flood region at 66000,66000 to be loaded and reset before the edit
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5600 seq=5600 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=89931 seq=89699 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5600 seq=5600 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=89931 seq=89699 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=None client=4
[FAIL] T56-unsupported-recovery-is-refused (16616ms)
       the SERVER must hold exactly the four recorded items after one recovery: expected 4, got None
------------------------------------------------------------------------
41/49 passed, 8 failed, 0 not run in 1357.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (49 total recorded)
retrying failed tests: T39 T40 T41 T42 T49 T50 T55 T56
Chronicle real-server suite: 8 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T39-db-unavailable-spill-and-replay (60746ms)
       timed out after 60s waiting for the flood region at 29000,1000 to be loaded and reset before the edit
[FAIL] T40-worker-exception-spill-and-replay (60245ms)
       timed out after 60s waiting for the flood region at 30000,1000 to be loaded and reset before the edit
[FAIL] T41-disk-full-fails-visibly (62215ms)
       timed out after 60s waiting for the flood region at 31000,1000 to be loaded and reset before the edit
[FAIL] T42-sequence-monotonic-across-spill-replay (60282ms)
       timed out after 60s waiting for the flood region at 32000,1000 to be loaded and reset before the edit
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #19 ROLLBACK COMPLETED plan=1 applied=1 centre=True
       [resume] op=20 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 68866, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 20 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 21, applying 27648 verified change(s) from operation 20.', '[Chronicle] Progress: 12544/27648 processed, 12544 applied, 0 skipped.', '[Chronicle] Operation 21 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 21']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (255013ms)
       [idempotent] resume replies: ['Operation 20 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 20 to inspect it.']
[PASS] T50-resume-idempotent (17103ms)
[FAIL] T55-api-flood-backpressure (60259ms)
       timed out after 60s waiting for the flood region at 66000,66000 to be loaded and reset before the edit
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5600 seq=5600 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=89931 seq=89699 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=96862 seq=96809 action=remove amount=-4 slot=2 reverted=0 journal=[] claim=[]
         op=21 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5600 seq=5600 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=89931 seq=89699 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=96862 seq=96809 action=remove amount=-4 slot=2 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=5600 seq=5600 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=89931 seq=89699 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=96862 seq=96809 action=remove amount=-4 slot=2 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 51 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=24 applied=41 skipped=24 plan=65
[PASS] T56-unsupported-recovery-is-refused (96193ms)
------------------------------------------------------------------------
5/10 passed, 5 failed, 0 not run in 672.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[22:19:01 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:19:03 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2240ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:19:11 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:19:13 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@45286b6f]
[22:19:13 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:19:13 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:19:13 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:19:22 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:19:22 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:19:22 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:19:22 INFO]: [Chronicle] WorldEdit integration attached.
[22:19:22 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 807ms (backend=mysql, server-id=server-1, locale=en_US)
[22:21:46 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:21:48 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:23:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:37:32] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:38:33] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:48:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:50:25] [Server thread/INFO]: TestBot issued server command: /chronicle resume 20 #confirm
[22:50:45] [Server thread/INFO]: TestBot issued server command: /chronicle resume 20 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:25] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:48:17] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:48:17] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:48:17] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:48:17] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:48:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:50:11] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 28ddc466-7ca7-4177-a1cc-94bac69f54b3, mapped to Slime['Slime'/47, uuid='28ddc466-7ca7-4177-a1cc-94bac69f54b3', l='ServerLevel[world]', x=-6.34, y=-60.00, z=-47.99, cpos=[-1, -3], tl=330, v=true], can't add Slime['Slime'/303, uuid='28ddc466-7ca7-4177-a1cc-94bac69f54b3', l='ServerLevel[world]', x=-7.31, y=-60.00, z=-48.14, cpos=[-1, -4], tl=134, v=false]
[22:50:34] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8958ms or 179 ticks behind
[22:50:54] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4591ms or 91 ticks behind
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
[PASS] T01-block-place-capture (6730ms)
[PASS] T02-block-break-capture (2760ms)
[PASS] T03-blockstate-fidelity (4557ms)
[PASS] T04-rollback-basic (10624ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11316ms)
[PASS] T52-conflict-skip-is-reported (19273ms)
[PASS] T08-container-transactions (6977ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17086ms)
[PASS] T11-sign-text (4648ms)
[PASS] T12-multiblock-door (3604ms)
[PASS] T13-integrity-verify (3064ms)
[PASS] T14-checkpoint-roundtrip (15939ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3608ms)
[PASS] T19-inventory-restore (2418ms)
[PASS] T21-multi-click-no-double-count (5150ms)
[PASS] T22-worldedit-integration (16448ms)
[PASS] T24-hash-chain-tamper-detection (9645ms)
[PASS] T25-overwrite-permission-gate (3783ms)
[PASS] T26-purge-safety (6072ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61767ms)
[PASS] T29-recovery-after-crash (17288ms)
[PASS] T32-undo-inventory-owner-not-requester (21414ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (15556ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58289ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35988ms)
[PASS] T36-concurrent-actors-attribution (32574ms)
[PASS] T37-perf-counters-reconcile (538ms)
[PASS] T38-shutdown-under-load-durability (62474ms)
[FAIL] T39-db-unavailable-spill-and-replay (60939ms)
[FAIL] T40-worker-exception-spill-and-replay (60348ms)
[FAIL] T41-disk-full-fails-visibly (60796ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (60356ms)
[FAIL] T49-resume-after-crash (281837ms)
[FAIL] T50-resume-idempotent (2036ms)
[PASS] T51-resume-refuses-conflict (143499ms)
[PASS] T53-unloaded-chunks-during-operation (85836ms)
[PASS] T54-concurrent-rollback-requests (53275ms)
[FAIL] T55-api-flood-backpressure (60442ms)
[FAIL] T56-unsupported-recovery-is-refused (16616ms)
retrying failed tests: T39 T40 T41 T42 T49 T50 T55 T56
[FAIL] T39-db-unavailable-spill-and-replay (60746ms)
[FAIL] T40-worker-exception-spill-and-replay (60245ms)
[FAIL] T41-disk-full-fails-visibly (62215ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (60282ms)
[PASS] T49-resume-after-crash (255013ms)
[PASS] T50-resume-idempotent (17103ms)
[FAIL] T55-api-flood-backpressure (60259ms)
[PASS] T56-unsupported-recovery-is-refused (96193ms)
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
