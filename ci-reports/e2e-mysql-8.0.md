# Database end-to-end world evidence

Run: 47700878477  Commit: 841c10eaf620e0d12c975d9d4294c07f732d882d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6768ms)
[PASS] T02-block-break-capture (2749ms)
[PASS] T03-blockstate-fidelity (3466ms)
[PASS] T04-rollback-basic (9467ms)
[PASS] T05-restore-basic (6537ms)
[PASS] T07-conflict-skip-policy (10267ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17000ms)
[PASS] T08-container-transactions (6338ms)
[PASS] T09-lookup-filters (38ms)
[PASS] T10-undo-journal (15997ms)
[PASS] T11-sign-text (3540ms)
[PASS] T12-multiblock-door (3646ms)
[PASS] T13-integrity-verify (3078ms)
[PASS] T14-checkpoint-roundtrip (15962ms)
[PASS] T15-permission-separation (3307ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3621ms)
[PASS] T19-inventory-restore (2179ms)
[PASS] T21-multi-click-no-double-count (4218ms)
[PASS] T22-worldedit-integration (16240ms)
[PASS] T24-hash-chain-tamper-detection (9597ms)
[PASS] T25-overwrite-permission-gate (3795ms)
[PASS] T26-purge-safety (6089ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (64507ms)
[PASS] T29-recovery-after-crash (12238ms)
[PASS] T32-undo-inventory-owner-not-requester (21532ms)
[PASS] T31-version-subcommand (94ms)
[FAIL] T30-multiblock-partner-capture (22986ms)
       lower half restored
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (40563ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 124, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'clientOnGround': True, 'clientPos': {'x': 315.75532562180024, 'y': -60, 'z': 320.6698346300252}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6534}], 'elapsedMs': 15000, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796591413476, 'packet': 'position', 'x': 313.521, 'y': -59.364, 'z': 328.777, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591413525, 'packet': 'position', 'x': 313.41, 'y': -59.173, 'z': 328.942, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591413578, 'packet': 'position', 'x': 313.309, 'y': -59.064, 'z': 329.092, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591413628, 'packet': 'position', 'x': 313.217, 'y': -59.035, 'z': 329.228, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591413678, 'packet': 'position', 'x': 313.134, 'y': -59.086, 'z': 329.353, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591413728, 'packet': 'position', 'x': 313.058, 'y': -59.214, 'z': 329.466, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591413778, 'packet': 'position', 'x': 312.989, 'y': -59.418, 'z': 329.569, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591413827, 'packet': 'position', 'x': 312.926, 'y': -59.696, 'z': 329.662, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591413877, 'packet': 'position', 'x': 312.869, 'y': -60, 'z': 329.748, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591413928, 'packet': 'position', 'x': 312.817, 'y': -60, 'z': 329.825, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591413979, 'packet': 'position', 'x': 312.788, 'y': -60, 'z': 329.867, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591414028, 'packet': 'position', 'x': 312.773, 'y': -60, 'z': 329.891, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591414079, 'packet': 'position', 'x': 312.764, 'y': -60, 'z': 329.903, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591414129, 'packet': 'position', 'x': 312.759, 'y': -60, 'z': 329.91, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591414179, 'packet': 'position', 'x': 312.759, 'y': -60, 'z': 329.914, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591415180, 'packet': 'position', 'x': 312.759, 'y': -60, 'z': 329.914, 'yaw': 158.25, 'pitch': 0.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591416775, 'packet': 'position_look', 'x': 0.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591416782, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591416833, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591417785, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591418786, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591419789, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591420791, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591421791, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591422792, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796591383518, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591398847, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591399850, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591416833, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796591399655, 'dir': 'in', 'teleportId': 115, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399655, 'dir': 'out', 'confirmId': 115}, {'atMs': 1796591399656, 'dir': 'in', 'teleportId': 116, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399656, 'dir': 'out', 'confirmId': 116}, {'atMs': 1796591399656, 'dir': 'in', 'teleportId': 117, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399656, 'dir': 'out', 'confirmId': 117}, {'atMs': 1796591399657, 'dir': 'in', 'teleportId': 118, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399657, 'dir': 'out', 'confirmId': 118}, {'atMs': 1796591399657, 'dir': 'in', 'teleportId': 119, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399657, 'dir': 'out', 'confirmId': 119}, {'atMs': 1796591399657, 'dir': 'in', 'teleportId': 120, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399657, 'dir': 'out', 'confirmId': 120}, {'atMs': 1796591399658, 'dir': 'in', 'teleportId': 121, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399658, 'dir': 'out', 'confirmId': 121}, {'atMs': 1796591399659, 'dir': 'in', 'teleportId': 122, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399659, 'dir': 'out', 'confirmId': 122}, {'atMs': 1796591399659, 'dir': 'in', 'teleportId': 123, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591399659, 'dir': 'out', 'confirmId': 123}, {'atMs': 1796591415275, 'dir': 'in', 'teleportId': 124, 'x': 0.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591415275, 'dir': 'out', 'confirmId': 124}], 'nanDrops': 0, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47658ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57998ms)
[PASS] T34-payload-format-coexistence (43ms)
[PASS] T35-burst-no-loss-and-ordering (35940ms)
[PASS] T36-concurrent-actors-attribution (32604ms)
[PASS] T37-perf-counters-reconcile (546ms)
       queue depth at stop=0 peak=2983 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62697ms)
[PASS] T39-db-unavailable-spill-and-replay (162080ms)
[PASS] T40-worker-exception-spill-and-replay (86697ms)
[PASS] T41-disk-full-fails-visibly (89910ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91931ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 11520/27648 processed, 11520 applied, 0 skipped.', '[Chronicle] Progress: 27136/27648 processed, 27136 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (102434ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17106ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (101001ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (83462ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58623ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4078 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4141 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4331 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=4331 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.346 us/event over 21985 samples
[PASS] T55-api-flood-backpressure (139910ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50994ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (127317ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1666.9s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 32/36 passed, 4 failed, 0 not run
    failed: T30-multiblock-partner-capture T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T30 T56 T57 T59
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T30-multiblock-partner-capture (18806ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-59]
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (32533ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 143, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -59, 'z': 314.5}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6150}], 'elapsedMs': 15004, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796592813796, 'packet': 'position', 'x': 309.085, 'y': -60, 'z': 312.317, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592813846, 'packet': 'position', 'x': 309.081, 'y': -60, 'z': 312.314, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592814246, 'packet': 'position', 'x': 308.892, 'y': -59.725, 'z': 312.204, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592814297, 'packet': 'position', 'x': 308.789, 'y': -59.534, 'z': 312.144, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592814347, 'packet': 'position', 'x': 308.695, 'y': -59.425, 'z': 312.089, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592814397, 'packet': 'position', 'x': 308.61, 'y': -59.396, 'z': 312.04, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592814447, 'packet': 'position', 'x': 308.532, 'y': -59.447, 'z': 311.994, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592814497, 'packet': 'position', 'x': 308.462, 'y': -59.575, 'z': 311.953, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592814547, 'packet': 'position', 'x': 308.398, 'y': -59.779, 'z': 311.916, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592814598, 'packet': 'position', 'x': 308.339, 'y': -60, 'z': 311.882, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592814648, 'packet': 'position', 'x': 308.286, 'y': -60, 'z': 311.851, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592814698, 'packet': 'position', 'x': 308.257, 'y': -60, 'z': 311.834, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592814747, 'packet': 'position', 'x': 308.241, 'y': -60, 'z': 311.825, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592814798, 'packet': 'position', 'x': 308.232, 'y': -60, 'z': 311.819, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592814848, 'packet': 'position', 'x': 308.228, 'y': -60, 'z': 311.819, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592816871, 'packet': 'position_look', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592816901, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592816951, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592817903, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592818906, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592819906, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592820907, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592821909, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592822910, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592823912, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796592764327, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592773348, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592774554, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592777360, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592792044, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592808237, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592816951, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796592773250, 'dir': 'in', 'teleportId': 567, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592773250, 'dir': 'out', 'confirmId': 567}, {'atMs': 1796592773251, 'dir': 'in', 'teleportId': 568, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592773251, 'dir': 'out', 'confirmId': 568}, {'atMs': 1796592773251, 'dir': 'in', 'teleportId': 569, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592773251, 'dir': 'out', 'confirmId': 569}, {'atMs': 1796592774460, 'dir': 'in', 'teleportId': 570, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592774461, 'dir': 'out', 'confirmId': 570}, {'atMs': 1796592775800, 'dir': 'in', 'teleportId': 571, 'x': 1.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592775800, 'dir': 'out', 'confirmId': 571}, {'atMs': 1796592789021, 'dir': 'in', 'teleportId': 572, 'x': 0.5, 'y': -62, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592789021, 'dir': 'out', 'confirmId': 572}, {'atMs': 1796592791858, 'dir': 'in', 'teleportId': 573, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592791858, 'dir': 'out', 'confirmId': 573}, {'atMs': 1796592791861, 'dir': 'in', 'teleportId': 574, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592791861, 'dir': 'out', 'confirmId': 574}, {'atMs': 1796592808166, 'dir': 'in', 'teleportId': 575, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592808166, 'dir': 'out', 'confirmId': 575}, {'atMs': 1796592815371, 'dir': 'in', 'teleportId': 576, 'x': -7.5, 'y': -60, 'z': -8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592815371, 'dir': 'out', 'confirmId': 576}], 'nanDrops': 0, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 50, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 54, 'ok': True, 'ms': 299}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 58, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50857ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48314ms)
------------------------------------------------------------------------
1/4 passed, 3 failed, 0 not run in 150.5s (engine=mysql)
  [real-client] 1/4 passed, 3 failed, 0 not run
    failed: T30-multiblock-partner-capture T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[21:04:13 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:04:16 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2264ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:04:25 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:04:27 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[21:04:27 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:04:27 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:04:27 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:04:37 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:04:37 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[21:04:37 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[21:04:38 INFO]: [Chronicle] WorldEdit integration attached.
[21:04:38 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 868ms (backend=mysql, server-id=server-1, locale=en_US)
[21:06:54 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:06:56 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:08:32] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:22:36] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:22:52] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:23:02] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[21:23:02] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
[21:23:14] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:23:24] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[21:23:24] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
[21:24:38] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:24:55] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[21:25:05] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[21:25:05] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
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
[21:40:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:40:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:40:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:40:25] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:40:25] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[21:40:27] [RCON Client /127.0.0.1 #912/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
```


## Server-side disconnects and movement diagnostics

```
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:39:40] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[21:40:10] [Server thread/WARN]: TestBotB moved wrongly!
[21:40:10] [Server thread/WARN]: TestBotB moved wrongly!
[21:40:11] [Server thread/WARN]: TestBotB moved wrongly!
[21:40:11] [Server thread/WARN]: TestBotB moved wrongly!
[21:40:26] [Server thread/INFO]: TestBot lost connection: Server closed
[21:40:26] [Server thread/INFO]: TestBotB lost connection: Server closed
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:05:46] [Server thread/WARN]: TestBot moved too quickly! 403.0,4.0,401.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:33] [Server thread/WARN]: TestBot moved too quickly! 401.0,43.0,597.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
[22:06:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-25.445858837125,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 21:03 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6768ms)
[PASS] T02-block-break-capture (2749ms)
[PASS] T03-blockstate-fidelity (3466ms)
[PASS] T04-rollback-basic (9467ms)
[PASS] T05-restore-basic (6537ms)
[PASS] T07-conflict-skip-policy (10267ms)
[PASS] T52-conflict-skip-is-reported (17000ms)
[PASS] T08-container-transactions (6338ms)
[PASS] T09-lookup-filters (38ms)
[PASS] T10-undo-journal (15997ms)
[PASS] T11-sign-text (3540ms)
[PASS] T12-multiblock-door (3646ms)
[PASS] T13-integrity-verify (3078ms)
[PASS] T14-checkpoint-roundtrip (15962ms)
[PASS] T15-permission-separation (3307ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3621ms)
[PASS] T19-inventory-restore (2179ms)
[PASS] T21-multi-click-no-double-count (4218ms)
[PASS] T22-worldedit-integration (16240ms)
[PASS] T24-hash-chain-tamper-detection (9597ms)
[PASS] T25-overwrite-permission-gate (3795ms)
[PASS] T26-purge-safety (6089ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (64507ms)
[PASS] T29-recovery-after-crash (12238ms)
[PASS] T32-undo-inventory-owner-not-requester (21532ms)
[PASS] T31-version-subcommand (94ms)
[FAIL] T30-multiblock-partner-capture (22986ms)
[FAIL] T57-interaction-ack-is-authoritative (40563ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47658ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57998ms)
[PASS] T34-payload-format-coexistence (43ms)
[PASS] T35-burst-no-loss-and-ordering (35940ms)
[PASS] T36-concurrent-actors-attribution (32604ms)
[PASS] T37-perf-counters-reconcile (546ms)
[PASS] T38-shutdown-under-load-durability (62697ms)
[PASS] T39-db-unavailable-spill-and-replay (162080ms)
[PASS] T40-worker-exception-spill-and-replay (86697ms)
[PASS] T41-disk-full-fails-visibly (89910ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91931ms)
[PASS] T49-resume-after-crash (102434ms)
[PASS] T50-resume-idempotent (17106ms)
[PASS] T51-resume-refuses-conflict (101001ms)
[PASS] T53-unloaded-chunks-during-operation (83462ms)
[PASS] T54-concurrent-rollback-requests (58623ms)
[PASS] T55-api-flood-backpressure (139910ms)
[FAIL] T56-unsupported-recovery-is-refused (50994ms)
[FAIL] T59-nonfinite-movement-never-teleported (127317ms)
retrying failed tests: T30 T56 T57 T59
[FAIL] T30-multiblock-partner-capture (18806ms)
[FAIL] T57-interaction-ack-is-authoritative (32533ms)
[FAIL] T56-unsupported-recovery-is-refused (50857ms)
[PASS] T59-nonfinite-movement-never-teleported (48314ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T30-multiblock-partner-capture",
    "T30-multiblock-partner-capture#run2",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
