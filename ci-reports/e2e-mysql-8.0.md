# Database end-to-end world evidence

Run: 46990081246  Commit: 89288072f059d99c0125a165bb197934b2f4f5c9
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6612ms)
[PASS] T02-block-break-capture (2711ms)
[PASS] T03-blockstate-fidelity (4504ms)
[PASS] T04-rollback-basic (10594ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11279ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19218ms)
[PASS] T08-container-transactions (5924ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (17099ms)
[PASS] T11-sign-text (4638ms)
[PASS] T12-multiblock-door (3780ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3591ms)
[PASS] T19-inventory-restore (2158ms)
[PASS] T21-multi-click-no-double-count (5167ms)
[PASS] T22-worldedit-integration (16910ms)
[PASS] T24-hash-chain-tamper-detection (9614ms)
[PASS] T25-overwrite-permission-gate (3780ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56568ms)
[PASS] T29-recovery-after-crash (17168ms)
[PASS] T32-undo-inventory-owner-not-requester (21454ms)
[PASS] T31-version-subcommand (72ms)
[PASS] T30-multiblock-partner-capture (14726ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (84241ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35753ms)
[PASS] T36-concurrent-actors-attribution (32461ms)
[PASS] T37-perf-counters-reconcile (516ms)
       queue depth at stop=0 peak=2958 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57741ms)
       [we] region holds None of 1024 after attempt 1; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 2; completing the fixture before asserting: ['Counted: 1024', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 1024 after attempt 3; completing the fixture before asserting: ['Counted: 1024', 'TestBotB left the game', 'TestBotB joined the game']
[FAIL] T39-db-unavailable-spill-and-replay (134399ms)
       the WorldEdit fixture could not create the full 1024-block volume at 29000,1000 after 3 attempts: ['Operation completed (1024 blocks affected).', 'TestBot joined the game']
       [we] region holds None of 576 after attempt 1; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 2; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 576 after attempt 3; completing the fixture before asserting: ['Counted: 576', 'TestBot joined the game']
[FAIL] T40-worker-exception-spill-and-replay (134069ms)
       the WorldEdit fixture could not create the full 576-block volume at 30000,1000 after 3 attempts: ['Operation completed (576 blocks affected).']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256', 'TestBotB was slain by Slime', 'TestBotB left the game']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBotB joined the game']
[FAIL] T41-disk-full-fails-visibly (133987ms)
       the WorldEdit fixture could not create the full 256-block volume at 31000,1000 after 3 attempts: ['Operation completed (256 blocks affected).']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot was slain by Zombie']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
[FAIL] T42-sequence-monotonic-across-spill-replay (134031ms)
       the WorldEdit fixture could not create the full 256-block volume at 32000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game']
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] No records matched; nothing to do.', 'TestBotB left the game']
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
[FAIL] T49-resume-after-crash (213162ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796252557451 w:world r:24 a:[block]'; #12 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796252598792 w:world r:12 a:[block]'; #11 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:10'; #10 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796252514473 w:world a:[inventory]'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796252562586 w:world r:12 a:[block]'; #8 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796252390982 a:[block]'
[FAIL] T50-resume-idempotent (23ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 32514 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (110114ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82010ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (60419ms)
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4608', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBotB left the game']
       [we] region holds None of 4608 after attempt 2; completing the fixture before asserting: ['Counted: 4608']
       [we] region holds None of 4608 after attempt 3; completing the fixture before asserting: ['Counted: 4608']
[FAIL] T55-api-flood-backpressure (134035ms)
       the WorldEdit fixture could not create the full 4608-block volume at 66000,66000 after 3 attempts: ['Operation completed (4608 blocks affected).', 'TestBotB left the game', 'TestBotB joined the game']
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5579 seq=5579 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=101796 seq=97340 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5579 seq=5579 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=101796 seq=97340 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5579 seq=5579 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=101796 seq=97340 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 6 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=8 skipped=10 plan=18
[PASS] T56-unsupported-recovery-is-refused (96729ms)
------------------------------------------------------------------------
43/50 passed, 7 failed, 0 not run in 1718.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T39 T40 T41 T42 T49 T50 T55
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [we] region holds None of 1024 after attempt 1; completing the fixture before asserting: ['Counted: 1024', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 1024 after attempt 2; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 3; completing the fixture before asserting: ['Counted: 1024']
[FAIL] T39-db-unavailable-spill-and-replay (133983ms)
       the WorldEdit fixture could not create the full 1024-block volume at 29000,1000 after 3 attempts: ['Operation completed (1024 blocks affected).', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 576 after attempt 1; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 2; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 3; completing the fixture before asserting: ['Counted: 576']
[FAIL] T40-worker-exception-spill-and-replay (133953ms)
       the WorldEdit fixture could not create the full 576-block volume at 30000,1000 after 3 attempts: ['Operation completed (576 blocks affected).', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256', 'TestBotB joined the game', 'TestBot was slain by Slime', 'TestBot joined the game']
[FAIL] T41-disk-full-fails-visibly (133939ms)
       the WorldEdit fixture could not create the full 256-block volume at 31000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBotB left the game']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256', 'TestBotB joined the game']
[FAIL] T42-sequence-monotonic-across-spill-replay (133952ms)
       the WorldEdit fixture could not create the full 256-block volume at 32000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBotB was slain by Slime', 'TestBotB left the game']
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #21 ROLLBACK COMPLETED plan=18 applied=8 centre=True
       [crash] newest op #21 ROLLBACK COMPLETED plan=18 applied=8 centre=True
       [resume] op=22 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 68886, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 22 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 23, applying 27648 verified change(s) from operation 22.', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (186124ms)
       [idempotent] resume replies: ['Operation 22 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 22 to inspect it.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T50-resume-idempotent (18598ms)
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4608', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 4608 after attempt 2; completing the fixture before asserting: ['Counted: 4608', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot was slain by Zombie']
       [we] region holds None of 4608 after attempt 3; completing the fixture before asserting: ['Counted: 4608', 'TestBotB joined the game', 'TestBot joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game']
[FAIL] T55-api-flood-backpressure (134005ms)
       the WorldEdit fixture could not create the full 4608-block volume at 66000,66000 after 3 attempts: ['Operation completed (4608 blocks affected).', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
------------------------------------------------------------------------
3/8 passed, 5 failed, 0 not run in 874.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[22:59:06 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:59:08 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1845ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:59:14 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:59:16 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1ff5a714]
[22:59:16 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:59:16 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:59:16 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:59:22 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:59:22 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[22:59:22 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:59:22 INFO]: [Chronicle] WorldEdit integration attached.
[22:59:22 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 588ms (backend=mysql, server-id=server-1, locale=en_US)
[23:01:45 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[23:01:47 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[23:03:18] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:21:22] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:21:57] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[23:39:02] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:40:10] [Server thread/INFO]: TestBot issued server command: /chronicle resume 22 #confirm
[23:40:31] [Server thread/INFO]: TestBot issued server command: /chronicle resume 22 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:36:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:37:02] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:37:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:37:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:37:05] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:37:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:37:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[23:38:59] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[23:38:59] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[23:38:59] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[23:38:59] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[23:39:02] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:40:17] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 6780ms or 135 ticks behind
[23:40:38] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 6147ms or 122 ticks behind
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
[PASS] T01-block-place-capture (6612ms)
[PASS] T02-block-break-capture (2711ms)
[PASS] T03-blockstate-fidelity (4504ms)
[PASS] T04-rollback-basic (10594ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11279ms)
[PASS] T52-conflict-skip-is-reported (19218ms)
[PASS] T08-container-transactions (5924ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (17099ms)
[PASS] T11-sign-text (4638ms)
[PASS] T12-multiblock-door (3780ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3591ms)
[PASS] T19-inventory-restore (2158ms)
[PASS] T21-multi-click-no-double-count (5167ms)
[PASS] T22-worldedit-integration (16910ms)
[PASS] T24-hash-chain-tamper-detection (9614ms)
[PASS] T25-overwrite-permission-gate (3780ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56568ms)
[PASS] T29-recovery-after-crash (17168ms)
[PASS] T32-undo-inventory-owner-not-requester (21454ms)
[PASS] T31-version-subcommand (72ms)
[PASS] T30-multiblock-partner-capture (14726ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (84241ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35753ms)
[PASS] T36-concurrent-actors-attribution (32461ms)
[PASS] T37-perf-counters-reconcile (516ms)
[PASS] T38-shutdown-under-load-durability (57741ms)
[FAIL] T39-db-unavailable-spill-and-replay (134399ms)
[FAIL] T40-worker-exception-spill-and-replay (134069ms)
[FAIL] T41-disk-full-fails-visibly (133987ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (134031ms)
[FAIL] T49-resume-after-crash (213162ms)
[FAIL] T50-resume-idempotent (23ms)
[PASS] T51-resume-refuses-conflict (110114ms)
[PASS] T53-unloaded-chunks-during-operation (82010ms)
[PASS] T54-concurrent-rollback-requests (60419ms)
[FAIL] T55-api-flood-backpressure (134035ms)
[PASS] T56-unsupported-recovery-is-refused (96729ms)
retrying failed tests: T39 T40 T41 T42 T49 T50 T55
[FAIL] T39-db-unavailable-spill-and-replay (133983ms)
[FAIL] T40-worker-exception-spill-and-replay (133953ms)
[FAIL] T41-disk-full-fails-visibly (133939ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (133952ms)
[PASS] T49-resume-after-crash (186124ms)
[PASS] T50-resume-idempotent (18598ms)
[FAIL] T55-api-flood-backpressure (134005ms)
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
