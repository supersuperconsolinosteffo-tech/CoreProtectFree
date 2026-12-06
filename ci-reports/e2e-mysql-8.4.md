# Database end-to-end world evidence

Run: 47684186614  Commit: f2f59b44efee8236f49372c806fa6d9e8bde172b
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12922ms)
[PASS] T02-block-break-capture (8957ms)
[PASS] T03-blockstate-fidelity (5950ms)
[PASS] T04-rollback-basic (10471ms)
[PASS] T05-restore-basic (6541ms)
[PASS] T07-conflict-skip-policy (11261ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18717ms)
[PASS] T08-container-transactions (5994ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17008ms)
[PASS] T11-sign-text (4551ms)
[PASS] T12-multiblock-door (3570ms)
[PASS] T13-integrity-verify (3067ms)
[PASS] T14-checkpoint-roundtrip (15946ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (35ms)
[PASS] T18-italian-locale-live (3606ms)
[PASS] T19-inventory-restore (2168ms)
[PASS] T21-multi-click-no-double-count (5259ms)
[PASS] T22-worldedit-integration (21986ms)
[PASS] T24-hash-chain-tamper-detection (9591ms)
[PASS] T25-overwrite-permission-gate (3795ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61642ms)
[PASS] T29-recovery-after-crash (17181ms)
[PASS] T32-undo-inventory-owner-not-requester (21814ms)
[PASS] T31-version-subcommand (81ms)
[PASS] T30-multiblock-partner-capture (14967ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25045ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47552ms)
       [interaction] T33 minecraft:oak_slab@342,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_slab observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=purpur_block mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 20}]
            clientPos={'x': 342.5, 'y': -59, 'z': 322.5} now={'x': -6.5, 'y': -60, 'z': 1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1796581475125, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581475176, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581475627, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581475677, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581476077, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581476127, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581476177, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581476629, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581476680, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581477380, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            non-finite movement values REPAIRED before send: 8 (each one would otherwise have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796581471488, 'dir': 'in', 'teleportId': 67, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581471488, 'dir': 'out', 'confirmId': 67}, {'atMs': 1796581475998, 'dir': 'in', 'teleportId': 68, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581475998, 'dir': 'out', 'confirmId': 68}, {'atMs': 1796581477078, 'dir': 'in', 'teleportId': 69, 'x': -6.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581477078, 'dir': 'out', 'confirmId': 69}]
            last moves: [{'atMs': 1796581487339, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581488339, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581489341, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581490341, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581491341, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_slab observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3001}]
            clientPos={'x': 342.5, 'y': -59, 'z': 322.5} now={'x': 342.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            non-finite movement values REPAIRED before send: 9 (each one would otherwise have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796581515810, 'dir': 'out', 'confirmId': 101}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (97707ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35850ms)
[PASS] T36-concurrent-actors-attribution (32512ms)
[PASS] T37-perf-counters-reconcile (533ms)
       queue depth at stop=0 peak=2955 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60351ms)
[PASS] T39-db-unavailable-spill-and-replay (158027ms)
[PASS] T40-worker-exception-spill-and-replay (82099ms)
[PASS] T41-disk-full-fails-visibly (94639ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91345ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (92867ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17098ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB was slain by Slime']
[PASS] T51-resume-refuses-conflict (93612ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77855ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', 'TestBot was slain by Slime']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57459ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4492 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4600 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4600 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.2s; peak=4600 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.974 us/event over 22072 samples
[PASS] T55-api-flood-backpressure (139595ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=6486 seq=6486 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112168 seq=107665 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: []
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=6486 seq=6486 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112168 seq=107665 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=0 client=0
[FAIL] T56-unsupported-recovery-is-refused (16136ms)
       the SERVER must hold exactly the four recorded items after one recovery: expected 4, got 0
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=23 total=116
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=75 total=191
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=57 total=248
[FAIL] T59-nonfinite-movement-never-teleported (200999ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1719.9s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T59
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T56-unsupported-recovery-is-refused (4871ms)
       precondition: the deposit must have emptied the owner's stack: expected 0, got 4
       [t59] dig 0: ok=True first_attempt=False non-finite values repaired=42 total=291
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=5 total=296
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=77 total=373
[FAIL] T59-nonfinite-movement-never-teleported (198116ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
0/2 passed, 2 failed, 0 not run in 203.0s (engine=mysql)
  [real-client] 0/2 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[18:17:26 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[18:17:28 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2294ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:35 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[18:17:38 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[18:17:38 INFO]: [WorldEdit] Default configuration file written: config.yml
[18:17:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:38 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[18:17:45 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:49 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[18:17:49 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[18:17:49 INFO]: [Chronicle] WorldEdit integration attached.
[18:17:49 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 3722ms (backend=mysql, server-id=server-1, locale=en_US)
[18:20:25 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:20:27 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[18:22:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:36:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:36:33] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[18:36:53] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[18:38:11] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:38:27] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[18:54:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:54:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:54:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:54:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:54:39] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:54:41] [RCON Client /127.0.0.1 #1057/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:54] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:54:40] [Server thread/INFO]: TestBot lost connection: Server closed
[18:54:40] [Server thread/INFO]: TestBotB lost connection: Server closed
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:03] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,611.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:14:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 18:17 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12922ms)
[PASS] T02-block-break-capture (8957ms)
[PASS] T03-blockstate-fidelity (5950ms)
[PASS] T04-rollback-basic (10471ms)
[PASS] T05-restore-basic (6541ms)
[PASS] T07-conflict-skip-policy (11261ms)
[PASS] T52-conflict-skip-is-reported (18717ms)
[PASS] T08-container-transactions (5994ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17008ms)
[PASS] T11-sign-text (4551ms)
[PASS] T12-multiblock-door (3570ms)
[PASS] T13-integrity-verify (3067ms)
[PASS] T14-checkpoint-roundtrip (15946ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (35ms)
[PASS] T18-italian-locale-live (3606ms)
[PASS] T19-inventory-restore (2168ms)
[PASS] T21-multi-click-no-double-count (5259ms)
[PASS] T22-worldedit-integration (21986ms)
[PASS] T24-hash-chain-tamper-detection (9591ms)
[PASS] T25-overwrite-permission-gate (3795ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61642ms)
[PASS] T29-recovery-after-crash (17181ms)
[PASS] T32-undo-inventory-owner-not-requester (21814ms)
[PASS] T31-version-subcommand (81ms)
[PASS] T30-multiblock-partner-capture (14967ms)
[PASS] T57-interaction-ack-is-authoritative (25045ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47552ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (97707ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35850ms)
[PASS] T36-concurrent-actors-attribution (32512ms)
[PASS] T37-perf-counters-reconcile (533ms)
[PASS] T38-shutdown-under-load-durability (60351ms)
[PASS] T39-db-unavailable-spill-and-replay (158027ms)
[PASS] T40-worker-exception-spill-and-replay (82099ms)
[PASS] T41-disk-full-fails-visibly (94639ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91345ms)
[PASS] T49-resume-after-crash (92867ms)
[PASS] T50-resume-idempotent (17098ms)
[PASS] T51-resume-refuses-conflict (93612ms)
[PASS] T53-unloaded-chunks-during-operation (77855ms)
[PASS] T54-concurrent-rollback-requests (57459ms)
[PASS] T55-api-flood-backpressure (139595ms)
[FAIL] T56-unsupported-recovery-is-refused (16136ms)
[FAIL] T59-nonfinite-movement-never-teleported (200999ms)
retrying failed tests: T56 T59
[FAIL] T56-unsupported-recovery-is-refused (4871ms)
[FAIL] T59-nonfinite-movement-never-teleported (198116ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T41-disk-full-fails-visibly#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run2",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
