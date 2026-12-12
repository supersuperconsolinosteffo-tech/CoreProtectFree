## Provenance

```
commit=6b10411eb783352273b53bab4fdc2624e4a83343
run_id=48977589883
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T14:06:14Z
```
# Database end-to-end world evidence

Run: 48977589883  Commit: 6b10411eb783352273b53bab4fdc2624e4a83343
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5365ms)
[PASS] T02-block-break-capture (2622ms)
[PASS] T03-blockstate-fidelity (3333ms)
[PASS] T04-rollback-basic (9450ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10199ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16911ms)
[PASS] T08-container-transactions (6267ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (15919ms)
[PASS] T11-sign-text (3498ms)
[PASS] T12-multiblock-door (3458ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15917ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4176ms)
[PASS] T22-worldedit-integration (16154ms)
[PASS] T24-hash-chain-tamper-detection (9513ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55991ms)
[PASS] T29-recovery-after-crash (16090ms)
[PASS] T32-undo-inventory-owner-not-requester (21489ms)
[PASS] T31-version-subcommand (64ms)
[FAIL] T30-multiblock-partner-capture (23752ms)
       lower half restored
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25174ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (86703ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 104, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': 'air', 'client_error': 'no server block_change packet', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797080978716, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080995097, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080996251, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081009232, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081018890, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081034959, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081043942, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081044644, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797081057709, 'packet': 'position', 'x': 404.12, 'y': -59.418, 'z': 407.306, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081057760, 'packet': 'position', 'x': 404.183, 'y': -59.696, 'z': 407.4, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081057810, 'packet': 'position', 'x': 404.241, 'y': -60, 'z': 407.484, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081057861, 'packet': 'position', 'x': 404.294, 'y': -60, 'z': 407.562, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081057911, 'packet': 'position', 'x': 404.323, 'y': -60, 'z': 407.604, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081057960, 'packet': 'position', 'x': 404.338, 'y': -60, 'z': 407.627, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081058011, 'packet': 'position', 'x': 404.347, 'y': -60, 'z': 407.639, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081058061, 'packet': 'position', 'x': 404.351, 'y': -60, 'z': 407.646, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081058112, 'packet': 'position', 'x': 404.351, 'y': -60, 'z': 407.65, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081058914, 'packet': 'position', 'x': 404.542, 'y': -59.639, 'z': 408.001, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081058963, 'packet': 'position', 'x': 404.646, 'y': -59.364, 'z': 408.193, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081059013, 'packet': 'position', 'x': 404.741, 'y': -59.173, 'z': 408.368, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081059063, 'packet': 'position', 'x': 404.827, 'y': -59.064, 'z': 408.527, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081059113, 'packet': 'position', 'x': 404.906, 'y': -59.035, 'z': 408.672, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081059163, 'packet': 'position', 'x': 404.977, 'y': -59.086, 'z': 408.803, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081059213, 'packet': 'position', 'x': 405.042, 'y': -59.214, 'z': 408.923, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081059263, 'packet': 'position', 'x': 405.101, 'y': -59.418, 'z': 409.032, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081059313, 'packet': 'position', 'x': 405.155, 'y': -59.696, 'z': 409.131, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081059364, 'packet': 'position', 'x': 405.204, 'y': -60, 'z': 409.221, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081059413, 'packet': 'position', 'x': 405.249, 'y': -60, 'z': 409.304, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081059463, 'packet': 'position', 'x': 405.273, 'y': -60, 'z': 409.348, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081059513, 'packet': 'position', 'x': 405.286, 'y': -60, 'z': 409.373, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081059563, 'packet': 'position', 'x': 405.294, 'y': -60, 'z': 409.386, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081059613, 'packet': 'position', 'x': 405.298, 'y': -60, 'z': 409.393, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081059664, 'packet': 'position', 'x': 405.298, 'y': -60, 'z': 409.397, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797081018704, 'dir': 'in', 'teleportId': 104, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081018704, 'dir': 'out', 'confirmId': 104}, {'atMs': 1797081018704, 'dir': 'in', 'teleportId': 105, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081018704, 'dir': 'out', 'confirmId': 105}, {'atMs': 1797081018704, 'dir': 'in', 'teleportId': 106, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081018704, 'dir': 'out', 'confirmId': 106}, {'atMs': 1797081018705, 'dir': 'in', 'teleportId': 107, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081018705, 'dir': 'out', 'confirmId': 107}, {'atMs': 1797081018705, 'dir': 'in', 'teleportId': 108, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081018705, 'dir': 'out', 'confirmId': 108}, {'atMs': 1797081018706, 'dir': 'in', 'teleportId': 109, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081018706, 'dir': 'out', 'confirmId': 109}, {'atMs': 1797081018706, 'dir': 'in', 'teleportId': 110, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081018706, 'dir': 'out', 'confirmId': 110}, {'atMs': 1797081034881, 'dir': 'in', 'teleportId': 111, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081034881, 'dir': 'out', 'confirmId': 111}, {'atMs': 1797081043856, 'dir': 'in', 'teleportId': 112, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081043856, 'dir': 'out', 'confirmId': 112}, {'atMs': 1797081044569, 'dir': 'in', 'teleportId': 113, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081044569, 'dir': 'out', 'confirmId': 113}], 'client_now': {'x': -7.5, 'y': -60, 'z': -4.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797081084156, 'dir': 'out', 'confirmId': 337}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57211ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35700ms)
[PASS] T36-concurrent-actors-attribution (32459ms)
[PASS] T37-perf-counters-reconcile (499ms)
       queue depth at stop=0 peak=2956 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55425ms)
[PASS] T39-db-unavailable-spill-and-replay (152574ms)
[PASS] T40-worker-exception-spill-and-replay (77117ms)
[PASS] T41-disk-full-fails-visibly (82370ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84127ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', 'TestBot was slain by Slime', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBotB was slain by Slime', 'TestBot was slain by Slime']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (90884ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBotB was slain by Slime']
[PASS] T50-resume-idempotent (17083ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBot was slain by Zombie', 'TestBotB was slain by Slime']
[PASS] T51-resume-refuses-conflict (79873ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75780ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51108ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4071 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4431 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4431 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=4431 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.754 us/event over 21739 samples
[PASS] T55-api-flood-backpressure (139065ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(105708, 3, 11), (110678, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5604 seq=5604 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110677 seq=106174 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 105708, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110678, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73143ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -5.900998640952374, 'y': -60, 'z': 6.845220603295738, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797082256773, 'dir': 'in', 'teleportId': 474, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082256773, 'dir': 'out', 'confirmId': 474}, {'atMs': 1797082265549, 'dir': 'in', 'teleportId': 475, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082265549, 'dir': 'out', 'confirmId': 475}, {'atMs': 1797082266922, 'dir': 'in', 'teleportId': 476, 'x': -8.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082266922, 'dir': 'out', 'confirmId': 476}]
            last moves: [{'atMs': 1797082280701, 'packet': 'position', 'x': -5.932, 'y': -60, 'z': 6.787, 'onGround': True, 'finite': True, 'dx': 0.03, 'dy': 0, 'dz': 0.054, 'gapMs': 50}, {'atMs': 1797082280752, 'packet': 'position', 'x': -5.915, 'y': -60, 'z': 6.816, 'onGround': True, 'finite': True, 'dx': 0.017, 'dy': 0, 'dz': 0.029, 'gapMs': 51}, {'atMs': 1797082280801, 'packet': 'position', 'x': -5.906, 'y': -60, 'z': 6.832, 'onGround': True, 'finite': True, 'dx': 0.009, 'dy': 0, 'dz': 0.016, 'gapMs': 49}, {'atMs': 1797082280852, 'packet': 'position', 'x': -5.901, 'y': -60, 'z': 6.84, 'onGround': True, 'finite': True, 'dx': 0.005, 'dy': 0, 'dz': 0.008, 'gapMs': 51}, {'atMs': 1797082280901, 'packet': 'position', 'x': -5.901, 'y': -60, 'z': 6.845, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.005, 'gapMs': 49}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797082298113, 'dir': 'out', 'confirmId': 523}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6451}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 7.5, 'y': -62, 'z': -9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797082256862, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082268478, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082285806, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082298370, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082306981, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082316005, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797082298113, 'dir': 'in', 'teleportId': 523, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082298113, 'dir': 'out', 'confirmId': 523}, {'atMs': 1797082306916, 'dir': 'in', 'teleportId': 524, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082306916, 'dir': 'out', 'confirmId': 524}, {'atMs': 1797082314421, 'dir': 'in', 'teleportId': 525, 'x': 7.5, 'y': -62, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082314421, 'dir': 'out', 'confirmId': 525}]
            last moves: [{'atMs': 1797082318959, 'packet': 'position', 'x': 7.5, 'y': -62, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082319959, 'packet': 'position', 'x': 7.5, 'y': -62, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082320960, 'packet': 'position', 'x': 7.5, 'y': -62, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082321963, 'packet': 'position', 'x': 7.5, 'y': -62, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082322964, 'packet': 'position', 'x': 7.5, 'y': -62, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=rotten_flesh mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797082346463, 'dir': 'out', 'confirmId': 1137}]
[FAIL] T59-nonfinite-movement-never-teleported (120199ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1607.2s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 32/36 passed, 4 failed, 0 not run
    failed: T30-multiblock-partner-capture T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T30 T56 T58 T59
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (14796ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3806}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (86678ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 191, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3806}], 'held': 'rotten_flesh', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797082346748, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082355514, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082356717, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082363484, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082370197, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082370947, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082377315, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797082373905, 'packet': 'position', 'x': 397.659, 'y': -58.035, 'z': 398.409, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082373955, 'packet': 'position', 'x': 397.808, 'y': -58.086, 'z': 398.397, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082374004, 'packet': 'position', 'x': 397.944, 'y': -58.214, 'z': 398.387, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082374055, 'packet': 'position', 'x': 398.068, 'y': -58.418, 'z': 398.377, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082374104, 'packet': 'position', 'x': 398.18, 'y': -58.696, 'z': 398.368, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082374154, 'packet': 'position', 'x': 398.283, 'y': -59, 'z': 398.36, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082374204, 'packet': 'position', 'x': 398.376, 'y': -59, 'z': 398.353, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082374254, 'packet': 'position', 'x': 398.427, 'y': -59, 'z': 398.349, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082374304, 'packet': 'position', 'x': 398.454, 'y': -59, 'z': 398.349, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082374354, 'packet': 'position', 'x': 398.47, 'y': -59, 'z': 398.349, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082374405, 'packet': 'position', 'x': 398.478, 'y': -59, 'z': 398.349, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082374454, 'packet': 'position', 'x': 398.482, 'y': -59, 'z': 398.349, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082375459, 'packet': 'position', 'x': 398.482, 'y': -59, 'z': 398.349, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082377225, 'packet': 'position_look', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082377265, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082377315, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082378264, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082379265, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082380270, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082381273, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082382274, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082383276, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082384279, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082385280, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082386282, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797082355463, 'dir': 'in', 'teleportId': 1140, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082355463, 'dir': 'out', 'confirmId': 1140}, {'atMs': 1797082355463, 'dir': 'in', 'teleportId': 1141, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082355463, 'dir': 'out', 'confirmId': 1141}, {'atMs': 1797082356628, 'dir': 'in', 'teleportId': 1142, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082356628, 'dir': 'out', 'confirmId': 1142}, {'atMs': 1797082363421, 'dir': 'in', 'teleportId': 1143, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082363421, 'dir': 'out', 'confirmId': 1143}, {'atMs': 1797082370142, 'dir': 'in', 'teleportId': 1144, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082370142, 'dir': 'out', 'confirmId': 1144}, {'atMs': 1797082370143, 'dir': 'in', 'teleportId': 1145, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082370143, 'dir': 'out', 'confirmId': 1145}, {'atMs': 1797082370144, 'dir': 'in', 'teleportId': 1146, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082370144, 'dir': 'out', 'confirmId': 1146}, {'atMs': 1797082370144, 'dir': 'in', 'teleportId': 1147, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082370144, 'dir': 'out', 'confirmId': 1147}, {'atMs': 1797082370859, 'dir': 'in', 'teleportId': 1148, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082370860, 'dir': 'out', 'confirmId': 1148}, {'atMs': 1797082375725, 'dir': 'in', 'teleportId': 1149, 'x': 8.5, 'y': -60, 'z': 0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082375725, 'dir': 'out', 'confirmId': 1149}], 'client_now': {'x': 8.5, 'y': -60, 'z': 0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 1, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797082410363, 'dir': 'out', 'confirmId': 1468}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110678, 4, -4), (110680, 3, 4), (111041, 3, 2), (111108, 3, 1), (111153, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5604 seq=5604 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110677 seq=106174 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111152 seq=106649 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 3 other skips', '[Chronicle]   item: 3', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110678, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 110680, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111041, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111108, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111153, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73072ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48024ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 222.6s (engine=mysql)
  [real-client] 2/4 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:05:06 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:05:08 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1629ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:05:13 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:05:15 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[13:05:15 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:05:15 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:05:15 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:05:20 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:05:21 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[13:05:21 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:05:21 INFO]: [Chronicle] WorldEdit integration attached.
[13:05:21 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 664ms (backend=mysql, server-id=server-1, locale=en_US)
[13:07:33 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:07:36 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:09:03] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:22:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:22:58] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[13:23:18] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[13:24:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:24:38] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[13:40:12] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:40:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:40:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:40:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:40:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:40:25] [RCON Client /127.0.0.1 #750/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:38] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:40:24] [Server thread/INFO]: TestBot lost connection: Server closed
[13:40:24] [Server thread/INFO]: TestBotB lost connection: Server closed
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:46] [Server thread/WARN]: TestBot moved too quickly! 407.0,44.0,596.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:05:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 13:04 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5365ms)
[PASS] T02-block-break-capture (2622ms)
[PASS] T03-blockstate-fidelity (3333ms)
[PASS] T04-rollback-basic (9450ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10199ms)
[PASS] T52-conflict-skip-is-reported (16911ms)
[PASS] T08-container-transactions (6267ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (15919ms)
[PASS] T11-sign-text (3498ms)
[PASS] T12-multiblock-door (3458ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15917ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4176ms)
[PASS] T22-worldedit-integration (16154ms)
[PASS] T24-hash-chain-tamper-detection (9513ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55991ms)
[PASS] T29-recovery-after-crash (16090ms)
[PASS] T32-undo-inventory-owner-not-requester (21489ms)
[PASS] T31-version-subcommand (64ms)
[FAIL] T30-multiblock-partner-capture (23752ms)
[PASS] T57-interaction-ack-is-authoritative (25174ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (86703ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57211ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35700ms)
[PASS] T36-concurrent-actors-attribution (32459ms)
[PASS] T37-perf-counters-reconcile (499ms)
[PASS] T38-shutdown-under-load-durability (55425ms)
[PASS] T39-db-unavailable-spill-and-replay (152574ms)
[PASS] T40-worker-exception-spill-and-replay (77117ms)
[PASS] T41-disk-full-fails-visibly (82370ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84127ms)
[PASS] T49-resume-after-crash (90884ms)
[PASS] T50-resume-idempotent (17083ms)
[PASS] T51-resume-refuses-conflict (79873ms)
[PASS] T53-unloaded-chunks-during-operation (75780ms)
[PASS] T54-concurrent-rollback-requests (51108ms)
[PASS] T55-api-flood-backpressure (139065ms)
[FAIL] T56-unsupported-recovery-is-refused (73143ms)
[FAIL] T59-nonfinite-movement-never-teleported (120199ms)
retrying failed tests: T30 T56 T58 T59
[PASS] T30-multiblock-partner-capture (14796ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (86678ms)
[FAIL] T56-unsupported-recovery-is-refused (73072ms)
[PASS] T59-nonfinite-movement-never-teleported (48024ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T42-sequence-monotonic-across-spill-replay#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
