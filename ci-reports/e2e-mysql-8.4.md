## Provenance

```
commit=6892db74adba7d63cd3d0e5c979334642ddcf9f1
run_id=50177821429
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-17T23:47:08Z
```
# Database end-to-end world evidence

Run: 50177821429  Commit: 6892db74adba7d63cd3d0e5c979334642ddcf9f1
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11970ms)
[PASS] T02-block-break-capture (6961ms)
[PASS] T03-blockstate-fidelity (3441ms)
[PASS] T04-rollback-basic (9483ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (10256ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17031ms)
[PASS] T08-container-transactions (6295ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (16005ms)
[PASS] T11-sign-text (3542ms)
[PASS] T12-multiblock-door (3558ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15945ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3605ms)
[PASS] T19-inventory-restore (2168ms)
[PASS] T21-multi-click-no-double-count (4206ms)
[PASS] T22-worldedit-integration (16453ms)
[PASS] T24-hash-chain-tamper-detection (9597ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (61684ms)
[PASS] T29-recovery-after-crash (16159ms)
[PASS] T32-undo-inventory-owner-not-requester (27874ms)
[FAIL] T31-version-subcommand (56ms)
       version must report the plugin version
[PASS] T30-multiblock-partner-capture (14983ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25051ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47597ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57808ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35811ms)
[PASS] T36-concurrent-actors-attribution (32503ms)
[PASS] T37-perf-counters-reconcile (540ms)
       queue depth at stop=0 peak=3271 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62446ms)
[PASS] T39-db-unavailable-spill-and-replay (157955ms)
[PASS] T40-worker-exception-spill-and-replay (82077ms)
[PASS] T41-disk-full-fails-visibly (85594ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87182ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12032/27648 processed, 12032 applied, 0 skipped.', '[Chronicle] Progress: 27392/27648 processed, 27392 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (99208ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17104ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (96017ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82443ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (53330ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4214 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4214 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4214 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.2s; peak=4214 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.665 us/event over 26780 samples
[PASS] T55-api-flood-backpressure (145836ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(120887, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5509 seq=5509 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=120886 seq=116377 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120887 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 120887, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120887 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 120887, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 1 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=1 skipped=0 plan=1
[PASS] T56-unsupported-recovery-is-refused (100268ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48269ms)
------------------------------------------------------------------------
53/54 passed, 1 failed, 0 not run in 1603.2s (engine=mysql)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 36/36 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
retrying failed tests: T31
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T31-version-subcommand (61ms)
       version must report the plugin version
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 0.1s (engine=mysql)
  [deterministic] 0/1 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[22:56:36 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[22:56:38 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 2261ms.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[22:56:46 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:56:47 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@2bab607f]
[22:56:47 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:56:47 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[22:56:47 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:56:54 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[22:56:58 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:56:58 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:56:58 INFO]: [Chronicle] WorldEdit integration attached.
[22:56:58 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 4057ms (backend=mysql, server-id=server-1, locale=en_US)
[22:59:23 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:59:25 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[23:00:59] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:14:29] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:14:45] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[23:15:05] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[23:16:25] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:16:41] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[23:27:12] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:18] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:27:22] [RCON Client /127.0.0.1 #407/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[23:44:00] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[23:44:00] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[23:44:00] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[23:44:00] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[23:44:03] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: db18e8da-2b5f-4d00-a4e5-53d859e8dc20, mapped to Sheep['Sheep'/48, uuid='db18e8da-2b5f-4d00-a4e5-53d859e8dc20', l='ServerLevel[world]', x=754.78, y=-60.00, z=683.83, cpos=[47, 42], tl=29172, v=true], can't add Sheep['Sheep'/51, uuid='db18e8da-2b5f-4d00-a4e5-53d859e8dc20', l='ServerLevel[world]', x=748.80, y=-60.00, z=684.26, cpos=[46, 42], tl=30397, v=false]
[23:44:03] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 1312decf-ff26-4f63-81af-4f15342173fc, mapped to Cow['Cow'/49, uuid='1312decf-ff26-4f63-81af-4f15342173fc', l='ServerLevel[world]', x=356.84, y=-60.00, z=364.22, cpos=[22, 22], tl=41301, v=true], can't add Cow['Cow'/56, uuid='1312decf-ff26-4f63-81af-4f15342173fc', l='ServerLevel[world]', x=349.86, y=-60.00, z=371.14, cpos=[21, 23], tl=42526, v=false]
[23:44:04] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 776de459-e396-4904-b4f2-6876aed626a1, mapped to Pig['Pig'/146, uuid='776de459-e396-4904-b4f2-6876aed626a1', l='ServerLevel[world]', x=31038.22, y=-60.00, z=993.26, cpos=[1939, 62], tl=3417, v=true], can't add Pig['Pig'/156, uuid='776de459-e396-4904-b4f2-6876aed626a1', l='ServerLevel[world]', x=31051.21, y=-60.00, z=1002.25, cpos=[1940, 62], tl=3784, v=false]
[23:44:17] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[23:46:41] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:27:21] [Server thread/INFO]: TestBot lost connection: Server closed
[23:27:21] [Server thread/INFO]: TestBotB lost connection: Server closed
[23:44:17] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[23:45:31] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[23:46:41] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 17 22:56 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11970ms)
[PASS] T02-block-break-capture (6961ms)
[PASS] T03-blockstate-fidelity (3441ms)
[PASS] T04-rollback-basic (9483ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (10256ms)
[PASS] T52-conflict-skip-is-reported (17031ms)
[PASS] T08-container-transactions (6295ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (16005ms)
[PASS] T11-sign-text (3542ms)
[PASS] T12-multiblock-door (3558ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15945ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3605ms)
[PASS] T19-inventory-restore (2168ms)
[PASS] T21-multi-click-no-double-count (4206ms)
[PASS] T22-worldedit-integration (16453ms)
[PASS] T24-hash-chain-tamper-detection (9597ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (61684ms)
[PASS] T29-recovery-after-crash (16159ms)
[PASS] T32-undo-inventory-owner-not-requester (27874ms)
[FAIL] T31-version-subcommand (56ms)
[PASS] T30-multiblock-partner-capture (14983ms)
[PASS] T57-interaction-ack-is-authoritative (25051ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47597ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57808ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35811ms)
[PASS] T36-concurrent-actors-attribution (32503ms)
[PASS] T37-perf-counters-reconcile (540ms)
[PASS] T38-shutdown-under-load-durability (62446ms)
[PASS] T39-db-unavailable-spill-and-replay (157955ms)
[PASS] T40-worker-exception-spill-and-replay (82077ms)
[PASS] T41-disk-full-fails-visibly (85594ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87182ms)
[PASS] T49-resume-after-crash (99208ms)
[PASS] T50-resume-idempotent (17104ms)
[PASS] T51-resume-refuses-conflict (96017ms)
[PASS] T53-unloaded-chunks-during-operation (82443ms)
[PASS] T54-concurrent-rollback-requests (53330ms)
[PASS] T55-api-flood-backpressure (145836ms)
[PASS] T56-unsupported-recovery-is-refused (100268ms)
[PASS] T59-nonfinite-movement-never-teleported (48269ms)
retrying failed tests: T31
[FAIL] T31-version-subcommand (61ms)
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
