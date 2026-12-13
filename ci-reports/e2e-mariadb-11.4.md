## Provenance

```
commit=39cf55bbdf71d0586e17eb410c73b8922470d829
run_id=49095611496
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-13T10:48:58Z
```
# Database end-to-end world evidence

Run: 49095611496  Commit: 39cf55bbdf71d0586e17eb410c73b8922470d829
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7153ms)
[PASS] T02-block-break-capture (2665ms)
[PASS] T03-blockstate-fidelity (3405ms)
[PASS] T04-rollback-basic (9487ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (10274ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17011ms)
[PASS] T08-container-transactions (6318ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16005ms)
[PASS] T11-sign-text (3550ms)
[PASS] T12-multiblock-door (3573ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15939ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3607ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (4198ms)
[PASS] T22-worldedit-integration (20718ms)
[PASS] T24-hash-chain-tamper-detection (9573ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6063ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (61133ms)
[PASS] T29-recovery-after-crash (9868ms)
[PASS] T32-undo-inventory-owner-not-requester (21575ms)
[PASS] T31-version-subcommand (83ms)
[PASS] T30-multiblock-partner-capture (14912ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25002ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
[PASS] T58-dig-after-teleport-is-acknowledged (47550ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57735ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35818ms)
[PASS] T36-concurrent-actors-attribution (32525ms)
[PASS] T37-perf-counters-reconcile (541ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60249ms)
[PASS] T39-db-unavailable-spill-and-replay (157818ms)
[PASS] T40-worker-exception-spill-and-replay (82193ms)
[PASS] T41-disk-full-fails-visibly (86658ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86988ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (98538ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17102ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (93796ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82912ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57596ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4419 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4419 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4467 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.2s; peak=4467 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.736 us/event over 26731 samples
[PASS] T55-api-flood-backpressure (145818ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(121127, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5785 seq=5785 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121126 seq=116936 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #121127 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 121127, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #121127 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 121127, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 2 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=2 skipped=0 plan=2
[PASS] T56-unsupported-recovery-is-refused (91468ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48274ms)
------------------------------------------------------------------------
54/54 passed, 0 failed, 0 not run in 1576.7s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 36/36 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[09:59:48 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[09:59:51 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2362ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:59:58 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[10:00:00 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@ce16dda]
[10:00:00 INFO]: [WorldEdit] Default configuration file written: config.yml
[10:00:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:00:00 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[10:00:07 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:00:10 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[10:00:10 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[10:00:11 INFO]: [Chronicle] WorldEdit integration attached.
[10:00:11 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 3527ms (backend=mysql, server-id=server-1, locale=en_US)
[10:02:26 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:02:28 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[10:04:05] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:17:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:17:37] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:17:57] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:19:16] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:19:31] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[10:29:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:29:51] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:29:52] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:29:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:29:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:30:07] [RCON Client /127.0.0.1 #405/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[10:46:33] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[10:46:33] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[10:46:33] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[10:46:33] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[10:46:35] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 1d605d5c-d0fd-4e1f-913f-67ca45b528e2, mapped to Pig['Pig'/15, uuid='1d605d5c-d0fd-4e1f-913f-67ca45b528e2', l='ServerLevel[world]', x=1258.77, y=-60.00, z=1185.74, cpos=[78, 74], tl=26011, v=true], can't add Pig['Pig'/16, uuid='1d605d5c-d0fd-4e1f-913f-67ca45b528e2', l='ServerLevel[world]', x=1265.19, y=-60.00, z=1184.76, cpos=[79, 74], tl=27226, v=false]
[10:46:35] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 594af4c0-0a9d-43ca-850d-fe4d3f1bb2e3, mapped to Pig['Pig'/14, uuid='594af4c0-0a9d-43ca-850d-fe4d3f1bb2e3', l='ServerLevel[world]', x=1252.78, y=-60.00, z=1185.74, cpos=[78, 74], tl=24797, v=true], can't add Pig['Pig'/22, uuid='594af4c0-0a9d-43ca-850d-fe4d3f1bb2e3', l='ServerLevel[world]', x=1248.98, y=-60.00, z=1183.93, cpos=[78, 73], tl=24849, v=false]
[10:46:35] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 877f482a-9cad-4673-bfd8-c41b39e0dc4d, mapped to Cow['Cow'/25, uuid='877f482a-9cad-4673-bfd8-c41b39e0dc4d', l='ServerLevel[world]', x=32006.83, y=-60.00, z=1034.17, cpos=[2000, 64], tl=2987, v=true], can't add Cow['Cow'/27, uuid='877f482a-9cad-4673-bfd8-c41b39e0dc4d', l='ServerLevel[world]', x=32021.87, y=-60.00, z=1035.21, cpos=[2001, 64], tl=2086, v=false]
[10:46:35] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 3d180e90-17f5-4212-b4c8-72953d9c4de6, mapped to Chicken['Chicken'/26, uuid='3d180e90-17f5-4212-b4c8-72953d9c4de6', l='ServerLevel[world]', x=32025.14, y=-60.00, z=1035.22, cpos=[2001, 64], tl=18581, v=true], can't add Chicken['Chicken'/31, uuid='3d180e90-17f5-4212-b4c8-72953d9c4de6', l='ServerLevel[world]', x=32018.79, y=-60.00, z=1040.12, cpos=[2001, 65], tl=19482, v=false]
[10:46:35] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: b51c4dc7-6fc3-437a-8a99-d7f323106978, mapped to Chicken['Chicken'/65, uuid='b51c4dc7-6fc3-437a-8a99-d7f323106978', l='ServerLevel[world]', x=361.92, y=-60.00, z=376.08, cpos=[22, 23], tl=38685, v=true], can't add Chicken['Chicken'/69, uuid='b51c4dc7-6fc3-437a-8a99-d7f323106978', l='ServerLevel[world]', x=369.21, y=-60.00, z=368.87, cpos=[23, 23], tl=37471, v=false]
[10:46:35] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 21f2d80e-b24d-49c1-9c8c-d021b7183bb5, mapped to Pig['Pig'/67, uuid='21f2d80e-b24d-49c1-9c8c-d021b7183bb5', l='ServerLevel[world]', x=380.22, y=-60.00, z=370.74, cpos=[23, 23], tl=18476, v=true], can't add Pig['Pig'/84, uuid='21f2d80e-b24d-49c1-9c8c-d021b7183bb5', l='ServerLevel[world]', x=384.08, y=-60.00, z=370.50, cpos=[24, 23], tl=18617, v=false]
[10:46:49] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[10:48:30] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[10:48:30] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[10:48:30] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:29:20] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:30:06] [Server thread/INFO]: TestBot lost connection: Server closed
[10:30:06] [Server thread/INFO]: TestBotB lost connection: Server closed
[10:46:49] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[10:48:02] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[10:48:30] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[10:48:30] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[10:48:30] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:48:31] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 13 09:59 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7153ms)
[PASS] T02-block-break-capture (2665ms)
[PASS] T03-blockstate-fidelity (3405ms)
[PASS] T04-rollback-basic (9487ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (10274ms)
[PASS] T52-conflict-skip-is-reported (17011ms)
[PASS] T08-container-transactions (6318ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16005ms)
[PASS] T11-sign-text (3550ms)
[PASS] T12-multiblock-door (3573ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15939ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3607ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (4198ms)
[PASS] T22-worldedit-integration (20718ms)
[PASS] T24-hash-chain-tamper-detection (9573ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6063ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (61133ms)
[PASS] T29-recovery-after-crash (9868ms)
[PASS] T32-undo-inventory-owner-not-requester (21575ms)
[PASS] T31-version-subcommand (83ms)
[PASS] T30-multiblock-partner-capture (14912ms)
[PASS] T57-interaction-ack-is-authoritative (25002ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47550ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57735ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35818ms)
[PASS] T36-concurrent-actors-attribution (32525ms)
[PASS] T37-perf-counters-reconcile (541ms)
[PASS] T38-shutdown-under-load-durability (60249ms)
[PASS] T39-db-unavailable-spill-and-replay (157818ms)
[PASS] T40-worker-exception-spill-and-replay (82193ms)
[PASS] T41-disk-full-fails-visibly (86658ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86988ms)
[PASS] T49-resume-after-crash (98538ms)
[PASS] T50-resume-idempotent (17102ms)
[PASS] T51-resume-refuses-conflict (93796ms)
[PASS] T53-unloaded-chunks-during-operation (82912ms)
[PASS] T54-concurrent-rollback-requests (57596ms)
[PASS] T55-api-flood-backpressure (145818ms)
[PASS] T56-unsupported-recovery-is-refused (91468ms)
[PASS] T59-nonfinite-movement-never-teleported (48274ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 74,
  "failed": [],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
