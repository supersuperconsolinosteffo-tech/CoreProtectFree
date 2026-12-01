# Database end-to-end world evidence

Run: 46740801342  Commit: ef60e28d2ac26d30cbef0fc393dcd8233316fa55
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7205ms)
[PASS] T02-block-break-capture (2724ms)
[PASS] T03-blockstate-fidelity (4572ms)
[PASS] T04-rollback-basic (10610ms)
[PASS] T05-restore-basic (6571ms)
[PASS] T07-conflict-skip-policy (11360ms)
[PASS] T08-container-transactions (7491ms)
[PASS] T09-lookup-filters (37ms)
[PASS] T10-undo-journal (17115ms)
[PASS] T11-sign-text (4710ms)
[PASS] T12-multiblock-door (3656ms)
[PASS] T13-integrity-verify (3075ms)
[PASS] T14-checkpoint-roundtrip (15972ms)
[PASS] T15-permission-separation (3311ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3636ms)
[PASS] T19-inventory-restore (2174ms)
[PASS] T21-multi-click-no-double-count (5201ms)
[PASS] T22-worldedit-integration (16293ms)
[PASS] T24-hash-chain-tamper-detection (9641ms)
[PASS] T25-overwrite-permission-gate (3823ms)
[PASS] T26-purge-safety (6077ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (77061ms)
[PASS] T29-recovery-after-crash (17553ms)
[PASS] T32-undo-inventory-owner-not-requester (27792ms)
[PASS] T31-version-subcommand (92ms)
[PASS] T30-multiblock-partner-capture (14829ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58281ms)
[PASS] T34-payload-format-coexistence (44ms)
[PASS] T35-burst-no-loss-and-ordering (36077ms)
[PASS] T36-concurrent-actors-attribution (32991ms)
[PASS] T37-perf-counters-reconcile (526ms)
       queue depth at stop=0 peak=2732 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (74790ms)
[FAIL] T39-db-unavailable-spill-and-replay (327836ms)
       timed out after 300s waiting for the whole blocked burst to be spilled
[FAIL] T40-worker-exception-spill-and-replay (77440ms)
       KeyError: 0
[PASS] T41-disk-full-fails-visibly (81979ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (51ms)
       ProgrammingError: (1064, "You have an error in your SQL syntax; check the manual that corresponds to your MariaDB server version for the right syntax to use near '' at line 1")
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27645 applied=512 pending=27133
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
       [resume] resume applied=27645 of plan=27645 (flags at crash: 512)
[FAIL] T49-resume-after-crash (188227ms)
       resume left part of the region unrestored (whole-region comparison failed)
[FAIL] T50-resume-idempotent (62ms)
       T49 must have left the region fully rolled back
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27645 applied=27645 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27645 applied=27645 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27645 applied=27645 centre=True
       [conflict] resume replies: ['TestBot joined the game']
[FAIL] T51-resume-refuses-conflict (108120ms)
       a conflicting position must refuse the resume with an explanation. replies: ['TestBot joined the game'] operations: #15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796157300232 w:world r:104 a:[block]'; #14 RESUME COMPLETED applied=27645 skipped=0 conflicts=0 params='resume-of:13'; #13 ROLLBACK COMPLETED applied=27645 skipped=0 conflicts=0 params='u:TestBot since:1796157113252 w:world r:104 a:[block]'; #12 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796158068322 w:world r:24 a:[block]'; #11 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796158135637 w:world r:12 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'
------------------------------------------------------------------------
39/45 passed, 6 failed, 0 not run in 1271.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T39 T40 T42 T49 T50 T51
Chronicle real-server suite: 6 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T39-db-unavailable-spill-and-replay (26709ms)
       //set failed: ['TestBot joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBot suffocated in a wall', 'TestBotB left the game']
[FAIL] T40-worker-exception-spill-and-replay (78461ms)
       KeyError: 0
[FAIL] T42-sequence-monotonic-across-spill-replay (43ms)
       ProgrammingError: (1064, "You have an error in your SQL syntax; check the manual that corresponds to your MariaDB server version for the right syntax to use near '' at line 1")
       [crash] region 700,700 span=96 logged=55293 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #15 ROLLBACK INTERRUPTED plan=27644 applied=512 centre=True
       [crash] newest op #15 ROLLBACK INTERRUPTED plan=27644 applied=512 centre=True
       [crash] newest op #15 ROLLBACK INTERRUPTED plan=27644 applied=512 centre=True
       [crash] newest op #16 ROLLBACK RUNNING plan=55287 applied=0 centre=True
       [resume] op=16 plan=55287 applied=512 pending=54775
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 143088, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
[FAIL] T49-resume-after-crash (108911ms)
       the resume attempt must be journalled as its own operation
[FAIL] T50-resume-idempotent (18318ms)
       T49 must have left the region fully rolled back
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #17 RESUME COMPLETED plan=55287 applied=55287 centre=True
       [crash] newest op #17 RESUME COMPLETED plan=55287 applied=55287 centre=True
       [crash] newest op #17 RESUME COMPLETED plan=55287 applied=55287 centre=True
       [conflict] resume replies: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[FAIL] T51-resume-refuses-conflict (111601ms)
       a conflicting position must refuse the resume with an explanation. replies: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game'] operations: #18 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796157644497 w:world r:104 a:[block]'; #17 RESUME COMPLETED applied=55287 skipped=0 conflicts=0 params='resume-of:16'; #16 ROLLBACK COMPLETED applied=55287 skipped=0 conflicts=0 params='u:TestBot since:1796157514047 w:world r:104 a:[block]'; #15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796157300232 w:world r:104 a:[block]'; #14 RESUME COMPLETED applied=27645 skipped=0 conflicts=0 params='resume-of:13'; #13 ROLLBACK COMPLETED applied=27645 skipped=0 conflicts=0 params='u:TestBot since:1796157113252 w:world r:104 a:[block]'
------------------------------------------------------------------------
1/7 passed, 6 failed, 0 not run in 344.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Plugin attachment

```
[20:44:14 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:44:17 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3223ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:44:29 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[20:44:32 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@15911d3a]
[20:44:32 INFO]: [WorldEdit] Default configuration file written: config.yml
[20:44:33 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:44:33 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[20:44:48 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:44:49 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[20:44:49 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[20:44:49 INFO]: [Chronicle] WorldEdit integration attached.
[20:44:49 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1666ms (backend=mysql, server-id=server-1, locale=en_US)
[20:46:55 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:46:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[20:48:46] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:02:54] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:03:17] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:03:28] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:03:28] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
[21:06:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:09:37] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:09:56] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[21:10:08] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:10:08] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
[21:10:13] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:10:13] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
[21:10:18] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:10:18] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
[21:11:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 20:43 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7205ms)
[PASS] T02-block-break-capture (2724ms)
[PASS] T03-blockstate-fidelity (4572ms)
[PASS] T04-rollback-basic (10610ms)
[PASS] T05-restore-basic (6571ms)
[PASS] T07-conflict-skip-policy (11360ms)
[PASS] T08-container-transactions (7491ms)
[PASS] T09-lookup-filters (37ms)
[PASS] T10-undo-journal (17115ms)
[PASS] T11-sign-text (4710ms)
[PASS] T12-multiblock-door (3656ms)
[PASS] T13-integrity-verify (3075ms)
[PASS] T14-checkpoint-roundtrip (15972ms)
[PASS] T15-permission-separation (3311ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3636ms)
[PASS] T19-inventory-restore (2174ms)
[PASS] T21-multi-click-no-double-count (5201ms)
[PASS] T22-worldedit-integration (16293ms)
[PASS] T24-hash-chain-tamper-detection (9641ms)
[PASS] T25-overwrite-permission-gate (3823ms)
[PASS] T26-purge-safety (6077ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (77061ms)
[PASS] T29-recovery-after-crash (17553ms)
[PASS] T32-undo-inventory-owner-not-requester (27792ms)
[PASS] T31-version-subcommand (92ms)
[PASS] T30-multiblock-partner-capture (14829ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58281ms)
[PASS] T34-payload-format-coexistence (44ms)
[PASS] T35-burst-no-loss-and-ordering (36077ms)
[PASS] T36-concurrent-actors-attribution (32991ms)
[PASS] T37-perf-counters-reconcile (526ms)
[PASS] T38-shutdown-under-load-durability (74790ms)
[FAIL] T39-db-unavailable-spill-and-replay (327836ms)
[FAIL] T40-worker-exception-spill-and-replay (77440ms)
[PASS] T41-disk-full-fails-visibly (81979ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (51ms)
[FAIL] T49-resume-after-crash (188227ms)
[FAIL] T50-resume-idempotent (62ms)
[FAIL] T51-resume-refuses-conflict (108120ms)
retrying failed tests: T39 T40 T42 T49 T50 T51
[FAIL] T39-db-unavailable-spill-and-replay (26709ms)
[FAIL] T40-worker-exception-spill-and-replay (78461ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (43ms)
[FAIL] T49-resume-after-crash (108911ms)
[FAIL] T50-resume-idempotent (18318ms)
[FAIL] T51-resume-refuses-conflict (111601ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 36,
  "failed": [
    "T39-db-unavailable-spill-and-replay",
    "T40-worker-exception-spill-and-replay",
    "T42-sequence-monotonic-across-spill-replay",
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict"
  ],
  "jar_sha256": [
    "1221c7689bf017c30f40e290d84ac8c02b97f9b642223cb494067a995f198ae2"
  ]
}
```
