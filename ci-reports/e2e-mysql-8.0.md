# Database end-to-end world evidence

Run: 46754107225  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7289ms)
[PASS] T02-block-break-capture (2757ms)
[PASS] T03-blockstate-fidelity (4532ms)
[PASS] T04-rollback-basic (10662ms)
[PASS] T05-restore-basic (6550ms)
[PASS] T07-conflict-skip-policy (11390ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply', '[Chronicle]   block: 1', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 3']
[FAIL] T52-conflict-skip-is-reported (13687ms)
       a conflicting position must not be overwritten by the default SKIP policy
[PASS] T08-container-transactions (6491ms)
[PASS] T09-lookup-filters (39ms)
[PASS] T10-undo-journal (17170ms)
[PASS] T11-sign-text (4703ms)
[PASS] T12-multiblock-door (3608ms)
[PASS] T13-integrity-verify (3079ms)
[PASS] T14-checkpoint-roundtrip (15971ms)
[PASS] T15-permission-separation (3314ms)
[PASS] T16-dashboard-security (33ms)
[PASS] T17-i18n-completeness (40ms)
[PASS] T18-italian-locale-live (3648ms)
[PASS] T19-inventory-restore (2182ms)
[PASS] T21-multi-click-no-double-count (5233ms)
[PASS] T22-worldedit-integration (18342ms)
[PASS] T24-hash-chain-tamper-detection (10698ms)
[PASS] T25-overwrite-permission-gate (3832ms)
[PASS] T26-purge-safety (6084ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (79040ms)
[PASS] T29-recovery-after-crash (17664ms)
[PASS] T32-undo-inventory-owner-not-requester (27803ms)
[PASS] T31-version-subcommand (98ms)
[PASS] T30-multiblock-partner-capture (14807ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58401ms)
[PASS] T34-payload-format-coexistence (46ms)
[PASS] T35-burst-no-loss-and-ordering (36212ms)
[PASS] T36-concurrent-actors-attribution (33067ms)
[PASS] T37-perf-counters-reconcile (580ms)
       queue depth at stop=0 peak=2915 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (75705ms)
[PASS] T39-db-unavailable-spill-and-replay (172348ms)
[PASS] T40-worker-exception-spill-and-replay (79735ms)
[PASS] T41-disk-full-fails-visibly (90213ms)
[PASS] T42-sequence-monotonic-across-spill-replay (94867ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27645 applied=512 pending=27133
       [coverage] region events=27648 plan rows=27645 uncovered=3 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 35451, 'seq': 31365, 'time': 1796163198766, 'x': 710, 'y': -59, 'z': 784, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 56994, 'seq': 52908, 'time': 1796163201895, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 56973, 'seq': 52887, 'time': 1796163201680, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 48014, 'seq': 43928, 'time': 1796163199412, 'x': 744, 'y': -58, 'z': 722, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 56768, 'seq': 52682, 'time': 1796163200294, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 53599, 'seq': 49513, 'time': 1796163199590, 'x': 784, 'y': -59, 'z': 747, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 56995, 'seq': 52909, 'time': 1796163201901, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 56974, 'seq': 52888, 'time': 1796163201687, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
       [resume] resume applied=27645 of plan=27645 (flags at crash: 512)
[PASS] T49-resume-after-crash (146440ms)
       [idempotent] resume replies: []
[FAIL] T50-resume-idempotent (11945ms)
       the refusal must be explained to the operator, got: []
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #15 RESUME COMPLETED plan=27645 applied=27645 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27645 applied=27645 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27645 applied=27645 centre=True
       [coverage] region events=27648 plan rows=27645 uncovered=3 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 63741, 'seq': 59655, 'time': 1796163356511, 'x': 1214, 'y': -59, 'z': 1207, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90701, 'seq': 86615, 'time': 1796163357618, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 70741, 'seq': 66655, 'time': 1796163356705, 'x': 1281, 'y': -59, 'z': 1292, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90700, 'seq': 86614, 'time': 1796163357612, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 86418, 'seq': 82332, 'time': 1796163357048, 'x': 1248, 'y': -59, 'z': 1248, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 94190, 'seq': 90104, 'time': 1796163455458, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}, {'id': 94185, 'seq': 90099, 'time': 1796163453348, 'category': 8, 'action': 12, 'cause': 'quit', 'reverted': 0, 'actor': 'TestBot'}, {'id': 93836, 'seq': 89750, 'time': 1796163450328, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}, {'id': 93829, 'seq': 89743, 'time': 1796163448206, 'category': 8, 'action': 12, 'cause': 'quit', 'reverted': 0, 'actor': 'TestBot'}]
       [cmd] no answer to '/chronicle resume 16 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 16 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 16 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (150013ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161576455 w:world r:104 a:[block]'; #15 RESUME COMPLETED applied=27645 skipped=0 conflicts=0 params='resume-of:14'; #14 ROLLBACK COMPLETED applied=27645 skipped=0 conflicts=0 params='u:TestBot since:1796161420813 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796162419246 w:world r:24 a:[block]'; #12 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796162486498 w:world r:12 a:[block]'; #11 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:10'
------------------------------------------------------------------------
43/46 passed, 3 failed, 0 not run in 1252.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T50 T51 T52
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply', '[Chronicle]   block: 1', '[Chronicle] Operation 17 started (1 changes queued).', '[Chronicle] Operation 17 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 17']
[FAIL] T52-conflict-skip-is-reported (17117ms)
       a conflicting position must not be overwritten by the default SKIP policy
       [idempotent] resume replies: []
[FAIL] T50-resume-idempotent (11922ms)
       the refusal must be explained to the operator, got: []
       [crash] //set gave no completion reply (attempt 1/3): ['Make a region selection first.', 'TestBot joined the game']
       [crash] //set gave no completion reply (attempt 2/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] //set gave no completion reply (attempt 3/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #17 ROLLBACK COMPLETED plan=1 applied=1 centre=True
       [crash] newest op #17 ROLLBACK COMPLETED plan=1 applied=1 centre=True
       [crash] newest op #18 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27133 uncovered=515 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 63741, 'seq': 59655, 'time': 1796163356511, 'x': 1214, 'y': -59, 'z': 1207, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90701, 'seq': 86615, 'time': 1796163357618, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 70741, 'seq': 66655, 'time': 1796163356705, 'x': 1281, 'y': -59, 'z': 1292, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90700, 'seq': 86614, 'time': 1796163357612, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 86418, 'seq': 82332, 'time': 1796163357048, 'x': 1248, 'y': -59, 'z': 1248, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 98048, 'seq': 93962, 'time': 1796163647903, 'category': 4, 'action': 6, 'cause': 'player-death:suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 97868, 'seq': 93782, 'time': 1796163645193, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}, {'id': 97860, 'seq': 93774, 'time': 1796163587986, 'category': 4, 'action': 6, 'cause': 'player-death:suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 97688, 'seq': 93602, 'time': 1796163584917, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}]
       [coverage] uncovered {'id': 90184, 'seq': 86098, 'time': 1796163357115, 'x': 1294, 'y': -57, 'z': 1232, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 90185, 'seq': 86099, 'time': 1796163357115, 'x': 1293, 'y': -57, 'z': 1232, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 90186, 'seq': 86100, 'time': 1796163357115, 'x': 1288, 'y': -57, 'z': 1248, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 90187, 'seq': 86101, 'time': 1796163357115, 'x': 1290, 'y': -57, 'z': 1228, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 90188, 'seq': 86102, 'time': 1796163357115, 'x': 1282, 'y': -57, 'z': 1228, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 90189, 'seq': 86103, 'time': 1796163357116, 'x': 1285, 'y': -58, 'z': 1277, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 90190, 'seq': 86104, 'time': 1796163357116, 'x': 1285, 'y': -59, 'z': 1257, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 90191, 'seq': 86105, 'time': 1796163357116, 'x': 1293, 'y': -57, 'z': 1263, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 90192, 'seq': 86106, 'time': 1796163357116, 'x': 1294, 'y': -58, 'z': 1265, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (171480ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #18 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161781856 w:world r:104 a:[block]'; #17 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796163390908 w:world r:4 a:[block]'; #16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161576455 w:world r:104 a:[block]'; #15 RESUME COMPLETED applied=27645 skipped=0 conflicts=0 params='resume-of:14'; #14 ROLLBACK COMPLETED applied=27645 skipped=0 conflicts=0 params='u:TestBot since:1796161420813 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796162419246 w:world r:24 a:[block]'
------------------------------------------------------------------------
0/3 passed, 3 failed, 0 not run in 200.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[21:56:27 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:56:30 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3452ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:56:42 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:56:46 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1f1150b2]
[21:56:46 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:56:46 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:56:46 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:57:01 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:57:02 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[21:57:02 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:57:02 INFO]: [Chronicle] WorldEdit integration attached.
[21:57:02 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1124ms (backend=mysql, server-id=server-1, locale=en_US)
[21:59:20 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:59:23 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:01:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:14:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:15:10] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:15:21] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:15:21] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:15:39] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:15:50] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:15:50] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:17:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:17:37] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[22:17:48] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:17:48] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:17:53] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[22:18:03] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:18:03] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:18:07] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[22:18:17] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:18:17] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:18:39] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:18:49] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:18:49] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:20:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:21:00] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
[22:21:10] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:21:10] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:21:16] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
[22:21:26] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:21:26] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:21:28] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
[22:21:38] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:21:38] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:06] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:12:35] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:12:35] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:12:35] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:12:35] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:12:38] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 75dbeec2-84dd-48be-8139-f018fd6cf188, mapped to Chicken['Chicken'/12, uuid='75dbeec2-84dd-48be-8139-f018fd6cf188', l='ServerLevel[world]', x=27053.20, y=-60.00, z=1023.12, cpos=[1690, 63], tl=4240, v=true], can't add Chicken['Chicken'/26, uuid='75dbeec2-84dd-48be-8139-f018fd6cf188', l='ServerLevel[world]', x=27056.83, y=-60.00, z=1039.17, cpos=[1691, 64], tl=3380, v=false]
[22:12:38] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: c204a4f6-bf87-4763-a9e4-fd5ca8a75754, mapped to Slime['Slime'/17, uuid='c204a4f6-bf87-4763-a9e4-fd5ca8a75754', l='ServerLevel[world]', x=26978.64, y=-60.00, z=1028.33, cpos=[1686, 64], tl=2154, v=true], can't add Slime['Slime'/37, uuid='c204a4f6-bf87-4763-a9e4-fd5ca8a75754', l='ServerLevel[world]', x=26973.85, y=-60.00, z=1028.39, cpos=[1685, 64], tl=20, v=false]
[22:12:43] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 75dbeec2-84dd-48be-8139-f018fd6cf188, mapped to Chicken['Chicken'/12, uuid='75dbeec2-84dd-48be-8139-f018fd6cf188', l='ServerLevel[world]', x=27053.20, y=-60.00, z=1023.12, cpos=[1690, 63], tl=4241, v=true], can't add Chicken['Chicken'/123, uuid='75dbeec2-84dd-48be-8139-f018fd6cf188', l='ServerLevel[world]', x=27042.12, y=-60.00, z=1064.79, cpos=[1690, 66], tl=866, v=false]
[22:12:43] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: dc5dae6f-6d41-43ac-8fc2-2087c03367ea, mapped to Chicken['Chicken'/131, uuid='dc5dae6f-6d41-43ac-8fc2-2087c03367ea', l='ServerLevel[world]', x=27005.71, y=-60.00, z=1069.82, cpos=[1687, 66], tl=1702, v=true], can't add Chicken['Chicken'/139, uuid='dc5dae6f-6d41-43ac-8fc2-2087c03367ea', l='ServerLevel[world]', x=27010.92, y=-60.00, z=1065.07, cpos=[1688, 66], tl=866, v=false]
[22:12:43] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: f8c44296-ad38-4e95-887a-8cba4ec7e9ed, mapped to Slime['Slime'/132, uuid='f8c44296-ad38-4e95-887a-8cba4ec7e9ed', l='ServerLevel[world]', x=27007.70, y=-60.00, z=1069.02, cpos=[1687, 66], tl=2481, v=true], can't add Slime['Slime'/143, uuid='f8c44296-ad38-4e95-887a-8cba4ec7e9ed', l='ServerLevel[world]', x=27013.08, y=-60.00, z=1067.34, cpos=[1688, 66], tl=985, v=false]
[22:12:43] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 6972c7a7-7c07-4066-99fb-151879421b09, mapped to Slime['Slime'/138, uuid='6972c7a7-7c07-4066-99fb-151879421b09', l='ServerLevel[world]', x=27008.70, y=-60.00, z=1060.30, cpos=[1688, 66], tl=1058, v=true], can't add Slime['Slime'/170, uuid='6972c7a7-7c07-4066-99fb-151879421b09', l='ServerLevel[world]', x=27006.63, y=-60.00, z=1072.30, cpos=[1687, 67], tl=1892, v=false]
[22:13:20] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 2551ms or 51 ticks behind
[22:14:39] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:14:39] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:14:39] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:14:39] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:14:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:15:23] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 11972ms or 239 ticks behind
[22:15:50] [spark-async-sampler-worker-thread/WARN]: [spark] Timed out waiting for world statistics
[22:15:51] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 11488ms or 229 ticks behind
[22:17:12] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:17:12] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:17:12] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:17:12] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:17:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:17:51] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 12926ms or 258 ticks behind
[22:18:18] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10920ms or 218 ticks behind
[22:18:50] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 11533ms or 230 ticks behind
[22:20:37] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:20:37] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:20:37] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:20:37] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:20:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:21:15] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 14260ms or 285 ticks behind
[22:21:39] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9307ms or 186 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 21:56 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7289ms)
[PASS] T02-block-break-capture (2757ms)
[PASS] T03-blockstate-fidelity (4532ms)
[PASS] T04-rollback-basic (10662ms)
[PASS] T05-restore-basic (6550ms)
[PASS] T07-conflict-skip-policy (11390ms)
[FAIL] T52-conflict-skip-is-reported (13687ms)
[PASS] T08-container-transactions (6491ms)
[PASS] T09-lookup-filters (39ms)
[PASS] T10-undo-journal (17170ms)
[PASS] T11-sign-text (4703ms)
[PASS] T12-multiblock-door (3608ms)
[PASS] T13-integrity-verify (3079ms)
[PASS] T14-checkpoint-roundtrip (15971ms)
[PASS] T15-permission-separation (3314ms)
[PASS] T16-dashboard-security (33ms)
[PASS] T17-i18n-completeness (40ms)
[PASS] T18-italian-locale-live (3648ms)
[PASS] T19-inventory-restore (2182ms)
[PASS] T21-multi-click-no-double-count (5233ms)
[PASS] T22-worldedit-integration (18342ms)
[PASS] T24-hash-chain-tamper-detection (10698ms)
[PASS] T25-overwrite-permission-gate (3832ms)
[PASS] T26-purge-safety (6084ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (79040ms)
[PASS] T29-recovery-after-crash (17664ms)
[PASS] T32-undo-inventory-owner-not-requester (27803ms)
[PASS] T31-version-subcommand (98ms)
[PASS] T30-multiblock-partner-capture (14807ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58401ms)
[PASS] T34-payload-format-coexistence (46ms)
[PASS] T35-burst-no-loss-and-ordering (36212ms)
[PASS] T36-concurrent-actors-attribution (33067ms)
[PASS] T37-perf-counters-reconcile (580ms)
[PASS] T38-shutdown-under-load-durability (75705ms)
[PASS] T39-db-unavailable-spill-and-replay (172348ms)
[PASS] T40-worker-exception-spill-and-replay (79735ms)
[PASS] T41-disk-full-fails-visibly (90213ms)
[PASS] T42-sequence-monotonic-across-spill-replay (94867ms)
[PASS] T49-resume-after-crash (146440ms)
[FAIL] T50-resume-idempotent (11945ms)
[FAIL] T51-resume-refuses-conflict (150013ms)
retrying failed tests: T50 T51 T52
[FAIL] T52-conflict-skip-is-reported (17117ms)
[FAIL] T50-resume-idempotent (11922ms)
[FAIL] T51-resume-refuses-conflict (171480ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 40,
  "failed": [
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict",
    "T52-conflict-skip-is-reported"
  ],
  "jar_sha256": [
    "fd9bf93fc9bd675ba4061086c5e80236aa75d71007a1c8a105eb8d3c3ab59f5e"
  ]
}
```
