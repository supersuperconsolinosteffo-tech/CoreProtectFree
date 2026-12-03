# Database end-to-end world evidence

Run: 47078951708  Commit: 38fa811d55a952599ac490ad9295f81b80c92a9e
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 48 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12899ms)
[PASS] T02-block-break-capture (8880ms)
[PASS] T03-blockstate-fidelity (7666ms)
[PASS] T04-rollback-basic (10400ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11129ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18563ms)
[PASS] T08-container-transactions (5943ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16933ms)
[PASS] T11-sign-text (4452ms)
[PASS] T12-multiblock-door (3454ms)
[PASS] T13-integrity-verify (3075ms)
[PASS] T14-checkpoint-roundtrip (15955ms)
[PASS] T15-permission-separation (3295ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3611ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5171ms)
[PASS] T22-worldedit-integration (16208ms)
[PASS] T24-hash-chain-tamper-detection (9476ms)
[PASS] T25-overwrite-permission-gate (3796ms)
[PASS] T26-purge-safety (6071ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64022ms)
[PASS] T29-recovery-after-crash (17054ms)
[PASS] T32-undo-inventory-owner-not-requester (21710ms)
[PASS] T31-version-subcommand (94ms)
       [interaction] T30 door: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
         #2 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
         #3 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
         #4 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
[FAIL] T30-multiblock-partner-capture (81384ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 118, 'ok': False, 'error': 'no block'}, 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 3, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 4, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False}], 'first_attempt': False}
       [ack] server-rejected dig: ok=False ack=False signal=client disconnected before acknowledgement observed=None
       [ack] in-range dig: ok=False ack=False signal=client disconnected before acknowledgement observed=None
[FAIL] T57-interaction-ack-is-authoritative (26404ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 167, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'client disconnected before acknowledgement', 'digError': None, 'error': 'client disconnected before acknowledgement'}
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_stairs observed=None server_removed=False err=client disconnected before acknowledgement
         #2 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_stairs observed=None server_removed=False err=client disconnected before acknowledgement
         #3 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_stairs observed=None server_removed=False err=client disconnected before acknowledgement
         #4 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_stairs observed=None server_removed=False err=client disconnected before acknowledgement
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (70675ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 248, 'ok': False, 'ack': False, 'before': 'oak_stairs', 'observed': None, 'signal': 'client disconnected before acknowledgement', 'digError': None, 'error': 'client disconnected before acknowledgement'}, 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_stairs', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_stairs', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 3, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_stairs', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 4, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_stairs', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}], 'first_attempt': False}
[PASS] T34-payload-format-coexistence (48ms)
[PASS] T35-burst-no-loss-and-ordering (36246ms)
[PASS] T36-concurrent-actors-attribution (32578ms)
[PASS] T37-perf-counters-reconcile (569ms)
       queue depth at stop=0 peak=3374 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62727ms)
[PASS] T39-db-unavailable-spill-and-replay (160179ms)
[PASS] T40-worker-exception-spill-and-replay (84465ms)
[FAIL] T41-disk-full-fails-visibly (103541ms)
       capture must resume after the disk-full episode: {'id': 7, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': 'Event blockUpdate:(31012, -59, 1000) did not fire within timeout of 5000ms', 'error': 'Event blockUpdate:(31012, -59, 1000) did not fire within timeout of 5000ms'}
[FAIL] T42-sequence-monotonic-across-spill-replay (100632ms)
       post-replay place failed: {'id': 8, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': 'Event blockUpdate:(32012, -59, 1000) did not fire within timeout of 5000ms', 'error': 'Event blockUpdate:(32012, -59, 1000) did not fire within timeout of 5000ms'}
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 UNDO COMPLETED plan=1 applied=1 centre=True
       [resume] op=12 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32503, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (180680ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (17110ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87799 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (168474ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (80133ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (54104ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4109 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4109 overflow=0 in_flight=0
       [we] region holds 4606 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4606', 'TestBotB left the game', 'TestBotB joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4606 overflow=0 in_flight=0
       [flood] 13824 blocks in 182.3s; peak=4606 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (183757ms)
       T55 flood round 3: every acknowledged block must be durable: expected 4608, got 4610
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=6489 seq=6489 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=120433 seq=115930 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=13 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=6489 seq=6489 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=120433 seq=115930 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=6489 seq=6489 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=120433 seq=115930 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 4 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=6 skipped=11 plan=17
[PASS] T56-unsupported-recovery-is-refused (96269ms)
------------------------------------------------------------------------
46/52 passed, 6 failed, 0 not run in 1820.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
retrying failed tests: T30 T33 T41 T42 T55 T57
Chronicle real-server suite: 6 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [interaction] T30 door: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_door observed=air server_removed=False err=no server block_change packet
         #2 client_ok=False server_ack=False signal=no server block_change packet before=oak_door observed=air server_removed=False err=no server block_change packet
         #3 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
         #4 client_ok=False server_ack=False signal=no server block_change packet before=oak_door observed=air server_removed=False err=no server block_change packet
[FAIL] T30-multiblock-partner-capture (94407ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 157, 'ok': False, 'ack': False, 'before': 'oak_door', 'observed': 'air', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet'}, 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_door', 'client_observed': 'air', 'client_error': 'no server block_change packet', 'server_removed': False}, {'attempt': 2, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_door', 'client_observed': 'air', 'client_error': 'no server block_change packet', 'server_removed': False}, {'attempt': 3, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False}, {'attempt': 4, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_door', 'client_observed': 'air', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24970ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57445ms)
[PASS] T41-disk-full-fails-visibly (88251ms)
[PASS] T42-sequence-monotonic-across-spill-replay (90964ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3587 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3911 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4013 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.8s; peak=4013 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 2.362 us/event over 14064 samples
[PASS] T55-api-flood-backpressure (140294ms)
------------------------------------------------------------------------
5/6 passed, 1 failed, 0 not run in 496.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
```

## Plugin attachment

```
[09:45:12 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[09:45:15 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2472ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:45:23 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[09:45:25 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@58143276]
[09:45:25 INFO]: [WorldEdit] Default configuration file written: config.yml
[09:45:25 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:45:25 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[09:45:33 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:45:33 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[09:45:33 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[09:45:34 INFO]: [Chronicle] WorldEdit integration attached.
[09:45:34 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 700ms (backend=mysql, server-id=server-1, locale=en_US)
[09:48:09 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[09:48:12 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[09:49:48] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:04:22] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:06:01] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[10:06:21] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[10:07:46] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:09:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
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
[10:19:49] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:19:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:19:59] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:20:01] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:20:01] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:20:05] [RCON Client /127.0.0.1 #326/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[10:41:17] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[10:41:17] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[10:41:17] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[10:41:17] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[10:41:18] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 275004db-97ff-42e2-9615-bee7d2f8238c, mapped to Sheep['Sheep'/11, uuid='275004db-97ff-42e2-9615-bee7d2f8238c', l='ServerLevel[world]', x=31.49, y=-60.00, z=-23.08, cpos=[1, -2], tl=14403, v=true], can't add Sheep['Sheep'/12, uuid='275004db-97ff-42e2-9615-bee7d2f8238c', l='ServerLevel[world]', x=32.39, y=-60.00, z=-24.08, cpos=[2, -2], tl=13300, v=false]
[10:41:28] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 59ffba5f-d156-48f1-b864-139959f8c0ad, mapped to Sheep['Sheep'/21, uuid='59ffba5f-d156-48f1-b864-139959f8c0ad', l='ServerLevel[world]', x=-22.21, y=-60.00, z=-44.79, cpos=[-2, -3], tl=19762, v=true], can't add Sheep['Sheep'/325, uuid='59ffba5f-d156-48f1-b864-139959f8c0ad', l='ServerLevel[world]', x=-15.78, y=-60.00, z=-51.84, cpos=[-1, -4], tl=16888, v=false]
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 09:44 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12899ms)
[PASS] T02-block-break-capture (8880ms)
[PASS] T03-blockstate-fidelity (7666ms)
[PASS] T04-rollback-basic (10400ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11129ms)
[PASS] T52-conflict-skip-is-reported (18563ms)
[PASS] T08-container-transactions (5943ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16933ms)
[PASS] T11-sign-text (4452ms)
[PASS] T12-multiblock-door (3454ms)
[PASS] T13-integrity-verify (3075ms)
[PASS] T14-checkpoint-roundtrip (15955ms)
[PASS] T15-permission-separation (3295ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3611ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5171ms)
[PASS] T22-worldedit-integration (16208ms)
[PASS] T24-hash-chain-tamper-detection (9476ms)
[PASS] T25-overwrite-permission-gate (3796ms)
[PASS] T26-purge-safety (6071ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64022ms)
[PASS] T29-recovery-after-crash (17054ms)
[PASS] T32-undo-inventory-owner-not-requester (21710ms)
[PASS] T31-version-subcommand (94ms)
[FAIL] T30-multiblock-partner-capture (81384ms)
[FAIL] T57-interaction-ack-is-authoritative (26404ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (70675ms)
[PASS] T34-payload-format-coexistence (48ms)
[PASS] T35-burst-no-loss-and-ordering (36246ms)
[PASS] T36-concurrent-actors-attribution (32578ms)
[PASS] T37-perf-counters-reconcile (569ms)
[PASS] T38-shutdown-under-load-durability (62727ms)
[PASS] T39-db-unavailable-spill-and-replay (160179ms)
[PASS] T40-worker-exception-spill-and-replay (84465ms)
[FAIL] T41-disk-full-fails-visibly (103541ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (100632ms)
[PASS] T49-resume-after-crash (180680ms)
[PASS] T50-resume-idempotent (17110ms)
[PASS] T51-resume-refuses-conflict (168474ms)
[PASS] T53-unloaded-chunks-during-operation (80133ms)
[PASS] T54-concurrent-rollback-requests (54104ms)
[FAIL] T55-api-flood-backpressure (183757ms)
[PASS] T56-unsupported-recovery-is-refused (96269ms)
retrying failed tests: T30 T33 T41 T42 T55 T57
[FAIL] T30-multiblock-partner-capture (94407ms)
[PASS] T57-interaction-ack-is-authoritative (24970ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57445ms)
[PASS] T41-disk-full-fails-visibly (88251ms)
[PASS] T42-sequence-monotonic-across-spill-replay (90964ms)
[PASS] T55-api-flood-backpressure (140294ms)
```

## Machine-readable results

```json
{
  "total": 66,
  "passed": 65,
  "failed": [
    "T30-multiblock-partner-capture"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
