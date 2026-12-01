# Database end-to-end world evidence

Run: 46740801342  Commit: ef60e28d2ac26d30cbef0fc393dcd8233316fa55
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13308ms)
[PASS] T02-block-break-capture (9037ms)
[PASS] T03-blockstate-fidelity (4781ms)
[PASS] T04-rollback-basic (10618ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11282ms)
[PASS] T08-container-transactions (7464ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (17084ms)
[PASS] T11-sign-text (4645ms)
[PASS] T12-multiblock-door (3538ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15932ms)
[PASS] T15-permission-separation (3301ms)
[PASS] T16-dashboard-security (34ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3612ms)
[PASS] T19-inventory-restore (2170ms)
[PASS] T21-multi-click-no-double-count (5188ms)
[PASS] T22-worldedit-integration (16962ms)
[PASS] T24-hash-chain-tamper-detection (9632ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (64089ms)
[PASS] T29-recovery-after-crash (10967ms)
[PASS] T32-undo-inventory-owner-not-requester (21481ms)
[PASS] T31-version-subcommand (74ms)
[PASS] T30-multiblock-partner-capture (14752ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58015ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35830ms)
[PASS] T36-concurrent-actors-attribution (32599ms)
[PASS] T37-perf-counters-reconcile (525ms)
       queue depth at stop=0 peak=2805 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (63164ms)
[FAIL] T39-db-unavailable-spill-and-replay (327126ms)
       timed out after 300s waiting for the whole blocked burst to be spilled
[FAIL] T40-worker-exception-spill-and-replay (67601ms)
       KeyError: 0
[PASS] T41-disk-full-fails-visibly (73281ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (29ms)
       OperationalError: (1248, 'Every derived table must have its own alias')
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=12 plan=27639 applied=512 pending=27127
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32504, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
       [resume] resume applied=27639 of plan=27639 (flags at crash: 512)
[FAIL] T49-resume-after-crash (186630ms)
       resume left part of the region unrestored (whole-region comparison failed)
[FAIL] T50-resume-idempotent (49ms)
       T49 must have left the region fully rolled back
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [conflict] resume replies: ['TestBotB joined the game', 'Operation 14 (INTERRUPTED): 27642 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87786 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.']
[PASS] T51-resume-refuses-conflict (138984ms)
------------------------------------------------------------------------
40/45 passed, 5 failed, 0 not run in 1255.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T39 T40 T42 T49 T50
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T39-db-unavailable-spill-and-replay (29080ms)
       //set failed: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game']
[FAIL] T40-worker-exception-spill-and-replay (67449ms)
       KeyError: 0
[FAIL] T42-sequence-monotonic-across-spill-replay (1046ms)
       OperationalError: (1248, 'Every derived table must have its own alias')
       [crash] region 700,700 span=96 logged=55287 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 ROLLBACK INTERRUPTED plan=27643 applied=256 centre=True
       [resume] op=15 plan=55021 applied=768 pending=54253
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 142807, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
[FAIL] T49-resume-after-crash (151434ms)
       the resume attempt must be journalled as its own operation
[FAIL] T50-resume-idempotent (4949ms)
       T49 must have left the region fully rolled back
------------------------------------------------------------------------
1/6 passed, 5 failed, 0 not run in 254.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Plugin attachment

```
[20:44:29 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:44:31 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2086ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:44:39 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[20:44:41 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1a054672]
[20:44:41 INFO]: [WorldEdit] Default configuration file written: config.yml
[20:44:41 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:44:41 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[20:44:49 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:44:50 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:44:50 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[20:44:50 INFO]: [Chronicle] WorldEdit integration attached.
[20:44:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 947ms (backend=mysql, server-id=server-1, locale=en_US)
[20:47:08 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:47:10 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[20:48:47] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:01:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:02:40] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[21:04:52] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:06:04] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:08:53] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:10:16] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 20:44 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13308ms)
[PASS] T02-block-break-capture (9037ms)
[PASS] T03-blockstate-fidelity (4781ms)
[PASS] T04-rollback-basic (10618ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11282ms)
[PASS] T08-container-transactions (7464ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (17084ms)
[PASS] T11-sign-text (4645ms)
[PASS] T12-multiblock-door (3538ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15932ms)
[PASS] T15-permission-separation (3301ms)
[PASS] T16-dashboard-security (34ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3612ms)
[PASS] T19-inventory-restore (2170ms)
[PASS] T21-multi-click-no-double-count (5188ms)
[PASS] T22-worldedit-integration (16962ms)
[PASS] T24-hash-chain-tamper-detection (9632ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (64089ms)
[PASS] T29-recovery-after-crash (10967ms)
[PASS] T32-undo-inventory-owner-not-requester (21481ms)
[PASS] T31-version-subcommand (74ms)
[PASS] T30-multiblock-partner-capture (14752ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58015ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35830ms)
[PASS] T36-concurrent-actors-attribution (32599ms)
[PASS] T37-perf-counters-reconcile (525ms)
[PASS] T38-shutdown-under-load-durability (63164ms)
[FAIL] T39-db-unavailable-spill-and-replay (327126ms)
[FAIL] T40-worker-exception-spill-and-replay (67601ms)
[PASS] T41-disk-full-fails-visibly (73281ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (29ms)
[FAIL] T49-resume-after-crash (186630ms)
[FAIL] T50-resume-idempotent (49ms)
[PASS] T51-resume-refuses-conflict (138984ms)
retrying failed tests: T39 T40 T42 T49 T50
[FAIL] T39-db-unavailable-spill-and-replay (29080ms)
[FAIL] T40-worker-exception-spill-and-replay (67449ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (1046ms)
[FAIL] T49-resume-after-crash (151434ms)
[FAIL] T50-resume-idempotent (4949ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 37,
  "failed": [
    "T39-db-unavailable-spill-and-replay",
    "T40-worker-exception-spill-and-replay",
    "T42-sequence-monotonic-across-spill-replay",
    "T49-resume-after-crash",
    "T50-resume-idempotent"
  ],
  "jar_sha256": [
    "1221c7689bf017c30f40e290d84ac8c02b97f9b642223cb494067a995f198ae2"
  ]
}
```
