# Database end-to-end world evidence

Run: 47066273767  Commit: acfe28cb96f3d25a2f803f232b8fff257a322609
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 48 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6600ms)
[PASS] T02-block-break-capture (2561ms)
[PASS] T03-blockstate-fidelity (4337ms)
[PASS] T04-rollback-basic (10401ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (11147ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18486ms)
[PASS] T08-container-transactions (5958ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (16885ms)
[PASS] T11-sign-text (4452ms)
[PASS] T12-multiblock-door (3422ms)
[PASS] T13-integrity-verify (3075ms)
[PASS] T14-checkpoint-roundtrip (15946ms)
[PASS] T15-permission-separation (3288ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3631ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (5197ms)
[PASS] T22-worldedit-integration (17976ms)
[PASS] T24-hash-chain-tamper-detection (9462ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64004ms)
[PASS] T29-recovery-after-crash (17080ms)
[PASS] T32-undo-inventory-owner-not-requester (21448ms)
[PASS] T31-version-subcommand (89ms)
       [interaction] T30 door: 1 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_door observed=oak_door server_removed=False err=no server block_change packet
[FAIL] T30-multiblock-partner-capture (23875ms)
       door dig failed: {'id': 31, 'ok': False, 'ack': False, 'before': 'oak_door', 'observed': 'oak_door', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet', 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_door', 'client_observed': 'oak_door', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=stone
       [ack] in-range dig: ok=False ack=None signal=None observed=None
[FAIL] T57-interaction-ack-is-authoritative (57525ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 144, 'ok': False, 'error': 'no block'}
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 1 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_stairs observed=oak_stairs server_removed=False err=no server block_change packet
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (25995ms)
       dig failed at 340,-59,320: {'id': 151, 'ok': False, 'ack': False, 'before': 'oak_stairs', 'observed': 'oak_stairs', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet', 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_stairs', 'client_observed': 'oak_stairs', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
[PASS] T34-payload-format-coexistence (42ms)
[PASS] T35-burst-no-loss-and-ordering (35879ms)
[PASS] T36-concurrent-actors-attribution (32841ms)
[PASS] T37-perf-counters-reconcile (3563ms)
       queue depth at stop=0 peak=2958 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62441ms)
[PASS] T39-db-unavailable-spill-and-replay (160093ms)
[PASS] T40-worker-exception-spill-and-replay (86396ms)
[FAIL] T41-disk-full-fails-visibly (101243ms)
       capture must resume after the disk-full episode: {'id': 7, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': 'Event blockUpdate:(31012, -59, 1000) did not fire within timeout of 5000ms', 'error': 'Event blockUpdate:(31012, -59, 1000) did not fire within timeout of 5000ms'}
[FAIL] T42-sequence-monotonic-across-spill-replay (100663ms)
       post-replay place failed: {'id': 8, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': 'Event blockUpdate:(32012, -59, 1000) did not fire within timeout of 5000ms', 'error': 'Event blockUpdate:(32012, -59, 1000) did not fire within timeout of 5000ms'}
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game', 'TestBot suffocated in a wall']
       [crash] newest op #11 UNDO COMPLETED plan=1 applied=1 centre=True
       [crash] newest op #12 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32506, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 12032/27648 processed, 12032 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (101965ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (17110ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87802 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.']
[PASS] T51-resume-refuses-conflict (183025ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (78383ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58649ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4413 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4413 overflow=0 in_flight=0
       [we] region holds 1920 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 1920', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4413 overflow=0 in_flight=0
       [flood] 13824 blocks in 183.3s; peak=4413 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.925 us/event over 28255 samples
[PASS] T55-api-flood-backpressure (192097ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5440 seq=5440 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=116637 seq=112134 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=13 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5440 seq=5440 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=116637 seq=112134 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: []
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5440 seq=5440 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=116637 seq=112134 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (93674ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
------------------------------------------------------------------------
45/51 passed, 6 failed, 0 not run in 1681.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T30 T33 T41 T42 T56 T57
Chronicle real-server suite: 6 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [interaction] T30 door: 1 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_door observed=oak_door server_removed=False err=no server block_change packet
[FAIL] T30-multiblock-partner-capture (23509ms)
       door dig failed: {'id': 77, 'ok': False, 'ack': False, 'before': 'oak_door', 'observed': 'oak_door', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet', 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_door', 'client_observed': 'oak_door', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=stone
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=stone
[FAIL] T57-interaction-ack-is-authoritative (32376ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 88, 'ok': False, 'ack': False, 'before': 'stone', 'observed': 'stone', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet'}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (84877ms)
[PASS] T41-disk-full-fails-visibly (90296ms)
[PASS] T42-sequence-monotonic-across-spill-replay (94275ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5440 seq=5440 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=116637 seq=112134 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=117137 seq=112634 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5440 seq=5440 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=116637 seq=112134 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=117137 seq=112634 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=5440 seq=5440 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=116637 seq=112134 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=117137 seq=112634 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 16 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=23 applied=46 skipped=19 plan=65
[PASS] T56-unsupported-recovery-is-refused (96302ms)
------------------------------------------------------------------------
5/7 passed, 2 failed, 0 not run in 421.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
```

## Plugin attachment

```
[08:30:56 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[08:30:58 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2245ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[08:31:06 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[08:31:09 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[08:31:09 INFO]: [WorldEdit] Default configuration file written: config.yml
[08:31:09 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[08:31:09 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[08:31:18 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[08:31:18 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[08:31:18 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[08:31:19 INFO]: [Chronicle] WorldEdit integration attached.
[08:31:19 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1018ms (backend=mysql, server-id=server-1, locale=en_US)
[08:33:39 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[08:33:42 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[08:35:21] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:48:48] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:49:05] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[08:49:25] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[08:50:50] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:52:28] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:02:37] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:02:37] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:02:38] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:02:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:02:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:02:56] [RCON Client /127.0.0.1 #272/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[09:23:57] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[09:23:57] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[09:23:57] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[09:23:57] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[09:23:59] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: ed72ad91-6813-4ffd-82ac-c500e99802e7, mapped to Cow['Cow'/44, uuid='ed72ad91-6813-4ffd-82ac-c500e99802e7', l='ServerLevel[world]', x=1234.53, y=-60.00, z=1190.84, cpos=[77, 74], tl=15465, v=true], can't add Cow['Cow'/49, uuid='ed72ad91-6813-4ffd-82ac-c500e99802e7', l='ServerLevel[world]', x=1224.83, y=-60.00, z=1196.56, cpos=[76, 74], tl=11725, v=false]
[09:23:59] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: b917ce47-6be8-4277-9aab-52518255d22a, mapped to Cow['Cow'/46, uuid='b917ce47-6be8-4277-9aab-52518255d22a', l='ServerLevel[world]', x=1234.15, y=-60.00, z=1189.85, cpos=[77, 74], tl=15465, v=true], can't add Cow['Cow'/53, uuid='b917ce47-6be8-4277-9aab-52518255d22a', l='ServerLevel[world]', x=1225.25, y=-60.00, z=1198.11, cpos=[76, 74], tl=11725, v=false]
[09:23:59] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 172a59aa-7d5f-4bac-923e-d92649fff261, mapped to Sheep['Sheep'/121, uuid='172a59aa-7d5f-4bac-923e-d92649fff261', l='ServerLevel[world]', x=344.16, y=-60.00, z=306.79, cpos=[21, 19], tl=5910, v=true], can't add Sheep['Sheep'/125, uuid='172a59aa-7d5f-4bac-923e-d92649fff261', l='ServerLevel[world]', x=354.70, y=-60.00, z=300.65, cpos=[22, 18], tl=2045, v=false]
[09:24:03] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 56252885-f7d1-471d-8a4a-6f575d3146d0, mapped to Pig['Pig'/79, uuid='56252885-f7d1-471d-8a4a-6f575d3146d0', l='ServerLevel[world]', x=31954.78, y=-60.00, z=1031.17, cpos=[1997, 64], tl=1484, v=true], can't add Pig['Pig'/217, uuid='56252885-f7d1-471d-8a4a-6f575d3146d0', l='ServerLevel[world]', x=31946.80, y=-60.00, z=1027.76, cpos=[1996, 64], tl=2372, v=false]
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 08:30 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6600ms)
[PASS] T02-block-break-capture (2561ms)
[PASS] T03-blockstate-fidelity (4337ms)
[PASS] T04-rollback-basic (10401ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (11147ms)
[PASS] T52-conflict-skip-is-reported (18486ms)
[PASS] T08-container-transactions (5958ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (16885ms)
[PASS] T11-sign-text (4452ms)
[PASS] T12-multiblock-door (3422ms)
[PASS] T13-integrity-verify (3075ms)
[PASS] T14-checkpoint-roundtrip (15946ms)
[PASS] T15-permission-separation (3288ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3631ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (5197ms)
[PASS] T22-worldedit-integration (17976ms)
[PASS] T24-hash-chain-tamper-detection (9462ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64004ms)
[PASS] T29-recovery-after-crash (17080ms)
[PASS] T32-undo-inventory-owner-not-requester (21448ms)
[PASS] T31-version-subcommand (89ms)
[FAIL] T30-multiblock-partner-capture (23875ms)
[FAIL] T57-interaction-ack-is-authoritative (57525ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (25995ms)
[PASS] T34-payload-format-coexistence (42ms)
[PASS] T35-burst-no-loss-and-ordering (35879ms)
[PASS] T36-concurrent-actors-attribution (32841ms)
[PASS] T37-perf-counters-reconcile (3563ms)
[PASS] T38-shutdown-under-load-durability (62441ms)
[PASS] T39-db-unavailable-spill-and-replay (160093ms)
[PASS] T40-worker-exception-spill-and-replay (86396ms)
[FAIL] T41-disk-full-fails-visibly (101243ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (100663ms)
[PASS] T49-resume-after-crash (101965ms)
[PASS] T50-resume-idempotent (17110ms)
[PASS] T51-resume-refuses-conflict (183025ms)
[PASS] T53-unloaded-chunks-during-operation (78383ms)
[PASS] T54-concurrent-rollback-requests (58649ms)
[PASS] T55-api-flood-backpressure (192097ms)
[FAIL] T56-unsupported-recovery-is-refused (93674ms)
retrying failed tests: T30 T33 T41 T42 T56 T57
[FAIL] T30-multiblock-partner-capture (23509ms)
[FAIL] T57-interaction-ack-is-authoritative (32376ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (84877ms)
[PASS] T41-disk-full-fails-visibly (90296ms)
[PASS] T42-sequence-monotonic-across-spill-replay (94275ms)
[PASS] T56-unsupported-recovery-is-refused (96302ms)
```

## Machine-readable results

```json
{
  "total": 66,
  "passed": 62,
  "failed": [
    "T30-multiblock-partner-capture",
    "T33-nondefault-blockstate-fidelity-and-rollback#run1",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
