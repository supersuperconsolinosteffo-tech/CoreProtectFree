## Provenance

```
commit=c4bf37a6dcc8223e0f70a5304dfc920aefa91473
run_id=50177889482
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-17T23:46:40Z
```
# Database end-to-end world evidence

Run: 50177889482  Commit: c4bf37a6dcc8223e0f70a5304dfc920aefa91473
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (8800ms)
[PASS] T02-block-break-capture (2833ms)
[PASS] T03-blockstate-fidelity (3382ms)
[PASS] T04-rollback-basic (9429ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10205ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16948ms)
[PASS] T08-container-transactions (6295ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15965ms)
[PASS] T11-sign-text (3490ms)
[PASS] T12-multiblock-door (3503ms)
[PASS] T13-integrity-verify (3058ms)
[PASS] T14-checkpoint-roundtrip (15930ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3597ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4182ms)
[PASS] T22-worldedit-integration (16178ms)
[PASS] T24-hash-chain-tamper-detection (9550ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6061ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (58611ms)
[PASS] T29-recovery-after-crash (16139ms)
[PASS] T32-undo-inventory-owner-not-requester (26076ms)
[FAIL] T31-version-subcommand (52ms)
       version must report the plugin version
[FAIL] T30-multiblock-partner-capture (8221ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-61, -59, -58]
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24973ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
[PASS] T58-dig-after-teleport-is-acknowledged (47300ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57523ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35767ms)
[PASS] T36-concurrent-actors-attribution (33124ms)
[PASS] T37-perf-counters-reconcile (518ms)
       queue depth at stop=0 peak=2958 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57787ms)
[PASS] T39-db-unavailable-spill-and-replay (157509ms)
[PASS] T40-worker-exception-spill-and-replay (79714ms)
[PASS] T41-disk-full-fails-visibly (82511ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86493ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (94671ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17092ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (91457ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82051ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57327ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4601 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4601 overflow=0 in_flight=1
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4601 overflow=0 in_flight=1
       [flood] 13824 blocks in 137.9s; peak=4601 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.616 us/event over 26809 samples
[PASS] T55-api-flood-backpressure (145716ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(121268, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=6179 seq=6179 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121267 seq=116764 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #121268 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 121268, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #121268 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 121268, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 2 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=2 skipped=0 plan=2
[PASS] T56-unsupported-recovery-is-refused (93100ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48096ms)
------------------------------------------------------------------------
52/54 passed, 2 failed, 0 not run in 1559.2s (engine=mysql)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 35/36 passed, 1 failed, 0 not run
    failed: T30-multiblock-partner-capture
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
retrying failed tests: T30 T31
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T31-version-subcommand (50ms)
       version must report the plugin version
[PASS] T30-multiblock-partner-capture (15113ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 15.2s (engine=mysql)
  [deterministic] 0/1 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 1/1 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[22:57:42 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[22:57:43 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 1809ms.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[22:57:50 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:57:52 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@41f546ae]
[22:57:52 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:57:52 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[22:57:52 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:57:59 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[22:58:01 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:58:02 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:58:02 INFO]: [Chronicle] WorldEdit integration attached.
[22:58:02 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 3257ms (backend=mysql, server-id=server-1, locale=en_US)
[23:00:18 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[23:00:21 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[23:01:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:14:56] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:15:13] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[23:15:33] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[23:16:48] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:17:04] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[23:27:39] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:40] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:41] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:55] [RCON Client /127.0.0.1 #435/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[23:44:15] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[23:44:15] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[23:44:15] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[23:44:15] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[23:44:17] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: ef680ba6-7503-4e72-8f68-62eebe3f3d46, mapped to Chicken['Chicken'/71, uuid='ef680ba6-7503-4e72-8f68-62eebe3f3d46', l='ServerLevel[world]', x=64015.76, y=-60.00, z=63994.17, cpos=[4000, 3999], tl=21516, v=true], can't add Chicken['Chicken'/72, uuid='ef680ba6-7503-4e72-8f68-62eebe3f3d46', l='ServerLevel[world]', x=64016.10, y=-60.00, z=63989.90, cpos=[4001, 3999], tl=20265, v=false]
[23:44:19] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 3032424f-8ca3-4b89-a99a-3343f74e661e, mapped to Pig['Pig'/138, uuid='3032424f-8ca3-4b89-a99a-3343f74e661e', l='ServerLevel[world]', x=31037.19, y=-60.00, z=1003.19, cpos=[1939, 62], tl=859, v=true], can't add Pig['Pig'/139, uuid='3032424f-8ca3-4b89-a99a-3343f74e661e', l='ServerLevel[world]', x=31040.73, y=-60.00, z=1003.38, cpos=[1940, 62], tl=1225, v=false]
[23:44:32] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[23:46:12] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:46:13] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[23:46:13] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
```


## Server-side disconnects and movement diagnostics

```
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:54] [Server thread/INFO]: TestBot lost connection: Server closed
[23:27:54] [Server thread/INFO]: TestBotB lost connection: Server closed
[23:44:32] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[23:45:45] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[23:46:12] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:46:13] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[23:46:13] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 17 22:57 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (8800ms)
[PASS] T02-block-break-capture (2833ms)
[PASS] T03-blockstate-fidelity (3382ms)
[PASS] T04-rollback-basic (9429ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10205ms)
[PASS] T52-conflict-skip-is-reported (16948ms)
[PASS] T08-container-transactions (6295ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15965ms)
[PASS] T11-sign-text (3490ms)
[PASS] T12-multiblock-door (3503ms)
[PASS] T13-integrity-verify (3058ms)
[PASS] T14-checkpoint-roundtrip (15930ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3597ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4182ms)
[PASS] T22-worldedit-integration (16178ms)
[PASS] T24-hash-chain-tamper-detection (9550ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6061ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (58611ms)
[PASS] T29-recovery-after-crash (16139ms)
[PASS] T32-undo-inventory-owner-not-requester (26076ms)
[FAIL] T31-version-subcommand (52ms)
[FAIL] T30-multiblock-partner-capture (8221ms)
[PASS] T57-interaction-ack-is-authoritative (24973ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47300ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57523ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35767ms)
[PASS] T36-concurrent-actors-attribution (33124ms)
[PASS] T37-perf-counters-reconcile (518ms)
[PASS] T38-shutdown-under-load-durability (57787ms)
[PASS] T39-db-unavailable-spill-and-replay (157509ms)
[PASS] T40-worker-exception-spill-and-replay (79714ms)
[PASS] T41-disk-full-fails-visibly (82511ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86493ms)
[PASS] T49-resume-after-crash (94671ms)
[PASS] T50-resume-idempotent (17092ms)
[PASS] T51-resume-refuses-conflict (91457ms)
[PASS] T53-unloaded-chunks-during-operation (82051ms)
[PASS] T54-concurrent-rollback-requests (57327ms)
[PASS] T55-api-flood-backpressure (145716ms)
[PASS] T56-unsupported-recovery-is-refused (93100ms)
[PASS] T59-nonfinite-movement-never-teleported (48096ms)
retrying failed tests: T30 T31
[FAIL] T31-version-subcommand (50ms)
[PASS] T30-multiblock-partner-capture (15113ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 73,
  "failed": [
    "T31-version-subcommand"
  ],
  "jar_sha256": [
    "4bd932a165d7fc453fc509f57f16f26e0e46362012cdd2ef45e77fb083ecae28"
  ]
}
```
