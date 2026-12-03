# Database end-to-end world evidence

Run: 47066273767  Commit: acfe28cb96f3d25a2f803f232b8fff257a322609
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 48 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12861ms)
[PASS] T02-block-break-capture (2574ms)
[PASS] T03-blockstate-fidelity (4322ms)
[PASS] T04-rollback-basic (10423ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11135ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18999ms)
[PASS] T08-container-transactions (5968ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (16884ms)
[PASS] T11-sign-text (4464ms)
[PASS] T12-multiblock-door (3396ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15944ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3619ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (5185ms)
[PASS] T22-worldedit-integration (17709ms)
[PASS] T24-hash-chain-tamper-detection (9426ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (62312ms)
[PASS] T29-recovery-after-crash (10767ms)
[PASS] T32-undo-inventory-owner-not-requester (21409ms)
[PASS] T31-version-subcommand (85ms)
[PASS] T30-multiblock-partner-capture (16591ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24931ms)
       [interaction] T33 minecraft:oak_stairs@350,-59,320: 1 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_stairs observed=oak_stairs server_removed=False err=no server block_change packet
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (59092ms)
       dig failed at 350,-59,320: {'id': 87, 'ok': False, 'ack': False, 'before': 'oak_stairs', 'observed': 'oak_stairs', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet', 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_stairs', 'client_observed': 'oak_stairs', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
[PASS] T34-payload-format-coexistence (38ms)
[FAIL] T35-burst-no-loss-and-ordering (21561ms)
       //set failed: ['TestBot joined the game', 'TestBot was slain by Slime', 'TestBot joined the game']
[PASS] T36-concurrent-actors-attribution (32516ms)
[PASS] T37-perf-counters-reconcile (544ms)
       queue depth at stop=0 peak=2966 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62476ms)
[PASS] T39-db-unavailable-spill-and-replay (160092ms)
[PASS] T40-worker-exception-spill-and-replay (84408ms)
       [we] region holds 255 of 256 after attempt 1; completing the fixture before asserting: ['Counted: 255']
[PASS] T41-disk-full-fails-visibly (132096ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92870ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32507, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (151536ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17119ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87803 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (178324ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77066ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58476ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [we] region holds 1920 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 1920', 'TestBotB joined the game', 'TestBot joined the game']
       [we] //set gave no completion reply (attempt 2/3): ['TestBot joined the game', 'TestBot joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] 13824 blocks in 207.9s; peak=4108 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.945 us/event over 28185 samples
[PASS] T55-api-flood-backpressure (209398ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5918 seq=5918 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111644 seq=107141 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5918 seq=5918 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111644 seq=107141 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: []
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5918 seq=5918 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111644 seq=107141 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (84438ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
------------------------------------------------------------------------
48/51 passed, 3 failed, 0 not run in 1728.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T33 T35 T56
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 1 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_stairs observed=oak_stairs server_removed=False err=no server block_change packet
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (29519ms)
       dig failed at 340,-59,320: {'id': 82, 'ok': False, 'ack': False, 'before': 'oak_stairs', 'observed': 'oak_stairs', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet', 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_stairs', 'client_observed': 'oak_stairs', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
[PASS] T35-burst-no-loss-and-ordering (24415ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5918 seq=5918 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111644 seq=107141 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         id=120292 seq=115789 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5918 seq=5918 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111644 seq=107141 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         id=120292 seq=115789 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=5918 seq=5918 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111644 seq=107141 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         id=120292 seq=115789 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 6 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=23 applied=10 skipped=10 plan=20
[PASS] T56-unsupported-recovery-is-refused (109574ms)
------------------------------------------------------------------------
3/4 passed, 1 failed, 0 not run in 163.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
```

## Plugin attachment

```
[08:30:55 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[08:30:57 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2218ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[08:31:05 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[08:31:09 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@6bbc9ba1]
[08:31:09 INFO]: [WorldEdit] Default configuration file written: config.yml
[08:31:09 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[08:31:09 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[08:31:17 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[08:31:18 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[08:31:18 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[08:31:18 INFO]: [Chronicle] WorldEdit integration attached.
[08:31:18 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 934ms (backend=mysql, server-id=server-1, locale=en_US)
[08:33:45 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[08:33:48 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[08:35:25] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:48:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:49:48] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[08:50:08] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[08:51:29] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:53:07] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[09:05:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:05:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:05:37] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:05:39] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:05:40] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:05:42] [RCON Client /127.0.0.1 #349/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[09:22:04] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[09:22:04] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[09:22:04] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[09:22:04] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[09:22:09] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 84fc195b-db14-429e-85b8-4221dcdcdbc4, mapped to Chicken['Chicken'/200, uuid='84fc195b-db14-429e-85b8-4221dcdcdbc4', l='ServerLevel[world]', x=28032.50, y=-60.00, z=1044.89, cpos=[1752, 65], tl=34581, v=true], can't add Chicken['Chicken'/202, uuid='84fc195b-db14-429e-85b8-4221dcdcdbc4', l='ServerLevel[world]', x=28028.79, y=-60.00, z=1036.88, cpos=[1751, 64], tl=35849, v=false]
[09:22:09] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 1f1d4fba-4e17-489c-835e-54e352437408, mapped to Sheep['Sheep'/219, uuid='1f1d4fba-4e17-489c-835e-54e352437408', l='ServerLevel[world]', x=26061.35, y=-60.00, z=1018.63, cpos=[1628, 63], tl=9731, v=true], can't add Sheep['Sheep'/222, uuid='1f1d4fba-4e17-489c-835e-54e352437408', l='ServerLevel[world]', x=26064.06, y=-60.00, z=1020.11, cpos=[1629, 63], tl=9891, v=false]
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
[PASS] T01-block-place-capture (12861ms)
[PASS] T02-block-break-capture (2574ms)
[PASS] T03-blockstate-fidelity (4322ms)
[PASS] T04-rollback-basic (10423ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11135ms)
[PASS] T52-conflict-skip-is-reported (18999ms)
[PASS] T08-container-transactions (5968ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (16884ms)
[PASS] T11-sign-text (4464ms)
[PASS] T12-multiblock-door (3396ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15944ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3619ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (5185ms)
[PASS] T22-worldedit-integration (17709ms)
[PASS] T24-hash-chain-tamper-detection (9426ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (62312ms)
[PASS] T29-recovery-after-crash (10767ms)
[PASS] T32-undo-inventory-owner-not-requester (21409ms)
[PASS] T31-version-subcommand (85ms)
[PASS] T30-multiblock-partner-capture (16591ms)
[PASS] T57-interaction-ack-is-authoritative (24931ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (59092ms)
[PASS] T34-payload-format-coexistence (38ms)
[FAIL] T35-burst-no-loss-and-ordering (21561ms)
[PASS] T36-concurrent-actors-attribution (32516ms)
[PASS] T37-perf-counters-reconcile (544ms)
[PASS] T38-shutdown-under-load-durability (62476ms)
[PASS] T39-db-unavailable-spill-and-replay (160092ms)
[PASS] T40-worker-exception-spill-and-replay (84408ms)
[PASS] T41-disk-full-fails-visibly (132096ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92870ms)
[PASS] T49-resume-after-crash (151536ms)
[PASS] T50-resume-idempotent (17119ms)
[PASS] T51-resume-refuses-conflict (178324ms)
[PASS] T53-unloaded-chunks-during-operation (77066ms)
[PASS] T54-concurrent-rollback-requests (58476ms)
[PASS] T55-api-flood-backpressure (209398ms)
[FAIL] T56-unsupported-recovery-is-refused (84438ms)
retrying failed tests: T33 T35 T56
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (29519ms)
[PASS] T35-burst-no-loss-and-ordering (24415ms)
[PASS] T56-unsupported-recovery-is-refused (109574ms)
```

## Machine-readable results

```json
{
  "total": 66,
  "passed": 60,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T42-sequence-monotonic-across-spill-replay#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
