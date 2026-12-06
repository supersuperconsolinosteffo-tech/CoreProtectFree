# Database end-to-end world evidence

Run: 47700878477  Commit: 841c10eaf620e0d12c975d9d4294c07f732d882d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6459ms)
[PASS] T02-block-break-capture (2653ms)
[PASS] T03-blockstate-fidelity (3375ms)
[PASS] T04-rollback-basic (9425ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10176ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16863ms)
[PASS] T08-container-transactions (6307ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15954ms)
[PASS] T11-sign-text (3466ms)
[PASS] T12-multiblock-door (3687ms)
[PASS] T13-integrity-verify (3056ms)
[PASS] T14-checkpoint-roundtrip (15920ms)
[PASS] T15-permission-separation (3278ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3599ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4184ms)
[PASS] T22-worldedit-integration (16167ms)
[PASS] T24-hash-chain-tamper-detection (9548ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (59085ms)
[PASS] T29-recovery-after-crash (10777ms)
[FAIL] T32-undo-inventory-owner-not-requester (21740ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (73ms)
[PASS] T30-multiblock-partner-capture (15058ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24989ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5581}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (87452ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 73, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5581}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796591353875, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591356128, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591357231, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591364193, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591370954, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591387181, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591395955, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591396707, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591406629, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591414797, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796591411994, 'packet': 'position', 'x': 390.9, 'y': -59.364, 'z': 399.024, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591412043, 'packet': 'position', 'x': 390.719, 'y': -59.173, 'z': 399.106, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591412093, 'packet': 'position', 'x': 390.555, 'y': -59.064, 'z': 399.181, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591412144, 'packet': 'position', 'x': 390.405, 'y': -59.035, 'z': 399.25, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591412194, 'packet': 'position', 'x': 390.269, 'y': -59.086, 'z': 399.312, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591412244, 'packet': 'position', 'x': 390.145, 'y': -59.214, 'z': 399.368, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591412294, 'packet': 'position', 'x': 390.032, 'y': -59.418, 'z': 399.42, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591412343, 'packet': 'position', 'x': 389.929, 'y': -59.696, 'z': 399.467, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591412393, 'packet': 'position', 'x': 389.836, 'y': -60, 'z': 399.509, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591412443, 'packet': 'position', 'x': 389.751, 'y': -60, 'z': 399.548, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591412493, 'packet': 'position', 'x': 389.705, 'y': -60, 'z': 399.569, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591412544, 'packet': 'position', 'x': 389.679, 'y': -60, 'z': 399.581, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591412594, 'packet': 'position', 'x': 389.665, 'y': -60, 'z': 399.587, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591412643, 'packet': 'position', 'x': 389.658, 'y': -60, 'z': 399.59, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591412694, 'packet': 'position', 'x': 389.654, 'y': -60, 'z': 399.59, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591414708, 'packet': 'position_look', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591414747, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591414797, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591415756, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591416763, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591417762, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591418765, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591419768, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591420770, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591421771, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796591395887, 'dir': 'in', 'teleportId': 72, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591395887, 'dir': 'out', 'confirmId': 72}, {'atMs': 1796591395887, 'dir': 'in', 'teleportId': 73, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591395887, 'dir': 'out', 'confirmId': 73}, {'atMs': 1796591395888, 'dir': 'in', 'teleportId': 74, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591395888, 'dir': 'out', 'confirmId': 74}, {'atMs': 1796591395888, 'dir': 'in', 'teleportId': 75, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591395888, 'dir': 'out', 'confirmId': 75}, {'atMs': 1796591395888, 'dir': 'in', 'teleportId': 76, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591395888, 'dir': 'out', 'confirmId': 76}, {'atMs': 1796591395889, 'dir': 'in', 'teleportId': 77, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591395889, 'dir': 'out', 'confirmId': 77}, {'atMs': 1796591396613, 'dir': 'in', 'teleportId': 78, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591396613, 'dir': 'out', 'confirmId': 78}, {'atMs': 1796591405839, 'dir': 'in', 'teleportId': 79, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591405839, 'dir': 'out', 'confirmId': 79}, {'atMs': 1796591406571, 'dir': 'in', 'teleportId': 80, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591406571, 'dir': 'out', 'confirmId': 80}, {'atMs': 1796591413208, 'dir': 'in', 'teleportId': 81, 'x': -8.5, 'y': -60, 'z': 0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591413208, 'dir': 'out', 'confirmId': 81}], 'client_now': {'x': -8.5, 'y': -60, 'z': 0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796591446197, 'dir': 'out', 'confirmId': 239}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57588ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35779ms)
[PASS] T36-concurrent-actors-attribution (32471ms)
[PASS] T37-perf-counters-reconcile (516ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60013ms)
[PASS] T39-db-unavailable-spill-and-replay (157554ms)
[PASS] T40-worker-exception-spill-and-replay (79827ms)
[PASS] T41-disk-full-fails-visibly (82559ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86379ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 11776/27648 processed, 11776 applied, 0 skipped.', '[Chronicle] Progress: 27136/27648 processed, 27136 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (90768ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Slime']
[PASS] T50-resume-idempotent (17090ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #16 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (87214ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76628ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51203ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4104 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4104 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4109 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.0s; peak=4109 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.519 us/event over 21807 samples
[PASS] T55-api-flood-backpressure (139392ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (50485ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (114418ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1593.9s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 32/36 passed, 4 failed, 0 not run
    failed: T32-undo-inventory-owner-not-requester T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T32 T56 T58 T59
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T32-undo-inventory-owner-not-requester (22370ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6904}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3933}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (126604ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 222, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6904}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796592709890, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592709991, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592725955, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592726705, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592736168, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796592733814, 'packet': 'position', 'x': 394.172, 'y': -59.396, 'z': 393.837, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592733864, 'packet': 'position', 'x': 394.176, 'y': -59.447, 'z': 393.739, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592733914, 'packet': 'position', 'x': 394.179, 'y': -59.575, 'z': 393.65, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592733963, 'packet': 'position', 'x': 394.179, 'y': -59.779, 'z': 393.569, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592734014, 'packet': 'position', 'x': 394.179, 'y': -60, 'z': 393.495, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592734064, 'packet': 'position', 'x': 394.179, 'y': -60, 'z': 393.428, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592734114, 'packet': 'position', 'x': 394.179, 'y': -60, 'z': 393.391, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592734164, 'packet': 'position', 'x': 394.093, 'y': -59.725, 'z': 393.179, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592734214, 'packet': 'position', 'x': 394.045, 'y': -59.534, 'z': 393.063, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592734264, 'packet': 'position', 'x': 394.003, 'y': -59.425, 'z': 392.957, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592734314, 'packet': 'position', 'x': 393.963, 'y': -59.396, 'z': 392.861, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592734364, 'packet': 'position', 'x': 393.928, 'y': -59.447, 'z': 392.774, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592734414, 'packet': 'position', 'x': 393.895, 'y': -59.575, 'z': 392.694, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592734464, 'packet': 'position', 'x': 393.866, 'y': -59.779, 'z': 392.622, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592734514, 'packet': 'position', 'x': 393.839, 'y': -60, 'z': 392.556, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592734563, 'packet': 'position', 'x': 393.815, 'y': -60, 'z': 392.496, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592736082, 'packet': 'position_look', 'x': -5.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592736117, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592736168, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592737123, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592738127, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592739128, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592740135, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592741139, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592742144, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796592725892, 'dir': 'in', 'teleportId': 1145, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592725892, 'dir': 'out', 'confirmId': 1145}, {'atMs': 1796592725894, 'dir': 'in', 'teleportId': 1146, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592725894, 'dir': 'out', 'confirmId': 1146}, {'atMs': 1796592725895, 'dir': 'in', 'teleportId': 1147, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592725895, 'dir': 'out', 'confirmId': 1147}, {'atMs': 1796592725895, 'dir': 'in', 'teleportId': 1148, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592725895, 'dir': 'out', 'confirmId': 1148}, {'atMs': 1796592725895, 'dir': 'in', 'teleportId': 1149, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592725895, 'dir': 'out', 'confirmId': 1149}, {'atMs': 1796592725895, 'dir': 'in', 'teleportId': 1150, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592725895, 'dir': 'out', 'confirmId': 1150}, {'atMs': 1796592725895, 'dir': 'in', 'teleportId': 1151, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592725895, 'dir': 'out', 'confirmId': 1151}, {'atMs': 1796592725896, 'dir': 'in', 'teleportId': 1152, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592725896, 'dir': 'out', 'confirmId': 1152}, {'atMs': 1796592726623, 'dir': 'in', 'teleportId': 1153, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592726623, 'dir': 'out', 'confirmId': 1153}, {'atMs': 1796592734582, 'dir': 'in', 'teleportId': 1154, 'x': -5.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592734582, 'dir': 'out', 'confirmId': 1154}], 'client_now': {'x': -6.842482714759068, 'y': -60, 'z': -2.031299382334526, 'onGround': True, 'velocity': {'x': -0.0026886347068658736, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796592766225, 'dir': 'out', 'confirmId': 1413}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (1, {'ok': True, 'id': 239, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3933}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796592755571, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592766482, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592775096, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592775798, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592782301, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796592779850, 'packet': 'position', 'x': 397.325, 'y': -58.725, 'z': 398.37, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592779900, 'packet': 'position', 'x': 397.229, 'y': -58.534, 'z': 398.298, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592779951, 'packet': 'position', 'x': 397.142, 'y': -58.425, 'z': 398.234, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592780000, 'packet': 'position', 'x': 397.063, 'y': -58.396, 'z': 398.175, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592780050, 'packet': 'position', 'x': 396.991, 'y': -58.447, 'z': 398.121, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592780100, 'packet': 'position', 'x': 396.925, 'y': -58.575, 'z': 398.072, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592780151, 'packet': 'position', 'x': 396.866, 'y': -58.779, 'z': 398.028, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592780201, 'packet': 'position', 'x': 396.811, 'y': -59, 'z': 397.987, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592780250, 'packet': 'position', 'x': 396.762, 'y': -59, 'z': 397.951, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592780301, 'packet': 'position', 'x': 396.735, 'y': -59, 'z': 397.931, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592780350, 'packet': 'position', 'x': 396.72, 'y': -59, 'z': 397.92, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592780400, 'packet': 'position', 'x': 396.712, 'y': -59, 'z': 397.914, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592780450, 'packet': 'position', 'x': 396.708, 'y': -59, 'z': 397.91, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592782233, 'packet': 'position_look', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592782251, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592782301, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592783253, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592784256, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592785258, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592786260, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592787259, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592788260, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592789261, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592790261, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592791266, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796592765122, 'dir': 'in', 'teleportId': 1407, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592765122, 'dir': 'out', 'confirmId': 1407}, {'atMs': 1796592765122, 'dir': 'in', 'teleportId': 1408, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592765122, 'dir': 'out', 'confirmId': 1408}, {'atMs': 1796592765123, 'dir': 'in', 'teleportId': 1409, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592765123, 'dir': 'out', 'confirmId': 1409}, {'atMs': 1796592765123, 'dir': 'in', 'teleportId': 1410, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592765123, 'dir': 'out', 'confirmId': 1410}, {'atMs': 1796592765123, 'dir': 'in', 'teleportId': 1411, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592765123, 'dir': 'out', 'confirmId': 1411}, {'atMs': 1796592766224, 'dir': 'in', 'teleportId': 1412, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592766224, 'dir': 'out', 'confirmId': 1412}, {'atMs': 1796592766225, 'dir': 'in', 'teleportId': 1413, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592766225, 'dir': 'out', 'confirmId': 1413}, {'atMs': 1796592775009, 'dir': 'in', 'teleportId': 1414, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592775009, 'dir': 'out', 'confirmId': 1414}, {'atMs': 1796592775745, 'dir': 'in', 'teleportId': 1415, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592775745, 'dir': 'out', 'confirmId': 1415}, {'atMs': 1796592780733, 'dir': 'in', 'teleportId': 1416, 'x': -5.5, 'y': -60, 'z': 4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592780733, 'dir': 'out', 'confirmId': 1416}], 'client_now': {'x': -3.340550910787996, 'y': -63, 'z': 9.58908183572674, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0.0029282329620926232}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796592815323, 'dir': 'out', 'confirmId': 1533}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 2
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 55, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 59, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 63, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50356ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48093ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 247.4s (engine=mysql)
  [real-client] 2/4 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[21:04:26 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:04:27 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1902ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:04:34 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:04:36 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@6e40a660]
[21:04:36 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:04:36 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:04:36 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:04:42 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:04:42 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[21:04:42 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[21:04:43 INFO]: [Chronicle] WorldEdit integration attached.
[21:04:43 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 710ms (backend=mysql, server-id=server-1, locale=en_US)
[21:06:56 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:06:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:08:29] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:22:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:22:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:22:46] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:23:59] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:24:13] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[21:39:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:39:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:39:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:39:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:39:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:39:36] [RCON Client /127.0.0.1 #956/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:04:11] [Server thread/WARN]: TestBot moved too quickly! 399.0,44.0,612.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:38:49] [Server thread/WARN]: TestBot moved too quickly! 31006.0,1.0,1011.0
[21:39:35] [Server thread/INFO]: TestBot lost connection: Server closed
[21:39:35] [Server thread/INFO]: TestBotB lost connection: Server closed
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:02:03] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,4.0,71997.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:14] [Server thread/WARN]: TestBot moved too quickly! 403.0,44.0,611.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:03:15] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[22:04:11] [Server thread/WARN]: TestBot moved too quickly! 399.0,44.0,612.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[22:04:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 21:04 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6459ms)
[PASS] T02-block-break-capture (2653ms)
[PASS] T03-blockstate-fidelity (3375ms)
[PASS] T04-rollback-basic (9425ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10176ms)
[PASS] T52-conflict-skip-is-reported (16863ms)
[PASS] T08-container-transactions (6307ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15954ms)
[PASS] T11-sign-text (3466ms)
[PASS] T12-multiblock-door (3687ms)
[PASS] T13-integrity-verify (3056ms)
[PASS] T14-checkpoint-roundtrip (15920ms)
[PASS] T15-permission-separation (3278ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3599ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4184ms)
[PASS] T22-worldedit-integration (16167ms)
[PASS] T24-hash-chain-tamper-detection (9548ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (59085ms)
[PASS] T29-recovery-after-crash (10777ms)
[FAIL] T32-undo-inventory-owner-not-requester (21740ms)
[PASS] T31-version-subcommand (73ms)
[PASS] T30-multiblock-partner-capture (15058ms)
[PASS] T57-interaction-ack-is-authoritative (24989ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (87452ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57588ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35779ms)
[PASS] T36-concurrent-actors-attribution (32471ms)
[PASS] T37-perf-counters-reconcile (516ms)
[PASS] T38-shutdown-under-load-durability (60013ms)
[PASS] T39-db-unavailable-spill-and-replay (157554ms)
[PASS] T40-worker-exception-spill-and-replay (79827ms)
[PASS] T41-disk-full-fails-visibly (82559ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86379ms)
[PASS] T49-resume-after-crash (90768ms)
[PASS] T50-resume-idempotent (17090ms)
[PASS] T51-resume-refuses-conflict (87214ms)
[PASS] T53-unloaded-chunks-during-operation (76628ms)
[PASS] T54-concurrent-rollback-requests (51203ms)
[PASS] T55-api-flood-backpressure (139392ms)
[FAIL] T56-unsupported-recovery-is-refused (50485ms)
[FAIL] T59-nonfinite-movement-never-teleported (114418ms)
retrying failed tests: T32 T56 T58 T59
[PASS] T32-undo-inventory-owner-not-requester (22370ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (126604ms)
[FAIL] T56-unsupported-recovery-is-refused (50356ms)
[PASS] T59-nonfinite-movement-never-teleported (48093ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
