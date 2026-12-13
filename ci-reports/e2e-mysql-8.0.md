## Provenance

```
commit=125fb33e3439890597690b0b06ec7d298f219391
run_id=49095579863
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-13T10:47:24Z
```
# Database end-to-end world evidence

Run: 49095579863  Commit: 125fb33e3439890597690b0b06ec7d298f219391
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5455ms)
[PASS] T02-block-break-capture (2609ms)
[PASS] T03-blockstate-fidelity (3348ms)
[PASS] T04-rollback-basic (9448ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10149ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16897ms)
[PASS] T08-container-transactions (6265ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (15975ms)
[PASS] T11-sign-text (4249ms)
[PASS] T12-multiblock-door (3447ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3581ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (4171ms)
[PASS] T22-worldedit-integration (16167ms)
[PASS] T24-hash-chain-tamper-detection (9523ms)
[PASS] T25-overwrite-permission-gate (3767ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (56174ms)
[PASS] T29-recovery-after-crash (16048ms)
[PASS] T32-undo-inventory-owner-not-requester (21508ms)
[PASS] T31-version-subcommand (62ms)
[PASS] T30-multiblock-partner-capture (14737ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24948ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47050ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57119ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35741ms)
[PASS] T36-concurrent-actors-attribution (32444ms)
[PASS] T37-perf-counters-reconcile (506ms)
       queue depth at stop=0 peak=3225 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55512ms)
[PASS] T39-db-unavailable-spill-and-replay (155200ms)
[PASS] T40-worker-exception-spill-and-replay (79438ms)
[PASS] T41-disk-full-fails-visibly (82697ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84644ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [resume] op=14 plan=27648 applied=1024 pending=26624
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 1024)
[PASS] T49-resume-after-crash (93669ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17085ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (87766ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82090ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57328ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4446 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4446 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4446 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=4446 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.253 us/event over 26906 samples
[PASS] T55-api-flood-backpressure (145308ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(121570, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=6272 seq=6272 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121569 seq=117380 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #121570 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 121570, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #121570 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 121570, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 2 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=2 skipped=0 plan=2
[PASS] T56-unsupported-recovery-is-refused (89741ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (47969ms)
------------------------------------------------------------------------
54/54 passed, 0 failed, 0 not run in 1538.9s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 36/36 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[09:59:23 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[09:59:25 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1785ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:59:31 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[09:59:32 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@63569182]
[09:59:32 INFO]: [WorldEdit] Default configuration file written: config.yml
[09:59:32 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:59:32 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[09:59:37 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:59:38 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[09:59:38 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[09:59:38 INFO]: [Chronicle] WorldEdit integration attached.
[09:59:38 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 565ms (backend=mysql, server-id=server-1, locale=en_US)
[10:01:51 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:01:53 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[10:03:21] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:16:18] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:16:36] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:16:56] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:18:07] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:18:24] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[10:28:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:28:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:28:41] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:28:41] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:28:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:28:55] [RCON Client /127.0.0.1 #405/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:08] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:28:54] [Server thread/INFO]: TestBot lost connection: Server closed
[10:28:54] [Server thread/INFO]: TestBotB lost connection: Server closed
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:46:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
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
[PASS] T01-block-place-capture (5455ms)
[PASS] T02-block-break-capture (2609ms)
[PASS] T03-blockstate-fidelity (3348ms)
[PASS] T04-rollback-basic (9448ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10149ms)
[PASS] T52-conflict-skip-is-reported (16897ms)
[PASS] T08-container-transactions (6265ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (15975ms)
[PASS] T11-sign-text (4249ms)
[PASS] T12-multiblock-door (3447ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3581ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (4171ms)
[PASS] T22-worldedit-integration (16167ms)
[PASS] T24-hash-chain-tamper-detection (9523ms)
[PASS] T25-overwrite-permission-gate (3767ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (56174ms)
[PASS] T29-recovery-after-crash (16048ms)
[PASS] T32-undo-inventory-owner-not-requester (21508ms)
[PASS] T31-version-subcommand (62ms)
[PASS] T30-multiblock-partner-capture (14737ms)
[PASS] T57-interaction-ack-is-authoritative (24948ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47050ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57119ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35741ms)
[PASS] T36-concurrent-actors-attribution (32444ms)
[PASS] T37-perf-counters-reconcile (506ms)
[PASS] T38-shutdown-under-load-durability (55512ms)
[PASS] T39-db-unavailable-spill-and-replay (155200ms)
[PASS] T40-worker-exception-spill-and-replay (79438ms)
[PASS] T41-disk-full-fails-visibly (82697ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84644ms)
[PASS] T49-resume-after-crash (93669ms)
[PASS] T50-resume-idempotent (17085ms)
[PASS] T51-resume-refuses-conflict (87766ms)
[PASS] T53-unloaded-chunks-during-operation (82090ms)
[PASS] T54-concurrent-rollback-requests (57328ms)
[PASS] T55-api-flood-backpressure (145308ms)
[PASS] T56-unsupported-recovery-is-refused (89741ms)
[PASS] T59-nonfinite-movement-never-teleported (47969ms)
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
