## Provenance

```
commit=2e2beee1caf64e4f7a670242127f4c7ca4bcd3e2
run_id=48970149172
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T12:48:16Z
```
# Database end-to-end world evidence

Run: 48970149172  Commit: 2e2beee1caf64e4f7a670242127f4c7ca4bcd3e2
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5467ms)
[PASS] T02-block-break-capture (2835ms)
[PASS] T03-blockstate-fidelity (3403ms)
[PASS] T04-rollback-basic (9443ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (10214ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16931ms)
[PASS] T08-container-transactions (6284ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (16183ms)
[PASS] T11-sign-text (3506ms)
[PASS] T12-multiblock-door (3499ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15918ms)
[PASS] T15-permission-separation (3282ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3590ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (4178ms)
[PASS] T22-worldedit-integration (17170ms)
[PASS] T24-hash-chain-tamper-detection (9555ms)
[PASS] T25-overwrite-permission-gate (3779ms)
[PASS] T26-purge-safety (6062ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (56859ms)
[PASS] T29-recovery-after-crash (16140ms)
[PASS] T32-undo-inventory-owner-not-requester (21488ms)
[PASS] T31-version-subcommand (77ms)
[PASS] T30-multiblock-partner-capture (14840ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24975ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
[FAIL] T58-dig-after-teleport-is-acknowledged (81051ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 104, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797076228221, 'packet': 'position', 'x': 396.227, 'y': -59.639, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797076228271, 'packet': 'position', 'x': 396.199, 'y': -59.364, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': -0.028, 'dy': 0.275, 'dz': 0, 'gapMs': 50}, {'atMs': 1797076228321, 'packet': 'position', 'x': 396.173, 'y': -59.173, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': -0.026, 'dy': 0.191, 'dz': 0, 'gapMs': 50}, {'atMs': 1797076228372, 'packet': 'position', 'x': 396.149, 'y': -59.064, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': -0.024, 'dy': 0.109, 'dz': 0, 'gapMs': 51}, {'atMs': 1797076228372, 'packet': 'position', 'x': 396.127, 'y': -59.035, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': -0.022, 'dy': 0.029, 'dz': 0, 'gapMs': 0}, {'atMs': 1797076228422, 'packet': 'position', 'x': 396.108, 'y': -59.086, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': -0.019, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1797076228472, 'packet': 'position', 'x': 396.09, 'y': -59.214, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': -0.018, 'dy': -0.128, 'dz': 0, 'gapMs': 50}, {'atMs': 1797076228522, 'packet': 'position', 'x': 396.073, 'y': -59.418, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': -0.017, 'dy': -0.204, 'dz': 0, 'gapMs': 50}, {'atMs': 1797076228573, 'packet': 'position', 'x': 396.059, 'y': -59.696, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': -0.014, 'dy': -0.278, 'dz': 0, 'gapMs': 51}, {'atMs': 1797076230111, 'packet': 'position_look', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': False, 'finite': True, 'dx': -396.559, 'dy': -0.304, 'dz': -406.8, 'gapMs': 1538}, {'atMs': 1797076230128, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 17}, {'atMs': 1797076230178, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797076231130, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 952}, {'atMs': 1797076232137, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1007}, {'atMs': 1797076233141, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797076234146, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797076235151, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797076236156, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797076237164, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1008}, {'atMs': 1797076238166, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797076239168, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}], 'teleports': [{'atMs': 1797076213993, 'dir': 'in', 'teleportId': 77, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213993, 'dir': 'out', 'confirmId': 77}, {'atMs': 1797076213994, 'dir': 'in', 'teleportId': 78, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213994, 'dir': 'out', 'confirmId': 78}, {'atMs': 1797076213994, 'dir': 'in', 'teleportId': 79, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213994, 'dir': 'out', 'confirmId': 79}, {'atMs': 1797076213994, 'dir': 'in', 'teleportId': 80, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213994, 'dir': 'out', 'confirmId': 80}, {'atMs': 1797076213995, 'dir': 'in', 'teleportId': 81, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213995, 'dir': 'out', 'confirmId': 81}, {'atMs': 1797076213995, 'dir': 'in', 'teleportId': 82, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213995, 'dir': 'out', 'confirmId': 82}, {'atMs': 1797076213996, 'dir': 'in', 'teleportId': 83, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213996, 'dir': 'out', 'confirmId': 83}, {'atMs': 1797076213996, 'dir': 'in', 'teleportId': 84, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213996, 'dir': 'out', 'confirmId': 84}, {'atMs': 1797076213997, 'dir': 'in', 'teleportId': 85, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213997, 'dir': 'out', 'confirmId': 85}, {'atMs': 1797076213997, 'dir': 'in', 'teleportId': 86, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213997, 'dir': 'out', 'confirmId': 86}, {'atMs': 1797076213998, 'dir': 'in', 'teleportId': 87, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213998, 'dir': 'out', 'confirmId': 87}, {'atMs': 1797076213998, 'dir': 'in', 'teleportId': 88, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213998, 'dir': 'out', 'confirmId': 88}, {'atMs': 1797076213998, 'dir': 'in', 'teleportId': 89, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213998, 'dir': 'out', 'confirmId': 89}, {'atMs': 1797076213999, 'dir': 'in', 'teleportId': 90, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213999, 'dir': 'out', 'confirmId': 90}, {'atMs': 1797076213999, 'dir': 'in', 'teleportId': 91, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213999, 'dir': 'out', 'confirmId': 91}, {'atMs': 1797076213999, 'dir': 'in', 'teleportId': 92, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076213999, 'dir': 'out', 'confirmId': 92}, {'atMs': 1797076214000, 'dir': 'in', 'teleportId': 93, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076214000, 'dir': 'out', 'confirmId': 93}, {'atMs': 1797076222746, 'dir': 'in', 'teleportId': 94, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076222746, 'dir': 'out', 'confirmId': 94}, {'atMs': 1797076224547, 'dir': 'in', 'teleportId': 95, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076224547, 'dir': 'out', 'confirmId': 95}, {'atMs': 1797076228611, 'dir': 'in', 'teleportId': 96, 'x': -0.5, 'y': -60, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076228611, 'dir': 'out', 'confirmId': 96}], 'client_now': {'x': -0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797076257198, 'dir': 'out', 'confirmId': 299}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [interaction] T33 minecraft:oak_log@346,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 5.5, 'y': -60, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797076316122, 'dir': 'in', 'teleportId': 320, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076316122, 'dir': 'out', 'confirmId': 320}, {'atMs': 1797076325723, 'dir': 'in', 'teleportId': 321, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076325723, 'dir': 'out', 'confirmId': 321}, {'atMs': 1797076331060, 'dir': 'in', 'teleportId': 322, 'x': 5.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076331060, 'dir': 'out', 'confirmId': 322}]
            last moves: [{'atMs': 1797076336583, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797076337584, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797076338584, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797076339584, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797076340584, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_log observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3000}]
            clientPos={'x': 346.5, 'y': -59, 'z': 322.5} now={'x': 346.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797076358448, 'dir': 'out', 'confirmId': 552}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (98443ms)
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35791ms)
[PASS] T36-concurrent-actors-attribution (32448ms)
[PASS] T37-perf-counters-reconcile (521ms)
       queue depth at stop=0 peak=2958 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57807ms)
[PASS] T39-db-unavailable-spill-and-replay (157430ms)
[PASS] T40-worker-exception-spill-and-replay (79713ms)
[PASS] T41-disk-full-fails-visibly (82629ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84424ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12544/27648 processed, 12544 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (90102ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17087ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', 'TestBot suffocated in a wall while fighting Slime']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #16 ROLLBACK PENDING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB was slain by Slime']
[PASS] T51-resume-refuses-conflict (86180ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75864ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57849ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=4108 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.073 us/event over 21684 samples
[PASS] T55-api-flood-backpressure (139274ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(108951, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5670 seq=5670 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108950 seq=104435 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (72146ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (87830ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1626.2s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T58 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6251}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=False computedDigMs=37500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 16988}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (193862ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 167, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797077563852, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797077564857, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797077565857, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797077566858, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797077567859, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797077568861, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797077569862, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797077570862, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797077571863, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797077572865, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797077573865, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797077574865, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797077575265, 'packet': 'position', 'x': 2.406, 'y': -59.725, 'z': -1.727, 'onGround': False, 'finite': True, 'dx': -0.094, 'dy': 0.275, 'dz': -0.227, 'gapMs': 400}, {'atMs': 1797077575315, 'packet': 'position', 'x': 2.354, 'y': -59.534, 'z': -1.851, 'onGround': False, 'finite': True, 'dx': -0.052, 'dy': 0.191, 'dz': -0.124, 'gapMs': 50}, {'atMs': 1797077575365, 'packet': 'position', 'x': 2.307, 'y': -59.425, 'z': -1.964, 'onGround': False, 'finite': True, 'dx': -0.047, 'dy': 0.109, 'dz': -0.113, 'gapMs': 50}, {'atMs': 1797077575415, 'packet': 'position', 'x': 2.265, 'y': -59.396, 'z': -2.067, 'onGround': False, 'finite': True, 'dx': -0.042, 'dy': 0.029, 'dz': -0.103, 'gapMs': 50}, {'atMs': 1797077575465, 'packet': 'position', 'x': 2.226, 'y': -59.447, 'z': -2.16, 'onGround': False, 'finite': True, 'dx': -0.039, 'dy': -0.051, 'dz': -0.093, 'gapMs': 50}, {'atMs': 1797077575515, 'packet': 'position', 'x': 2.19, 'y': -59.575, 'z': -2.245, 'onGround': False, 'finite': True, 'dx': -0.036, 'dy': -0.128, 'dz': -0.085, 'gapMs': 50}, {'atMs': 1797077575565, 'packet': 'position', 'x': 2.158, 'y': -59.779, 'z': -2.323, 'onGround': False, 'finite': True, 'dx': -0.032, 'dy': -0.204, 'dz': -0.078, 'gapMs': 50}, {'atMs': 1797077575615, 'packet': 'position', 'x': 2.129, 'y': -60, 'z': -2.393, 'onGround': True, 'finite': True, 'dx': -0.029, 'dy': -0.221, 'dz': -0.07, 'gapMs': 50}, {'atMs': 1797077575665, 'packet': 'position', 'x': 2.102, 'y': -60, 'z': -2.457, 'onGround': True, 'finite': True, 'dx': -0.027, 'dy': 0, 'dz': -0.064, 'gapMs': 50}], 'teleports': [{'atMs': 1797077541678, 'dir': 'in', 'teleportId': 535, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541678, 'dir': 'out', 'confirmId': 535}, {'atMs': 1797077541678, 'dir': 'in', 'teleportId': 536, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541678, 'dir': 'out', 'confirmId': 536}, {'atMs': 1797077541678, 'dir': 'in', 'teleportId': 537, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541678, 'dir': 'out', 'confirmId': 537}, {'atMs': 1797077541678, 'dir': 'in', 'teleportId': 538, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541678, 'dir': 'out', 'confirmId': 538}, {'atMs': 1797077541678, 'dir': 'in', 'teleportId': 539, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541678, 'dir': 'out', 'confirmId': 539}, {'atMs': 1797077541679, 'dir': 'in', 'teleportId': 540, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541679, 'dir': 'out', 'confirmId': 540}, {'atMs': 1797077541679, 'dir': 'in', 'teleportId': 541, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541679, 'dir': 'out', 'confirmId': 541}, {'atMs': 1797077541679, 'dir': 'in', 'teleportId': 542, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541679, 'dir': 'out', 'confirmId': 542}, {'atMs': 1797077541679, 'dir': 'in', 'teleportId': 543, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541679, 'dir': 'out', 'confirmId': 543}, {'atMs': 1797077541679, 'dir': 'in', 'teleportId': 544, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541679, 'dir': 'out', 'confirmId': 544}, {'atMs': 1797077541680, 'dir': 'in', 'teleportId': 545, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541680, 'dir': 'out', 'confirmId': 545}, {'atMs': 1797077541680, 'dir': 'in', 'teleportId': 546, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541680, 'dir': 'out', 'confirmId': 546}, {'atMs': 1797077541680, 'dir': 'in', 'teleportId': 547, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541680, 'dir': 'out', 'confirmId': 547}, {'atMs': 1797077541680, 'dir': 'in', 'teleportId': 548, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541680, 'dir': 'out', 'confirmId': 548}, {'atMs': 1797077541680, 'dir': 'in', 'teleportId': 549, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541680, 'dir': 'out', 'confirmId': 549}, {'atMs': 1797077541680, 'dir': 'in', 'teleportId': 550, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077541680, 'dir': 'out', 'confirmId': 550}, {'atMs': 1797077550498, 'dir': 'in', 'teleportId': 551, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077550498, 'dir': 'out', 'confirmId': 551}, {'atMs': 1797077559506, 'dir': 'in', 'teleportId': 552, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077559506, 'dir': 'out', 'confirmId': 552}, {'atMs': 1797077560231, 'dir': 'in', 'teleportId': 553, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077560231, 'dir': 'out', 'confirmId': 553}, {'atMs': 1797077560340, 'dir': 'in', 'teleportId': 554, 'x': 2.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077560340, 'dir': 'out', 'confirmId': 554}], 'client_now': {'x': 2.1023224992483245, 'y': -60, 'z': -2.457059627636812, 'onGround': True, 'velocity': {'x': -0.014538914959409567, 'y': -0.0784000015258789, 'z': -0.034989680107612164}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797077592882, 'dir': 'out', 'confirmId': 899}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (1, {'ok': True, 'id': 184, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6251}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797077593144, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077601701, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077602401, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077611222, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797077608911, 'packet': 'position', 'x': 393.912, 'y': -60, 'z': 398.158, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077608961, 'packet': 'position', 'x': 393.854, 'y': -60, 'z': 398.177, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077609011, 'packet': 'position', 'x': 393.822, 'y': -60, 'z': 398.188, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077609062, 'packet': 'position', 'x': 393.804, 'y': -60, 'z': 398.194, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077609112, 'packet': 'position', 'x': 393.665, 'y': -59.725, 'z': 398.37, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077609162, 'packet': 'position', 'x': 393.589, 'y': -59.534, 'z': 398.467, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077609212, 'packet': 'position', 'x': 393.519, 'y': -59.425, 'z': 398.555, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077609262, 'packet': 'position', 'x': 393.456, 'y': -59.396, 'z': 398.635, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077609312, 'packet': 'position', 'x': 393.399, 'y': -59.447, 'z': 398.707, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077609362, 'packet': 'position', 'x': 393.346, 'y': -59.575, 'z': 398.774, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077609413, 'packet': 'position', 'x': 393.299, 'y': -59.779, 'z': 398.834, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077609463, 'packet': 'position', 'x': 393.255, 'y': -60, 'z': 398.889, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077609513, 'packet': 'position', 'x': 393.216, 'y': -60, 'z': 398.938, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077609563, 'packet': 'position', 'x': 393.195, 'y': -60, 'z': 398.966, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077609613, 'packet': 'position', 'x': 393.183, 'y': -60, 'z': 398.981, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077611140, 'packet': 'position_look', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077611172, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077611222, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077612176, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077613177, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077614180, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077615181, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077616186, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077617188, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077618193, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797077592881, 'dir': 'in', 'teleportId': 893, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 893}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 894, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 894}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 895, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 895}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 896, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 896}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 897, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 897}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 898, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 898}, {'atMs': 1797077592882, 'dir': 'in', 'teleportId': 899, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592882, 'dir': 'out', 'confirmId': 899}, {'atMs': 1797077601612, 'dir': 'in', 'teleportId': 900, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077601612, 'dir': 'out', 'confirmId': 900}, {'atMs': 1797077602336, 'dir': 'in', 'teleportId': 901, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077602336, 'dir': 'out', 'confirmId': 901}, {'atMs': 1797077609639, 'dir': 'in', 'teleportId': 902, 'x': -2.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077609639, 'dir': 'out', 'confirmId': 902}], 'client_now': {'x': -2.5, 'y': -60, 'z': -5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797077641932, 'dir': 'out', 'confirmId': 909}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (2, {'ok': True, 'id': 239, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797077663826, 'packet': 'position', 'x': -9.72, 'y': -59.725, 'z': 4.005, 'onGround': False, 'finite': True, 'dx': -0.219, 'dy': 0.275, 'dz': -0.022, 'gapMs': 100}, {'atMs': 1797077663876, 'packet': 'position', 'x': -9.839, 'y': -59.534, 'z': 3.993, 'onGround': False, 'finite': True, 'dx': -0.119, 'dy': 0.191, 'dz': -0.012, 'gapMs': 50}, {'atMs': 1797077663926, 'packet': 'position', 'x': -9.948, 'y': -59.425, 'z': 3.982, 'onGround': False, 'finite': True, 'dx': -0.109, 'dy': 0.109, 'dz': -0.011, 'gapMs': 50}, {'atMs': 1797077663976, 'packet': 'position', 'x': -10.047, 'y': -59.396, 'z': 3.972, 'onGround': False, 'finite': True, 'dx': -0.099, 'dy': 0.029, 'dz': -0.01, 'gapMs': 50}, {'atMs': 1797077664026, 'packet': 'position', 'x': -10.137, 'y': -59.447, 'z': 3.963, 'onGround': False, 'finite': True, 'dx': -0.09, 'dy': -0.051, 'dz': -0.009, 'gapMs': 50}, {'atMs': 1797077664076, 'packet': 'position', 'x': -10.219, 'y': -59.575, 'z': 3.955, 'onGround': False, 'finite': True, 'dx': -0.082, 'dy': -0.128, 'dz': -0.008, 'gapMs': 50}, {'atMs': 1797077664126, 'packet': 'position', 'x': -10.294, 'y': -59.779, 'z': 3.948, 'onGround': False, 'finite': True, 'dx': -0.075, 'dy': -0.204, 'dz': -0.007, 'gapMs': 50}, {'atMs': 1797077664176, 'packet': 'position', 'x': -10.362, 'y': -60, 'z': 3.941, 'onGround': True, 'finite': True, 'dx': -0.068, 'dy': -0.221, 'dz': -0.007, 'gapMs': 50}, {'atMs': 1797077664226, 'packet': 'position', 'x': -10.424, 'y': -60, 'z': 3.935, 'onGround': True, 'finite': True, 'dx': -0.062, 'dy': 0, 'dz': -0.006, 'gapMs': 50}, {'atMs': 1797077664276, 'packet': 'position', 'x': -10.457, 'y': -60, 'z': 3.931, 'onGround': True, 'finite': True, 'dx': -0.033, 'dy': 0, 'dz': -0.004, 'gapMs': 50}, {'atMs': 1797077664326, 'packet': 'position', 'x': -10.476, 'y': -60, 'z': 3.931, 'onGround': True, 'finite': True, 'dx': -0.019, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797077664377, 'packet': 'position', 'x': -10.486, 'y': -60, 'z': 3.931, 'onGround': True, 'finite': True, 'dx': -0.01, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797077664426, 'packet': 'position', 'x': -10.491, 'y': -60, 'z': 3.931, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797077664876, 'packet': 'position', 'x': -10.704, 'y': -59.725, 'z': 3.98, 'onGround': False, 'finite': True, 'dx': -0.213, 'dy': 0.275, 'dz': 0.049, 'gapMs': 450}, {'atMs': 1797077664926, 'packet': 'position', 'x': -10.82, 'y': -59.534, 'z': 4.007, 'onGround': False, 'finite': True, 'dx': -0.116, 'dy': 0.191, 'dz': 0.027, 'gapMs': 50}, {'atMs': 1797077664976, 'packet': 'position', 'x': -10.926, 'y': -59.425, 'z': 4.031, 'onGround': False, 'finite': True, 'dx': -0.106, 'dy': 0.109, 'dz': 0.024, 'gapMs': 50}, {'atMs': 1797077665026, 'packet': 'position', 'x': -11.022, 'y': -59.396, 'z': 4.053, 'onGround': False, 'finite': True, 'dx': -0.096, 'dy': 0.029, 'dz': 0.022, 'gapMs': 50}, {'atMs': 1797077665076, 'packet': 'position', 'x': -11.11, 'y': -59.447, 'z': 4.073, 'onGround': False, 'finite': True, 'dx': -0.088, 'dy': -0.051, 'dz': 0.02, 'gapMs': 50}, {'atMs': 1797077665126, 'packet': 'position', 'x': -11.189, 'y': -59.575, 'z': 4.091, 'onGround': False, 'finite': True, 'dx': -0.079, 'dy': -0.128, 'dz': 0.018, 'gapMs': 50}, {'atMs': 1797077665176, 'packet': 'position', 'x': -11.262, 'y': -59.779, 'z': 4.108, 'onGround': False, 'finite': True, 'dx': -0.073, 'dy': -0.204, 'dz': 0.017, 'gapMs': 50}, {'atMs': 1797077665226, 'packet': 'position', 'x': -11.328, 'y': -60, 'z': 4.123, 'onGround': True, 'finite': True, 'dx': -0.066, 'dy': -0.221, 'dz': 0.015, 'gapMs': 50}, {'atMs': 1797077665277, 'packet': 'position', 'x': -11.388, 'y': -60, 'z': 4.137, 'onGround': True, 'finite': True, 'dx': -0.06, 'dy': 0, 'dz': 0.014, 'gapMs': 51}, {'atMs': 1797077665326, 'packet': 'position', 'x': -11.421, 'y': -60, 'z': 4.144, 'onGround': True, 'finite': True, 'dx': -0.033, 'dy': 0, 'dz': 0.007, 'gapMs': 49}, {'atMs': 1797077665376, 'packet': 'position', 'x': -11.439, 'y': -60, 'z': 4.148, 'onGround': True, 'finite': True, 'dx': -0.018, 'dy': 0, 'dz': 0.004, 'gapMs': 50}, {'atMs': 1797077665426, 'packet': 'position', 'x': -11.448, 'y': -60, 'z': 4.148, 'onGround': True, 'finite': True, 'dx': -0.009, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797077665476, 'packet': 'position', 'x': -11.454, 'y': -60, 'z': 4.148, 'onGround': True, 'finite': True, 'dx': -0.006, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797077665877, 'packet': 'position', 'x': -11.68, 'y': -59.725, 'z': 4.209, 'onGround': False, 'finite': True, 'dx': -0.226, 'dy': 0.275, 'dz': 0.061, 'gapMs': 401}, {'atMs': 1797077665926, 'packet': 'position', 'x': -11.803, 'y': -59.534, 'z': 4.242, 'onGround': False, 'finite': True, 'dx': -0.123, 'dy': 0.191, 'dz': 0.033, 'gapMs': 49}, {'atMs': 1797077665976, 'packet': 'position', 'x': -11.915, 'y': -59.425, 'z': 4.272, 'onGround': False, 'finite': True, 'dx': -0.112, 'dy': 0.109, 'dz': 0.03, 'gapMs': 50}, {'atMs': 1797077666026, 'packet': 'position', 'x': -12.017, 'y': -59.396, 'z': 4.299, 'onGround': False, 'finite': True, 'dx': -0.102, 'dy': 0.029, 'dz': 0.027, 'gapMs': 50}, {'atMs': 1797077666076, 'packet': 'position', 'x': -12.11, 'y': -59.447, 'z': 4.324, 'onGround': False, 'finite': True, 'dx': -0.093, 'dy': -0.051, 'dz': 0.025, 'gapMs': 50}, {'atMs': 1797077666126, 'packet': 'position', 'x': -12.195, 'y': -59.575, 'z': 4.346, 'onGround': False, 'finite': True, 'dx': -0.085, 'dy': -0.128, 'dz': 0.022, 'gapMs': 50}, {'atMs': 1797077666176, 'packet': 'position', 'x': -12.272, 'y': -59.779, 'z': 4.367, 'onGround': False, 'finite': True, 'dx': -0.077, 'dy': -0.204, 'dz': 0.021, 'gapMs': 50}, {'atMs': 1797077666226, 'packet': 'position', 'x': -12.342, 'y': -60, 'z': 4.385, 'onGround': True, 'finite': True, 'dx': -0.07, 'dy': -0.221, 'dz': 0.018, 'gapMs': 50}, {'atMs': 1797077666277, 'packet': 'position', 'x': -12.405, 'y': -60, 'z': 4.402, 'onGround': True, 'finite': True, 'dx': -0.063, 'dy': 0, 'dz': 0.017, 'gapMs': 51}, {'atMs': 1797077666328, 'packet': 'position', 'x': -12.44, 'y': -60, 'z': 4.412, 'onGround': True, 'finite': True, 'dx': -0.035, 'dy': 0, 'dz': 0.01, 'gapMs': 51}, {'atMs': 1797077666379, 'packet': 'position', 'x': -12.459, 'y': -60, 'z': 4.417, 'onGround': True, 'finite': True, 'dx': -0.019, 'dy': 0, 'dz': 0.005, 'gapMs': 51}, {'atMs': 1797077666430, 'packet': 'position', 'x': -12.47, 'y': -60, 'z': 4.417, 'onGround': True, 'finite': True, 'dx': -0.011, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797077666480, 'packet': 'position', 'x': -12.475, 'y': -60, 'z': 4.417, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797077666531, 'packet': 'position', 'x': -12.478, 'y': -60, 'z': 4.417, 'onGround': True, 'finite': True, 'dx': -0.003, 'dy': 0, 'dz': 0, 'gapMs': 51}], 'teleports': [{'atMs': 1797077592881, 'dir': 'in', 'teleportId': 894, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 894}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 895, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 895}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 896, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 896}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 897, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 897}, {'atMs': 1797077592881, 'dir': 'in', 'teleportId': 898, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592881, 'dir': 'out', 'confirmId': 898}, {'atMs': 1797077592882, 'dir': 'in', 'teleportId': 899, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077592882, 'dir': 'out', 'confirmId': 899}, {'atMs': 1797077601612, 'dir': 'in', 'teleportId': 900, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077601612, 'dir': 'out', 'confirmId': 900}, {'atMs': 1797077602336, 'dir': 'in', 'teleportId': 901, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077602336, 'dir': 'out', 'confirmId': 901}, {'atMs': 1797077609639, 'dir': 'in', 'teleportId': 902, 'x': -2.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077609639, 'dir': 'out', 'confirmId': 902}, {'atMs': 1797077637891, 'dir': 'in', 'teleportId': 903, 'x': 6.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077637891, 'dir': 'out', 'confirmId': 903}, {'atMs': 1797077640780, 'dir': 'in', 'teleportId': 904, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077640780, 'dir': 'out', 'confirmId': 904}, {'atMs': 1797077640783, 'dir': 'in', 'teleportId': 905, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077640783, 'dir': 'out', 'confirmId': 905}, {'atMs': 1797077641928, 'dir': 'in', 'teleportId': 906, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077641928, 'dir': 'out', 'confirmId': 906}, {'atMs': 1797077641931, 'dir': 'in', 'teleportId': 907, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077641931, 'dir': 'out', 'confirmId': 907}, {'atMs': 1797077641932, 'dir': 'in', 'teleportId': 908, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077641932, 'dir': 'out', 'confirmId': 908}, {'atMs': 1797077641932, 'dir': 'in', 'teleportId': 909, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077641932, 'dir': 'out', 'confirmId': 909}, {'atMs': 1797077650716, 'dir': 'in', 'teleportId': 910, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077650716, 'dir': 'out', 'confirmId': 910}, {'atMs': 1797077651446, 'dir': 'in', 'teleportId': 911, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077651446, 'dir': 'out', 'confirmId': 911}, {'atMs': 1797077657440, 'dir': 'in', 'teleportId': 912, 'x': -3.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077657440, 'dir': 'out', 'confirmId': 912}, {'atMs': 1797077666689, 'dir': 'in', 'teleportId': 913, 'x': 6.5, 'y': -60, 'z': 4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077666689, 'dir': 'out', 'confirmId': 913}], 'client_now': {'x': 6.5, 'y': -60, 'z': 4.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797077684082, 'dir': 'out', 'confirmId': 1341}], 'client_now': {'x': 398.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (4, {'ok': True, 'id': 264, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': False, 'computed_dig_ms': 37500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 16988}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': 'stone', 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 400.45690525, 'y': -58.533652496278286, 'z': 398.86775474999996}, 'aim_ms': 0, 'yaw_after_aim': -0.018, 'pitch_after_aim': -0.589, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797077684355, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077692868, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077693619, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077702572, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077703072, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797077703823, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797077719144, 'packet': 'position', 'x': 397.493, 'y': -59.534, 'z': 402.716, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077719194, 'packet': 'position', 'x': 397.399, 'y': -59.425, 'z': 402.615, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077719244, 'packet': 'position', 'x': 397.313, 'y': -59.396, 'z': 402.523, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077719294, 'packet': 'position', 'x': 397.235, 'y': -59.447, 'z': 402.438, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077719345, 'packet': 'position', 'x': 397.165, 'y': -59.575, 'z': 402.362, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077719395, 'packet': 'position', 'x': 397.1, 'y': -59.779, 'z': 402.292, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077719445, 'packet': 'position', 'x': 397.041, 'y': -60, 'z': 402.229, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077719496, 'packet': 'position', 'x': 396.988, 'y': -60, 'z': 402.171, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077719546, 'packet': 'position', 'x': 396.959, 'y': -60, 'z': 402.14, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077719597, 'packet': 'position', 'x': 396.943, 'y': -60, 'z': 402.123, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077719647, 'packet': 'position', 'x': 396.934, 'y': -60, 'z': 402.113, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077719697, 'packet': 'position', 'x': 396.93, 'y': -60, 'z': 402.108, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077720097, 'packet': 'position', 'x': 396.752, 'y': -59.725, 'z': 401.982, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077720147, 'packet': 'position', 'x': 396.655, 'y': -59.534, 'z': 401.912, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077720197, 'packet': 'position', 'x': 396.566, 'y': -59.425, 'z': 401.85, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077720248, 'packet': 'position', 'x': 396.486, 'y': -59.396, 'z': 401.792, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077720298, 'packet': 'position', 'x': 396.413, 'y': -59.447, 'z': 401.74, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077720348, 'packet': 'position', 'x': 396.346, 'y': -59.575, 'z': 401.693, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077720399, 'packet': 'position', 'x': 396.285, 'y': -59.779, 'z': 401.65, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797077720448, 'packet': 'position', 'x': 396.23, 'y': -60, 'z': 401.611, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077720498, 'packet': 'position', 'x': 396.18, 'y': -60, 'z': 401.575, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077720549, 'packet': 'position', 'x': 396.153, 'y': -60, 'z': 401.556, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077720599, 'packet': 'position', 'x': 396.138, 'y': -60, 'z': 401.545, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077720649, 'packet': 'position', 'x': 396.13, 'y': -60, 'z': 401.539, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797077720699, 'packet': 'position', 'x': 396.125, 'y': -60, 'z': 401.536, 'yaw': 181.05, 'pitch': 33.75, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797077702243, 'dir': 'in', 'teleportId': 1344, 'x': 10.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702243, 'dir': 'out', 'confirmId': 1344}, {'atMs': 1797077702280, 'dir': 'in', 'teleportId': 1345, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702280, 'dir': 'out', 'confirmId': 1345}, {'atMs': 1797077702281, 'dir': 'in', 'teleportId': 1346, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702281, 'dir': 'out', 'confirmId': 1346}, {'atMs': 1797077702281, 'dir': 'in', 'teleportId': 1347, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702281, 'dir': 'out', 'confirmId': 1347}, {'atMs': 1797077702281, 'dir': 'in', 'teleportId': 1348, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702281, 'dir': 'out', 'confirmId': 1348}, {'atMs': 1797077702281, 'dir': 'in', 'teleportId': 1349, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702281, 'dir': 'out', 'confirmId': 1349}, {'atMs': 1797077702282, 'dir': 'in', 'teleportId': 1350, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702282, 'dir': 'out', 'confirmId': 1350}, {'atMs': 1797077702282, 'dir': 'in', 'teleportId': 1351, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702282, 'dir': 'out', 'confirmId': 1351}, {'atMs': 1797077702996, 'dir': 'in', 'teleportId': 1352, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077702996, 'dir': 'out', 'confirmId': 1352}, {'atMs': 1797077703743, 'dir': 'in', 'teleportId': 1353, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077703743, 'dir': 'out', 'confirmId': 1353}], 'client_now': {'x': 4.306784014127231, 'y': -60, 'z': -7.339728265730709, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 400.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797077744582, 'dir': 'out', 'confirmId': 1682}], 'client_now': {'x': 400.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 4
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 44, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(108951, 4, -4), (109159, 3, 4), (109160, 3, 2), (109170, 3, 1), (109249, 3, 1), (109250, 3, 1), (109251, 3, 1), (109257, 3, 14), (109263, 3, 3), (109267, 3, 16), (109273, 3, 2), (109328, 3, 2), (109447, 3, 16), (109449, 3, 1), (109455, 3, 1), (109456, 3, 2), (109458, 3, 16), (109461, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5670 seq=5670 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108950 seq=104435 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=109460 seq=104945 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (72142ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48107ms)
------------------------------------------------------------------------
1/3 passed, 2 failed, 0 not run in 314.1s (engine=mysql)
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[11:44:49 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[11:44:51 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1835ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:44:57 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[11:44:59 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@4a155d7b]
[11:44:59 INFO]: [WorldEdit] Default configuration file written: config.yml
[11:44:59 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:44:59 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[11:45:06 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:45:06 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[11:45:06 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[11:45:06 INFO]: [Chronicle] WorldEdit integration attached.
[11:45:06 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 775ms (backend=mysql, server-id=server-1, locale=en_US)
[11:47:19 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[11:47:22 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[11:48:53] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:03:06] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:03:22] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[12:03:43] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[12:04:52] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:05:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[12:21:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:53] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:55] [RCON Client /127.0.0.1 #837/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:09] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:54] [Server thread/INFO]: TestBot lost connection: Server closed
[12:21:54] [Server thread/INFO]: TestBotB lost connection: Server closed
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[12:47:58] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 11:44 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5467ms)
[PASS] T02-block-break-capture (2835ms)
[PASS] T03-blockstate-fidelity (3403ms)
[PASS] T04-rollback-basic (9443ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (10214ms)
[PASS] T52-conflict-skip-is-reported (16931ms)
[PASS] T08-container-transactions (6284ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (16183ms)
[PASS] T11-sign-text (3506ms)
[PASS] T12-multiblock-door (3499ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15918ms)
[PASS] T15-permission-separation (3282ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3590ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (4178ms)
[PASS] T22-worldedit-integration (17170ms)
[PASS] T24-hash-chain-tamper-detection (9555ms)
[PASS] T25-overwrite-permission-gate (3779ms)
[PASS] T26-purge-safety (6062ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (56859ms)
[PASS] T29-recovery-after-crash (16140ms)
[PASS] T32-undo-inventory-owner-not-requester (21488ms)
[PASS] T31-version-subcommand (77ms)
[PASS] T30-multiblock-partner-capture (14840ms)
[PASS] T57-interaction-ack-is-authoritative (24975ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (81051ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (98443ms)
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35791ms)
[PASS] T36-concurrent-actors-attribution (32448ms)
[PASS] T37-perf-counters-reconcile (521ms)
[PASS] T38-shutdown-under-load-durability (57807ms)
[PASS] T39-db-unavailable-spill-and-replay (157430ms)
[PASS] T40-worker-exception-spill-and-replay (79713ms)
[PASS] T41-disk-full-fails-visibly (82629ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84424ms)
[PASS] T49-resume-after-crash (90102ms)
[PASS] T50-resume-idempotent (17087ms)
[PASS] T51-resume-refuses-conflict (86180ms)
[PASS] T53-unloaded-chunks-during-operation (75864ms)
[PASS] T54-concurrent-rollback-requests (57849ms)
[PASS] T55-api-flood-backpressure (139274ms)
[FAIL] T56-unsupported-recovery-is-refused (72146ms)
[FAIL] T59-nonfinite-movement-never-teleported (87830ms)
retrying failed tests: T56 T58 T59
[FAIL] T58-dig-after-teleport-is-acknowledged (193862ms)
[FAIL] T56-unsupported-recovery-is-refused (72142ms)
[PASS] T59-nonfinite-movement-never-teleported (48107ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
