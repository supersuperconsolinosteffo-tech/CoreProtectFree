# Database end-to-end world evidence

Run: 47707646530  Commit: c9fd462b6e5bc7a025244f227ac291477fde380f
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5359ms)
[PASS] T02-block-break-capture (2579ms)
[PASS] T03-blockstate-fidelity (3345ms)
[PASS] T04-rollback-basic (9442ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10164ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16914ms)
[PASS] T08-container-transactions (6282ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15920ms)
[PASS] T11-sign-text (3499ms)
[PASS] T12-multiblock-door (3466ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15914ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3583ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (4174ms)
[PASS] T22-worldedit-integration (17154ms)
[PASS] T24-hash-chain-tamper-detection (9521ms)
[PASS] T25-overwrite-permission-gate (3769ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (56086ms)
[PASS] T29-recovery-after-crash (16064ms)
[FAIL] T32-undo-inventory-owner-not-requester (35814ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (61ms)
[PASS] T30-multiblock-partner-capture (14752ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24947ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47051ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57607ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35705ms)
[PASS] T36-concurrent-actors-attribution (32429ms)
[PASS] T37-perf-counters-reconcile (500ms)
       queue depth at stop=0 peak=3418 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55566ms)
[PASS] T39-db-unavailable-spill-and-replay (153032ms)
[PASS] T40-worker-exception-spill-and-replay (77476ms)
[PASS] T41-disk-full-fails-visibly (82364ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82166ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (91150ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17085ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (82296ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75768ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51372ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=4108 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.895 us/event over 21959 samples
[PASS] T55-api-flood-backpressure (139804ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (50242ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48025ms)
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1481.6s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T32-undo-inventory-owner-not-requester T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T32 T56
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T32-undo-inventory-owner-not-requester (22113ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 54, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(111146, 3, 16), (111237, 4, -4), (111245, 4, -4), (111248, 3, 4), (111251, 4, -4), (111253, 3, 4), (111414, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 6
         id=5574 seq=5574 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111236 seq=106733 action=remove amount=-4 slot=0 reverted=0 journal=[{'op': 21, 'applied': 0}] claim=[]
         id=111244 seq=106741 action=remove amount=-4 slot=0 reverted=0 journal=[{'op': 21, 'applied': 0}] claim=[]
         id=111250 seq=106747 action=remove amount=-4 slot=0 reverted=0 journal=[{'op': 21, 'applied': 0}] claim=[]
         id=111402 seq=106899 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}, {'op': 22, 'applied': 1}] claim=[]
         id=111413 seq=106910 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=22 UNDO COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=3 conflicts=3 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (72135ms)
       the first inventory recovery must create an operation; nothing was journalled
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 94.2s (engine=mysql)
  [real-client] 1/2 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[22:08:16 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:08:18 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1890ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:08:24 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:08:26 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[22:08:26 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:08:26 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:08:26 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:08:31 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:08:32 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[22:08:32 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:08:32 INFO]: [Chronicle] WorldEdit integration attached.
[22:08:32 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 553ms (backend=mysql, server-id=server-1, locale=en_US)
[22:10:44 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:10:46 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:12:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:25:18] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:25:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:25:55] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:27:02] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:27:17] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[22:38:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:38:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:38:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:38:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:38:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:38:26] [RCON Client /127.0.0.1 #488/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:37:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[22:38:25] [Server thread/INFO]: TestBot lost connection: Server closed
[22:38:25] [Server thread/INFO]: TestBotB lost connection: Server closed
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[22:58:27] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 22:08 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5359ms)
[PASS] T02-block-break-capture (2579ms)
[PASS] T03-blockstate-fidelity (3345ms)
[PASS] T04-rollback-basic (9442ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10164ms)
[PASS] T52-conflict-skip-is-reported (16914ms)
[PASS] T08-container-transactions (6282ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15920ms)
[PASS] T11-sign-text (3499ms)
[PASS] T12-multiblock-door (3466ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15914ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3583ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (4174ms)
[PASS] T22-worldedit-integration (17154ms)
[PASS] T24-hash-chain-tamper-detection (9521ms)
[PASS] T25-overwrite-permission-gate (3769ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (56086ms)
[PASS] T29-recovery-after-crash (16064ms)
[FAIL] T32-undo-inventory-owner-not-requester (35814ms)
[PASS] T31-version-subcommand (61ms)
[PASS] T30-multiblock-partner-capture (14752ms)
[PASS] T57-interaction-ack-is-authoritative (24947ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47051ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57607ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35705ms)
[PASS] T36-concurrent-actors-attribution (32429ms)
[PASS] T37-perf-counters-reconcile (500ms)
[PASS] T38-shutdown-under-load-durability (55566ms)
[PASS] T39-db-unavailable-spill-and-replay (153032ms)
[PASS] T40-worker-exception-spill-and-replay (77476ms)
[PASS] T41-disk-full-fails-visibly (82364ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82166ms)
[PASS] T49-resume-after-crash (91150ms)
[PASS] T50-resume-idempotent (17085ms)
[PASS] T51-resume-refuses-conflict (82296ms)
[PASS] T53-unloaded-chunks-during-operation (75768ms)
[PASS] T54-concurrent-rollback-requests (51372ms)
[PASS] T55-api-flood-backpressure (139804ms)
[FAIL] T56-unsupported-recovery-is-refused (50242ms)
[PASS] T59-nonfinite-movement-never-teleported (48025ms)
retrying failed tests: T32 T56
[PASS] T32-undo-inventory-owner-not-requester (22113ms)
[FAIL] T56-unsupported-recovery-is-refused (72135ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 68,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
