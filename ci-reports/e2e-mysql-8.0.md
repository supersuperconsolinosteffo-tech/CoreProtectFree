# Database end-to-end world evidence

Run: 46740801342  Commit: ef60e28d2ac26d30cbef0fc393dcd8233316fa55
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6744ms)
[PASS] T02-block-break-capture (2707ms)
[PASS] T03-blockstate-fidelity (4520ms)
[PASS] T04-rollback-basic (10578ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11326ms)
[PASS] T08-container-transactions (7370ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (17103ms)
[PASS] T11-sign-text (4635ms)
[PASS] T12-multiblock-door (3506ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15934ms)
[PASS] T15-permission-separation (3311ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3604ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (5191ms)
[PASS] T22-worldedit-integration (16698ms)
[PASS] T24-hash-chain-tamper-detection (9631ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2025ms)
[PASS] T28-crash-recovery (64589ms)
[PASS] T29-recovery-after-crash (17300ms)
[PASS] T32-undo-inventory-owner-not-requester (34046ms)
[PASS] T31-version-subcommand (73ms)
[FAIL] T30-multiblock-partner-capture (46174ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 88, 'ok': False, 'error': 'no block'}}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (46963ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 153, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (59ms)
[PASS] T35-burst-no-loss-and-ordering (35811ms)
[PASS] T36-concurrent-actors-attribution (32549ms)
[PASS] T37-perf-counters-reconcile (498ms)
       queue depth at stop=0 peak=2956 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62896ms)
[FAIL] T39-db-unavailable-spill-and-replay (327412ms)
       timed out after 300s waiting for the whole blocked burst to be spilled
[FAIL] T40-worker-exception-spill-and-replay (65010ms)
       KeyError: 0
[PASS] T41-disk-full-fails-visibly (72122ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (28ms)
       OperationalError: (1248, 'Every derived table must have its own alias')
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #10 UNDO COMPLETED plan=1 applied=1 centre=True
       [crash] newest op #11 ROLLBACK RUNNING plan=27642 applied=0 centre=True
       [resume] op=11 plan=27642 applied=256 pending=27386
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32501, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
       [resume] resume applied=27642 of plan=27642 (flags at crash: 256)
[FAIL] T49-resume-after-crash (159530ms)
       resume left part of the region unrestored (whole-region comparison failed)
[FAIL] T50-resume-idempotent (53ms)
       T49 must have left the region fully rolled back
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 RESUME COMPLETED plan=27642 applied=27642 centre=True
       [conflict] resume replies: ['Operation 13 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87791 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 13.']
[PASS] T51-resume-refuses-conflict (110413ms)
------------------------------------------------------------------------
38/45 passed, 7 failed, 0 not run in 1222.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T30 T33 T39 T40 T42 T49 T50
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (14799ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (132368ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 196, 'ok': True}}
[FAIL] T39-db-unavailable-spill-and-replay (326917ms)
       timed out after 300s waiting for the whole blocked burst to be spilled
[FAIL] T40-worker-exception-spill-and-replay (65159ms)
       KeyError: 0
[FAIL] T42-sequence-monotonic-across-spill-replay (72ms)
       OperationalError: (1248, 'Every derived table must have its own alias')
       [crash] region 700,700 span=96 logged=55290 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #15 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=15 plan=55279 applied=768 pending=54511
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 143072, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
[FAIL] T49-resume-after-crash (120803ms)
       the resume attempt must be journalled as its own operation
[FAIL] T50-resume-idempotent (4061ms)
       T49 must have left the region fully rolled back
------------------------------------------------------------------------
2/8 passed, 6 failed, 0 not run in 664.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Plugin attachment

```
[20:44:26 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:44:28 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2383ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:44:36 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[20:44:38 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1a054672]
[20:44:38 INFO]: [WorldEdit] Default configuration file written: config.yml
[20:44:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:44:38 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[20:44:48 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:44:50 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[20:44:50 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[20:44:50 INFO]: [Chronicle] WorldEdit integration attached.
[20:44:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 2258ms (backend=mysql, server-id=server-1, locale=en_US)
[20:46:55 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:46:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[20:48:36] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:02:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:02:36] [Server thread/INFO]: TestBot issued server command: /chronicle resume 11 #confirm
[21:04:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:05:31] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:15:43] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:16:34] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[PASS] T01-block-place-capture (6744ms)
[PASS] T02-block-break-capture (2707ms)
[PASS] T03-blockstate-fidelity (4520ms)
[PASS] T04-rollback-basic (10578ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11326ms)
[PASS] T08-container-transactions (7370ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (17103ms)
[PASS] T11-sign-text (4635ms)
[PASS] T12-multiblock-door (3506ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15934ms)
[PASS] T15-permission-separation (3311ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3604ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (5191ms)
[PASS] T22-worldedit-integration (16698ms)
[PASS] T24-hash-chain-tamper-detection (9631ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2025ms)
[PASS] T28-crash-recovery (64589ms)
[PASS] T29-recovery-after-crash (17300ms)
[PASS] T32-undo-inventory-owner-not-requester (34046ms)
[PASS] T31-version-subcommand (73ms)
[FAIL] T30-multiblock-partner-capture (46174ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (46963ms)
[PASS] T34-payload-format-coexistence (59ms)
[PASS] T35-burst-no-loss-and-ordering (35811ms)
[PASS] T36-concurrent-actors-attribution (32549ms)
[PASS] T37-perf-counters-reconcile (498ms)
[PASS] T38-shutdown-under-load-durability (62896ms)
[FAIL] T39-db-unavailable-spill-and-replay (327412ms)
[FAIL] T40-worker-exception-spill-and-replay (65010ms)
[PASS] T41-disk-full-fails-visibly (72122ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (28ms)
[FAIL] T49-resume-after-crash (159530ms)
[FAIL] T50-resume-idempotent (53ms)
[PASS] T51-resume-refuses-conflict (110413ms)
retrying failed tests: T30 T33 T39 T40 T42 T49 T50
[PASS] T30-multiblock-partner-capture (14799ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (132368ms)
[FAIL] T39-db-unavailable-spill-and-replay (326917ms)
[FAIL] T40-worker-exception-spill-and-replay (65159ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (72ms)
[FAIL] T49-resume-after-crash (120803ms)
[FAIL] T50-resume-idempotent (4061ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 36,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback",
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
