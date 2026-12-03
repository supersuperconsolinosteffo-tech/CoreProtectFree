# Database end-to-end world evidence

Run: 47116587959  Commit: 2db1dd3b4bbce0850a0b126c8f7d3da8024a72a4
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 49 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (9844ms)
[PASS] T02-block-break-capture (2582ms)
[PASS] T03-blockstate-fidelity (4312ms)
[PASS] T04-rollback-basic (10393ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11103ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18471ms)
[PASS] T08-container-transactions (5910ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (16916ms)
[PASS] T11-sign-text (4461ms)
[PASS] T12-multiblock-door (3367ms)
[PASS] T13-integrity-verify (3060ms)
[PASS] T14-checkpoint-roundtrip (15929ms)
[PASS] T15-permission-separation (3264ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3582ms)
[PASS] T19-inventory-restore (2148ms)
[PASS] T21-multi-click-no-double-count (5167ms)
[PASS] T22-worldedit-integration (19429ms)
[PASS] T24-hash-chain-tamper-detection (9468ms)
[PASS] T25-overwrite-permission-gate (3769ms)
[PASS] T26-purge-safety (6051ms)
[PASS] T27-unbounded-query-refusal (2020ms)
[PASS] T28-crash-recovery (53402ms)
[PASS] T29-recovery-after-crash (10644ms)
[PASS] T32-undo-inventory-owner-not-requester (21374ms)
[PASS] T31-version-subcommand (59ms)
       [interaction] T30 door: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
            grounded(server)=True onGround(client)=True computedDigMs=4550 held=purpur_block mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4551}]
         #2 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
            grounded(server)=True onGround(client)=True computedDigMs=4550 held=purpur_block mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4551}]
         #3 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
            grounded(server)=True onGround(client)=True computedDigMs=4550 held=purpur_block mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4550}]
         #4 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
            grounded(server)=True onGround(client)=True computedDigMs=4550 held=purpur_block mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4550}]
[FAIL] T30-multiblock-partner-capture (62171ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 73, 'ok': False, 'ack': False, 'before': 'oak_door', 'observed': None, 'signal': 'client disconnected before acknowledgement', 'digError': None, 'trace': {'target': {'x': 372, 'y': -59, 'z': 372}, 'clientOnGround': True, 'clientPos': {'x': 372.5, 'y': -60, 'z': 374.5}, 'gameMode': 'survival', 'held': 'purpur_block', 'eyeInWater': False, 'computedDigMs': 4550, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4550}], 'elapsedMs': 4551, 'serverAck': False, 'serverObserved': None}, 'error': 'client disconnected before acknowledgement'}, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 4550, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4551}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 4550, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4551}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 4550, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4550}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 4550, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4550}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}], 'first_attempt': False}
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24813ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (46551ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56716ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (35653ms)
[PASS] T36-concurrent-actors-attribution (32398ms)
[PASS] T37-perf-counters-reconcile (493ms)
       queue depth at stop=0 peak=2900 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (53373ms)
[PASS] T39-db-unavailable-spill-and-replay (153148ms)
[PASS] T40-worker-exception-spill-and-replay (77465ms)
[PASS] T41-disk-full-fails-visibly (81492ms)
[PASS] T42-sequence-monotonic-across-spill-replay (83904ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBot joined the game', 'TestBotB joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (199979ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17076ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87808 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (142360ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76671ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58471ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4189 overflow=0 in_flight=0
       [we] region holds 10752 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 10752', 'TestBot joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=5640 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=5640 overflow=0 in_flight=0
       [flood] 13824 blocks in 181.7s; peak=5640 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.749 us/event over 27456 samples
[PASS] T55-api-flood-backpressure (189393ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5630 seq=5630 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119762 seq=115259 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5630 seq=5630 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119762 seq=115259 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5630 seq=5630 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119762 seq=115259 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 15 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=16 skipped=7 plan=23
[PASS] T56-unsupported-recovery-is-refused (105252ms)
------------------------------------------------------------------------
52/53 passed, 1 failed, 0 not run in 1750.7s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/35 passed, 1 failed, 0 not run
    failed: T30-multiblock-partner-capture
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T30
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (14906ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 14.9s (engine=mysql)
  [real-client] 1/1 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:36:57 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:36:59 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1595ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:37:04 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:37:06 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[13:37:06 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:37:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:37:06 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:37:11 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:37:11 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[13:37:11 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:37:12 INFO]: [Chronicle] WorldEdit integration attached.
[13:37:12 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 688ms (backend=mysql, server-id=server-1, locale=en_US)
[13:39:35 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:39:37 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:41:07] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:54:30] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:56:40] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[13:57:00] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[13:58:07] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:59:23] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[14:10:39] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:10:41] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:10:41] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:10:48] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:10:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:10:51] [RCON Client /127.0.0.1 #370/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:36:43] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[14:36:43] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[14:36:43] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[14:36:43] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 13:36 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (9844ms)
[PASS] T02-block-break-capture (2582ms)
[PASS] T03-blockstate-fidelity (4312ms)
[PASS] T04-rollback-basic (10393ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11103ms)
[PASS] T52-conflict-skip-is-reported (18471ms)
[PASS] T08-container-transactions (5910ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (16916ms)
[PASS] T11-sign-text (4461ms)
[PASS] T12-multiblock-door (3367ms)
[PASS] T13-integrity-verify (3060ms)
[PASS] T14-checkpoint-roundtrip (15929ms)
[PASS] T15-permission-separation (3264ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3582ms)
[PASS] T19-inventory-restore (2148ms)
[PASS] T21-multi-click-no-double-count (5167ms)
[PASS] T22-worldedit-integration (19429ms)
[PASS] T24-hash-chain-tamper-detection (9468ms)
[PASS] T25-overwrite-permission-gate (3769ms)
[PASS] T26-purge-safety (6051ms)
[PASS] T27-unbounded-query-refusal (2020ms)
[PASS] T28-crash-recovery (53402ms)
[PASS] T29-recovery-after-crash (10644ms)
[PASS] T32-undo-inventory-owner-not-requester (21374ms)
[PASS] T31-version-subcommand (59ms)
[FAIL] T30-multiblock-partner-capture (62171ms)
[PASS] T57-interaction-ack-is-authoritative (24813ms)
[PASS] T58-dig-after-teleport-is-acknowledged (46551ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56716ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (35653ms)
[PASS] T36-concurrent-actors-attribution (32398ms)
[PASS] T37-perf-counters-reconcile (493ms)
[PASS] T38-shutdown-under-load-durability (53373ms)
[PASS] T39-db-unavailable-spill-and-replay (153148ms)
[PASS] T40-worker-exception-spill-and-replay (77465ms)
[PASS] T41-disk-full-fails-visibly (81492ms)
[PASS] T42-sequence-monotonic-across-spill-replay (83904ms)
[PASS] T49-resume-after-crash (199979ms)
[PASS] T50-resume-idempotent (17076ms)
[PASS] T51-resume-refuses-conflict (142360ms)
[PASS] T53-unloaded-chunks-during-operation (76671ms)
[PASS] T54-concurrent-rollback-requests (58471ms)
[PASS] T55-api-flood-backpressure (189393ms)
[PASS] T56-unsupported-recovery-is-refused (105252ms)
retrying failed tests: T30
[PASS] T30-multiblock-partner-capture (14906ms)
```

## Machine-readable results

```json
{
  "total": 70,
  "passed": 62,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T41-disk-full-fails-visibly#run3",
    "T42-sequence-monotonic-across-spill-replay#run3",
    "T56-unsupported-recovery-is-refused#run2",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
