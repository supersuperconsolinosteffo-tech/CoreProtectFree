## Provenance

```
commit=481d4c581ee5424d647abf887d27d5c16524d9cf
run_id=50502977601
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-19T16:00:36Z
```
# Database end-to-end world evidence

Run: 50502977601  Commit: 481d4c581ee5424d647abf887d27d5c16524d9cf
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12141ms)
[PASS] T02-block-break-capture (8961ms)
[PASS] T03-blockstate-fidelity (7197ms)
[PASS] T04-rollback-basic (9503ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (10268ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17005ms)
[PASS] T08-container-transactions (6313ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16002ms)
[PASS] T11-sign-text (3557ms)
[PASS] T12-multiblock-door (3545ms)
[PASS] T13-integrity-verify (3067ms)
[PASS] T14-checkpoint-roundtrip (15949ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2170ms)
[PASS] T21-multi-click-no-double-count (4208ms)
[PASS] T22-worldedit-integration (20482ms)
[PASS] T24-hash-chain-tamper-detection (9589ms)
[PASS] T25-overwrite-permission-gate (3794ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64333ms)
[PASS] T29-recovery-after-crash (16228ms)
[PASS] T32-undo-inventory-owner-not-requester (24093ms)
[PASS] T31-version-subcommand (93ms)
[PASS] T30-multiblock-partner-capture (16314ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25081ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47704ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58134ms)
[PASS] T34-payload-format-coexistence (41ms)
[PASS] T35-burst-no-loss-and-ordering (35935ms)
[PASS] T36-concurrent-actors-attribution (32596ms)
[PASS] T37-perf-counters-reconcile (544ms)
       queue depth at stop=0 peak=2866 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62493ms)
[PASS] T39-db-unavailable-spill-and-replay (160050ms)
[PASS] T40-worker-exception-spill-and-replay (86697ms)
[PASS] T41-disk-full-fails-visibly (89465ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91976ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (104870ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17111ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (98961ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (83540ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58574ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4109 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4109 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4109 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=4109 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.990 us/event over 26734 samples
[PASS] T55-api-flood-backpressure (146072ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(121595, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5796 seq=5796 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121594 seq=117398 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #121595 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 121595, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #121595 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 121595, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 300}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
[PASS] T56-unsupported-recovery-is-refused (86754ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48326ms)
------------------------------------------------------------------------
55/55 passed, 0 failed, 0 not run in 1631.4s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 36/36 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (55 total recorded)
```

## Plugin attachment

```
[15:10:11 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[15:10:13 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 2408ms.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[15:10:22 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[15:10:24 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@2bab607f]
[15:10:24 INFO]: [WorldEdit] Default configuration file written: config.yml
[15:10:24 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[15:10:24 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[15:10:33 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[15:10:33 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[15:10:33 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[15:10:34 INFO]: [Chronicle] WorldEdit integration attached.
[15:10:34 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 749ms (backend=mysql, server-id=server-1, locale=en_US)
[15:13:04 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[15:13:06 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[15:14:47] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:28:35] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:28:52] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:29:12] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:30:36] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:30:51] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[15:41:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:41:05] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:41:09] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:41:12] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:41:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:41:26] [RCON Client /127.0.0.1 #404/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[15:58:12] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[15:58:12] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[15:58:12] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[15:58:12] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[15:58:25] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 8347aabb-0683-4324-8295-0139be0cf0b0, mapped to Chicken['Chicken'/136, uuid='8347aabb-0683-4324-8295-0139be0cf0b0', l='ServerLevel[world]', x=72024.88, y=-60.00, z=72028.35, cpos=[4501, 4501], tl=18922, v=true], can't add Chicken['Chicken'/139, uuid='8347aabb-0683-4324-8295-0139be0cf0b0', l='ServerLevel[world]', x=72023.07, y=-60.00, z=72032.07, cpos=[4501, 4502], tl=20030, v=false]
[15:58:30] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[16:00:08] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:00:08] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:00:08] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:00:08] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:40:39] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:41:25] [Server thread/INFO]: TestBot lost connection: Server closed
[15:41:25] [Server thread/INFO]: TestBotB lost connection: Server closed
[15:58:30] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[15:59:44] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[16:00:08] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:00:08] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:00:08] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:00:08] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:00:09] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 19 15:09 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12141ms)
[PASS] T02-block-break-capture (8961ms)
[PASS] T03-blockstate-fidelity (7197ms)
[PASS] T04-rollback-basic (9503ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (10268ms)
[PASS] T52-conflict-skip-is-reported (17005ms)
[PASS] T08-container-transactions (6313ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16002ms)
[PASS] T11-sign-text (3557ms)
[PASS] T12-multiblock-door (3545ms)
[PASS] T13-integrity-verify (3067ms)
[PASS] T14-checkpoint-roundtrip (15949ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2170ms)
[PASS] T21-multi-click-no-double-count (4208ms)
[PASS] T22-worldedit-integration (20482ms)
[PASS] T24-hash-chain-tamper-detection (9589ms)
[PASS] T25-overwrite-permission-gate (3794ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64333ms)
[PASS] T29-recovery-after-crash (16228ms)
[PASS] T32-undo-inventory-owner-not-requester (24093ms)
[PASS] T31-version-subcommand (93ms)
[PASS] T30-multiblock-partner-capture (16314ms)
[PASS] T57-interaction-ack-is-authoritative (25081ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47704ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58134ms)
[PASS] T34-payload-format-coexistence (41ms)
[PASS] T35-burst-no-loss-and-ordering (35935ms)
[PASS] T36-concurrent-actors-attribution (32596ms)
[PASS] T37-perf-counters-reconcile (544ms)
[PASS] T38-shutdown-under-load-durability (62493ms)
[PASS] T39-db-unavailable-spill-and-replay (160050ms)
[PASS] T40-worker-exception-spill-and-replay (86697ms)
[PASS] T41-disk-full-fails-visibly (89465ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91976ms)
[PASS] T49-resume-after-crash (104870ms)
[PASS] T50-resume-idempotent (17111ms)
[PASS] T51-resume-refuses-conflict (98961ms)
[PASS] T53-unloaded-chunks-during-operation (83540ms)
[PASS] T54-concurrent-rollback-requests (58574ms)
[PASS] T55-api-flood-backpressure (146072ms)
[PASS] T56-unsupported-recovery-is-refused (86754ms)
[PASS] T59-nonfinite-movement-never-teleported (48326ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 74,
  "failed": [],
  "jar_sha256": [
    "d502bea7051028bee4e35fc2c58073aa4465468000a757cd75d346d4efc024dc"
  ]
}
```
