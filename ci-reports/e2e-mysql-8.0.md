## Provenance

```
commit=07751e6e873dd8209198312dfaec4a04bf98903f
run_id=50181656364
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-18T00:10:33Z
```
# Database end-to-end world evidence

Run: 50181656364  Commit: 07751e6e873dd8209198312dfaec4a04bf98903f
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (9661ms)
[PASS] T02-block-break-capture (2671ms)
[PASS] T03-blockstate-fidelity (3445ms)
[PASS] T04-rollback-basic (9463ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (10260ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16977ms)
[PASS] T08-container-transactions (6286ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (15958ms)
[PASS] T11-sign-text (3539ms)
[PASS] T12-multiblock-door (3556ms)
[PASS] T13-integrity-verify (3068ms)
[PASS] T14-checkpoint-roundtrip (15934ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3613ms)
[PASS] T19-inventory-restore (2164ms)
[PASS] T21-multi-click-no-double-count (4209ms)
[PASS] T22-worldedit-integration (16209ms)
[PASS] T24-hash-chain-tamper-detection (9579ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6061ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (64322ms)
[PASS] T29-recovery-after-crash (13920ms)
[PASS] T32-undo-inventory-owner-not-requester (22330ms)
[FAIL] T31-version-subcommand (55ms)
       version must report the plugin version
[PASS] T30-multiblock-partner-capture (15153ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25001ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47551ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58486ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35881ms)
[PASS] T36-concurrent-actors-attribution (32600ms)
[PASS] T37-perf-counters-reconcile (545ms)
       queue depth at stop=0 peak=3403 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62584ms)
[PASS] T39-db-unavailable-spill-and-replay (160367ms)
[PASS] T40-worker-exception-spill-and-replay (84233ms)
[PASS] T41-disk-full-fails-visibly (88635ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91640ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (106177ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17105ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #16 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (100343ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (83430ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (54670ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4105 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4570 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4570 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.2s; peak=4570 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.979 us/event over 26686 samples
[PASS] T55-api-flood-backpressure (146061ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(122218, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=6151 seq=6151 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=122217 seq=117714 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #122218 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 122218, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #122218 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 122218, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
[PASS] T56-unsupported-recovery-is-refused (100380ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48206ms)
------------------------------------------------------------------------
54/55 passed, 1 failed, 0 not run in 1618.1s (engine=mysql)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 36/36 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (55 total recorded)
retrying failed tests: T31
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T31-version-subcommand (68ms)
       version must report the plugin version
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 0.1s (engine=mysql)
  [deterministic] 0/1 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (55 total recorded)
```

## Plugin attachment

```
[23:20:34 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[23:20:36 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 2143ms.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[23:20:44 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[23:20:47 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@5fbce607]
[23:20:47 INFO]: [WorldEdit] Default configuration file written: config.yml
[23:20:47 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[23:20:47 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[23:20:55 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[23:20:56 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[23:20:56 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[23:20:56 INFO]: [Chronicle] WorldEdit integration attached.
[23:20:56 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 859ms (backend=mysql, server-id=server-1, locale=en_US)
[23:23:13 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[23:23:16 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[23:24:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:38:32] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:38:50] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[23:39:00] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.3.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[23:39:00] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.3.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
[23:39:10] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[23:40:34] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:40:51] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[23:41:01] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.3.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[23:41:01] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.3.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[00:06:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[00:06:42] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:06:42] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:06:42] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:06:42] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:06:59] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:07:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:07:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:07:50] [RCON Client /127.0.0.1 #37/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:03:49] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:04:36] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[00:05:35] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:06:21] [Server thread/INFO]: TestBot lost connection: Server closed
[00:06:21] [Server thread/INFO]: TestBotB lost connection: Server closed
[00:06:59] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:03] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:49] [Server thread/INFO]: TestBot lost connection: Server closed
[00:07:49] [Server thread/INFO]: TestBotB lost connection: Server closed
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:10:06] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 17 23:20 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (9661ms)
[PASS] T02-block-break-capture (2671ms)
[PASS] T03-blockstate-fidelity (3445ms)
[PASS] T04-rollback-basic (9463ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (10260ms)
[PASS] T52-conflict-skip-is-reported (16977ms)
[PASS] T08-container-transactions (6286ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (15958ms)
[PASS] T11-sign-text (3539ms)
[PASS] T12-multiblock-door (3556ms)
[PASS] T13-integrity-verify (3068ms)
[PASS] T14-checkpoint-roundtrip (15934ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3613ms)
[PASS] T19-inventory-restore (2164ms)
[PASS] T21-multi-click-no-double-count (4209ms)
[PASS] T22-worldedit-integration (16209ms)
[PASS] T24-hash-chain-tamper-detection (9579ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6061ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (64322ms)
[PASS] T29-recovery-after-crash (13920ms)
[PASS] T32-undo-inventory-owner-not-requester (22330ms)
[FAIL] T31-version-subcommand (55ms)
[PASS] T30-multiblock-partner-capture (15153ms)
[PASS] T57-interaction-ack-is-authoritative (25001ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47551ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58486ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35881ms)
[PASS] T36-concurrent-actors-attribution (32600ms)
[PASS] T37-perf-counters-reconcile (545ms)
[PASS] T38-shutdown-under-load-durability (62584ms)
[PASS] T39-db-unavailable-spill-and-replay (160367ms)
[PASS] T40-worker-exception-spill-and-replay (84233ms)
[PASS] T41-disk-full-fails-visibly (88635ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91640ms)
[PASS] T49-resume-after-crash (106177ms)
[PASS] T50-resume-idempotent (17105ms)
[PASS] T51-resume-refuses-conflict (100343ms)
[PASS] T53-unloaded-chunks-during-operation (83430ms)
[PASS] T54-concurrent-rollback-requests (54670ms)
[PASS] T55-api-flood-backpressure (146061ms)
[PASS] T56-unsupported-recovery-is-refused (100380ms)
[PASS] T59-nonfinite-movement-never-teleported (48206ms)
retrying failed tests: T31
[FAIL] T31-version-subcommand (68ms)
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
    "da1a031d885744ba3b78d16d87e883c792211f2da4e72fa021bd98cbdd72d4fc"
  ]
}
```
