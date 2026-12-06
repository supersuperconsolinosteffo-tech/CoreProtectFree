# Database end-to-end world evidence

Run: 47707646530  Commit: c9fd462b6e5bc7a025244f227ac291477fde380f
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5661ms)
[PASS] T02-block-break-capture (2654ms)
[PASS] T03-blockstate-fidelity (3411ms)
[PASS] T04-rollback-basic (9463ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (10219ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17718ms)
[PASS] T08-container-transactions (6305ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (15988ms)
[PASS] T11-sign-text (3542ms)
[PASS] T12-multiblock-door (3543ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3285ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3616ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (4197ms)
[PASS] T22-worldedit-integration (17973ms)
[PASS] T24-hash-chain-tamper-detection (9562ms)
[PASS] T25-overwrite-permission-gate (3784ms)
[PASS] T26-purge-safety (6064ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (63827ms)
[PASS] T29-recovery-after-crash (9951ms)
[PASS] T32-undo-inventory-owner-not-requester (21533ms)
[PASS] T31-version-subcommand (87ms)
[PASS] T30-multiblock-partner-capture (14925ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25054ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47750ms)
       [interaction] T33 minecraft:repeater@344,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -1.5, 'y': -60, 'z': -8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1796595287371, 'dir': 'in', 'teleportId': 54, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595287371, 'dir': 'out', 'confirmId': 54}, {'atMs': 1796595291898, 'dir': 'in', 'teleportId': 55, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595291898, 'dir': 'out', 'confirmId': 55}, {'atMs': 1796595292872, 'dir': 'in', 'teleportId': 56, 'x': -1.5, 'y': -60, 'z': -8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595292872, 'dir': 'out', 'confirmId': 56}]
            last moves: [{'atMs': 1796595302417, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796595303418, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796595304418, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796595305421, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796595306421, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=True server_ack=True signal=server block_change before=repeater observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=0 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 2}]
            clientPos={'x': 344.5, 'y': -59, 'z': 322.5} now={'x': 344.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1796595324760, 'dir': 'out', 'confirmId': 202}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90784ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35895ms)
[PASS] T36-concurrent-actors-attribution (32547ms)
[PASS] T37-perf-counters-reconcile (530ms)
       queue depth at stop=0 peak=2952 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62274ms)
[PASS] T39-db-unavailable-spill-and-replay (160138ms)
[PASS] T40-worker-exception-spill-and-replay (84043ms)
[PASS] T41-disk-full-fails-visibly (88459ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89481ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=27648 applied=256 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (101522ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17099ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (95948ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77921ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58572ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4067 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.3s; peak=4108 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.966 us/event over 21802 samples
[PASS] T55-api-flood-backpressure (139703ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 303}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50862ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (193557ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1719.3s (engine=mysql)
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
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 48, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 52, 'ok': True, 'ms': 300}
       [fixture] give reply=['Gave 4 [Amethyst Shard] to TestBotB', 'TestBotB was slain by Zombie'] held=0
[FAIL] T56-unsupported-recovery-is-refused (35178ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (81103ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
0/2 passed, 2 failed, 0 not run in 116.3s (engine=mysql)
  [real-client] 0/2 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[22:08:09 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:08:11 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2426ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:08:20 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:08:22 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[22:08:22 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:08:22 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:08:22 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:08:31 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:08:32 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[22:08:32 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:08:32 INFO]: [Chronicle] WorldEdit integration attached.
[22:08:32 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1402ms (backend=mysql, server-id=server-1, locale=en_US)
[22:10:46 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:10:49 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:12:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:26:28] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:26:44] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:27:05] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:28:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:28:40] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[22:42:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:42:53] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:42:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:42:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:42:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[22:42:57] [RCON Client /127.0.0.1 #801/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:03] [Server thread/WARN]: TestBot moved too quickly! -408.0,-41.0,-602.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
```


## Server-side disconnects and movement diagnostics

```
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:39:58] [Server thread/WARN]: TestBot moved too quickly! 306.0,1.0,328.0
[22:40:23] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[22:40:23] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[22:40:23] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[22:40:23] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[22:40:23] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:41:11] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:10] [Server thread/WARN]: TestBot moved too quickly! 30990.0,4.0,1018.0
[22:42:56] [Server thread/INFO]: TestBotB lost connection: Server closed
[22:42:56] [Server thread/INFO]: TestBot lost connection: Server closed
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:02:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:02] [Server thread/WARN]: TestBot moved too quickly! 408.0,41.0,602.0
[23:03:03] [Server thread/WARN]: TestBot moved too quickly! -408.0,-41.0,-602.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
[23:03:04] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.337245859261582,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 22:07 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5661ms)
[PASS] T02-block-break-capture (2654ms)
[PASS] T03-blockstate-fidelity (3411ms)
[PASS] T04-rollback-basic (9463ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (10219ms)
[PASS] T52-conflict-skip-is-reported (17718ms)
[PASS] T08-container-transactions (6305ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (15988ms)
[PASS] T11-sign-text (3542ms)
[PASS] T12-multiblock-door (3543ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3285ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3616ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (4197ms)
[PASS] T22-worldedit-integration (17973ms)
[PASS] T24-hash-chain-tamper-detection (9562ms)
[PASS] T25-overwrite-permission-gate (3784ms)
[PASS] T26-purge-safety (6064ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (63827ms)
[PASS] T29-recovery-after-crash (9951ms)
[PASS] T32-undo-inventory-owner-not-requester (21533ms)
[PASS] T31-version-subcommand (87ms)
[PASS] T30-multiblock-partner-capture (14925ms)
[PASS] T57-interaction-ack-is-authoritative (25054ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47750ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90784ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35895ms)
[PASS] T36-concurrent-actors-attribution (32547ms)
[PASS] T37-perf-counters-reconcile (530ms)
[PASS] T38-shutdown-under-load-durability (62274ms)
[PASS] T39-db-unavailable-spill-and-replay (160138ms)
[PASS] T40-worker-exception-spill-and-replay (84043ms)
[PASS] T41-disk-full-fails-visibly (88459ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89481ms)
[PASS] T49-resume-after-crash (101522ms)
[PASS] T50-resume-idempotent (17099ms)
[PASS] T51-resume-refuses-conflict (95948ms)
[PASS] T53-unloaded-chunks-during-operation (77921ms)
[PASS] T54-concurrent-rollback-requests (58572ms)
[PASS] T55-api-flood-backpressure (139703ms)
[FAIL] T56-unsupported-recovery-is-refused (50862ms)
[FAIL] T59-nonfinite-movement-never-teleported (193557ms)
retrying failed tests: T56 T59
[FAIL] T56-unsupported-recovery-is-refused (35178ms)
[FAIL] T59-nonfinite-movement-never-teleported (81103ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 66,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T42-sequence-monotonic-across-spill-replay#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
