## Provenance

```
commit=11f6c470d1b6d9ba2094b82fbe6833188f0f9b76
run_id=47795996509
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-07T11:03:27Z
```
# Real-server integration evidence

Run: 47795996509  Commit: 11f6c470d1b6d9ba2094b82fbe6833188f0f9b76
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5548ms)
[PASS] T02-block-break-capture (2627ms)
[PASS] T03-blockstate-fidelity (3382ms)
[PASS] T04-rollback-basic (9443ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10211ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16886ms)
[PASS] T08-container-transactions (6241ms)
[PASS] T09-lookup-filters (24ms)
[PASS] T10-undo-journal (15931ms)
[PASS] T11-sign-text (3478ms)
[PASS] T12-multiblock-door (3513ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3609ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (4174ms)
[PASS] T22-worldedit-integration (20426ms)
[PASS] T24-hash-chain-tamper-detection (9532ms)
[PASS] T25-overwrite-permission-gate (3776ms)
[PASS] T26-purge-safety (6051ms)
[PASS] T27-unbounded-query-refusal (2025ms)
[PASS] T28-crash-recovery (54277ms)
[PASS] T29-recovery-after-crash (9760ms)
[PASS] T32-undo-inventory-owner-not-requester (21479ms)
[PASS] T31-version-subcommand (72ms)
[PASS] T30-multiblock-partner-capture (14873ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24975ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (87101ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 66, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'no server block_change packet', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796638023678, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638035601, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638052038, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638053245, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638060061, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638066776, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638079146, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638091776, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638092577, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638103837, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796638100931, 'packet': 'position', 'x': 402.597, 'y': -60, 'z': 407.34, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638100981, 'packet': 'position', 'x': 402.597, 'y': -60, 'z': 407.345, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638101031, 'packet': 'position', 'x': 402.614, 'y': -59.639, 'z': 407.745, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101081, 'packet': 'position', 'x': 402.623, 'y': -59.364, 'z': 407.964, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101131, 'packet': 'position', 'x': 402.631, 'y': -59.173, 'z': 408.164, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101181, 'packet': 'position', 'x': 402.638, 'y': -59.064, 'z': 408.345, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101231, 'packet': 'position', 'x': 402.645, 'y': -59.035, 'z': 408.51, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101281, 'packet': 'position', 'x': 402.651, 'y': -59.086, 'z': 408.66, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101331, 'packet': 'position', 'x': 402.657, 'y': -59.214, 'z': 408.796, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101382, 'packet': 'position', 'x': 402.662, 'y': -59.418, 'z': 408.921, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101432, 'packet': 'position', 'x': 402.666, 'y': -59.696, 'z': 409.034, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638101482, 'packet': 'position', 'x': 402.671, 'y': -60, 'z': 409.137, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638101532, 'packet': 'position', 'x': 402.674, 'y': -60, 'z': 409.23, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638101582, 'packet': 'position', 'x': 402.674, 'y': -60, 'z': 409.282, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638101633, 'packet': 'position', 'x': 402.674, 'y': -60, 'z': 409.309, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638101682, 'packet': 'position', 'x': 402.674, 'y': -60, 'z': 409.325, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638101732, 'packet': 'position', 'x': 402.674, 'y': -60, 'z': 409.333, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638101783, 'packet': 'position', 'x': 402.674, 'y': -60, 'z': 409.338, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638103776, 'packet': 'position_look', 'x': -0.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638103786, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638103837, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638104787, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638105786, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638106787, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638107787, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796638091708, 'dir': 'in', 'teleportId': 34, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638091708, 'dir': 'out', 'confirmId': 34}, {'atMs': 1796638091709, 'dir': 'in', 'teleportId': 35, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638091709, 'dir': 'out', 'confirmId': 35}, {'atMs': 1796638091709, 'dir': 'in', 'teleportId': 36, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638091709, 'dir': 'out', 'confirmId': 36}, {'atMs': 1796638091710, 'dir': 'in', 'teleportId': 37, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638091710, 'dir': 'out', 'confirmId': 37}, {'atMs': 1796638091710, 'dir': 'in', 'teleportId': 38, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638091710, 'dir': 'out', 'confirmId': 38}, {'atMs': 1796638091710, 'dir': 'in', 'teleportId': 39, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638091710, 'dir': 'out', 'confirmId': 39}, {'atMs': 1796638091711, 'dir': 'in', 'teleportId': 40, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638091711, 'dir': 'out', 'confirmId': 40}, {'atMs': 1796638091711, 'dir': 'in', 'teleportId': 41, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638091711, 'dir': 'out', 'confirmId': 41}, {'atMs': 1796638092484, 'dir': 'in', 'teleportId': 42, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638092484, 'dir': 'out', 'confirmId': 42}, {'atMs': 1796638102275, 'dir': 'in', 'teleportId': 43, 'x': -0.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638102275, 'dir': 'out', 'confirmId': 43}], 'client_now': {'x': -0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796638132115, 'dir': 'out', 'confirmId': 141}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57839ms)
[PASS] T34-payload-format-coexistence (29ms)
[PASS] T35-burst-no-loss-and-ordering (35583ms)
[PASS] T36-concurrent-actors-attribution (32354ms)
[PASS] T37-perf-counters-reconcile (506ms)
       queue depth at stop=0 peak=2686 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57740ms)
[PASS] T39-db-unavailable-spill-and-replay (155394ms)
[PASS] T40-worker-exception-spill-and-replay (79750ms)
[PASS] T41-disk-full-fails-visibly (82543ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84385ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (84944ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17080ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (78034ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (74833ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).', '[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (49575ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3207 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3207 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3647 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=3647 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.944 us/event over 21841 samples
[PASS] T55-api-flood-backpressure (139079ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 302}
[FAIL] T56-unsupported-recovery-is-refused (50351ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (157507ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1607.9s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T58 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3049}]
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4685}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (159213ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 243, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3049}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796639407832, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639416549, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639417303, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639422909, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796639431182, 'packet': 'position', 'x': 4.338, 'y': -59.425, 'z': 1.126, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639431283, 'packet': 'position', 'x': 4.309, 'y': -59.396, 'z': 1.23, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639431283, 'packet': 'position', 'x': 4.283, 'y': -59.447, 'z': 1.326, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639431333, 'packet': 'position', 'x': 4.259, 'y': -59.575, 'z': 1.413, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639431383, 'packet': 'position', 'x': 4.238, 'y': -59.779, 'z': 1.491, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639431434, 'packet': 'position', 'x': 4.218, 'y': -60, 'z': 1.563, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639431485, 'packet': 'position', 'x': 4.2, 'y': -60, 'z': 1.629, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639431534, 'packet': 'position', 'x': 4.19, 'y': -60, 'z': 1.664, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639431585, 'packet': 'position', 'x': 4.185, 'y': -60, 'z': 1.684, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639431635, 'packet': 'position', 'x': 4.185, 'y': -60, 'z': 1.694, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639431685, 'packet': 'position', 'x': 4.185, 'y': -60, 'z': 1.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639431735, 'packet': 'position', 'x': 4.185, 'y': -60, 'z': 1.703, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639432287, 'packet': 'position', 'x': 4.123, 'y': -59.725, 'z': 1.913, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639432337, 'packet': 'position', 'x': 4.089, 'y': -59.534, 'z': 2.027, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639432387, 'packet': 'position', 'x': 4.058, 'y': -59.425, 'z': 2.131, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639432437, 'packet': 'position', 'x': 4.03, 'y': -59.396, 'z': 2.225, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639432486, 'packet': 'position', 'x': 4.004, 'y': -59.447, 'z': 2.312, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639432536, 'packet': 'position', 'x': 3.981, 'y': -59.575, 'z': 2.39, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639432587, 'packet': 'position', 'x': 3.96, 'y': -59.779, 'z': 2.461, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639432638, 'packet': 'position', 'x': 3.941, 'y': -60, 'z': 2.526, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639432688, 'packet': 'position', 'x': 3.923, 'y': -60, 'z': 2.585, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639432738, 'packet': 'position', 'x': 3.914, 'y': -60, 'z': 2.617, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639432788, 'packet': 'position', 'x': 3.908, 'y': -60, 'z': 2.635, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639432838, 'packet': 'position', 'x': 3.908, 'y': -60, 'z': 2.645, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639432889, 'packet': 'position', 'x': 3.908, 'y': -60, 'z': 2.65, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796639407550, 'dir': 'in', 'teleportId': 876, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639407550, 'dir': 'out', 'confirmId': 876}, {'atMs': 1796639407550, 'dir': 'in', 'teleportId': 877, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639407550, 'dir': 'out', 'confirmId': 877}, {'atMs': 1796639407551, 'dir': 'in', 'teleportId': 878, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639407551, 'dir': 'out', 'confirmId': 878}, {'atMs': 1796639407551, 'dir': 'in', 'teleportId': 879, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639407551, 'dir': 'out', 'confirmId': 879}, {'atMs': 1796639407551, 'dir': 'in', 'teleportId': 880, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639407551, 'dir': 'out', 'confirmId': 880}, {'atMs': 1796639407551, 'dir': 'in', 'teleportId': 881, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639407551, 'dir': 'out', 'confirmId': 881}, {'atMs': 1796639416477, 'dir': 'in', 'teleportId': 882, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639416477, 'dir': 'out', 'confirmId': 882}, {'atMs': 1796639416478, 'dir': 'in', 'teleportId': 883, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639416478, 'dir': 'out', 'confirmId': 883}, {'atMs': 1796639417206, 'dir': 'in', 'teleportId': 884, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639417206, 'dir': 'out', 'confirmId': 884}, {'atMs': 1796639421309, 'dir': 'in', 'teleportId': 885, 'x': 5.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639421309, 'dir': 'out', 'confirmId': 885}], 'client_now': {'x': 5.402921520790253, 'y': -60, 'z': 3.587293919250833, 'onGround': True, 'velocity': {'x': 0.033121766530045636, 'y': -0.0784000015258789, 'z': 0.005873336506781346}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796639466319, 'packet': 'position', 'x': 7.274, 'y': -59.396, 'z': 14.865, 'onGround': False, 'finite': True, 'dx': -0.012, 'dy': 0.029, 'dz': 0.098, 'gapMs': 50}, {'atMs': 1796639466369, 'packet': 'position', 'x': 7.263, 'y': -59.447, 'z': 14.954, 'onGround': False, 'finite': True, 'dx': -0.011, 'dy': -0.051, 'dz': 0.089, 'gapMs': 50}, {'atMs': 1796639466419, 'packet': 'position', 'x': 7.253, 'y': -59.575, 'z': 15.035, 'onGround': False, 'finite': True, 'dx': -0.01, 'dy': -0.128, 'dz': 0.081, 'gapMs': 50}, {'atMs': 1796639466469, 'packet': 'position', 'x': 7.244, 'y': -59.779, 'z': 15.109, 'onGround': False, 'finite': True, 'dx': -0.009, 'dy': -0.204, 'dz': 0.074, 'gapMs': 50}, {'atMs': 1796639466520, 'packet': 'position', 'x': 7.236, 'y': -60, 'z': 15.176, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': -0.221, 'dz': 0.067, 'gapMs': 51}, {'atMs': 1796639466569, 'packet': 'position', 'x': 7.228, 'y': -60, 'z': 15.237, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': 0, 'dz': 0.061, 'gapMs': 49}, {'atMs': 1796639466620, 'packet': 'position', 'x': 7.224, 'y': -60, 'z': 15.27, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': 0.033, 'gapMs': 51}, {'atMs': 1796639466670, 'packet': 'position', 'x': 7.224, 'y': -60, 'z': 15.289, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.019, 'gapMs': 50}, {'atMs': 1796639466720, 'packet': 'position', 'x': 7.224, 'y': -60, 'z': 15.299, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.01, 'gapMs': 50}, {'atMs': 1796639466769, 'packet': 'position', 'x': 7.224, 'y': -60, 'z': 15.304, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.005, 'gapMs': 49}, {'atMs': 1796639467171, 'packet': 'position', 'x': 7.173, 'y': -59.725, 'z': 15.516, 'onGround': False, 'finite': True, 'dx': -0.051, 'dy': 0.275, 'dz': 0.212, 'gapMs': 402}, {'atMs': 1796639467220, 'packet': 'position', 'x': 7.145, 'y': -59.534, 'z': 15.632, 'onGround': False, 'finite': True, 'dx': -0.028, 'dy': 0.191, 'dz': 0.116, 'gapMs': 49}, {'atMs': 1796639467271, 'packet': 'position', 'x': 7.119, 'y': -59.425, 'z': 15.737, 'onGround': False, 'finite': True, 'dx': -0.026, 'dy': 0.109, 'dz': 0.105, 'gapMs': 51}, {'atMs': 1796639467321, 'packet': 'position', 'x': 7.096, 'y': -59.396, 'z': 15.833, 'onGround': False, 'finite': True, 'dx': -0.023, 'dy': 0.029, 'dz': 0.096, 'gapMs': 50}, {'atMs': 1796639467372, 'packet': 'position', 'x': 7.075, 'y': -59.447, 'z': 15.921, 'onGround': False, 'finite': True, 'dx': -0.021, 'dy': -0.051, 'dz': 0.088, 'gapMs': 51}, {'atMs': 1796639467422, 'packet': 'position', 'x': 7.056, 'y': -59.575, 'z': 16, 'onGround': False, 'finite': True, 'dx': -0.019, 'dy': -0.128, 'dz': 0.079, 'gapMs': 50}, {'atMs': 1796639467471, 'packet': 'position', 'x': 7.038, 'y': -59.779, 'z': 16.072, 'onGround': False, 'finite': True, 'dx': -0.018, 'dy': -0.204, 'dz': 0.072, 'gapMs': 49}, {'atMs': 1796639467521, 'packet': 'position', 'x': 7.022, 'y': -60, 'z': 16.138, 'onGround': True, 'finite': True, 'dx': -0.016, 'dy': -0.221, 'dz': 0.066, 'gapMs': 50}, {'atMs': 1796639467571, 'packet': 'position', 'x': 7.008, 'y': -60, 'z': 16.198, 'onGround': True, 'finite': True, 'dx': -0.014, 'dy': 0, 'dz': 0.06, 'gapMs': 50}, {'atMs': 1796639467621, 'packet': 'position', 'x': 7, 'y': -60, 'z': 16.231, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': 0, 'dz': 0.033, 'gapMs': 50}, {'atMs': 1796639467671, 'packet': 'position', 'x': 6.995, 'y': -60, 'z': 16.248, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0.017, 'gapMs': 50}, {'atMs': 1796639467721, 'packet': 'position', 'x': 6.995, 'y': -60, 'z': 16.258, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.01, 'gapMs': 50}, {'atMs': 1796639467772, 'packet': 'position', 'x': 6.995, 'y': -60, 'z': 16.264, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.006, 'gapMs': 51}, {'atMs': 1796639468172, 'packet': 'position', 'x': 6.9, 'y': -59.725, 'z': 16.46, 'onGround': False, 'finite': True, 'dx': -0.095, 'dy': 0.275, 'dz': 0.196, 'gapMs': 400}, {'atMs': 1796639468223, 'packet': 'position', 'x': 6.848, 'y': -59.534, 'z': 16.567, 'onGround': False, 'finite': True, 'dx': -0.052, 'dy': 0.191, 'dz': 0.107, 'gapMs': 51}, {'atMs': 1796639468272, 'packet': 'position', 'x': 6.801, 'y': -59.425, 'z': 16.665, 'onGround': False, 'finite': True, 'dx': -0.047, 'dy': 0.109, 'dz': 0.098, 'gapMs': 49}, {'atMs': 1796639468322, 'packet': 'position', 'x': 6.757, 'y': -59.396, 'z': 16.753, 'onGround': False, 'finite': True, 'dx': -0.044, 'dy': 0.029, 'dz': 0.088, 'gapMs': 50}, {'atMs': 1796639468373, 'packet': 'position', 'x': 6.718, 'y': -59.447, 'z': 16.834, 'onGround': False, 'finite': True, 'dx': -0.039, 'dy': -0.051, 'dz': 0.081, 'gapMs': 51}, {'atMs': 1796639468424, 'packet': 'position', 'x': 6.682, 'y': -59.575, 'z': 16.908, 'onGround': False, 'finite': True, 'dx': -0.036, 'dy': -0.128, 'dz': 0.074, 'gapMs': 51}, {'atMs': 1796639468474, 'packet': 'position', 'x': 6.65, 'y': -59.779, 'z': 16.975, 'onGround': False, 'finite': True, 'dx': -0.032, 'dy': -0.204, 'dz': 0.067, 'gapMs': 50}, {'atMs': 1796639468523, 'packet': 'position', 'x': 6.62, 'y': -60, 'z': 17.036, 'onGround': True, 'finite': True, 'dx': -0.03, 'dy': -0.221, 'dz': 0.061, 'gapMs': 49}, {'atMs': 1796639468574, 'packet': 'position', 'x': 6.593, 'y': -60, 'z': 17.091, 'onGround': True, 'finite': True, 'dx': -0.027, 'dy': 0, 'dz': 0.055, 'gapMs': 51}, {'atMs': 1796639468624, 'packet': 'position', 'x': 6.579, 'y': -60, 'z': 17.121, 'onGround': True, 'finite': True, 'dx': -0.014, 'dy': 0, 'dz': 0.03, 'gapMs': 50}, {'atMs': 1796639468673, 'packet': 'position', 'x': 6.571, 'y': -60, 'z': 17.138, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': 0, 'dz': 0.017, 'gapMs': 49}, {'atMs': 1796639468724, 'packet': 'position', 'x': 6.566, 'y': -60, 'z': 17.147, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0.009, 'gapMs': 51}, {'atMs': 1796639468774, 'packet': 'position', 'x': 6.566, 'y': -60, 'z': 17.152, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.005, 'gapMs': 50}, {'atMs': 1796639470611, 'packet': 'position_look', 'x': -1.5, 'y': -60, 'z': -7.5, 'onGround': False, 'finite': True, 'dx': -8.066, 'dy': 0, 'dz': -24.652, 'gapMs': 1837}, {'atMs': 1796639470628, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 17}, {'atMs': 1796639470679, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 51}, {'atMs': 1796639471631, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 952}], 'teleports': [{'atMs': 1796639456798, 'dir': 'in', 'teleportId': 976, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456798, 'dir': 'out', 'confirmId': 976}, {'atMs': 1796639456798, 'dir': 'in', 'teleportId': 977, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456798, 'dir': 'out', 'confirmId': 977}, {'atMs': 1796639456798, 'dir': 'in', 'teleportId': 978, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456798, 'dir': 'out', 'confirmId': 978}, {'atMs': 1796639456799, 'dir': 'in', 'teleportId': 979, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456799, 'dir': 'out', 'confirmId': 979}, {'atMs': 1796639456799, 'dir': 'in', 'teleportId': 980, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456799, 'dir': 'out', 'confirmId': 980}, {'atMs': 1796639456799, 'dir': 'in', 'teleportId': 981, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456799, 'dir': 'out', 'confirmId': 981}, {'atMs': 1796639456799, 'dir': 'in', 'teleportId': 982, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456799, 'dir': 'out', 'confirmId': 982}, {'atMs': 1796639456799, 'dir': 'in', 'teleportId': 983, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456799, 'dir': 'out', 'confirmId': 983}, {'atMs': 1796639456799, 'dir': 'in', 'teleportId': 984, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456799, 'dir': 'out', 'confirmId': 984}, {'atMs': 1796639456800, 'dir': 'in', 'teleportId': 985, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456800, 'dir': 'out', 'confirmId': 985}, {'atMs': 1796639456800, 'dir': 'in', 'teleportId': 986, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456800, 'dir': 'out', 'confirmId': 986}, {'atMs': 1796639456800, 'dir': 'in', 'teleportId': 987, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456800, 'dir': 'out', 'confirmId': 987}, {'atMs': 1796639456800, 'dir': 'in', 'teleportId': 988, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456800, 'dir': 'out', 'confirmId': 988}, {'atMs': 1796639456800, 'dir': 'in', 'teleportId': 989, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456800, 'dir': 'out', 'confirmId': 989}, {'atMs': 1796639456801, 'dir': 'in', 'teleportId': 990, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456801, 'dir': 'out', 'confirmId': 990}, {'atMs': 1796639456801, 'dir': 'in', 'teleportId': 991, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456801, 'dir': 'out', 'confirmId': 991}, {'atMs': 1796639456801, 'dir': 'in', 'teleportId': 992, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456801, 'dir': 'out', 'confirmId': 992}, {'atMs': 1796639456801, 'dir': 'in', 'teleportId': 993, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639456801, 'dir': 'out', 'confirmId': 993}, {'atMs': 1796639457107, 'dir': 'in', 'teleportId': 994, 'x': 6.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639457107, 'dir': 'out', 'confirmId': 994}, {'atMs': 1796639469111, 'dir': 'in', 'teleportId': 995, 'x': -1.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639469111, 'dir': 'out', 'confirmId': 995}], 'client_now': {'x': -1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796639489499, 'dir': 'out', 'confirmId': 1460}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (1, {'ok': True, 'id': 260, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4685}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796639489766, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639498323, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639499022, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796639504282, 'packet': 'position', 'x': 396.223, 'y': -59.725, 'z': 399.565, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639504332, 'packet': 'position', 'x': 396.075, 'y': -59.534, 'z': 399.623, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639504383, 'packet': 'position', 'x': 395.941, 'y': -59.425, 'z': 399.675, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639504383, 'packet': 'position', 'x': 395.818, 'y': -59.396, 'z': 399.723, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639504432, 'packet': 'position', 'x': 395.707, 'y': -59.447, 'z': 399.767, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639504483, 'packet': 'position', 'x': 395.606, 'y': -59.575, 'z': 399.806, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639504532, 'packet': 'position', 'x': 395.514, 'y': -59.779, 'z': 399.842, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639504582, 'packet': 'position', 'x': 395.43, 'y': -60, 'z': 399.875, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639504632, 'packet': 'position', 'x': 395.353, 'y': -60, 'z': 399.905, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639504683, 'packet': 'position', 'x': 395.312, 'y': -60, 'z': 399.921, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639506209, 'packet': 'position_look', 'x': -6.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639506238, 'packet': 'position', 'x': -6.449, 'y': -60, 'z': 5.504, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639506288, 'packet': 'position', 'x': -6.402, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639506338, 'packet': 'position', 'x': -6.376, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639506388, 'packet': 'position', 'x': -6.362, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639506438, 'packet': 'position', 'x': -6.355, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639506487, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639507488, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639508497, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639509498, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639510501, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639511504, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639512506, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639513510, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639514514, 'packet': 'position', 'x': -6.351, 'y': -60, 'z': 5.508, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796639489498, 'dir': 'in', 'teleportId': 1454, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639489498, 'dir': 'out', 'confirmId': 1454}, {'atMs': 1796639489499, 'dir': 'in', 'teleportId': 1455, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639489499, 'dir': 'out', 'confirmId': 1455}, {'atMs': 1796639489499, 'dir': 'in', 'teleportId': 1456, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639489499, 'dir': 'out', 'confirmId': 1456}, {'atMs': 1796639489499, 'dir': 'in', 'teleportId': 1457, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639489499, 'dir': 'out', 'confirmId': 1457}, {'atMs': 1796639489499, 'dir': 'in', 'teleportId': 1458, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639489499, 'dir': 'out', 'confirmId': 1458}, {'atMs': 1796639489499, 'dir': 'in', 'teleportId': 1459, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639489499, 'dir': 'out', 'confirmId': 1459}, {'atMs': 1796639489499, 'dir': 'in', 'teleportId': 1460, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639489499, 'dir': 'out', 'confirmId': 1460}, {'atMs': 1796639498234, 'dir': 'in', 'teleportId': 1461, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639498234, 'dir': 'out', 'confirmId': 1461}, {'atMs': 1796639498970, 'dir': 'in', 'teleportId': 1462, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639498970, 'dir': 'out', 'confirmId': 1462}, {'atMs': 1796639504709, 'dir': 'in', 'teleportId': 1463, 'x': -6.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639504709, 'dir': 'out', 'confirmId': 1463}], 'client_now': {'x': -1.8508513933237658, 'y': -59.44678661298478, 'z': 6.065078723717, 'onGround': False, 'velocity': {'x': 0.07549228875347253, 'y': -0.127939264817991, 'z': -0.03135761529127501}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796639538535, 'dir': 'out', 'confirmId': 1581}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 2
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 49, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 53, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 57, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (50307ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (26442ms)
------------------------------------------------------------------------
1/3 passed, 2 failed, 0 not run in 236.0s (engine=sqlite)
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-07T10_02_33_313Z-debug-0.log
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'mineflayer@4.39.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'minecraft-protocol@1.68.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 91 packages in 4s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  7 10:02 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[10:02:49 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[10:02:51 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1825ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:02:59 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:03:05 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:03:06 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[10:03:06 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[10:03:06 INFO]: [Chronicle] WorldEdit integration attached.
[10:03:06 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 370ms (backend=sqlite, server-id=server-1, locale=en_US)
[10:05:14 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:05:16 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:00:54 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:01:02 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:01:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:01:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:01:10 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[11:01:10 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:01:26 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:01:30 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:01:30 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[11:01:30 INFO]: [Chronicle] [Chronicle] replayed 271 spilled records; archive kept at overflow.spill.replayed-1796641290785
[11:01:30 INFO]: [Chronicle] Recovered 271 records from the overflow spill file.
[11:01:30 INFO]: [Chronicle] WorldEdit integration attached.
[11:01:30 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 435ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[11:01:30] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 271 spilled records; archive kept at overflow.spill.replayed-1796641290785
```

## Bot client logs

```
--- .testbot/bot.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-b.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-25580.out ---
@@{"id":76,"ok":true,"name":"stone"}
@@{"id":77,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":78,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":79,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":16.5,"food":19}
@@{"id":80,"ok":true,"name":"stone"}
[bot] CHAT TestBotB was slain by Slime
@@{"id":81,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7519,"serverAck":true,"serverObserved":"air"}}
@@{"id":82,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796641390299,"dir":"out","confirmId":43}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":83,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":84,"ok":true,"ready":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":85,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":86,"ok":true,"name":"stone"}
@@{"id":87,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":88,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":89,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":17.5,"food":17}
@@{"id":90,"ok":true,"name":"stone"}
@@{"id":91,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7521,"serverAck":true,"serverObserved":"air"}}
@@{"id":92,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796641399098,"dir":"out","confirmId":44}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":93,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":94,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":95,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796641399098,"dir":"out","confirmId":44}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":96,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":10,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":11,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":12,"ok":true,"ms":301}
@@{"id":13,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":14,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":15,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":16,"ok":true,"ms":301}
[bot] CHAT TestBot was slain by Slime
@@{"id":17,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":18,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":19,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":20,"ok":true,"ms":300}
@@{"id":21,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
```

## Player connections (server view)

```
[11:01:32] [Server thread/INFO]: TestBot joined the game
[11:01:33] [Server thread/INFO]: TestBot[/127.0.0.1:45952] logged in with entity id 294 at ([world]32000.5, -60.0, 1010.5)
[11:01:37] [Server thread/INFO]: TestBotB joined the game
[11:01:37] [Server thread/INFO]: TestBotB[/127.0.0.1:45968] logged in with entity id 337 at ([world]-4.8694072301489015, -63.0, -4.3)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[FAIL] T30-multiblock-partner-capture#run1 (22906ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24959ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (47305ms)
       [interaction] T33 minecraft:oak_log@346,-59,320: 2 attempt(s)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (90693ms)
[PASS] T41-disk-full-fails-visibly#run1 (82809ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (85342ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (50391ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (78235ms)
[FAIL] T30-multiblock-partner-capture#run2 (22900ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24995ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run2 (47299ms)
       [interaction] T33 minecraft:oak_stairs@350,-59,320: 2 attempt(s)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (90336ms)
[PASS] T41-disk-full-fails-visibly#run2 (84953ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (84665ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (50441ms)
[FAIL] T59-nonfinite-movement-never-teleported#run2 (177168ms)
       [interaction] T30 door: 2 attempt(s)
[PASS] T30-multiblock-partner-capture#run3 (47519ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
[FAIL] T57-interaction-ack-is-authoritative#run3 (55539ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run3 (87289ms)
       [interaction] T33 minecraft:oak_log@346,-59,320: 4 attempt(s)
       [interaction] T33 minecraft:dispenser@348,-59,320: 3 attempt(s)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback#run3 (230306ms)
[PASS] T41-disk-full-fails-visibly#run3 (85720ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (85000ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (50370ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48133ms)
15/24 passed, 9 failed, 0 not run in 1755.3s (engine=sqlite)
  [real-client] 15/24 passed, 9 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (5548ms)
[PASS] T02-block-break-capture (2627ms)
[PASS] T03-blockstate-fidelity (3382ms)
[PASS] T04-rollback-basic (9443ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10211ms)
[PASS] T52-conflict-skip-is-reported (16886ms)
[PASS] T08-container-transactions (6241ms)
[PASS] T09-lookup-filters (24ms)
[PASS] T10-undo-journal (15931ms)
[PASS] T11-sign-text (3478ms)
[PASS] T12-multiblock-door (3513ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3609ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (4174ms)
[PASS] T22-worldedit-integration (20426ms)
[PASS] T24-hash-chain-tamper-detection (9532ms)
[PASS] T25-overwrite-permission-gate (3776ms)
[PASS] T26-purge-safety (6051ms)
[PASS] T27-unbounded-query-refusal (2025ms)
[PASS] T28-crash-recovery (54277ms)
[PASS] T29-recovery-after-crash (9760ms)
[PASS] T32-undo-inventory-owner-not-requester (21479ms)
[PASS] T31-version-subcommand (72ms)
[PASS] T30-multiblock-partner-capture (14873ms)
[PASS] T57-interaction-ack-is-authoritative (24975ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (87101ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57839ms)
[PASS] T34-payload-format-coexistence (29ms)
[PASS] T35-burst-no-loss-and-ordering (35583ms)
[PASS] T36-concurrent-actors-attribution (32354ms)
[PASS] T37-perf-counters-reconcile (506ms)
[PASS] T38-shutdown-under-load-durability (57740ms)
[PASS] T39-db-unavailable-spill-and-replay (155394ms)
[PASS] T40-worker-exception-spill-and-replay (79750ms)
[PASS] T41-disk-full-fails-visibly (82543ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84385ms)
[PASS] T49-resume-after-crash (84944ms)
[PASS] T50-resume-idempotent (17080ms)
[PASS] T51-resume-refuses-conflict (78034ms)
[PASS] T53-unloaded-chunks-during-operation (74833ms)
[PASS] T54-concurrent-rollback-requests (49575ms)
[PASS] T55-api-flood-backpressure (139079ms)
[FAIL] T56-unsupported-recovery-is-refused (50351ms)
[FAIL] T59-nonfinite-movement-never-teleported (157507ms)
retrying failed tests: T56 T58 T59
[FAIL] T58-dig-after-teleport-is-acknowledged (159213ms)
[FAIL] T56-unsupported-recovery-is-refused (50307ms)
[PASS] T59-nonfinite-movement-never-teleported (26442ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run2",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
