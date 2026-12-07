## Provenance

```
commit=e98d1b1b56b030d1ded7f0a15b7a952be1d9547c
run_id=47790570458
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-07T10:32:50Z
```
# Real-server integration evidence

Run: 47790570458  Commit: e98d1b1b56b030d1ded7f0a15b7a952be1d9547c
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5624ms)
[PASS] T02-block-break-capture (2631ms)
[PASS] T03-blockstate-fidelity (3370ms)
[PASS] T04-rollback-basic (9447ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10195ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16889ms)
[PASS] T08-container-transactions (6253ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15967ms)
[PASS] T11-sign-text (3513ms)
[PASS] T12-multiblock-door (3504ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3277ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3594ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (4179ms)
[PASS] T22-worldedit-integration (17410ms)
[PASS] T24-hash-chain-tamper-detection (9544ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6049ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56760ms)
[PASS] T29-recovery-after-crash (11783ms)
[PASS] T32-undo-inventory-owner-not-requester (21459ms)
[PASS] T31-version-subcommand (70ms)
[PASS] T30-multiblock-partner-capture (14885ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (40487ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 87, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'aimMs': 0, 'aimTook': True, 'yawAfterAim': 2.322, 'pitchAfterAim': -0.01, 'clientOnGround': True, 'clientPos': {'x': 320.14113823225284, 'y': -60, 'z': 305.36400491917846}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1685}], 'elapsedMs': 15001, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796636176003, 'packet': 'position', 'x': 321.286, 'y': -59.035, 'z': 305.164, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636176052, 'packet': 'position', 'x': 321.434, 'y': -59.086, 'z': 305.138, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636176102, 'packet': 'position', 'x': 321.568, 'y': -59.214, 'z': 305.115, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636176153, 'packet': 'position', 'x': 321.69, 'y': -59.418, 'z': 305.094, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636176203, 'packet': 'position', 'x': 321.801, 'y': -59.696, 'z': 305.074, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636176252, 'packet': 'position', 'x': 321.903, 'y': -60, 'z': 305.057, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636176303, 'packet': 'position', 'x': 321.995, 'y': -60, 'z': 305.041, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636176352, 'packet': 'position', 'x': 322.045, 'y': -60, 'z': 305.032, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636176403, 'packet': 'position', 'x': 322.072, 'y': -60, 'z': 305.027, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636176453, 'packet': 'position', 'x': 322.087, 'y': -60, 'z': 305.027, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636176502, 'packet': 'position', 'x': 322.095, 'y': -60, 'z': 305.027, 'yaw': 46.95, 'pitch': 0.6, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636178018, 'packet': 'position_look', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636178056, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636178107, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636179061, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636180065, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636181066, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636182068, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636183071, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636184073, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636185076, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636186077, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636187079, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636188085, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636189087, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796636102270, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636106435, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636118356, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636134819, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636135972, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636142784, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636149547, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636164725, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636165927, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636178107, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796636165753, 'dir': 'in', 'teleportId': 79, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165753, 'dir': 'out', 'confirmId': 79}, {'atMs': 1796636165754, 'dir': 'in', 'teleportId': 80, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165754, 'dir': 'out', 'confirmId': 80}, {'atMs': 1796636165754, 'dir': 'in', 'teleportId': 81, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165754, 'dir': 'out', 'confirmId': 81}, {'atMs': 1796636165755, 'dir': 'in', 'teleportId': 82, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165755, 'dir': 'out', 'confirmId': 82}, {'atMs': 1796636165755, 'dir': 'in', 'teleportId': 83, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165755, 'dir': 'out', 'confirmId': 83}, {'atMs': 1796636165756, 'dir': 'in', 'teleportId': 84, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165756, 'dir': 'out', 'confirmId': 84}, {'atMs': 1796636165756, 'dir': 'in', 'teleportId': 85, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165756, 'dir': 'out', 'confirmId': 85}, {'atMs': 1796636165756, 'dir': 'in', 'teleportId': 86, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165756, 'dir': 'out', 'confirmId': 86}, {'atMs': 1796636165757, 'dir': 'in', 'teleportId': 87, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636165757, 'dir': 'out', 'confirmId': 87}, {'atMs': 1796636176518, 'dir': 'in', 'teleportId': 88, 'x': 1.5, 'y': -60, 'z': 4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636176518, 'dir': 'out', 'confirmId': 88}], 'nanDrops': 0, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=False attempts=4
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6929}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7091}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (166352ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 130, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6929}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796636165927, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636178107, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636190189, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636190788, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636199748, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636200451, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636209923, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796636206968, 'packet': 'position', 'x': 403.16, 'y': -59.639, 'z': 399.13, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207017, 'packet': 'position', 'x': 403.366, 'y': -59.364, 'z': 399.202, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207067, 'packet': 'position', 'x': 403.554, 'y': -59.173, 'z': 399.267, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207117, 'packet': 'position', 'x': 403.724, 'y': -59.064, 'z': 399.327, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207168, 'packet': 'position', 'x': 403.88, 'y': -59.035, 'z': 399.381, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207217, 'packet': 'position', 'x': 404.021, 'y': -59.086, 'z': 399.43, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207267, 'packet': 'position', 'x': 404.15, 'y': -59.214, 'z': 399.475, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207318, 'packet': 'position', 'x': 404.267, 'y': -59.418, 'z': 399.516, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207368, 'packet': 'position', 'x': 404.373, 'y': -59.696, 'z': 399.553, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636207418, 'packet': 'position', 'x': 404.47, 'y': -60, 'z': 399.587, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636207468, 'packet': 'position', 'x': 404.559, 'y': -60, 'z': 399.618, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636207517, 'packet': 'position', 'x': 404.607, 'y': -60, 'z': 399.635, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636207568, 'packet': 'position', 'x': 404.633, 'y': -60, 'z': 399.644, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636207617, 'packet': 'position', 'x': 404.648, 'y': -60, 'z': 399.649, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636207668, 'packet': 'position', 'x': 404.655, 'y': -60, 'z': 399.649, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636207718, 'packet': 'position', 'x': 404.66, 'y': -60, 'z': 399.649, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636209872, 'packet': 'position_look', 'x': -8.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636209873, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636209923, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636210875, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636211879, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636212878, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636213881, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636214884, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636215885, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796636190005, 'dir': 'in', 'teleportId': 136, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636190005, 'dir': 'out', 'confirmId': 136}, {'atMs': 1796636190006, 'dir': 'in', 'teleportId': 137, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636190006, 'dir': 'out', 'confirmId': 137}, {'atMs': 1796636190006, 'dir': 'in', 'teleportId': 138, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636190006, 'dir': 'out', 'confirmId': 138}, {'atMs': 1796636190006, 'dir': 'in', 'teleportId': 139, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636190006, 'dir': 'out', 'confirmId': 139}, {'atMs': 1796636190006, 'dir': 'in', 'teleportId': 140, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636190006, 'dir': 'out', 'confirmId': 140}, {'atMs': 1796636190007, 'dir': 'in', 'teleportId': 141, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636190007, 'dir': 'out', 'confirmId': 141}, {'atMs': 1796636190718, 'dir': 'in', 'teleportId': 142, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636190718, 'dir': 'out', 'confirmId': 142}, {'atMs': 1796636199660, 'dir': 'in', 'teleportId': 143, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636199660, 'dir': 'out', 'confirmId': 143}, {'atMs': 1796636200385, 'dir': 'in', 'teleportId': 144, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636200385, 'dir': 'out', 'confirmId': 144}, {'atMs': 1796636208372, 'dir': 'in', 'teleportId': 145, 'x': -8.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636208372, 'dir': 'out', 'confirmId': 145}], 'client_now': {'x': -8.5, 'y': -60, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'no server block_change packet', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796636178107, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636190189, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636190788, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636199748, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636200451, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636209923, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636240230, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636253364, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796636249700, 'packet': 'position', 'x': 390.853, 'y': -59.214, 'z': 401.683, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636249750, 'packet': 'position', 'x': 390.752, 'y': -59.418, 'z': 401.754, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636249800, 'packet': 'position', 'x': 390.659, 'y': -59.696, 'z': 401.819, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636249850, 'packet': 'position', 'x': 390.575, 'y': -60, 'z': 401.877, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636249901, 'packet': 'position', 'x': 390.498, 'y': -60, 'z': 401.931, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636249950, 'packet': 'position', 'x': 390.456, 'y': -60, 'z': 401.96, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636250000, 'packet': 'position', 'x': 390.433, 'y': -60, 'z': 401.976, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636250050, 'packet': 'position', 'x': 390.421, 'y': -60, 'z': 401.985, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636250101, 'packet': 'position', 'x': 390.414, 'y': -60, 'z': 401.989, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636250150, 'packet': 'position', 'x': 390.41, 'y': -60, 'z': 401.989, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636251154, 'packet': 'position', 'x': 390.41, 'y': -60, 'z': 401.989, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636251354, 'packet': 'position', 'x': 390.051, 'y': -59.639, 'z': 401.815, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636251405, 'packet': 'position', 'x': 389.854, 'y': -59.364, 'z': 401.72, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636251455, 'packet': 'position', 'x': 389.675, 'y': -59.173, 'z': 401.633, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636251505, 'packet': 'position', 'x': 389.513, 'y': -59.064, 'z': 401.554, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636251555, 'packet': 'position', 'x': 389.365, 'y': -59.035, 'z': 401.482, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636251605, 'packet': 'position', 'x': 389.23, 'y': -59.086, 'z': 401.417, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636251655, 'packet': 'position', 'x': 389.107, 'y': -59.214, 'z': 401.357, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636251705, 'packet': 'position', 'x': 388.996, 'y': -59.418, 'z': 401.303, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636251756, 'packet': 'position', 'x': 388.894, 'y': -59.696, 'z': 401.254, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636253267, 'packet': 'position_look', 'x': 8.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636253313, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636253364, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636254318, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636255321, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796636238808, 'dir': 'in', 'teleportId': 147, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636238808, 'dir': 'out', 'confirmId': 147}, {'atMs': 1796636239951, 'dir': 'in', 'teleportId': 148, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636239951, 'dir': 'out', 'confirmId': 148}, {'atMs': 1796636239954, 'dir': 'in', 'teleportId': 149, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636239954, 'dir': 'out', 'confirmId': 149}, {'atMs': 1796636239955, 'dir': 'in', 'teleportId': 150, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636239955, 'dir': 'out', 'confirmId': 150}, {'atMs': 1796636239955, 'dir': 'in', 'teleportId': 151, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636239955, 'dir': 'out', 'confirmId': 151}, {'atMs': 1796636239956, 'dir': 'in', 'teleportId': 152, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636239956, 'dir': 'out', 'confirmId': 152}, {'atMs': 1796636239956, 'dir': 'in', 'teleportId': 153, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636239956, 'dir': 'out', 'confirmId': 153}, {'atMs': 1796636239956, 'dir': 'in', 'teleportId': 154, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636239956, 'dir': 'out', 'confirmId': 154}, {'atMs': 1796636239957, 'dir': 'in', 'teleportId': 155, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636239957, 'dir': 'out', 'confirmId': 155}, {'atMs': 1796636251766, 'dir': 'in', 'teleportId': 156, 'x': 8.5, 'y': -60, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636251766, 'dir': 'out', 'confirmId': 156}], 'client_now': {'x': 8.5, 'y': -60, 'z': -9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7091}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796636240230, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636253364, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636279872, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636289338, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796636284784, 'packet': 'position', 'x': 399.521, 'y': -60, 'z': 395.638, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636284834, 'packet': 'position', 'x': 399.537, 'y': -60, 'z': 395.613, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636284884, 'packet': 'position', 'x': 399.545, 'y': -60, 'z': 395.599, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636284935, 'packet': 'position', 'x': 399.55, 'y': -60, 'z': 395.592, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636284984, 'packet': 'position', 'x': 399.55, 'y': -60, 'z': 395.588, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636285986, 'packet': 'position', 'x': 399.55, 'y': -60, 'z': 395.588, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636286987, 'packet': 'position', 'x': 399.55, 'y': -60, 'z': 395.588, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636287336, 'packet': 'position', 'x': 399.128, 'y': -59.639, 'z': 395.688, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636287387, 'packet': 'position', 'x': 398.898, 'y': -59.364, 'z': 395.743, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636287436, 'packet': 'position', 'x': 398.688, 'y': -59.173, 'z': 395.793, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636287486, 'packet': 'position', 'x': 398.497, 'y': -59.064, 'z': 395.838, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636287536, 'packet': 'position', 'x': 398.324, 'y': -59.035, 'z': 395.88, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636287586, 'packet': 'position', 'x': 398.3, 'y': -59.086, 'z': 395.917, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636287637, 'packet': 'position', 'x': 398.3, 'y': -59.214, 'z': 395.952, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636287686, 'packet': 'position', 'x': 398.3, 'y': -59.418, 'z': 395.983, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636287736, 'packet': 'position', 'x': 398.3, 'y': -59.696, 'z': 396.011, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636289267, 'packet': 'position_look', 'x': 9.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636289288, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796636289338, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636290288, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636291288, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636292289, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636293288, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636294289, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636295290, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796636279604, 'dir': 'in', 'teleportId': 342, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279604, 'dir': 'out', 'confirmId': 342}, {'atMs': 1796636279605, 'dir': 'in', 'teleportId': 343, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279605, 'dir': 'out', 'confirmId': 343}, {'atMs': 1796636279605, 'dir': 'in', 'teleportId': 344, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279605, 'dir': 'out', 'confirmId': 344}, {'atMs': 1796636279605, 'dir': 'in', 'teleportId': 345, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279605, 'dir': 'out', 'confirmId': 345}, {'atMs': 1796636279606, 'dir': 'in', 'teleportId': 346, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279606, 'dir': 'out', 'confirmId': 346}, {'atMs': 1796636279606, 'dir': 'in', 'teleportId': 347, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279606, 'dir': 'out', 'confirmId': 347}, {'atMs': 1796636279606, 'dir': 'in', 'teleportId': 348, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279606, 'dir': 'out', 'confirmId': 348}, {'atMs': 1796636279607, 'dir': 'in', 'teleportId': 349, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279607, 'dir': 'out', 'confirmId': 349}, {'atMs': 1796636279608, 'dir': 'in', 'teleportId': 350, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636279608, 'dir': 'out', 'confirmId': 350}, {'atMs': 1796636287766, 'dir': 'in', 'teleportId': 351, 'x': 9.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636287766, 'dir': 'out', 'confirmId': 351}], 'client_now': {'x': 9.5, 'y': -60, 'z': -1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796636319207, 'dir': 'out', 'confirmId': 498}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [interaction] T33 minecraft:oak_slab@342,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_slab observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 2166}]
            clientPos={'x': 348.15075699713003, 'y': -60, 'z': 321.3} now={'x': 0.49366507341495364, 'y': -60, 'z': 7.085402198881213, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms yaw=1.429 pitch=-0.021
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1796636319467, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636328028, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636328727, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636337446, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636346911, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636347612, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636359630, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636364138, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796636376861, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1796636359578, 'dir': 'in', 'teleportId': 514, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636359578, 'dir': 'out', 'confirmId': 514}, {'atMs': 1796636364054, 'dir': 'in', 'teleportId': 515, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636364054, 'dir': 'out', 'confirmId': 515}, {'atMs': 1796636375315, 'dir': 'in', 'teleportId': 516, 'x': -2.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636375315, 'dir': 'out', 'confirmId': 516}]
            last moves: [{'atMs': 1796636387638, 'packet': 'position', 'x': -3.902, 'y': -60, 'z': 0.268, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636387688, 'packet': 'position', 'x': -3.907, 'y': -60, 'z': 0.296, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636387738, 'packet': 'position', 'x': -3.907, 'y': -60, 'z': 0.311, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636387788, 'packet': 'position', 'x': -3.907, 'y': -60, 'z': 0.319, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796636387838, 'packet': 'position', 'x': -3.907, 'y': -60, 'z': 0.323, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_slab observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3000}]
            clientPos={'x': 342.5, 'y': -59, 'z': 322.5} now={'x': 342.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1796636411657, 'dir': 'out', 'confirmId': 693}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (104998ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35600ms)
[PASS] T36-concurrent-actors-attribution (32340ms)
[PASS] T37-perf-counters-reconcile (508ms)
       queue depth at stop=0 peak=2112 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57701ms)
[PASS] T39-db-unavailable-spill-and-replay (155189ms)
[PASS] T40-worker-exception-spill-and-replay (79563ms)
[PASS] T41-disk-full-fails-visibly (83187ms)
       [place] the client never received the reference block at (32014, -60, 1000); re-sending the chunk
[PASS] T42-sequence-monotonic-across-spill-replay (114721ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (78708ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Slime']
[PASS] T50-resume-idempotent (17089ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Slime']
[PASS] T51-resume-refuses-conflict (74085ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76413ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 20 started (4608 changes queued).']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (48563ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=2601 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3608 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3608 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=3608 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.124 us/event over 21789 samples
[PASS] T55-api-flood-backpressure (139341ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 300}
       [fixture] give reply=['Gave 4 [Amethyst Shard] to TestBotB', 'TestBotB was slain by Spider'] held=0
[FAIL] T56-unsupported-recovery-is-refused (35040ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=False first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (183385ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1783.2s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 32/36 passed, 4 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T57 T58 T59
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (32426ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 297, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'aimMs': 0, 'aimTook': True, 'yawAfterAim': 0, 'pitchAfterAim': -0.511, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -59, 'z': 314.5}, 'gameMode': 'survival', 'held': 'rotten_flesh', 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1765}], 'elapsedMs': 15000, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796637702496, 'packet': 'position', 'x': 1.44, 'y': -59.725, 'z': -4.017, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637702546, 'packet': 'position', 'x': 1.35, 'y': -59.534, 'z': -4.095, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637702597, 'packet': 'position', 'x': 1.268, 'y': -59.425, 'z': -4.166, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637702647, 'packet': 'position', 'x': 1.194, 'y': -59.396, 'z': -4.231, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637702697, 'packet': 'position', 'x': 1.126, 'y': -59.447, 'z': -4.29, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637702747, 'packet': 'position', 'x': 1.065, 'y': -59.575, 'z': -4.344, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637702797, 'packet': 'position', 'x': 1.009, 'y': -59.779, 'z': -4.392, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637702847, 'packet': 'position', 'x': 0.957, 'y': -60, 'z': -4.437, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637702897, 'packet': 'position', 'x': 0.911, 'y': -60, 'z': -4.477, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637702948, 'packet': 'position', 'x': 0.886, 'y': -60, 'z': -4.499, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637702997, 'packet': 'position', 'x': 0.872, 'y': -60, 'z': -4.512, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637703047, 'packet': 'position', 'x': 0.864, 'y': -60, 'z': -4.518, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637703098, 'packet': 'position', 'x': 0.86, 'y': -60, 'z': -4.522, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637703497, 'packet': 'position', 'x': 0.756, 'y': -59.725, 'z': -4.714, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637703548, 'packet': 'position', 'x': 0.699, 'y': -59.534, 'z': -4.818, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637703597, 'packet': 'position', 'x': 0.647, 'y': -59.425, 'z': -4.914, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637703647, 'packet': 'position', 'x': 0.6, 'y': -59.396, 'z': -5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637703698, 'packet': 'position', 'x': 0.558, 'y': -59.447, 'z': -5.079, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637703747, 'packet': 'position', 'x': 0.519, 'y': -59.575, 'z': -5.151, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637703798, 'packet': 'position', 'x': 0.483, 'y': -59.779, 'z': -5.217, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637703848, 'packet': 'position', 'x': 0.451, 'y': -60, 'z': -5.276, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637703898, 'packet': 'position', 'x': 0.421, 'y': -60, 'z': -5.33, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637703947, 'packet': 'position', 'x': 0.405, 'y': -60, 'z': -5.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637703998, 'packet': 'position', 'x': 0.397, 'y': -60, 'z': -5.376, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637704048, 'packet': 'position', 'x': 0.392, 'y': -60, 'z': -5.385, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796637664124, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637673143, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637689221, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637693530, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796637672971, 'dir': 'in', 'teleportId': 1363, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637672971, 'dir': 'out', 'confirmId': 1363}, {'atMs': 1796637672971, 'dir': 'in', 'teleportId': 1364, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637672971, 'dir': 'out', 'confirmId': 1364}, {'atMs': 1796637672971, 'dir': 'in', 'teleportId': 1365, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637672971, 'dir': 'out', 'confirmId': 1365}, {'atMs': 1796637672972, 'dir': 'in', 'teleportId': 1366, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637672972, 'dir': 'out', 'confirmId': 1366}, {'atMs': 1796637672972, 'dir': 'in', 'teleportId': 1367, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637672972, 'dir': 'out', 'confirmId': 1367}, {'atMs': 1796637672972, 'dir': 'in', 'teleportId': 1368, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637672972, 'dir': 'out', 'confirmId': 1368}, {'atMs': 1796637672972, 'dir': 'in', 'teleportId': 1369, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637672972, 'dir': 'out', 'confirmId': 1369}, {'atMs': 1796637689159, 'dir': 'in', 'teleportId': 1370, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637689159, 'dir': 'out', 'confirmId': 1370}, {'atMs': 1796637691979, 'dir': 'in', 'teleportId': 1371, 'x': 6.5, 'y': -60, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637691979, 'dir': 'out', 'confirmId': 1371}, {'atMs': 1796637704080, 'dir': 'in', 'teleportId': 1372, 'x': 3.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637704081, 'dir': 'out', 'confirmId': 1372}], 'nanDrops': 0, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=False computedDigMs=37500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1812}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (88933ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 322, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': False, 'computed_dig_ms': 37500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1812}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 398.05694893463476, 'y': -58.44678661298478, 'z': 398.8044508853385}, 'aim_ms': 0, 'yaw_after_aim': 0.238, 'pitch_after_aim': -0.615, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796637705700, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637706200, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637714873, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637717677, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637722041, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796637730857, 'packet': 'position', 'x': 6.368, 'y': -61.425, 'z': 4.177, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637730907, 'packet': 'position', 'x': 6.339, 'y': -61.396, 'z': 4.083, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637730958, 'packet': 'position', 'x': 6.313, 'y': -61.447, 'z': 3.997, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637731008, 'packet': 'position', 'x': 6.3, 'y': -61.575, 'z': 3.919, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637731057, 'packet': 'position', 'x': 6.3, 'y': -61.779, 'z': 3.848, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637731107, 'packet': 'position', 'x': 6.3, 'y': -62, 'z': 3.783, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637731157, 'packet': 'position', 'x': 6.3, 'y': -62, 'z': 3.724, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637731207, 'packet': 'position', 'x': 6.3, 'y': -62, 'z': 3.692, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637731257, 'packet': 'position', 'x': 6.3, 'y': -62, 'z': 3.675, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637731307, 'packet': 'position', 'x': 6.3, 'y': -62, 'z': 3.665, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637731358, 'packet': 'position', 'x': 6.3, 'y': -62, 'z': 3.66, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637732358, 'packet': 'position', 'x': 6.3, 'y': -62, 'z': 3.66, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637732960, 'packet': 'position', 'x': 6.412, 'y': -61.725, 'z': 3.468, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637733009, 'packet': 'position', 'x': 6.474, 'y': -61.534, 'z': 3.364, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637733059, 'packet': 'position', 'x': 6.529, 'y': -61.425, 'z': 3.268, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637733109, 'packet': 'position', 'x': 6.58, 'y': -61.396, 'z': 3.182, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637733159, 'packet': 'position', 'x': 6.626, 'y': -61.447, 'z': 3.103, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637733209, 'packet': 'position', 'x': 6.668, 'y': -61.575, 'z': 3.031, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637733260, 'packet': 'position', 'x': 6.707, 'y': -61.779, 'z': 2.966, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637733309, 'packet': 'position', 'x': 6.741, 'y': -62, 'z': 2.906, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637733359, 'packet': 'position', 'x': 6.773, 'y': -62, 'z': 2.852, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637733409, 'packet': 'position', 'x': 6.79, 'y': -62, 'z': 2.823, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637733459, 'packet': 'position', 'x': 6.8, 'y': -62, 'z': 2.807, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637733509, 'packet': 'position', 'x': 6.805, 'y': -62, 'z': 2.798, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637733559, 'packet': 'position', 'x': 6.805, 'y': -62, 'z': 2.793, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796637705421, 'dir': 'in', 'teleportId': 1496, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637705421, 'dir': 'out', 'confirmId': 1496}, {'atMs': 1796637705422, 'dir': 'in', 'teleportId': 1497, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637705422, 'dir': 'out', 'confirmId': 1497}, {'atMs': 1796637705422, 'dir': 'in', 'teleportId': 1498, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637705422, 'dir': 'out', 'confirmId': 1498}, {'atMs': 1796637705422, 'dir': 'in', 'teleportId': 1499, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637705422, 'dir': 'out', 'confirmId': 1499}, {'atMs': 1796637705422, 'dir': 'in', 'teleportId': 1500, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637705422, 'dir': 'out', 'confirmId': 1500}, {'atMs': 1796637705582, 'dir': 'in', 'teleportId': 1501, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637705582, 'dir': 'out', 'confirmId': 1501}, {'atMs': 1796637706101, 'dir': 'in', 'teleportId': 1502, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637706101, 'dir': 'out', 'confirmId': 1502}, {'atMs': 1796637714801, 'dir': 'in', 'teleportId': 1503, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637714802, 'dir': 'out', 'confirmId': 1503}, {'atMs': 1796637717614, 'dir': 'in', 'teleportId': 1504, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637717614, 'dir': 'out', 'confirmId': 1504}, {'atMs': 1796637720481, 'dir': 'in', 'teleportId': 1505, 'x': 6.5, 'y': -62, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637720481, 'dir': 'out', 'confirmId': 1505}], 'client_now': {'x': 9.5, 'y': -60, 'z': -5.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796637757172, 'dir': 'out', 'confirmId': 1885}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 49, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 53, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 57, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50294ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (26455ms)
------------------------------------------------------------------------
1/4 passed, 3 failed, 0 not run in 198.1s (engine=sqlite)
  [real-client] 1/4 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-07T09_30_35_263Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  7 09:30 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[09:30:49 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[09:30:51 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1901ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:31:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:31:06 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:31:07 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[09:31:07 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[09:31:07 INFO]: [Chronicle] WorldEdit integration attached.
[09:31:07 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 621ms (backend=sqlite, server-id=server-1, locale=en_US)
[09:33:15 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[09:33:18 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:30:21 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:30:24 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:30:27 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:30:30 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:30:31 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[10:30:31 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:30:48 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:30:52 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:30:52 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[10:30:52 INFO]: [Chronicle] [Chronicle] replayed 270 spilled records; archive kept at overflow.spill.replayed-1796639452936
[10:30:52 INFO]: [Chronicle] Recovered 270 records from the overflow spill file.
[10:30:53 INFO]: [Chronicle] WorldEdit integration attached.
[10:30:53 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 723ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[10:30:52] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 270 spilled records; archive kept at overflow.spill.replayed-1796639452936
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
@@{"id":75,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":76,"ok":true,"name":"stone"}
@@{"id":77,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":78,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":79,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":17.499998092651367,"food":19}
@@{"id":80,"ok":true,"name":"stone"}
@@{"id":81,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7540,"serverAck":true,"serverObserved":"air"}}
@@{"id":82,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796639553112,"dir":"out","confirmId":102}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":83,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":84,"ok":true,"ready":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":85,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":86,"ok":true,"name":"stone"}
@@{"id":87,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":88,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":89,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":18.499998092651367,"food":17}
@@{"id":90,"ok":true,"name":"stone"}
@@{"id":91,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":1,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7537,"serverAck":true,"serverObserved":"air"}}
@@{"id":92,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796639561914,"dir":"out","confirmId":103}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":93,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":94,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":95,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796639561914,"dir":"out","confirmId":103}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":96,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":10,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":11,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":12,"ok":true,"ms":302}
@@{"id":13,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":14,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":15,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":16,"ok":true,"ms":300}
@@{"id":17,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":18,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":19,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":20,"ok":true,"ms":300}
@@{"id":21,"ok":true,"ready":true,"pos":{"x":72000.09071693869,"y":-60,"z":72010.8370189125}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
```

## Player connections (server view)

```
[10:30:56] [Server thread/INFO]: TestBot joined the game
[10:30:56] [Server thread/INFO]: TestBot[/127.0.0.1:44890] logged in with entity id 296 at ([world]1.5, -60.0, 9.5)
[10:31:01] [Server thread/INFO]: TestBotB joined the game
[10:31:01] [Server thread/INFO]: TestBotB[/127.0.0.1:44904] logged in with entity id 323 at ([world]-0.5, -63.0, -6.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (15089ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24933ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (68901ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (57550ms)
[PASS] T41-disk-full-fails-visibly#run1 (82765ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (84874ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (50329ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (48110ms)
[PASS] T30-multiblock-partner-capture#run2 (14805ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24941ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run2 (86853ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (57938ms)
[PASS] T41-disk-full-fails-visibly#run2 (82555ms)
[FAIL] T42-sequence-monotonic-across-spill-replay#run2 (117278ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (50297ms)
[FAIL] T59-nonfinite-movement-never-teleported#run2 (193603ms)
       [interaction] T30 door: 4 attempt(s)
[FAIL] T30-multiblock-partner-capture#run3 (128485ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative#run3 (32413ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run3 (152650ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (57562ms)
[PASS] T41-disk-full-fails-visibly#run3 (82620ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (86513ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (50305ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48122ms)
15/24 passed, 9 failed, 0 not run in 1699.5s (engine=sqlite)
  [real-client] 15/24 passed, 9 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (5624ms)
[PASS] T02-block-break-capture (2631ms)
[PASS] T03-blockstate-fidelity (3370ms)
[PASS] T04-rollback-basic (9447ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10195ms)
[PASS] T52-conflict-skip-is-reported (16889ms)
[PASS] T08-container-transactions (6253ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15967ms)
[PASS] T11-sign-text (3513ms)
[PASS] T12-multiblock-door (3504ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3277ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3594ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (4179ms)
[PASS] T22-worldedit-integration (17410ms)
[PASS] T24-hash-chain-tamper-detection (9544ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6049ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56760ms)
[PASS] T29-recovery-after-crash (11783ms)
[PASS] T32-undo-inventory-owner-not-requester (21459ms)
[PASS] T31-version-subcommand (70ms)
[PASS] T30-multiblock-partner-capture (14885ms)
[FAIL] T57-interaction-ack-is-authoritative (40487ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (166352ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (104998ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35600ms)
[PASS] T36-concurrent-actors-attribution (32340ms)
[PASS] T37-perf-counters-reconcile (508ms)
[PASS] T38-shutdown-under-load-durability (57701ms)
[PASS] T39-db-unavailable-spill-and-replay (155189ms)
[PASS] T40-worker-exception-spill-and-replay (79563ms)
[PASS] T41-disk-full-fails-visibly (83187ms)
[PASS] T42-sequence-monotonic-across-spill-replay (114721ms)
[PASS] T49-resume-after-crash (78708ms)
[PASS] T50-resume-idempotent (17089ms)
[PASS] T51-resume-refuses-conflict (74085ms)
[PASS] T53-unloaded-chunks-during-operation (76413ms)
[PASS] T54-concurrent-rollback-requests (48563ms)
[PASS] T55-api-flood-backpressure (139341ms)
[FAIL] T56-unsupported-recovery-is-refused (35040ms)
[FAIL] T59-nonfinite-movement-never-teleported (183385ms)
retrying failed tests: T56 T57 T58 T59
[FAIL] T57-interaction-ack-is-authoritative (32426ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (88933ms)
[FAIL] T56-unsupported-recovery-is-refused (50294ms)
[PASS] T59-nonfinite-movement-never-teleported (26455ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 62,
  "failed": [
    "T30-multiblock-partner-capture#run3",
    "T42-sequence-monotonic-across-spill-replay#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative",
    "T57-interaction-ack-is-authoritative#run3",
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
