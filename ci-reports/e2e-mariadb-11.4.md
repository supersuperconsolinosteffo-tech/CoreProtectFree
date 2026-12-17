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
generated_at=2026-12-17T23:45:19Z
```
# Database end-to-end world evidence

Run: 50177821429  Commit: 6892db74adba7d63cd3d0e5c979334642ddcf9f1
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5514ms)
[PASS] T02-block-break-capture (2597ms)
[PASS] T03-blockstate-fidelity (3350ms)
[PASS] T04-rollback-basic (9441ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (10186ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16876ms)
[PASS] T08-container-transactions (6245ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15920ms)
[PASS] T11-sign-text (3494ms)
[PASS] T12-multiblock-door (3467ms)
[PASS] T13-integrity-verify (3054ms)
[PASS] T14-checkpoint-roundtrip (15914ms)
[PASS] T15-permission-separation (3280ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (30ms)
[PASS] T18-italian-locale-live (3589ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (4176ms)
[PASS] T22-worldedit-integration (17160ms)
[PASS] T24-hash-chain-tamper-detection (9540ms)
[PASS] T25-overwrite-permission-gate (3775ms)
[PASS] T26-purge-safety (6053ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56300ms)
[PASS] T29-recovery-after-crash (16078ms)
[PASS] T32-undo-inventory-owner-not-requester (27798ms)
[FAIL] T31-version-subcommand (70ms)
       version must report the plugin version
[FAIL] T30-multiblock-partner-capture (8167ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-61, -59, -58]
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24966ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47301ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57472ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35733ms)
[PASS] T36-concurrent-actors-attribution (32446ms)
[PASS] T37-perf-counters-reconcile (509ms)
       queue depth at stop=0 peak=3316 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57638ms)
[PASS] T39-db-unavailable-spill-and-replay (154973ms)
[PASS] T40-worker-exception-spill-and-replay (79399ms)
[PASS] T41-disk-full-fails-visibly (82381ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84746ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (93855ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17087ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (88829ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82091ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (55073ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4417 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4417 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.0s; peak=4417 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.755 us/event over 26783 samples
[PASS] T55-api-flood-backpressure (145682ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(120857, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5793 seq=5793 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=120856 seq=116353 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120857 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 120857, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120857 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 120857, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 3 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=3 skipped=0 plan=3
[PASS] T56-unsupported-recovery-is-refused (96191ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48151ms)
------------------------------------------------------------------------
52/54 passed, 2 failed, 0 not run in 1547.4s (engine=mysql)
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
[FAIL] T31-version-subcommand (49ms)
       version must report the plugin version
[PASS] T30-multiblock-partner-capture (14850ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 14.9s (engine=mysql)
  [deterministic] 0/1 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 1/1 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[22:56:45 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[22:56:47 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 1873ms.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[22:56:54 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:56:56 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@2bab607f]
[22:56:56 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:56:56 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[22:56:56 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:57:02 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[22:57:05 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[22:57:05 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[22:57:05 INFO]: [Chronicle] WorldEdit integration attached.
[22:57:05 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 2957ms (backend=mysql, server-id=server-1, locale=en_US)
[22:59:18 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:59:21 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[23:00:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:13:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:14:06] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[23:14:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[23:15:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:15:55] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[23:26:25] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:26:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:26:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:26:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:26:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[23:26:46] [RCON Client /127.0.0.1 #433/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:00] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[23:26:46] [Server thread/INFO]: TestBot lost connection: Server closed
[23:26:46] [Server thread/INFO]: TestBotB lost connection: Server closed
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:51] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[23:44:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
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
[PASS] T01-block-place-capture (5514ms)
[PASS] T02-block-break-capture (2597ms)
[PASS] T03-blockstate-fidelity (3350ms)
[PASS] T04-rollback-basic (9441ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (10186ms)
[PASS] T52-conflict-skip-is-reported (16876ms)
[PASS] T08-container-transactions (6245ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15920ms)
[PASS] T11-sign-text (3494ms)
[PASS] T12-multiblock-door (3467ms)
[PASS] T13-integrity-verify (3054ms)
[PASS] T14-checkpoint-roundtrip (15914ms)
[PASS] T15-permission-separation (3280ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (30ms)
[PASS] T18-italian-locale-live (3589ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (4176ms)
[PASS] T22-worldedit-integration (17160ms)
[PASS] T24-hash-chain-tamper-detection (9540ms)
[PASS] T25-overwrite-permission-gate (3775ms)
[PASS] T26-purge-safety (6053ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56300ms)
[PASS] T29-recovery-after-crash (16078ms)
[PASS] T32-undo-inventory-owner-not-requester (27798ms)
[FAIL] T31-version-subcommand (70ms)
[FAIL] T30-multiblock-partner-capture (8167ms)
[PASS] T57-interaction-ack-is-authoritative (24966ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47301ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57472ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35733ms)
[PASS] T36-concurrent-actors-attribution (32446ms)
[PASS] T37-perf-counters-reconcile (509ms)
[PASS] T38-shutdown-under-load-durability (57638ms)
[PASS] T39-db-unavailable-spill-and-replay (154973ms)
[PASS] T40-worker-exception-spill-and-replay (79399ms)
[PASS] T41-disk-full-fails-visibly (82381ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84746ms)
[PASS] T49-resume-after-crash (93855ms)
[PASS] T50-resume-idempotent (17087ms)
[PASS] T51-resume-refuses-conflict (88829ms)
[PASS] T53-unloaded-chunks-during-operation (82091ms)
[PASS] T54-concurrent-rollback-requests (55073ms)
[PASS] T55-api-flood-backpressure (145682ms)
[PASS] T56-unsupported-recovery-is-refused (96191ms)
[PASS] T59-nonfinite-movement-never-teleported (48151ms)
retrying failed tests: T30 T31
[FAIL] T31-version-subcommand (49ms)
[PASS] T30-multiblock-partner-capture (14850ms)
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
