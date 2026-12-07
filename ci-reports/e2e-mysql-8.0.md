## Provenance

```
commit=11f6c470d1b6d9ba2094b82fbe6833188f0f9b76
run_id=47795996644
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-07T11:02:56Z
```
# Database end-to-end world evidence

Run: 47795996644  Commit: 11f6c470d1b6d9ba2094b82fbe6833188f0f9b76
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5499ms)
[PASS] T02-block-break-capture (2641ms)
[PASS] T03-blockstate-fidelity (3372ms)
[PASS] T04-rollback-basic (9489ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10207ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17174ms)
[PASS] T08-container-transactions (6561ms)
[PASS] T09-lookup-filters (30ms)
[PASS] T10-undo-journal (15959ms)
[PASS] T11-sign-text (3491ms)
[PASS] T12-multiblock-door (3525ms)
[PASS] T13-integrity-verify (3057ms)
[PASS] T14-checkpoint-roundtrip (15929ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3605ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4183ms)
[PASS] T22-worldedit-integration (18191ms)
[PASS] T24-hash-chain-tamper-detection (9558ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (57932ms)
[PASS] T29-recovery-after-crash (9810ms)
[PASS] T32-undo-inventory-owner-not-requester (21524ms)
[PASS] T31-version-subcommand (73ms)
[FAIL] T30-multiblock-partner-capture (22887ms)
       lower half restored
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24961ms)
       [t58] dig 0: ok=False first_attempt=False attempts=4
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
       [t58] dig 1: ok=False first_attempt=False attempts=4
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (266151ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 236, 'ok': False, 'error': 'no block'}, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'no server block_change packet', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796638060162, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638072091, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638088629, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638096593, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638106819, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638111431, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638127562, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638136330, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638137083, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638148954, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796638146049, 'packet': 'position', 'x': 404.031, 'y': -59.418, 'z': 394.633, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638146098, 'packet': 'position', 'x': 404.139, 'y': -59.696, 'z': 394.665, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638146148, 'packet': 'position', 'x': 404.238, 'y': -60, 'z': 394.694, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638146198, 'packet': 'position', 'x': 404.327, 'y': -60, 'z': 394.72, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638146248, 'packet': 'position', 'x': 404.376, 'y': -60, 'z': 394.734, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638146299, 'packet': 'position', 'x': 404.403, 'y': -60, 'z': 394.742, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638146348, 'packet': 'position', 'x': 404.418, 'y': -60, 'z': 394.747, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638146398, 'packet': 'position', 'x': 404.426, 'y': -60, 'z': 394.747, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638146448, 'packet': 'position', 'x': 404.43, 'y': -60, 'z': 394.747, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638146949, 'packet': 'position', 'x': 404.633, 'y': -59.639, 'z': 394.402, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638146998, 'packet': 'position', 'x': 404.745, 'y': -59.364, 'z': 394.214, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638147049, 'packet': 'position', 'x': 404.846, 'y': -59.173, 'z': 394.043, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638147098, 'packet': 'position', 'x': 404.938, 'y': -59.064, 'z': 393.888, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638147148, 'packet': 'position', 'x': 405.021, 'y': -59.035, 'z': 393.746, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638147198, 'packet': 'position', 'x': 405.098, 'y': -59.086, 'z': 393.617, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638147248, 'packet': 'position', 'x': 405.167, 'y': -59.214, 'z': 393.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638147298, 'packet': 'position', 'x': 405.23, 'y': -59.418, 'z': 393.393, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638147348, 'packet': 'position', 'x': 405.287, 'y': -59.696, 'z': 393.296, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638148876, 'packet': 'position_look', 'x': -1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638148904, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796638148954, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796638149905, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638150908, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638151909, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796638152910, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796638111265, 'dir': 'in', 'teleportId': 50, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638111265, 'dir': 'out', 'confirmId': 50}, {'atMs': 1796638111266, 'dir': 'in', 'teleportId': 51, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638111266, 'dir': 'out', 'confirmId': 51}, {'atMs': 1796638111266, 'dir': 'in', 'teleportId': 52, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638111266, 'dir': 'out', 'confirmId': 52}, {'atMs': 1796638127508, 'dir': 'in', 'teleportId': 53, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638127508, 'dir': 'out', 'confirmId': 53}, {'atMs': 1796638136262, 'dir': 'in', 'teleportId': 54, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638136262, 'dir': 'out', 'confirmId': 54}, {'atMs': 1796638136264, 'dir': 'in', 'teleportId': 55, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638136264, 'dir': 'out', 'confirmId': 55}, {'atMs': 1796638136266, 'dir': 'in', 'teleportId': 56, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638136266, 'dir': 'out', 'confirmId': 56}, {'atMs': 1796638136266, 'dir': 'in', 'teleportId': 57, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638136266, 'dir': 'out', 'confirmId': 57}, {'atMs': 1796638136999, 'dir': 'in', 'teleportId': 58, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638136999, 'dir': 'out', 'confirmId': 58}, {'atMs': 1796638147375, 'dir': 'in', 'teleportId': 59, 'x': -1.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638147375, 'dir': 'out', 'confirmId': 59}], 'client_now': {'x': -1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796638180097, 'packet': 'position', 'x': 396.525, 'y': -59.696, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796638180148, 'packet': 'position', 'x': 396.465, 'y': -60, 'z': 399.3, 'onGround': True, 'finite': True, 'dx': -0.06, 'dy': -0.304, 'dz': 0, 'gapMs': 51}, {'atMs': 1796638180197, 'packet': 'position', 'x': 396.833, 'y': -59.639, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.368, 'dy': 0.361, 'dz': 0, 'gapMs': 49}, {'atMs': 1796638180247, 'packet': 'position', 'x': 397.033, 'y': -59.364, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.2, 'dy': 0.275, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638180297, 'packet': 'position', 'x': 397.216, 'y': -59.173, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.183, 'dy': 0.191, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638180348, 'packet': 'position', 'x': 397.382, 'y': -59.064, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.166, 'dy': 0.109, 'dz': 0, 'gapMs': 51}, {'atMs': 1796638180397, 'packet': 'position', 'x': 397.533, 'y': -59.035, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.151, 'dy': 0.029, 'dz': 0, 'gapMs': 49}, {'atMs': 1796638180447, 'packet': 'position', 'x': 397.671, 'y': -59.086, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.138, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638180498, 'packet': 'position', 'x': 397.796, 'y': -59.214, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.125, 'dy': -0.128, 'dz': 0, 'gapMs': 51}, {'atMs': 1796638180548, 'packet': 'position', 'x': 397.91, 'y': -59.418, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.114, 'dy': -0.204, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638180598, 'packet': 'position', 'x': 398.014, 'y': -59.696, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.104, 'dy': -0.278, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638182130, 'packet': 'position_look', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': False, 'finite': True, 'dx': -392.514, 'dy': -0.304, 'dz': -406.8, 'gapMs': 1532}, {'atMs': 1796638182150, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 20}, {'atMs': 1796638182199, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 49}, {'atMs': 1796638183151, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 952}, {'atMs': 1796638184153, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638185154, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638186157, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796638187157, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638188157, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638189158, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638190158, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638191159, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}], 'teleports': [{'atMs': 1796638176611, 'dir': 'in', 'teleportId': 186, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176611, 'dir': 'out', 'confirmId': 186}, {'atMs': 1796638176611, 'dir': 'in', 'teleportId': 187, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176611, 'dir': 'out', 'confirmId': 187}, {'atMs': 1796638176612, 'dir': 'in', 'teleportId': 188, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176612, 'dir': 'out', 'confirmId': 188}, {'atMs': 1796638176612, 'dir': 'in', 'teleportId': 189, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176612, 'dir': 'out', 'confirmId': 189}, {'atMs': 1796638176612, 'dir': 'in', 'teleportId': 190, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176612, 'dir': 'out', 'confirmId': 190}, {'atMs': 1796638176612, 'dir': 'in', 'teleportId': 191, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176612, 'dir': 'out', 'confirmId': 191}, {'atMs': 1796638176613, 'dir': 'in', 'teleportId': 192, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176613, 'dir': 'out', 'confirmId': 192}, {'atMs': 1796638176613, 'dir': 'in', 'teleportId': 193, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176613, 'dir': 'out', 'confirmId': 193}, {'atMs': 1796638176614, 'dir': 'in', 'teleportId': 194, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176614, 'dir': 'out', 'confirmId': 194}, {'atMs': 1796638176614, 'dir': 'in', 'teleportId': 195, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176614, 'dir': 'out', 'confirmId': 195}, {'atMs': 1796638176614, 'dir': 'in', 'teleportId': 196, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176614, 'dir': 'out', 'confirmId': 196}, {'atMs': 1796638176614, 'dir': 'in', 'teleportId': 197, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176614, 'dir': 'out', 'confirmId': 197}, {'atMs': 1796638176615, 'dir': 'in', 'teleportId': 198, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176615, 'dir': 'out', 'confirmId': 198}, {'atMs': 1796638176615, 'dir': 'in', 'teleportId': 199, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176615, 'dir': 'out', 'confirmId': 199}, {'atMs': 1796638176615, 'dir': 'in', 'teleportId': 200, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176615, 'dir': 'out', 'confirmId': 200}, {'atMs': 1796638176615, 'dir': 'in', 'teleportId': 201, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176615, 'dir': 'out', 'confirmId': 201}, {'atMs': 1796638176616, 'dir': 'in', 'teleportId': 202, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176616, 'dir': 'out', 'confirmId': 202}, {'atMs': 1796638176616, 'dir': 'in', 'teleportId': 203, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176616, 'dir': 'out', 'confirmId': 203}, {'atMs': 1796638176616, 'dir': 'in', 'teleportId': 204, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638176616, 'dir': 'out', 'confirmId': 204}, {'atMs': 1796638180630, 'dir': 'in', 'teleportId': 205, 'x': 5.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638180630, 'dir': 'out', 'confirmId': 205}], 'client_now': {'x': 5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796638213527, 'packet': 'position_look', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796638213531, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 4}, {'atMs': 1796638213580, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 49}, {'atMs': 1796638214531, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 951}, {'atMs': 1796638215532, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638216532, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638217531, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1796638218534, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796638219534, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638220534, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638221535, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638222535, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638223536, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638224537, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}], 'teleports': [{'atMs': 1796638209260, 'dir': 'in', 'teleportId': 224, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209260, 'dir': 'out', 'confirmId': 224}, {'atMs': 1796638209260, 'dir': 'in', 'teleportId': 225, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209260, 'dir': 'out', 'confirmId': 225}, {'atMs': 1796638209260, 'dir': 'in', 'teleportId': 226, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209260, 'dir': 'out', 'confirmId': 226}, {'atMs': 1796638209261, 'dir': 'in', 'teleportId': 227, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209261, 'dir': 'out', 'confirmId': 227}, {'atMs': 1796638209261, 'dir': 'in', 'teleportId': 228, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209261, 'dir': 'out', 'confirmId': 228}, {'atMs': 1796638209261, 'dir': 'in', 'teleportId': 229, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209261, 'dir': 'out', 'confirmId': 229}, {'atMs': 1796638209261, 'dir': 'in', 'teleportId': 230, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209261, 'dir': 'out', 'confirmId': 230}, {'atMs': 1796638209261, 'dir': 'in', 'teleportId': 231, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209261, 'dir': 'out', 'confirmId': 231}, {'atMs': 1796638209262, 'dir': 'in', 'teleportId': 232, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209262, 'dir': 'out', 'confirmId': 232}, {'atMs': 1796638209262, 'dir': 'in', 'teleportId': 233, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209262, 'dir': 'out', 'confirmId': 233}, {'atMs': 1796638209263, 'dir': 'in', 'teleportId': 234, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209263, 'dir': 'out', 'confirmId': 234}, {'atMs': 1796638209263, 'dir': 'in', 'teleportId': 235, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209263, 'dir': 'out', 'confirmId': 235}, {'atMs': 1796638209265, 'dir': 'in', 'teleportId': 236, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209265, 'dir': 'out', 'confirmId': 236}, {'atMs': 1796638209265, 'dir': 'in', 'teleportId': 237, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209265, 'dir': 'out', 'confirmId': 237}, {'atMs': 1796638209265, 'dir': 'in', 'teleportId': 238, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209265, 'dir': 'out', 'confirmId': 238}, {'atMs': 1796638209265, 'dir': 'in', 'teleportId': 239, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209265, 'dir': 'out', 'confirmId': 239}, {'atMs': 1796638209266, 'dir': 'in', 'teleportId': 240, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209266, 'dir': 'out', 'confirmId': 240}, {'atMs': 1796638209266, 'dir': 'in', 'teleportId': 241, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209266, 'dir': 'out', 'confirmId': 241}, {'atMs': 1796638209266, 'dir': 'in', 'teleportId': 242, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209266, 'dir': 'out', 'confirmId': 242}, {'atMs': 1796638212027, 'dir': 'in', 'teleportId': 243, 'x': -4.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638212027, 'dir': 'out', 'confirmId': 243}], 'client_now': {'x': -4.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796638245463, 'packet': 'position', 'x': 396.145, 'y': -59.696, 'z': 404.546, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796638245513, 'packet': 'position', 'x': 396.085, 'y': -60, 'z': 404.63, 'onGround': True, 'finite': True, 'dx': -0.06, 'dy': -0.304, 'dz': 0.084, 'gapMs': 50}, {'atMs': 1796638245564, 'packet': 'position', 'x': 396.031, 'y': -60, 'z': 404.706, 'onGround': True, 'finite': True, 'dx': -0.054, 'dy': 0, 'dz': 0.076, 'gapMs': 51}, {'atMs': 1796638245613, 'packet': 'position', 'x': 396.001, 'y': -60, 'z': 404.747, 'onGround': True, 'finite': True, 'dx': -0.03, 'dy': 0, 'dz': 0.041, 'gapMs': 49}, {'atMs': 1796638245664, 'packet': 'position', 'x': 395.985, 'y': -60, 'z': 404.77, 'onGround': True, 'finite': True, 'dx': -0.016, 'dy': 0, 'dz': 0.023, 'gapMs': 51}, {'atMs': 1796638245713, 'packet': 'position', 'x': 395.976, 'y': -60, 'z': 404.782, 'onGround': True, 'finite': True, 'dx': -0.009, 'dy': 0, 'dz': 0.012, 'gapMs': 49}, {'atMs': 1796638245764, 'packet': 'position', 'x': 395.971, 'y': -60, 'z': 404.789, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0.007, 'gapMs': 51}, {'atMs': 1796638245813, 'packet': 'position', 'x': 395.971, 'y': -60, 'z': 404.793, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.004, 'gapMs': 49}, {'atMs': 1796638247428, 'packet': 'position_look', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': False, 'finite': True, 'dx': -385.471, 'dy': 0, 'dz': -409.293, 'gapMs': 1615}, {'atMs': 1796638247467, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 39}, {'atMs': 1796638247517, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1796638248469, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 952}, {'atMs': 1796638249469, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638250470, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638251471, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638252472, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638253473, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638254474, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638255473, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1796638256474, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}], 'teleports': [{'atMs': 1796638209265, 'dir': 'in', 'teleportId': 237, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209265, 'dir': 'out', 'confirmId': 237}, {'atMs': 1796638209265, 'dir': 'in', 'teleportId': 238, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209265, 'dir': 'out', 'confirmId': 238}, {'atMs': 1796638209265, 'dir': 'in', 'teleportId': 239, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209265, 'dir': 'out', 'confirmId': 239}, {'atMs': 1796638209266, 'dir': 'in', 'teleportId': 240, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209266, 'dir': 'out', 'confirmId': 240}, {'atMs': 1796638209266, 'dir': 'in', 'teleportId': 241, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209266, 'dir': 'out', 'confirmId': 241}, {'atMs': 1796638209266, 'dir': 'in', 'teleportId': 242, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638209266, 'dir': 'out', 'confirmId': 242}, {'atMs': 1796638212027, 'dir': 'in', 'teleportId': 243, 'x': -4.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638212027, 'dir': 'out', 'confirmId': 243}, {'atMs': 1796638240811, 'dir': 'in', 'teleportId': 244, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638240811, 'dir': 'out', 'confirmId': 244}, {'atMs': 1796638240815, 'dir': 'in', 'teleportId': 245, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638240815, 'dir': 'out', 'confirmId': 245}, {'atMs': 1796638240816, 'dir': 'in', 'teleportId': 246, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638240816, 'dir': 'out', 'confirmId': 246}, {'atMs': 1796638240816, 'dir': 'in', 'teleportId': 247, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638240816, 'dir': 'out', 'confirmId': 247}, {'atMs': 1796638240816, 'dir': 'in', 'teleportId': 248, 'x': 396.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638240816, 'dir': 'out', 'confirmId': 248}, {'atMs': 1796638241963, 'dir': 'in', 'teleportId': 249, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638241963, 'dir': 'out', 'confirmId': 249}, {'atMs': 1796638241965, 'dir': 'in', 'teleportId': 250, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638241965, 'dir': 'out', 'confirmId': 250}, {'atMs': 1796638241965, 'dir': 'in', 'teleportId': 251, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638241965, 'dir': 'out', 'confirmId': 251}, {'atMs': 1796638241965, 'dir': 'in', 'teleportId': 252, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638241965, 'dir': 'out', 'confirmId': 252}, {'atMs': 1796638241965, 'dir': 'in', 'teleportId': 253, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638241965, 'dir': 'out', 'confirmId': 253}, {'atMs': 1796638241966, 'dir': 'in', 'teleportId': 254, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638241966, 'dir': 'out', 'confirmId': 254}, {'atMs': 1796638241966, 'dir': 'in', 'teleportId': 255, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638241966, 'dir': 'out', 'confirmId': 255}, {'atMs': 1796638245927, 'dir': 'in', 'teleportId': 256, 'x': 10.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638245928, 'dir': 'out', 'confirmId': 256}], 'client_now': {'x': 10.5, 'y': -60, 'z': -4.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}], 'first_attempt': False}), (1, {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 423, 'ok': False, 'error': 'no block'}, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796638263084, 'packet': 'position', 'x': 398.199, 'y': -59.639, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796638263134, 'packet': 'position', 'x': 398.251, 'y': -59.364, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': 0.052, 'dy': 0.275, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638263184, 'packet': 'position', 'x': 398.299, 'y': -59.173, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': 0.048, 'dy': 0.191, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638263234, 'packet': 'position', 'x': 398.342, 'y': -59.064, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': 0.043, 'dy': 0.109, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638263285, 'packet': 'position', 'x': 398.382, 'y': -59.035, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': 0.04, 'dy': 0.029, 'dz': 0, 'gapMs': 51}, {'atMs': 1796638263334, 'packet': 'position', 'x': 398.418, 'y': -59.086, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': 0.036, 'dy': -0.051, 'dz': 0, 'gapMs': 49}, {'atMs': 1796638263384, 'packet': 'position', 'x': 398.45, 'y': -59.214, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': 0.032, 'dy': -0.128, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638263434, 'packet': 'position', 'x': 398.48, 'y': -59.418, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': 0.03, 'dy': -0.204, 'dz': 0, 'gapMs': 50}, {'atMs': 1796638263485, 'packet': 'position', 'x': 398.507, 'y': -59.696, 'z': 397.3, 'onGround': False, 'finite': True, 'dx': 0.027, 'dy': -0.278, 'dz': 0, 'gapMs': 51}, {'atMs': 1796638263534, 'packet': 'position', 'x': 398.532, 'y': -60, 'z': 397.3, 'onGround': True, 'finite': True, 'dx': 0.025, 'dy': -0.304, 'dz': 0, 'gapMs': 49}, {'atMs': 1796638263584, 'packet': 'position', 'x': 398.387, 'y': -59.639, 'z': 397.605, 'onGround': False, 'finite': True, 'dx': -0.145, 'dy': 0.361, 'dz': 0.305, 'gapMs': 50}, {'atMs': 1796638263634, 'packet': 'position', 'x': 398.307, 'y': -59.364, 'z': 397.771, 'onGround': False, 'finite': True, 'dx': -0.08, 'dy': 0.275, 'dz': 0.166, 'gapMs': 50}, {'atMs': 1796638263685, 'packet': 'position', 'x': 398.3, 'y': -59.173, 'z': 397.922, 'onGround': False, 'finite': True, 'dx': -0.007, 'dy': 0.191, 'dz': 0.151, 'gapMs': 51}, {'atMs': 1796638263734, 'packet': 'position', 'x': 398.3, 'y': -59.064, 'z': 398.06, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.109, 'dz': 0.138, 'gapMs': 49}, {'atMs': 1796638263784, 'packet': 'position', 'x': 398.3, 'y': -59.035, 'z': 398.185, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.029, 'dz': 0.125, 'gapMs': 50}, {'atMs': 1796638263834, 'packet': 'position', 'x': 398.3, 'y': -59.086, 'z': 398.299, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': 0.114, 'gapMs': 50}, {'atMs': 1796638263885, 'packet': 'position', 'x': 398.3, 'y': -59.214, 'z': 398.403, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': 0.104, 'gapMs': 51}, {'atMs': 1796638263935, 'packet': 'position', 'x': 398.3, 'y': -59.418, 'z': 398.497, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': 0.094, 'gapMs': 50}, {'atMs': 1796638263985, 'packet': 'position', 'x': 398.3, 'y': -59.696, 'z': 398.583, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.278, 'dz': 0.086, 'gapMs': 50}, {'atMs': 1796638265527, 'packet': 'position_look', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': False, 'finite': True, 'dx': -395.8, 'dy': -0.304, 'dz': -396.083, 'gapMs': 1542}, {'atMs': 1796638265536, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 9}, {'atMs': 1796638265586, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1796638266537, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 951}, {'atMs': 1796638267539, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638268541, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638269541, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638270542, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638271542, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638272544, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638273543, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1796638274545, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}], 'teleports': [{'atMs': 1796638258363, 'dir': 'in', 'teleportId': 259, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258363, 'dir': 'out', 'confirmId': 259}, {'atMs': 1796638258363, 'dir': 'in', 'teleportId': 260, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258363, 'dir': 'out', 'confirmId': 260}, {'atMs': 1796638258363, 'dir': 'in', 'teleportId': 261, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258363, 'dir': 'out', 'confirmId': 261}, {'atMs': 1796638258364, 'dir': 'in', 'teleportId': 262, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258364, 'dir': 'out', 'confirmId': 262}, {'atMs': 1796638258364, 'dir': 'in', 'teleportId': 263, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258364, 'dir': 'out', 'confirmId': 263}, {'atMs': 1796638258364, 'dir': 'in', 'teleportId': 264, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258364, 'dir': 'out', 'confirmId': 264}, {'atMs': 1796638258364, 'dir': 'in', 'teleportId': 265, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258364, 'dir': 'out', 'confirmId': 265}, {'atMs': 1796638258364, 'dir': 'in', 'teleportId': 266, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258364, 'dir': 'out', 'confirmId': 266}, {'atMs': 1796638258365, 'dir': 'in', 'teleportId': 267, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258365, 'dir': 'out', 'confirmId': 267}, {'atMs': 1796638258365, 'dir': 'in', 'teleportId': 268, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258365, 'dir': 'out', 'confirmId': 268}, {'atMs': 1796638258365, 'dir': 'in', 'teleportId': 269, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258365, 'dir': 'out', 'confirmId': 269}, {'atMs': 1796638258365, 'dir': 'in', 'teleportId': 270, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258365, 'dir': 'out', 'confirmId': 270}, {'atMs': 1796638258365, 'dir': 'in', 'teleportId': 271, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258365, 'dir': 'out', 'confirmId': 271}, {'atMs': 1796638258366, 'dir': 'in', 'teleportId': 272, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258366, 'dir': 'out', 'confirmId': 272}, {'atMs': 1796638258366, 'dir': 'in', 'teleportId': 273, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258366, 'dir': 'out', 'confirmId': 273}, {'atMs': 1796638258366, 'dir': 'in', 'teleportId': 274, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258366, 'dir': 'out', 'confirmId': 274}, {'atMs': 1796638258366, 'dir': 'in', 'teleportId': 275, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638258366, 'dir': 'out', 'confirmId': 275}, {'atMs': 1796638259613, 'dir': 'in', 'teleportId': 276, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638259613, 'dir': 'out', 'confirmId': 276}, {'atMs': 1796638262584, 'dir': 'in', 'teleportId': 277, 'x': 398.103, 'y': -60, 'z': 397.3, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638262584, 'dir': 'out', 'confirmId': 277}, {'atMs': 1796638264027, 'dir': 'in', 'teleportId': 278, 'x': 2.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638264027, 'dir': 'out', 'confirmId': 278}], 'client_now': {'x': 2.5, 'y': -60, 'z': 2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796638296325, 'packet': 'position_look', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796638296329, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 4}, {'atMs': 1796638296379, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1796638297332, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 953}, {'atMs': 1796638298337, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1796638299338, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638300339, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638301339, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638302339, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638303341, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638304342, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638305343, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638306343, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638307343, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}], 'teleports': [{'atMs': 1796638292297, 'dir': 'in', 'teleportId': 286, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292297, 'dir': 'out', 'confirmId': 286}, {'atMs': 1796638292297, 'dir': 'in', 'teleportId': 287, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292297, 'dir': 'out', 'confirmId': 287}, {'atMs': 1796638292298, 'dir': 'in', 'teleportId': 288, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292298, 'dir': 'out', 'confirmId': 288}, {'atMs': 1796638292298, 'dir': 'in', 'teleportId': 289, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292298, 'dir': 'out', 'confirmId': 289}, {'atMs': 1796638292299, 'dir': 'in', 'teleportId': 290, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292299, 'dir': 'out', 'confirmId': 290}, {'atMs': 1796638292299, 'dir': 'in', 'teleportId': 291, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292299, 'dir': 'out', 'confirmId': 291}, {'atMs': 1796638292302, 'dir': 'in', 'teleportId': 292, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292302, 'dir': 'out', 'confirmId': 292}, {'atMs': 1796638292302, 'dir': 'in', 'teleportId': 293, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292302, 'dir': 'out', 'confirmId': 293}, {'atMs': 1796638292303, 'dir': 'in', 'teleportId': 294, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292303, 'dir': 'out', 'confirmId': 294}, {'atMs': 1796638292303, 'dir': 'in', 'teleportId': 295, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292303, 'dir': 'out', 'confirmId': 295}, {'atMs': 1796638292307, 'dir': 'in', 'teleportId': 296, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292307, 'dir': 'out', 'confirmId': 296}, {'atMs': 1796638292308, 'dir': 'in', 'teleportId': 297, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292308, 'dir': 'out', 'confirmId': 297}, {'atMs': 1796638292308, 'dir': 'in', 'teleportId': 298, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292308, 'dir': 'out', 'confirmId': 298}, {'atMs': 1796638292308, 'dir': 'in', 'teleportId': 299, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292308, 'dir': 'out', 'confirmId': 299}, {'atMs': 1796638292309, 'dir': 'in', 'teleportId': 300, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292309, 'dir': 'out', 'confirmId': 300}, {'atMs': 1796638292309, 'dir': 'in', 'teleportId': 301, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292309, 'dir': 'out', 'confirmId': 301}, {'atMs': 1796638292313, 'dir': 'in', 'teleportId': 302, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292313, 'dir': 'out', 'confirmId': 302}, {'atMs': 1796638292316, 'dir': 'in', 'teleportId': 303, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292316, 'dir': 'out', 'confirmId': 303}, {'atMs': 1796638292316, 'dir': 'in', 'teleportId': 304, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638292316, 'dir': 'out', 'confirmId': 304}, {'atMs': 1796638294825, 'dir': 'in', 'teleportId': 305, 'x': 3.5, 'y': -60, 'z': 4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638294825, 'dir': 'out', 'confirmId': 305}], 'client_now': {'x': 3.5, 'y': -60, 'z': 4.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796638328974, 'packet': 'position_look', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796638329021, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 47}, {'atMs': 1796638329072, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 51}, {'atMs': 1796638330023, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 951}, {'atMs': 1796638331026, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796638332025, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1796638333026, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638334027, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638335028, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638336029, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638337029, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638338031, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638339033, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638340035, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}], 'teleports': [{'atMs': 1796638323863, 'dir': 'in', 'teleportId': 466, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323863, 'dir': 'out', 'confirmId': 466}, {'atMs': 1796638323863, 'dir': 'in', 'teleportId': 467, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323863, 'dir': 'out', 'confirmId': 467}, {'atMs': 1796638323864, 'dir': 'in', 'teleportId': 468, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323864, 'dir': 'out', 'confirmId': 468}, {'atMs': 1796638323864, 'dir': 'in', 'teleportId': 469, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323864, 'dir': 'out', 'confirmId': 469}, {'atMs': 1796638323864, 'dir': 'in', 'teleportId': 470, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323864, 'dir': 'out', 'confirmId': 470}, {'atMs': 1796638323864, 'dir': 'in', 'teleportId': 471, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323864, 'dir': 'out', 'confirmId': 471}, {'atMs': 1796638323864, 'dir': 'in', 'teleportId': 472, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323864, 'dir': 'out', 'confirmId': 472}, {'atMs': 1796638323865, 'dir': 'in', 'teleportId': 473, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323865, 'dir': 'out', 'confirmId': 473}, {'atMs': 1796638323865, 'dir': 'in', 'teleportId': 474, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323865, 'dir': 'out', 'confirmId': 474}, {'atMs': 1796638323865, 'dir': 'in', 'teleportId': 475, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323865, 'dir': 'out', 'confirmId': 475}, {'atMs': 1796638323865, 'dir': 'in', 'teleportId': 476, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323865, 'dir': 'out', 'confirmId': 476}, {'atMs': 1796638323865, 'dir': 'in', 'teleportId': 477, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323865, 'dir': 'out', 'confirmId': 477}, {'atMs': 1796638323865, 'dir': 'in', 'teleportId': 478, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323865, 'dir': 'out', 'confirmId': 478}, {'atMs': 1796638323866, 'dir': 'in', 'teleportId': 479, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323866, 'dir': 'out', 'confirmId': 479}, {'atMs': 1796638323866, 'dir': 'in', 'teleportId': 480, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323866, 'dir': 'out', 'confirmId': 480}, {'atMs': 1796638323866, 'dir': 'in', 'teleportId': 481, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323866, 'dir': 'out', 'confirmId': 481}, {'atMs': 1796638323866, 'dir': 'in', 'teleportId': 482, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638323866, 'dir': 'out', 'confirmId': 482}, {'atMs': 1796638324963, 'dir': 'in', 'teleportId': 483, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638324963, 'dir': 'out', 'confirmId': 483}, {'atMs': 1796638324965, 'dir': 'in', 'teleportId': 484, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638324965, 'dir': 'out', 'confirmId': 484}, {'atMs': 1796638327474, 'dir': 'in', 'teleportId': 485, 'x': -2.5, 'y': -60, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638327474, 'dir': 'out', 'confirmId': 485}], 'client_now': {'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796638361876, 'packet': 'position_look', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796638361890, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 14}, {'atMs': 1796638361940, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1796638362892, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 952}, {'atMs': 1796638363894, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638364895, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638365896, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638366896, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638367898, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796638368897, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1796638369898, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638370898, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796638371899, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796638372901, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}], 'teleports': [{'atMs': 1796638357662, 'dir': 'in', 'teleportId': 647, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357662, 'dir': 'out', 'confirmId': 647}, {'atMs': 1796638357662, 'dir': 'in', 'teleportId': 648, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357662, 'dir': 'out', 'confirmId': 648}, {'atMs': 1796638357663, 'dir': 'in', 'teleportId': 649, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357663, 'dir': 'out', 'confirmId': 649}, {'atMs': 1796638357663, 'dir': 'in', 'teleportId': 650, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357663, 'dir': 'out', 'confirmId': 650}, {'atMs': 1796638357663, 'dir': 'in', 'teleportId': 651, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357663, 'dir': 'out', 'confirmId': 651}, {'atMs': 1796638357663, 'dir': 'in', 'teleportId': 652, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357663, 'dir': 'out', 'confirmId': 652}, {'atMs': 1796638357663, 'dir': 'in', 'teleportId': 653, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357663, 'dir': 'out', 'confirmId': 653}, {'atMs': 1796638357664, 'dir': 'in', 'teleportId': 654, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357664, 'dir': 'out', 'confirmId': 654}, {'atMs': 1796638357664, 'dir': 'in', 'teleportId': 655, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357664, 'dir': 'out', 'confirmId': 655}, {'atMs': 1796638357664, 'dir': 'in', 'teleportId': 656, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357664, 'dir': 'out', 'confirmId': 656}, {'atMs': 1796638357664, 'dir': 'in', 'teleportId': 657, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357664, 'dir': 'out', 'confirmId': 657}, {'atMs': 1796638357665, 'dir': 'in', 'teleportId': 658, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357665, 'dir': 'out', 'confirmId': 658}, {'atMs': 1796638357665, 'dir': 'in', 'teleportId': 659, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357665, 'dir': 'out', 'confirmId': 659}, {'atMs': 1796638357665, 'dir': 'in', 'teleportId': 660, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357665, 'dir': 'out', 'confirmId': 660}, {'atMs': 1796638357665, 'dir': 'in', 'teleportId': 661, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357665, 'dir': 'out', 'confirmId': 661}, {'atMs': 1796638357665, 'dir': 'in', 'teleportId': 662, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357665, 'dir': 'out', 'confirmId': 662}, {'atMs': 1796638357666, 'dir': 'in', 'teleportId': 663, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357666, 'dir': 'out', 'confirmId': 663}, {'atMs': 1796638357666, 'dir': 'in', 'teleportId': 664, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357666, 'dir': 'out', 'confirmId': 664}, {'atMs': 1796638357666, 'dir': 'in', 'teleportId': 665, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638357666, 'dir': 'out', 'confirmId': 665}, {'atMs': 1796638360376, 'dir': 'in', 'teleportId': 666, 'x': 3.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796638360376, 'dir': 'out', 'confirmId': 666}], 'client_now': {'x': 3.5, 'y': -60, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}], 'first_attempt': False})]: expected 0, got 2
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (69470ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35758ms)
[PASS] T36-concurrent-actors-attribution (32437ms)
[PASS] T37-perf-counters-reconcile (510ms)
       queue depth at stop=0 peak=3366 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57736ms)
[PASS] T39-db-unavailable-spill-and-replay (155589ms)
[PASS] T40-worker-exception-spill-and-replay (79545ms)
[PASS] T41-disk-full-fails-visibly (83471ms)
[PASS] T42-sequence-monotonic-across-spill-replay (85515ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (95802ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie', 'TestBot was blown up by Creeper']
[PASS] T50-resume-idempotent (17091ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie']
[PASS] T51-resume-refuses-conflict (84764ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75893ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51655ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4157 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4611 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4611 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=4611 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.735 us/event over 22067 samples
[PASS] T55-api-flood-backpressure (139303ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (50540ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (117840ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1792.7s (engine=mysql)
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
[PASS] T30-multiblock-partner-capture (15333ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6065}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (86873ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 202, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6065}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796639626845, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639635703, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639636904, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639644172, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639650884, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639651634, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639660244, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796639657841, 'packet': 'position', 'x': 397.116, 'y': -58.364, 'z': 398.442, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639657891, 'packet': 'position', 'x': 397.314, 'y': -58.173, 'z': 398.424, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639657941, 'packet': 'position', 'x': 397.494, 'y': -58.064, 'z': 398.407, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639657991, 'packet': 'position', 'x': 397.657, 'y': -58.035, 'z': 398.392, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639658041, 'packet': 'position', 'x': 397.807, 'y': -58.086, 'z': 398.378, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639658091, 'packet': 'position', 'x': 397.942, 'y': -58.214, 'z': 398.365, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639658141, 'packet': 'position', 'x': 398.066, 'y': -58.418, 'z': 398.354, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639658191, 'packet': 'position', 'x': 398.178, 'y': -58.696, 'z': 398.343, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639658241, 'packet': 'position', 'x': 398.28, 'y': -59, 'z': 398.333, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639658291, 'packet': 'position', 'x': 398.373, 'y': -59, 'z': 398.325, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639658341, 'packet': 'position', 'x': 398.424, 'y': -59, 'z': 398.32, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639658392, 'packet': 'position', 'x': 398.452, 'y': -59, 'z': 398.32, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639658441, 'packet': 'position', 'x': 398.467, 'y': -59, 'z': 398.32, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639658491, 'packet': 'position', 'x': 398.475, 'y': -59, 'z': 398.32, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639658541, 'packet': 'position', 'x': 398.48, 'y': -59, 'z': 398.32, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639660188, 'packet': 'position_look', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639660194, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796639660244, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796639661196, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639662196, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639663196, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639664197, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639665198, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639666200, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796639667200, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796639635621, 'dir': 'in', 'teleportId': 1355, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639635621, 'dir': 'out', 'confirmId': 1355}, {'atMs': 1796639635621, 'dir': 'in', 'teleportId': 1356, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639635621, 'dir': 'out', 'confirmId': 1356}, {'atMs': 1796639636811, 'dir': 'in', 'teleportId': 1357, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639636811, 'dir': 'out', 'confirmId': 1357}, {'atMs': 1796639644086, 'dir': 'in', 'teleportId': 1358, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639644086, 'dir': 'out', 'confirmId': 1358}, {'atMs': 1796639650822, 'dir': 'in', 'teleportId': 1359, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639650822, 'dir': 'out', 'confirmId': 1359}, {'atMs': 1796639650823, 'dir': 'in', 'teleportId': 1360, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639650823, 'dir': 'out', 'confirmId': 1360}, {'atMs': 1796639650823, 'dir': 'in', 'teleportId': 1361, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639650823, 'dir': 'out', 'confirmId': 1361}, {'atMs': 1796639650824, 'dir': 'in', 'teleportId': 1362, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639650824, 'dir': 'out', 'confirmId': 1362}, {'atMs': 1796639651567, 'dir': 'in', 'teleportId': 1363, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639651567, 'dir': 'out', 'confirmId': 1363}, {'atMs': 1796639658688, 'dir': 'in', 'teleportId': 1364, 'x': -4.5, 'y': -60, 'z': -8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796639658688, 'dir': 'out', 'confirmId': 1364}], 'client_now': {'x': -4.5, 'y': -60, 'z': -8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 1, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796639691128, 'dir': 'out', 'confirmId': 1407}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 50, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 54, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 58, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50322ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48079ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 200.6s (engine=mysql)
  [real-client] 2/4 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[10:03:15 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[10:03:17 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1826ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:03:23 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[10:03:25 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[10:03:25 INFO]: [WorldEdit] Default configuration file written: config.yml
[10:03:25 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:03:25 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[10:03:31 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:03:36 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[10:03:36 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[10:03:36 INFO]: [Chronicle] WorldEdit integration attached.
[10:03:36 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 4760ms (backend=mysql, server-id=server-1, locale=en_US)
[10:05:49 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:05:51 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[10:07:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:24:19] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:24:38] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[10:24:58] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[10:26:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:26:22] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[10:40:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:40:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:40:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:40:25] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:40:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:40:36] [RCON Client /127.0.0.1 #798/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[10:37:16] [Server thread/WARN]: TestBot moved too quickly! -34.0,0.0,-32.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:37:39] [Server thread/WARN]: TestBot moved too quickly! 317.0,4.0,312.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:04] [Server thread/WARN]: TestBot moved too quickly! 84.0,0.0,84.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:38:51] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:39:49] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:40:35] [Server thread/INFO]: TestBotB lost connection: Server closed
[10:40:35] [Server thread/INFO]: TestBot lost connection: Server closed
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[11:02:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  7 10:02 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5499ms)
[PASS] T02-block-break-capture (2641ms)
[PASS] T03-blockstate-fidelity (3372ms)
[PASS] T04-rollback-basic (9489ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10207ms)
[PASS] T52-conflict-skip-is-reported (17174ms)
[PASS] T08-container-transactions (6561ms)
[PASS] T09-lookup-filters (30ms)
[PASS] T10-undo-journal (15959ms)
[PASS] T11-sign-text (3491ms)
[PASS] T12-multiblock-door (3525ms)
[PASS] T13-integrity-verify (3057ms)
[PASS] T14-checkpoint-roundtrip (15929ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3605ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4183ms)
[PASS] T22-worldedit-integration (18191ms)
[PASS] T24-hash-chain-tamper-detection (9558ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (57932ms)
[PASS] T29-recovery-after-crash (9810ms)
[PASS] T32-undo-inventory-owner-not-requester (21524ms)
[PASS] T31-version-subcommand (73ms)
[FAIL] T30-multiblock-partner-capture (22887ms)
[PASS] T57-interaction-ack-is-authoritative (24961ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (266151ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (69470ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35758ms)
[PASS] T36-concurrent-actors-attribution (32437ms)
[PASS] T37-perf-counters-reconcile (510ms)
[PASS] T38-shutdown-under-load-durability (57736ms)
[PASS] T39-db-unavailable-spill-and-replay (155589ms)
[PASS] T40-worker-exception-spill-and-replay (79545ms)
[PASS] T41-disk-full-fails-visibly (83471ms)
[PASS] T42-sequence-monotonic-across-spill-replay (85515ms)
[PASS] T49-resume-after-crash (95802ms)
[PASS] T50-resume-idempotent (17091ms)
[PASS] T51-resume-refuses-conflict (84764ms)
[PASS] T53-unloaded-chunks-during-operation (75893ms)
[PASS] T54-concurrent-rollback-requests (51655ms)
[PASS] T55-api-flood-backpressure (139303ms)
[FAIL] T56-unsupported-recovery-is-refused (50540ms)
[FAIL] T59-nonfinite-movement-never-teleported (117840ms)
retrying failed tests: T30 T56 T58 T59
[PASS] T30-multiblock-partner-capture (15333ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (86873ms)
[FAIL] T56-unsupported-recovery-is-refused (50322ms)
[PASS] T59-nonfinite-movement-never-teleported (48079ms)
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
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run1"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
