# Database end-to-end world evidence

Run: 47700878477  Commit: 841c10eaf620e0d12c975d9d4294c07f732d882d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12775ms)
[PASS] T02-block-break-capture (5879ms)
[PASS] T03-blockstate-fidelity (3370ms)
[PASS] T04-rollback-basic (9414ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10161ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16881ms)
[PASS] T08-container-transactions (6292ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15955ms)
[PASS] T11-sign-text (3467ms)
[PASS] T12-multiblock-door (3471ms)
[PASS] T13-integrity-verify (3058ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3593ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4179ms)
[PASS] T22-worldedit-integration (21233ms)
[PASS] T24-hash-chain-tamper-detection (9550ms)
[PASS] T25-overwrite-permission-gate (3792ms)
[PASS] T26-purge-safety (6056ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (56719ms)
[PASS] T29-recovery-after-crash (17070ms)
[PASS] T32-undo-inventory-owner-not-requester (27774ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (14829ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24982ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47301ms)
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1796591454957, 'dir': 'in', 'teleportId': 55, 'x': 340.5, 'y': -59, 'z': 324.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591454957, 'dir': 'out', 'confirmId': 55}, {'atMs': 1796591458352, 'dir': 'in', 'teleportId': 56, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591458352, 'dir': 'out', 'confirmId': 56}, {'atMs': 1796591463751, 'dir': 'in', 'teleportId': 57, 'x': 1.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591463751, 'dir': 'out', 'confirmId': 57}]
            last moves: [{'atMs': 1796591469284, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796591470288, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1796591471294, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1006}, {'atMs': 1796591472296, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796591473300, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 2.5, 'y': -60, 'z': 5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1796591491031, 'dir': 'in', 'teleportId': 193, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591491031, 'dir': 'out', 'confirmId': 193}, {'atMs': 1796591491032, 'dir': 'in', 'teleportId': 194, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591491032, 'dir': 'out', 'confirmId': 194}, {'atMs': 1796591497840, 'dir': 'in', 'teleportId': 195, 'x': 2.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591497841, 'dir': 'out', 'confirmId': 195}]
            last moves: [{'atMs': 1796591502360, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1796591503364, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1796591504367, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796591505370, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796591506379, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1009}]
         #3 client_ok=True server_ack=True signal=server block_change before=oak_stairs observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3001}]
            clientPos={'x': 340.5, 'y': -59, 'z': 322.5} now={'x': 340.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1796591523732, 'dir': 'out', 'confirmId': 281}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (123674ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35760ms)
[PASS] T36-concurrent-actors-attribution (32454ms)
[PASS] T37-perf-counters-reconcile (520ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57747ms)
[PASS] T39-db-unavailable-spill-and-replay (155764ms)
[PASS] T40-worker-exception-spill-and-replay (79517ms)
[PASS] T41-disk-full-fails-visibly (83356ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84271ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (92667ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17087ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #16 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (89129ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76096ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51173ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4556 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4556 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.1s; peak=4556 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.886 us/event over 21881 samples
[PASS] T55-api-flood-backpressure (139406ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (50399ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (153087ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1680.0s (engine=mysql)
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
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 48, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 52, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 56, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50306ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48104ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 98.4s (engine=mysql)
  [real-client] 1/2 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[21:04:13 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:04:15 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1827ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:04:21 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:04:23 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@60d478ca]
[21:04:23 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:04:23 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:04:23 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:04:29 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:04:30 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[21:04:30 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[21:04:30 INFO]: [Chronicle] WorldEdit integration attached.
[21:04:30 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 728ms (backend=mysql, server-id=server-1, locale=en_US)
[21:06:53 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:06:56 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:08:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:22:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:23:00] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:23:20] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:24:33] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:24:49] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[21:38:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:38:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:38:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:39:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:39:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:39:06] [RCON Client /127.0.0.1 #884/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
```


## Server-side disconnects and movement diagnostics

```
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:38:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:05] [Server thread/INFO]: TestBotB lost connection: Server closed
[21:39:05] [Server thread/INFO]: TestBot lost connection: Server closed
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[21:59:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 21:03 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12775ms)
[PASS] T02-block-break-capture (5879ms)
[PASS] T03-blockstate-fidelity (3370ms)
[PASS] T04-rollback-basic (9414ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10161ms)
[PASS] T52-conflict-skip-is-reported (16881ms)
[PASS] T08-container-transactions (6292ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15955ms)
[PASS] T11-sign-text (3467ms)
[PASS] T12-multiblock-door (3471ms)
[PASS] T13-integrity-verify (3058ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3593ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4179ms)
[PASS] T22-worldedit-integration (21233ms)
[PASS] T24-hash-chain-tamper-detection (9550ms)
[PASS] T25-overwrite-permission-gate (3792ms)
[PASS] T26-purge-safety (6056ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (56719ms)
[PASS] T29-recovery-after-crash (17070ms)
[PASS] T32-undo-inventory-owner-not-requester (27774ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (14829ms)
[PASS] T57-interaction-ack-is-authoritative (24982ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47301ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (123674ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35760ms)
[PASS] T36-concurrent-actors-attribution (32454ms)
[PASS] T37-perf-counters-reconcile (520ms)
[PASS] T38-shutdown-under-load-durability (57747ms)
[PASS] T39-db-unavailable-spill-and-replay (155764ms)
[PASS] T40-worker-exception-spill-and-replay (79517ms)
[PASS] T41-disk-full-fails-visibly (83356ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84271ms)
[PASS] T49-resume-after-crash (92667ms)
[PASS] T50-resume-idempotent (17087ms)
[PASS] T51-resume-refuses-conflict (89129ms)
[PASS] T53-unloaded-chunks-during-operation (76096ms)
[PASS] T54-concurrent-rollback-requests (51173ms)
[PASS] T55-api-flood-backpressure (139406ms)
[FAIL] T56-unsupported-recovery-is-refused (50399ms)
[FAIL] T59-nonfinite-movement-never-teleported (153087ms)
retrying failed tests: T56 T59
[FAIL] T56-unsupported-recovery-is-refused (50306ms)
[PASS] T59-nonfinite-movement-never-teleported (48104ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 65,
  "failed": [
    "T42-sequence-monotonic-across-spill-replay#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
