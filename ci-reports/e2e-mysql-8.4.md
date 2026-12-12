## Provenance

```
commit=047d37e3b0ca6c964a67efbf4f9c382fc06cdb76
run_id=48994475494
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T17:00:32Z
```
# Database end-to-end world evidence

Run: 48994475494  Commit: 047d37e3b0ca6c964a67efbf4f9c382fc06cdb76
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (9308ms)
[PASS] T02-block-break-capture (2672ms)
[PASS] T03-blockstate-fidelity (3432ms)
[PASS] T04-rollback-basic (9468ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (10258ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16999ms)
[PASS] T08-container-transactions (6319ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16002ms)
[PASS] T11-sign-text (3533ms)
[PASS] T12-multiblock-door (3572ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3294ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3618ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (4204ms)
[PASS] T22-worldedit-integration (16981ms)
[PASS] T24-hash-chain-tamper-detection (9586ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6065ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (62009ms)
[PASS] T29-recovery-after-crash (16345ms)
[PASS] T32-undo-inventory-owner-not-requester (28053ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (15218ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (32533ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 49, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': None, 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'aimMs': 0, 'aimTook': True, 'yawAfterAim': 0, 'pitchAfterAim': -0.511, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -59, 'z': 314.5}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}], 'elapsedMs': 15000, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1797091443915, 'packet': 'position', 'x': 301.049, 'y': -60, 'z': 318.301, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091443966, 'packet': 'position', 'x': 301.023, 'y': -60, 'z': 318.312, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091444016, 'packet': 'position', 'x': 301.009, 'y': -60, 'z': 318.318, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091444066, 'packet': 'position', 'x': 301.001, 'y': -60, 'z': 318.321, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091444116, 'packet': 'position', 'x': 300.997, 'y': -60, 'z': 318.321, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091444666, 'packet': 'position', 'x': 300.702, 'y': -59.639, 'z': 318.592, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091444716, 'packet': 'position', 'x': 300.542, 'y': -59.364, 'z': 318.74, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091444766, 'packet': 'position', 'x': 300.395, 'y': -59.173, 'z': 318.874, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091444816, 'packet': 'position', 'x': 300.262, 'y': -59.064, 'z': 318.997, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091444866, 'packet': 'position', 'x': 300.141, 'y': -59.035, 'z': 319.108, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091444916, 'packet': 'position', 'x': 300.031, 'y': -59.086, 'z': 319.21, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091444966, 'packet': 'position', 'x': 299.931, 'y': -59.214, 'z': 319.302, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091445016, 'packet': 'position', 'x': 299.839, 'y': -59.418, 'z': 319.386, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091445065, 'packet': 'position', 'x': 299.756, 'y': -59.696, 'z': 319.462, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091445116, 'packet': 'position', 'x': 299.681, 'y': -60, 'z': 319.532, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091445165, 'packet': 'position', 'x': 299.612, 'y': -60, 'z': 319.595, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091445216, 'packet': 'position', 'x': 299.574, 'y': -60, 'z': 319.63, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091445266, 'packet': 'position', 'x': 299.554, 'y': -60, 'z': 319.648, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091446787, 'packet': 'position_look', 'x': 6.5, 'y': -60, 'z': 3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091446817, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091446868, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091447821, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091448822, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091449823, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091450828, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1797091360799, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091369385, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091387864, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091404412, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091405614, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091412681, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091419483, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091432449, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091435904, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091446868, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1797091435718, 'dir': 'in', 'teleportId': 81, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435718, 'dir': 'out', 'confirmId': 81}, {'atMs': 1797091435719, 'dir': 'in', 'teleportId': 82, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435719, 'dir': 'out', 'confirmId': 82}, {'atMs': 1797091435719, 'dir': 'in', 'teleportId': 83, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435719, 'dir': 'out', 'confirmId': 83}, {'atMs': 1797091435720, 'dir': 'in', 'teleportId': 84, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435720, 'dir': 'out', 'confirmId': 84}, {'atMs': 1797091435720, 'dir': 'in', 'teleportId': 85, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435720, 'dir': 'out', 'confirmId': 85}, {'atMs': 1797091435720, 'dir': 'in', 'teleportId': 86, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435720, 'dir': 'out', 'confirmId': 86}, {'atMs': 1797091435721, 'dir': 'in', 'teleportId': 87, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435721, 'dir': 'out', 'confirmId': 87}, {'atMs': 1797091435721, 'dir': 'in', 'teleportId': 88, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435721, 'dir': 'out', 'confirmId': 88}, {'atMs': 1797091435722, 'dir': 'in', 'teleportId': 89, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091435722, 'dir': 'out', 'confirmId': 89}, {'atMs': 1797091445287, 'dir': 'in', 'teleportId': 90, 'x': 6.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091445287, 'dir': 'out', 'confirmId': 90}], 'nanDrops': 0, 'nanUnrepairable': 0}, 'error': 'no server block_change packet'}
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (114350ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 159, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797091467059, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797091468064, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797091469064, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797091470066, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797091471068, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797091472071, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797091473073, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797091474075, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797091475077, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797091476078, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797091477083, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797091478083, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}], 'teleports': [{'atMs': 1797091451963, 'dir': 'in', 'teleportId': 140, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451963, 'dir': 'out', 'confirmId': 140}, {'atMs': 1797091451964, 'dir': 'in', 'teleportId': 141, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451964, 'dir': 'out', 'confirmId': 141}, {'atMs': 1797091451964, 'dir': 'in', 'teleportId': 142, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451964, 'dir': 'out', 'confirmId': 142}, {'atMs': 1797091451965, 'dir': 'in', 'teleportId': 143, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451965, 'dir': 'out', 'confirmId': 143}, {'atMs': 1797091451965, 'dir': 'in', 'teleportId': 144, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451965, 'dir': 'out', 'confirmId': 144}, {'atMs': 1797091451968, 'dir': 'in', 'teleportId': 145, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451968, 'dir': 'out', 'confirmId': 145}, {'atMs': 1797091451968, 'dir': 'in', 'teleportId': 146, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451968, 'dir': 'out', 'confirmId': 146}, {'atMs': 1797091451968, 'dir': 'in', 'teleportId': 147, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451968, 'dir': 'out', 'confirmId': 147}, {'atMs': 1797091451969, 'dir': 'in', 'teleportId': 148, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451969, 'dir': 'out', 'confirmId': 148}, {'atMs': 1797091451969, 'dir': 'in', 'teleportId': 149, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451969, 'dir': 'out', 'confirmId': 149}, {'atMs': 1797091451969, 'dir': 'in', 'teleportId': 150, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451969, 'dir': 'out', 'confirmId': 150}, {'atMs': 1797091451970, 'dir': 'in', 'teleportId': 151, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451970, 'dir': 'out', 'confirmId': 151}, {'atMs': 1797091451970, 'dir': 'in', 'teleportId': 152, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451970, 'dir': 'out', 'confirmId': 152}, {'atMs': 1797091451971, 'dir': 'in', 'teleportId': 153, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451971, 'dir': 'out', 'confirmId': 153}, {'atMs': 1797091451971, 'dir': 'in', 'teleportId': 154, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451971, 'dir': 'out', 'confirmId': 154}, {'atMs': 1797091451972, 'dir': 'in', 'teleportId': 155, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091451972, 'dir': 'out', 'confirmId': 155}, {'atMs': 1797091452701, 'dir': 'in', 'teleportId': 156, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091452701, 'dir': 'out', 'confirmId': 156}, {'atMs': 1797091461642, 'dir': 'in', 'teleportId': 157, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091461642, 'dir': 'out', 'confirmId': 157}, {'atMs': 1797091463464, 'dir': 'in', 'teleportId': 158, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091463464, 'dir': 'out', 'confirmId': 158}, {'atMs': 1797091464533, 'dir': 'in', 'teleportId': 159, 'x': -2.5, 'y': -60, 'z': -8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091464533, 'dir': 'out', 'confirmId': 159}], 'client_now': {'x': -2.5, 'y': -60, 'z': -8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797091500421, 'packet': 'position', 'x': 395.646, 'y': -60, 'z': 399.668, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797091501225, 'packet': 'position', 'x': 395.922, 'y': -59.639, 'z': 399.379, 'onGround': False, 'finite': True, 'dx': 0.276, 'dy': 0.361, 'dz': -0.289, 'gapMs': 804}, {'atMs': 1797091501276, 'packet': 'position', 'x': 396.073, 'y': -59.364, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.151, 'dy': 0.275, 'dz': -0.079, 'gapMs': 51}, {'atMs': 1797091501326, 'packet': 'position', 'x': 396.211, 'y': -59.173, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.138, 'dy': 0.191, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501376, 'packet': 'position', 'x': 396.335, 'y': -59.064, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.124, 'dy': 0.109, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501426, 'packet': 'position', 'x': 396.449, 'y': -59.035, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.114, 'dy': 0.029, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501476, 'packet': 'position', 'x': 396.553, 'y': -59.086, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.104, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501526, 'packet': 'position', 'x': 396.647, 'y': -59.214, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.094, 'dy': -0.128, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501576, 'packet': 'position', 'x': 396.733, 'y': -59.418, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.086, 'dy': -0.204, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501626, 'packet': 'position', 'x': 396.811, 'y': -59.696, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.078, 'dy': -0.278, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501676, 'packet': 'position', 'x': 396.881, 'y': -60, 'z': 399.3, 'onGround': True, 'finite': True, 'dx': 0.07, 'dy': -0.304, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501727, 'packet': 'position', 'x': 396.946, 'y': -60, 'z': 399.3, 'onGround': True, 'finite': True, 'dx': 0.065, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797091501777, 'packet': 'position', 'x': 396.981, 'y': -60, 'z': 399.3, 'onGround': True, 'finite': True, 'dx': 0.035, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501827, 'packet': 'position', 'x': 397.001, 'y': -60, 'z': 399.3, 'onGround': True, 'finite': True, 'dx': 0.02, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501877, 'packet': 'position', 'x': 397.011, 'y': -60, 'z': 399.3, 'onGround': True, 'finite': True, 'dx': 0.01, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501927, 'packet': 'position', 'x': 397.017, 'y': -60, 'z': 399.3, 'onGround': True, 'finite': True, 'dx': 0.006, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091501977, 'packet': 'position', 'x': 397.02, 'y': -60, 'z': 399.3, 'onGround': True, 'finite': True, 'dx': 0.003, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091502178, 'packet': 'position', 'x': 397.362, 'y': -59.639, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.342, 'dy': 0.361, 'dz': 0, 'gapMs': 201}, {'atMs': 1797091502227, 'packet': 'position', 'x': 397.549, 'y': -59.364, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.187, 'dy': 0.275, 'dz': 0, 'gapMs': 49}, {'atMs': 1797091502277, 'packet': 'position', 'x': 397.72, 'y': -59.173, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.171, 'dy': 0.191, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091502328, 'packet': 'position', 'x': 397.874, 'y': -59.064, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.154, 'dy': 0.109, 'dz': 0, 'gapMs': 51}, {'atMs': 1797091502377, 'packet': 'position', 'x': 398.015, 'y': -59.035, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.141, 'dy': 0.029, 'dz': 0, 'gapMs': 49}, {'atMs': 1797091502427, 'packet': 'position', 'x': 398.144, 'y': -59.086, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.129, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091502478, 'packet': 'position', 'x': 398.26, 'y': -59.214, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.116, 'dy': -0.128, 'dz': 0, 'gapMs': 51}, {'atMs': 1797091502527, 'packet': 'position', 'x': 398.367, 'y': -59.418, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.107, 'dy': -0.204, 'dz': 0, 'gapMs': 49}, {'atMs': 1797091502578, 'packet': 'position', 'x': 398.463, 'y': -59.696, 'z': 399.3, 'onGround': False, 'finite': True, 'dx': 0.096, 'dy': -0.278, 'dz': 0, 'gapMs': 51}, {'atMs': 1797091504135, 'packet': 'position_look', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': False, 'finite': True, 'dx': -397.963, 'dy': -0.304, 'dz': -406.8, 'gapMs': 1557}, {'atMs': 1797091504137, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 2}, {'atMs': 1797091504186, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 49}, {'atMs': 1797091505139, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 953}, {'atMs': 1797091506140, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797091507140, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797091508141, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797091509144, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797091510146, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797091511148, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}], 'teleports': [{'atMs': 1797091494815, 'dir': 'in', 'teleportId': 168, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494815, 'dir': 'out', 'confirmId': 168}, {'atMs': 1797091494815, 'dir': 'in', 'teleportId': 169, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494815, 'dir': 'out', 'confirmId': 169}, {'atMs': 1797091494815, 'dir': 'in', 'teleportId': 170, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494815, 'dir': 'out', 'confirmId': 170}, {'atMs': 1797091494817, 'dir': 'in', 'teleportId': 171, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494817, 'dir': 'out', 'confirmId': 171}, {'atMs': 1797091494818, 'dir': 'in', 'teleportId': 172, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494818, 'dir': 'out', 'confirmId': 172}, {'atMs': 1797091494818, 'dir': 'in', 'teleportId': 173, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494818, 'dir': 'out', 'confirmId': 173}, {'atMs': 1797091494818, 'dir': 'in', 'teleportId': 174, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494818, 'dir': 'out', 'confirmId': 174}, {'atMs': 1797091494819, 'dir': 'in', 'teleportId': 175, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494819, 'dir': 'out', 'confirmId': 175}, {'atMs': 1797091494819, 'dir': 'in', 'teleportId': 176, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494819, 'dir': 'out', 'confirmId': 176}, {'atMs': 1797091494820, 'dir': 'in', 'teleportId': 177, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494820, 'dir': 'out', 'confirmId': 177}, {'atMs': 1797091494820, 'dir': 'in', 'teleportId': 178, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494820, 'dir': 'out', 'confirmId': 178}, {'atMs': 1797091494820, 'dir': 'in', 'teleportId': 179, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494820, 'dir': 'out', 'confirmId': 179}, {'atMs': 1797091494821, 'dir': 'in', 'teleportId': 180, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494821, 'dir': 'out', 'confirmId': 180}, {'atMs': 1797091494821, 'dir': 'in', 'teleportId': 181, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494821, 'dir': 'out', 'confirmId': 181}, {'atMs': 1797091494822, 'dir': 'in', 'teleportId': 182, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091494822, 'dir': 'out', 'confirmId': 182}, {'atMs': 1797091495966, 'dir': 'in', 'teleportId': 183, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091495966, 'dir': 'out', 'confirmId': 183}, {'atMs': 1797091495970, 'dir': 'in', 'teleportId': 184, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091495970, 'dir': 'out', 'confirmId': 184}, {'atMs': 1797091495971, 'dir': 'in', 'teleportId': 185, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091495971, 'dir': 'out', 'confirmId': 185}, {'atMs': 1797091495971, 'dir': 'in', 'teleportId': 186, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091495971, 'dir': 'out', 'confirmId': 186}, {'atMs': 1797091502635, 'dir': 'in', 'teleportId': 187, 'x': 0.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091502635, 'dir': 'out', 'confirmId': 187}], 'client_now': {'x': 0.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797091528922, 'dir': 'out', 'confirmId': 327}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57940ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35967ms)
[PASS] T36-concurrent-actors-attribution (31619ms)
[PASS] T37-perf-counters-reconcile (541ms)
       queue depth at stop=0 peak=2891 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62502ms)
[PASS] T39-db-unavailable-spill-and-replay (160236ms)
[PASS] T40-worker-exception-spill-and-replay (86720ms)
[PASS] T41-disk-full-fails-visibly (87249ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (99383ms)
       post-replay place failed: {'id': 19, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': 'Server refused to place purpur_block at (32014, -59, 1000): the block is still air', 'error': 'Server refused to place purpur_block at (32014, -59, 1000): the block is still air', 'verified': False}
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 11776/27648 processed, 11776 applied, 0 skipped.', '[Chronicle] Progress: 27392/27648 processed, 27392 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (102165ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17118ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (96428ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (81448ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (52278ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4012 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4013 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4050 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=4050 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.533 us/event over 21806 samples
[PASS] T55-api-flood-backpressure (139845ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(106505, 3, 1), (111458, 3, 2), (111463, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5717 seq=5717 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111462 seq=106959 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #111463 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 106505, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111458, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111463, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 2.533031295581924, 'y': -60, 'z': -0.8210131027665002} deaths=15
[FAIL] T56-unsupported-recovery-is-refused (35608ms)
       NameError: name 'once' is not defined
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3385}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 3.3081303612400124, 'y': -60, 'z': -11.091217228922938, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797092725260, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092735233, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092744108, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092750024, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797092735150, 'dir': 'in', 'teleportId': 178, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092735150, 'dir': 'out', 'confirmId': 178}, {'atMs': 1797092744009, 'dir': 'in', 'teleportId': 179, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092744009, 'dir': 'out', 'confirmId': 179}, {'atMs': 1797092748449, 'dir': 'in', 'teleportId': 180, 'x': -1.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092748449, 'dir': 'out', 'confirmId': 180}]
            last moves: [{'atMs': 1797092759598, 'packet': 'position', 'x': 0.293, 'y': -60, 'z': -8.346, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092759648, 'packet': 'position', 'x': 0.318, 'y': -60, 'z': -8.358, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092759698, 'packet': 'position', 'x': 0.333, 'y': -60, 'z': -8.365, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092759748, 'packet': 'position', 'x': 0.34, 'y': -60, 'z': -8.369, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092759798, 'packet': 'position', 'x': 0.344, 'y': -60, 'z': -8.369, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 3.1055166909604335, 'y': -60, 'z': -5.592357728188598, 'onGround': True, 'velocity': {'x': -0.019969028643200003, 'y': -0.0784000015258789, 'z': -0.1585041648554}}
            teleport handshake: [{'atMs': 1797092783840, 'dir': 'in', 'teleportId': 257, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092783840, 'dir': 'out', 'confirmId': 257}, {'atMs': 1797092784161, 'dir': 'in', 'teleportId': 258, 'x': -1.5, 'y': -60, 'z': 10.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092784161, 'dir': 'out', 'confirmId': 258}, {'atMs': 1797092791553, 'dir': 'in', 'teleportId': 259, 'x': 0.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092791553, 'dir': 'out', 'confirmId': 259}]
            last moves: [{'atMs': 1797092799713, 'packet': 'position', 'x': 3.207, 'y': -59.682, 'z': -4.785, 'onGround': False, 'finite': True, 'dx': -0.032, 'dy': 0.118, 'dz': -0.254, 'gapMs': 49}, {'atMs': 1797092799763, 'packet': 'position', 'x': 3.178, 'y': -59.645, 'z': -5.016, 'onGround': False, 'finite': True, 'dx': -0.029, 'dy': 0.037, 'dz': -0.231, 'gapMs': 50}, {'atMs': 1797092799814, 'packet': 'position', 'x': 3.152, 'y': -59.687, 'z': -5.227, 'onGround': False, 'finite': True, 'dx': -0.026, 'dy': -0.042, 'dz': -0.211, 'gapMs': 51}, {'atMs': 1797092799864, 'packet': 'position', 'x': 3.127, 'y': -59.807, 'z': -5.418, 'onGround': False, 'finite': True, 'dx': -0.025, 'dy': -0.12, 'dz': -0.191, 'gapMs': 50}, {'atMs': 1797092799915, 'packet': 'position', 'x': 3.106, 'y': -60, 'z': -5.592, 'onGround': True, 'finite': True, 'dx': -0.021, 'dy': -0.193, 'dz': -0.174, 'gapMs': 51}]
         #3 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=arrow mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797092817290, 'dir': 'out', 'confirmId': 317}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=arrow mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3525}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 4.5, 'y': -63, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797092784138, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092785749, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092804469, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092817550, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092832329, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797092817290, 'dir': 'in', 'teleportId': 317, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092817290, 'dir': 'out', 'confirmId': 317}, {'atMs': 1797092826170, 'dir': 'in', 'teleportId': 318, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092826170, 'dir': 'out', 'confirmId': 318}, {'atMs': 1797092830750, 'dir': 'in', 'teleportId': 319, 'x': 4.5, 'y': -63, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092830750, 'dir': 'out', 'confirmId': 319}]
            last moves: [{'atMs': 1797092837295, 'packet': 'position', 'x': 4.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092838295, 'packet': 'position', 'x': 4.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092839297, 'packet': 'position', 'x': 4.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092840299, 'packet': 'position', 'x': 4.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092841305, 'packet': 'position', 'x': 4.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=dirt mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797092866040, 'dir': 'out', 'confirmId': 645}]
[FAIL] T59-nonfinite-movement-never-teleported (161480ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
48/53 passed, 5 failed, 0 not run in 1736.1s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 31/36 passed, 5 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T58-dig-after-teleport-is-acknowledged T42-sequence-monotonic-across-spill-replay T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T42 T56 T57 T58 T59
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25060ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
       [t58] dig 2: ok=True first_attempt=False attempts=4
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (139602ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(2, {'ok': True, 'id': 345, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797092925306, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797092926057, 'packet': 'position', 'x': 2.291, 'y': -59.725, 'z': 9.436, 'onGround': False, 'finite': True, 'dx': -0.209, 'dy': 0.275, 'dz': -0.064, 'gapMs': 751}, {'atMs': 1797092926107, 'packet': 'position', 'x': 2.177, 'y': -59.534, 'z': 9.401, 'onGround': False, 'finite': True, 'dx': -0.114, 'dy': 0.191, 'dz': -0.035, 'gapMs': 50}, {'atMs': 1797092926157, 'packet': 'position', 'x': 2.074, 'y': -59.425, 'z': 9.37, 'onGround': False, 'finite': True, 'dx': -0.103, 'dy': 0.109, 'dz': -0.031, 'gapMs': 50}, {'atMs': 1797092926207, 'packet': 'position', 'x': 1.979, 'y': -59.396, 'z': 9.341, 'onGround': False, 'finite': True, 'dx': -0.095, 'dy': 0.029, 'dz': -0.029, 'gapMs': 50}, {'atMs': 1797092926256, 'packet': 'position', 'x': 1.893, 'y': -59.447, 'z': 9.314, 'onGround': False, 'finite': True, 'dx': -0.086, 'dy': -0.051, 'dz': -0.027, 'gapMs': 49}, {'atMs': 1797092926306, 'packet': 'position', 'x': 1.815, 'y': -59.575, 'z': 9.29, 'onGround': False, 'finite': True, 'dx': -0.078, 'dy': -0.128, 'dz': -0.024, 'gapMs': 50}, {'atMs': 1797092926357, 'packet': 'position', 'x': 1.744, 'y': -59.779, 'z': 9.269, 'onGround': False, 'finite': True, 'dx': -0.071, 'dy': -0.204, 'dz': -0.021, 'gapMs': 51}, {'atMs': 1797092926406, 'packet': 'position', 'x': 1.679, 'y': -60, 'z': 9.249, 'onGround': True, 'finite': True, 'dx': -0.065, 'dy': -0.221, 'dz': -0.02, 'gapMs': 49}, {'atMs': 1797092926457, 'packet': 'position', 'x': 1.62, 'y': -60, 'z': 9.231, 'onGround': True, 'finite': True, 'dx': -0.059, 'dy': 0, 'dz': -0.018, 'gapMs': 51}, {'atMs': 1797092926507, 'packet': 'position', 'x': 1.588, 'y': -60, 'z': 9.221, 'onGround': True, 'finite': True, 'dx': -0.032, 'dy': 0, 'dz': -0.01, 'gapMs': 50}, {'atMs': 1797092926556, 'packet': 'position', 'x': 1.571, 'y': -60, 'z': 9.216, 'onGround': True, 'finite': True, 'dx': -0.017, 'dy': 0, 'dz': -0.005, 'gapMs': 49}, {'atMs': 1797092926606, 'packet': 'position', 'x': 1.353, 'y': -59.725, 'z': 9.153, 'onGround': False, 'finite': True, 'dx': -0.218, 'dy': 0.275, 'dz': -0.063, 'gapMs': 50}, {'atMs': 1797092926656, 'packet': 'position', 'x': 1.234, 'y': -59.534, 'z': 9.118, 'onGround': False, 'finite': True, 'dx': -0.119, 'dy': 0.191, 'dz': -0.035, 'gapMs': 50}, {'atMs': 1797092926707, 'packet': 'position', 'x': 1.126, 'y': -59.425, 'z': 9.087, 'onGround': False, 'finite': True, 'dx': -0.108, 'dy': 0.109, 'dz': -0.031, 'gapMs': 51}, {'atMs': 1797092926758, 'packet': 'position', 'x': 1.027, 'y': -59.396, 'z': 9.058, 'onGround': False, 'finite': True, 'dx': -0.099, 'dy': 0.029, 'dz': -0.029, 'gapMs': 51}, {'atMs': 1797092926809, 'packet': 'position', 'x': 0.938, 'y': -59.447, 'z': 9.033, 'onGround': False, 'finite': True, 'dx': -0.089, 'dy': -0.051, 'dz': -0.025, 'gapMs': 51}, {'atMs': 1797092926859, 'packet': 'position', 'x': 0.856, 'y': -59.575, 'z': 9.009, 'onGround': False, 'finite': True, 'dx': -0.082, 'dy': -0.128, 'dz': -0.024, 'gapMs': 50}, {'atMs': 1797092926909, 'packet': 'position', 'x': 0.782, 'y': -59.779, 'z': 8.987, 'onGround': False, 'finite': True, 'dx': -0.074, 'dy': -0.204, 'dz': -0.022, 'gapMs': 50}, {'atMs': 1797092926958, 'packet': 'position', 'x': 0.715, 'y': -60, 'z': 8.968, 'onGround': True, 'finite': True, 'dx': -0.067, 'dy': -0.221, 'dz': -0.019, 'gapMs': 49}, {'atMs': 1797092927009, 'packet': 'position', 'x': 0.653, 'y': -60, 'z': 8.95, 'onGround': True, 'finite': True, 'dx': -0.062, 'dy': 0, 'dz': -0.018, 'gapMs': 51}, {'atMs': 1797092927059, 'packet': 'position', 'x': 0.62, 'y': -60, 'z': 8.94, 'onGround': True, 'finite': True, 'dx': -0.033, 'dy': 0, 'dz': -0.01, 'gapMs': 50}, {'atMs': 1797092927109, 'packet': 'position', 'x': 0.601, 'y': -60, 'z': 8.935, 'onGround': True, 'finite': True, 'dx': -0.019, 'dy': 0, 'dz': -0.005, 'gapMs': 50}, {'atMs': 1797092927160, 'packet': 'position', 'x': 0.591, 'y': -60, 'z': 8.935, 'onGround': True, 'finite': True, 'dx': -0.01, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797092927209, 'packet': 'position', 'x': 0.586, 'y': -60, 'z': 8.935, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797092927610, 'packet': 'position', 'x': 0.389, 'y': -59.725, 'z': 8.841, 'onGround': False, 'finite': True, 'dx': -0.197, 'dy': 0.275, 'dz': -0.094, 'gapMs': 401}, {'atMs': 1797092927660, 'packet': 'position', 'x': 0.282, 'y': -59.534, 'z': 8.789, 'onGround': False, 'finite': True, 'dx': -0.107, 'dy': 0.191, 'dz': -0.052, 'gapMs': 50}, {'atMs': 1797092927710, 'packet': 'position', 'x': 0.184, 'y': -59.425, 'z': 8.742, 'onGround': False, 'finite': True, 'dx': -0.098, 'dy': 0.109, 'dz': -0.047, 'gapMs': 50}, {'atMs': 1797092927761, 'packet': 'position', 'x': 0.095, 'y': -59.396, 'z': 8.699, 'onGround': False, 'finite': True, 'dx': -0.089, 'dy': 0.029, 'dz': -0.043, 'gapMs': 51}, {'atMs': 1797092927811, 'packet': 'position', 'x': 0.014, 'y': -59.447, 'z': 8.66, 'onGround': False, 'finite': True, 'dx': -0.081, 'dy': -0.051, 'dz': -0.039, 'gapMs': 50}, {'atMs': 1797092927861, 'packet': 'position', 'x': -0.06, 'y': -59.575, 'z': 8.625, 'onGround': False, 'finite': True, 'dx': -0.074, 'dy': -0.128, 'dz': -0.035, 'gapMs': 50}, {'atMs': 1797092927912, 'packet': 'position', 'x': -0.127, 'y': -59.779, 'z': 8.592, 'onGround': False, 'finite': True, 'dx': -0.067, 'dy': -0.204, 'dz': -0.033, 'gapMs': 51}, {'atMs': 1797092927961, 'packet': 'position', 'x': -0.188, 'y': -60, 'z': 8.563, 'onGround': True, 'finite': True, 'dx': -0.061, 'dy': -0.221, 'dz': -0.029, 'gapMs': 49}, {'atMs': 1797092928011, 'packet': 'position', 'x': -0.243, 'y': -60, 'z': 8.536, 'onGround': True, 'finite': True, 'dx': -0.055, 'dy': 0, 'dz': -0.027, 'gapMs': 50}, {'atMs': 1797092928061, 'packet': 'position', 'x': -0.274, 'y': -60, 'z': 8.522, 'onGround': True, 'finite': True, 'dx': -0.031, 'dy': 0, 'dz': -0.014, 'gapMs': 50}, {'atMs': 1797092928112, 'packet': 'position', 'x': -0.29, 'y': -60, 'z': 8.514, 'onGround': True, 'finite': True, 'dx': -0.016, 'dy': 0, 'dz': -0.008, 'gapMs': 51}, {'atMs': 1797092928163, 'packet': 'position', 'x': -0.299, 'y': -60, 'z': 8.51, 'onGround': True, 'finite': True, 'dx': -0.009, 'dy': 0, 'dz': -0.004, 'gapMs': 51}, {'atMs': 1797092928212, 'packet': 'position', 'x': -0.304, 'y': -60, 'z': 8.51, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797092928614, 'packet': 'position', 'x': -0.517, 'y': -59.725, 'z': 8.463, 'onGround': False, 'finite': True, 'dx': -0.213, 'dy': 0.275, 'dz': -0.047, 'gapMs': 402}, {'atMs': 1797092928664, 'packet': 'position', 'x': -0.634, 'y': -59.534, 'z': 8.438, 'onGround': False, 'finite': True, 'dx': -0.117, 'dy': 0.191, 'dz': -0.025, 'gapMs': 50}], 'teleports': [{'atMs': 1797092900137, 'dir': 'in', 'teleportId': 975, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900137, 'dir': 'out', 'confirmId': 975}, {'atMs': 1797092900138, 'dir': 'in', 'teleportId': 976, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900138, 'dir': 'out', 'confirmId': 976}, {'atMs': 1797092900138, 'dir': 'in', 'teleportId': 977, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900138, 'dir': 'out', 'confirmId': 977}, {'atMs': 1797092900138, 'dir': 'in', 'teleportId': 978, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900138, 'dir': 'out', 'confirmId': 978}, {'atMs': 1797092900138, 'dir': 'in', 'teleportId': 979, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900138, 'dir': 'out', 'confirmId': 979}, {'atMs': 1797092900139, 'dir': 'in', 'teleportId': 980, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900139, 'dir': 'out', 'confirmId': 980}, {'atMs': 1797092900139, 'dir': 'in', 'teleportId': 981, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900139, 'dir': 'out', 'confirmId': 981}, {'atMs': 1797092900139, 'dir': 'in', 'teleportId': 982, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900139, 'dir': 'out', 'confirmId': 982}, {'atMs': 1797092900139, 'dir': 'in', 'teleportId': 983, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900139, 'dir': 'out', 'confirmId': 983}, {'atMs': 1797092900139, 'dir': 'in', 'teleportId': 984, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900139, 'dir': 'out', 'confirmId': 984}, {'atMs': 1797092900140, 'dir': 'in', 'teleportId': 985, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900140, 'dir': 'out', 'confirmId': 985}, {'atMs': 1797092900140, 'dir': 'in', 'teleportId': 986, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900140, 'dir': 'out', 'confirmId': 986}, {'atMs': 1797092900140, 'dir': 'in', 'teleportId': 987, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900140, 'dir': 'out', 'confirmId': 987}, {'atMs': 1797092900140, 'dir': 'in', 'teleportId': 988, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900140, 'dir': 'out', 'confirmId': 988}, {'atMs': 1797092900872, 'dir': 'in', 'teleportId': 989, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092900872, 'dir': 'out', 'confirmId': 989}, {'atMs': 1797092909928, 'dir': 'in', 'teleportId': 990, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092909928, 'dir': 'out', 'confirmId': 990}, {'atMs': 1797092910681, 'dir': 'in', 'teleportId': 991, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092910681, 'dir': 'out', 'confirmId': 991}, {'atMs': 1797092911897, 'dir': 'in', 'teleportId': 992, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092911897, 'dir': 'out', 'confirmId': 992}, {'atMs': 1797092913183, 'dir': 'in', 'teleportId': 993, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092913183, 'dir': 'out', 'confirmId': 993}, {'atMs': 1797092915751, 'dir': 'in', 'teleportId': 994, 'x': 2.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092915751, 'dir': 'out', 'confirmId': 994}], 'client_now': {'x': -0.6339982928137211, 'y': -59.533652496278286, 'z': 8.438040393123863, 'onGround': False, 'velocity': {'x': -0.10601750250000001, 'y': 0.10899805576868063, 'z': -0.022979775}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797092949905, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797092950906, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797092951908, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797092952907, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1797092953909, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797092954913, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797092955914, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797092956918, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797092957917, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1797092958419, 'packet': 'position', 'x': 1.671, 'y': -59.814, 'z': -6.926, 'onGround': False, 'finite': True, 'dx': 0.171, 'dy': 0.186, 'dz': -0.426, 'gapMs': 502}, {'atMs': 1797092958469, 'packet': 'position', 'x': 1.765, 'y': -59.711, 'z': -7.159, 'onGround': False, 'finite': True, 'dx': 0.094, 'dy': 0.103, 'dz': -0.233, 'gapMs': 50}, {'atMs': 1797092958518, 'packet': 'position', 'x': 1.85, 'y': -59.688, 'z': -7.371, 'onGround': False, 'finite': True, 'dx': 0.085, 'dy': 0.023, 'dz': -0.212, 'gapMs': 49}, {'atMs': 1797092958568, 'packet': 'position', 'x': 1.928, 'y': -59.744, 'z': -7.564, 'onGround': False, 'finite': True, 'dx': 0.078, 'dy': -0.056, 'dz': -0.193, 'gapMs': 50}, {'atMs': 1797092958619, 'packet': 'position', 'x': 1.998, 'y': -59.877, 'z': -7.739, 'onGround': False, 'finite': True, 'dx': 0.07, 'dy': -0.133, 'dz': -0.175, 'gapMs': 51}, {'atMs': 1797092958669, 'packet': 'position', 'x': 2.063, 'y': -60, 'z': -7.899, 'onGround': True, 'finite': True, 'dx': 0.065, 'dy': -0.123, 'dz': -0.16, 'gapMs': 50}, {'atMs': 1797092958718, 'packet': 'position', 'x': 2.121, 'y': -60, 'z': -8.044, 'onGround': True, 'finite': True, 'dx': 0.058, 'dy': 0, 'dz': -0.145, 'gapMs': 49}, {'atMs': 1797092958769, 'packet': 'position', 'x': 2.153, 'y': -60, 'z': -8.123, 'onGround': True, 'finite': True, 'dx': 0.032, 'dy': 0, 'dz': -0.079, 'gapMs': 51}, {'atMs': 1797092958819, 'packet': 'position', 'x': 2.17, 'y': -60, 'z': -8.167, 'onGround': True, 'finite': True, 'dx': 0.017, 'dy': 0, 'dz': -0.044, 'gapMs': 50}, {'atMs': 1797092958869, 'packet': 'position', 'x': 2.18, 'y': -60, 'z': -8.19, 'onGround': True, 'finite': True, 'dx': 0.01, 'dy': 0, 'dz': -0.023, 'gapMs': 50}, {'atMs': 1797092958919, 'packet': 'position', 'x': 2.185, 'y': -60, 'z': -8.203, 'onGround': True, 'finite': True, 'dx': 0.005, 'dy': 0, 'dz': -0.013, 'gapMs': 50}, {'atMs': 1797092958969, 'packet': 'position', 'x': 2.185, 'y': -60, 'z': -8.21, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.007, 'gapMs': 50}, {'atMs': 1797092959020, 'packet': 'position', 'x': 2.185, 'y': -60, 'z': -8.214, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.004, 'gapMs': 51}, {'atMs': 1797092960019, 'packet': 'position', 'x': 2.185, 'y': -60, 'z': -8.214, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1797092961019, 'packet': 'position', 'x': 2.185, 'y': -60, 'z': -8.214, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}], 'teleports': [{'atMs': 1797092944886, 'dir': 'in', 'teleportId': 1058, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944886, 'dir': 'out', 'confirmId': 1058}, {'atMs': 1797092944886, 'dir': 'in', 'teleportId': 1059, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944886, 'dir': 'out', 'confirmId': 1059}, {'atMs': 1797092944887, 'dir': 'in', 'teleportId': 1060, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944887, 'dir': 'out', 'confirmId': 1060}, {'atMs': 1797092944887, 'dir': 'in', 'teleportId': 1061, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944887, 'dir': 'out', 'confirmId': 1061}, {'atMs': 1797092944887, 'dir': 'in', 'teleportId': 1062, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944887, 'dir': 'out', 'confirmId': 1062}, {'atMs': 1797092944888, 'dir': 'in', 'teleportId': 1063, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944888, 'dir': 'out', 'confirmId': 1063}, {'atMs': 1797092944888, 'dir': 'in', 'teleportId': 1064, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944888, 'dir': 'out', 'confirmId': 1064}, {'atMs': 1797092944888, 'dir': 'in', 'teleportId': 1065, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944888, 'dir': 'out', 'confirmId': 1065}, {'atMs': 1797092944888, 'dir': 'in', 'teleportId': 1066, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944888, 'dir': 'out', 'confirmId': 1066}, {'atMs': 1797092944889, 'dir': 'in', 'teleportId': 1067, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944889, 'dir': 'out', 'confirmId': 1067}, {'atMs': 1797092944889, 'dir': 'in', 'teleportId': 1068, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944889, 'dir': 'out', 'confirmId': 1068}, {'atMs': 1797092944889, 'dir': 'in', 'teleportId': 1069, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944889, 'dir': 'out', 'confirmId': 1069}, {'atMs': 1797092944889, 'dir': 'in', 'teleportId': 1070, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944889, 'dir': 'out', 'confirmId': 1070}, {'atMs': 1797092944889, 'dir': 'in', 'teleportId': 1071, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944889, 'dir': 'out', 'confirmId': 1071}, {'atMs': 1797092944890, 'dir': 'in', 'teleportId': 1072, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944890, 'dir': 'out', 'confirmId': 1072}, {'atMs': 1797092944890, 'dir': 'in', 'teleportId': 1073, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944890, 'dir': 'out', 'confirmId': 1073}, {'atMs': 1797092944890, 'dir': 'in', 'teleportId': 1074, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944890, 'dir': 'out', 'confirmId': 1074}, {'atMs': 1797092944890, 'dir': 'in', 'teleportId': 1075, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092944890, 'dir': 'out', 'confirmId': 1075}, {'atMs': 1797092946039, 'dir': 'in', 'teleportId': 1076, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092946039, 'dir': 'out', 'confirmId': 1076}, {'atMs': 1797092946397, 'dir': 'in', 'teleportId': 1077, 'x': 1.5, 'y': -60, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092946397, 'dir': 'out', 'confirmId': 1077}], 'client_now': {'x': 2.185049689160838, 'y': -60, 'z': -8.213981252568711, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797092990466, 'packet': 'position', 'x': -4.3, 'y': -61.447, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092990516, 'packet': 'position', 'x': -4.3, 'y': -61.575, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092990566, 'packet': 'position', 'x': -4.3, 'y': -61.779, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092990615, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.506, 'onGround': True, 'finite': True, 'dx': 0, 'dy': -0.221, 'dz': 0, 'gapMs': 49}, {'atMs': 1797092991067, 'packet': 'position', 'x': -4.3, 'y': -61.725, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.275, 'dz': 0, 'gapMs': 452}, {'atMs': 1797092991117, 'packet': 'position', 'x': -4.3, 'y': -61.534, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.191, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092991167, 'packet': 'position', 'x': -4.3, 'y': -61.425, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.109, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092991217, 'packet': 'position', 'x': -4.3, 'y': -61.396, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.029, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092991267, 'packet': 'position', 'x': -4.3, 'y': -61.447, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092991317, 'packet': 'position', 'x': -4.3, 'y': -61.575, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092991367, 'packet': 'position', 'x': -4.3, 'y': -61.779, 'z': 4.506, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092991416, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.506, 'onGround': True, 'finite': True, 'dx': 0, 'dy': -0.221, 'dz': 0, 'gapMs': 49}, {'atMs': 1797092991667, 'packet': 'position', 'x': -4.3, 'y': -61.725, 'z': 4.473, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.275, 'dz': -0.033, 'gapMs': 251}, {'atMs': 1797092991717, 'packet': 'position', 'x': -4.3, 'y': -61.534, 'z': 4.455, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.191, 'dz': -0.018, 'gapMs': 50}, {'atMs': 1797092991767, 'packet': 'position', 'x': -4.3, 'y': -61.425, 'z': 4.439, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.109, 'dz': -0.016, 'gapMs': 50}, {'atMs': 1797092991816, 'packet': 'position', 'x': -4.3, 'y': -61.396, 'z': 4.424, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.029, 'dz': -0.015, 'gapMs': 49}, {'atMs': 1797092991866, 'packet': 'position', 'x': -4.3, 'y': -61.447, 'z': 4.41, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': -0.014, 'gapMs': 50}, {'atMs': 1797092991916, 'packet': 'position', 'x': -4.3, 'y': -61.575, 'z': 4.398, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': -0.012, 'gapMs': 50}, {'atMs': 1797092991967, 'packet': 'position', 'x': -4.3, 'y': -61.779, 'z': 4.387, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': -0.011, 'gapMs': 51}, {'atMs': 1797092992017, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.377, 'onGround': True, 'finite': True, 'dx': 0, 'dy': -0.221, 'dz': -0.01, 'gapMs': 50}, {'atMs': 1797092992068, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.367, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.01, 'gapMs': 51}, {'atMs': 1797092992117, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.362, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.005, 'gapMs': 49}, {'atMs': 1797092992268, 'packet': 'position', 'x': -4.3, 'y': -61.725, 'z': 4.432, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.275, 'dz': 0.07, 'gapMs': 151}, {'atMs': 1797092992319, 'packet': 'position', 'x': -4.3, 'y': -61.534, 'z': 4.47, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.191, 'dz': 0.038, 'gapMs': 51}, {'atMs': 1797092992369, 'packet': 'position', 'x': -4.3, 'y': -61.425, 'z': 4.505, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.109, 'dz': 0.035, 'gapMs': 50}, {'atMs': 1797092992419, 'packet': 'position', 'x': -4.3, 'y': -61.396, 'z': 4.537, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.029, 'dz': 0.032, 'gapMs': 50}, {'atMs': 1797092992468, 'packet': 'position', 'x': -4.3, 'y': -61.447, 'z': 4.566, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': 0.029, 'gapMs': 49}, {'atMs': 1797092992518, 'packet': 'position', 'x': -4.3, 'y': -61.575, 'z': 4.592, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': 0.026, 'gapMs': 50}, {'atMs': 1797092992569, 'packet': 'position', 'x': -4.3, 'y': -61.779, 'z': 4.616, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': 0.024, 'gapMs': 51}, {'atMs': 1797092992619, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.637, 'onGround': True, 'finite': True, 'dx': 0, 'dy': -0.221, 'dz': 0.021, 'gapMs': 50}, {'atMs': 1797092992668, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.657, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.02, 'gapMs': 49}, {'atMs': 1797092992719, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.668, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.011, 'gapMs': 51}, {'atMs': 1797092992768, 'packet': 'position', 'x': -4.3, 'y': -61.725, 'z': 4.668, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.275, 'dz': 0, 'gapMs': 49}, {'atMs': 1797092992819, 'packet': 'position', 'x': -4.3, 'y': -61.534, 'z': 4.668, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.191, 'dz': 0, 'gapMs': 51}, {'atMs': 1797092992869, 'packet': 'position', 'x': -4.3, 'y': -61.425, 'z': 4.668, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.109, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092992919, 'packet': 'position', 'x': -4.3, 'y': -61.396, 'z': 4.668, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.029, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092992968, 'packet': 'position', 'x': -4.3, 'y': -61.447, 'z': 4.668, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': 0, 'gapMs': 49}, {'atMs': 1797092993019, 'packet': 'position', 'x': -4.3, 'y': -61.575, 'z': 4.668, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': 0, 'gapMs': 51}, {'atMs': 1797092993068, 'packet': 'position', 'x': -4.3, 'y': -61.779, 'z': 4.668, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': 0, 'gapMs': 49}, {'atMs': 1797092993119, 'packet': 'position', 'x': -4.3, 'y': -62, 'z': 4.668, 'onGround': True, 'finite': True, 'dx': 0, 'dy': -0.221, 'dz': 0, 'gapMs': 51}], 'teleports': [{'atMs': 1797092978986, 'dir': 'in', 'teleportId': 1369, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978986, 'dir': 'out', 'confirmId': 1369}, {'atMs': 1797092978986, 'dir': 'in', 'teleportId': 1370, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978986, 'dir': 'out', 'confirmId': 1370}, {'atMs': 1797092978987, 'dir': 'in', 'teleportId': 1371, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978987, 'dir': 'out', 'confirmId': 1371}, {'atMs': 1797092978987, 'dir': 'in', 'teleportId': 1372, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978987, 'dir': 'out', 'confirmId': 1372}, {'atMs': 1797092978987, 'dir': 'in', 'teleportId': 1373, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978987, 'dir': 'out', 'confirmId': 1373}, {'atMs': 1797092978987, 'dir': 'in', 'teleportId': 1374, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978987, 'dir': 'out', 'confirmId': 1374}, {'atMs': 1797092978988, 'dir': 'in', 'teleportId': 1375, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978988, 'dir': 'out', 'confirmId': 1375}, {'atMs': 1797092978988, 'dir': 'in', 'teleportId': 1376, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978988, 'dir': 'out', 'confirmId': 1376}, {'atMs': 1797092978988, 'dir': 'in', 'teleportId': 1377, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978988, 'dir': 'out', 'confirmId': 1377}, {'atMs': 1797092978988, 'dir': 'in', 'teleportId': 1378, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978988, 'dir': 'out', 'confirmId': 1378}, {'atMs': 1797092978989, 'dir': 'in', 'teleportId': 1379, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978989, 'dir': 'out', 'confirmId': 1379}, {'atMs': 1797092978989, 'dir': 'in', 'teleportId': 1380, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978989, 'dir': 'out', 'confirmId': 1380}, {'atMs': 1797092978989, 'dir': 'in', 'teleportId': 1381, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978989, 'dir': 'out', 'confirmId': 1381}, {'atMs': 1797092978989, 'dir': 'in', 'teleportId': 1382, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978989, 'dir': 'out', 'confirmId': 1382}, {'atMs': 1797092978990, 'dir': 'in', 'teleportId': 1383, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978990, 'dir': 'out', 'confirmId': 1383}, {'atMs': 1797092978990, 'dir': 'in', 'teleportId': 1384, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978990, 'dir': 'out', 'confirmId': 1384}, {'atMs': 1797092978990, 'dir': 'in', 'teleportId': 1385, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978990, 'dir': 'out', 'confirmId': 1385}, {'atMs': 1797092978990, 'dir': 'in', 'teleportId': 1386, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092978990, 'dir': 'out', 'confirmId': 1386}, {'atMs': 1797092979300, 'dir': 'in', 'teleportId': 1387, 'x': -4.5, 'y': -61, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092979300, 'dir': 'out', 'confirmId': 1387}, {'atMs': 1797092993249, 'dir': 'in', 'teleportId': 1388, 'x': 7.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092993249, 'dir': 'out', 'confirmId': 1388}], 'client_now': {'x': 7.5, 'y': -60, 'z': -5.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797093011890, 'dir': 'out', 'confirmId': 1534}], 'client_now': {'x': 398.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T42-sequence-monotonic-across-spill-replay (90752ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 12, 'ok': True, 'ms': 304}
       [t56] dropped-item records present: [(111458, 3, 2), (111463, 4, -4), (111465, 3, 4), (111518, 3, 2), (111519, 3, 12), (111526, 3, 12), (111578, 3, 2), (111646, 3, 1), (111703, 3, 2), (111754, 3, 1), (111759, 3, 2), (111847, 3, 1), (111852, 3, 2), (111853, 3, 15), (111858, 3, 1), (111861, 3, 16), (111916, 3, 2), (111924, 3, 2), (111981, 3, 1), (112392, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5717 seq=5717 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111462 seq=106959 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=112391 seq=107888 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #112392 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 111458, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111463, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 111465, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111518, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111519, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111526, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111578, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111646, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111703, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111754, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111759, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111847, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111852, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111853, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111858, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111861, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111916, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111924, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111981, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 112392, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
[FAIL] T56-unsupported-recovery-is-refused (35092ms)
       NameError: name 'once' is not defined
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48277ms)
------------------------------------------------------------------------
3/5 passed, 2 failed, 0 not run in 338.8s (engine=mysql)
  [real-client] 3/5 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[15:58:10 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[15:58:12 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2221ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:58:20 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[15:58:22 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1ff5a714]
[15:58:22 INFO]: [WorldEdit] Default configuration file written: config.yml
[15:58:22 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:58:22 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[15:58:31 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:58:31 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[15:58:31 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[15:58:32 INFO]: [Chronicle] WorldEdit integration attached.
[15:58:32 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1065ms (backend=mysql, server-id=server-1, locale=en_US)
[16:00:49 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:00:51 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:02:27] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:17:33] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:17:50] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[16:18:10] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[16:19:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:19:46] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:31:26] [RCON Client /127.0.0.1 #606/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
```


## Server-side disconnects and movement diagnostics

```
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:30:40] [Server thread/WARN]: TestBot moved too quickly! 31600.0,0.0,612.0
[16:31:25] [Server thread/INFO]: TestBot lost connection: Server closed
[16:31:25] [Server thread/INFO]: TestBotB lost connection: Server closed
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[16:59:10] [Server thread/WARN]: TestBotB moved too quickly! 71991.0,4.0,71995.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:04] [Server thread/WARN]: TestBot moved too quickly! 405.0,41.0,594.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[17:00:05] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 15:57 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (9308ms)
[PASS] T02-block-break-capture (2672ms)
[PASS] T03-blockstate-fidelity (3432ms)
[PASS] T04-rollback-basic (9468ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (10258ms)
[PASS] T52-conflict-skip-is-reported (16999ms)
[PASS] T08-container-transactions (6319ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16002ms)
[PASS] T11-sign-text (3533ms)
[PASS] T12-multiblock-door (3572ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3294ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3618ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (4204ms)
[PASS] T22-worldedit-integration (16981ms)
[PASS] T24-hash-chain-tamper-detection (9586ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6065ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (62009ms)
[PASS] T29-recovery-after-crash (16345ms)
[PASS] T32-undo-inventory-owner-not-requester (28053ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (15218ms)
[FAIL] T57-interaction-ack-is-authoritative (32533ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (114350ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57940ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35967ms)
[PASS] T36-concurrent-actors-attribution (31619ms)
[PASS] T37-perf-counters-reconcile (541ms)
[PASS] T38-shutdown-under-load-durability (62502ms)
[PASS] T39-db-unavailable-spill-and-replay (160236ms)
[PASS] T40-worker-exception-spill-and-replay (86720ms)
[PASS] T41-disk-full-fails-visibly (87249ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (99383ms)
[PASS] T49-resume-after-crash (102165ms)
[PASS] T50-resume-idempotent (17118ms)
[PASS] T51-resume-refuses-conflict (96428ms)
[PASS] T53-unloaded-chunks-during-operation (81448ms)
[PASS] T54-concurrent-rollback-requests (52278ms)
[PASS] T55-api-flood-backpressure (139845ms)
[FAIL] T56-unsupported-recovery-is-refused (35608ms)
[FAIL] T59-nonfinite-movement-never-teleported (161480ms)
retrying failed tests: T42 T56 T57 T58 T59
[PASS] T57-interaction-ack-is-authoritative (25060ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (139602ms)
[PASS] T42-sequence-monotonic-across-spill-replay (90752ms)
[FAIL] T56-unsupported-recovery-is-refused (35092ms)
[PASS] T59-nonfinite-movement-never-teleported (48277ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 62,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run2",
    "T30-multiblock-partner-capture#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
