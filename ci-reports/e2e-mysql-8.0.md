## Provenance

```
commit=e9356faf758d3ded69d219c2bd75753f9c89200d
run_id=48986621101
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T15:44:14Z
```
# Database end-to-end world evidence

Run: 48986621101  Commit: e9356faf758d3ded69d219c2bd75753f9c89200d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (10473ms)
[PASS] T02-block-break-capture (2639ms)
[PASS] T03-blockstate-fidelity (3401ms)
[PASS] T04-rollback-basic (9485ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (10271ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17046ms)
[PASS] T08-container-transactions (6305ms)
[PASS] T09-lookup-filters (36ms)
[PASS] T10-undo-journal (16004ms)
[PASS] T11-sign-text (3540ms)
[PASS] T12-multiblock-door (3583ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3288ms)
[PASS] T16-dashboard-security (26ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3615ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (4203ms)
[PASS] T22-worldedit-integration (18479ms)
[PASS] T24-hash-chain-tamper-detection (9595ms)
[PASS] T25-overwrite-permission-gate (3788ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64282ms)
[PASS] T29-recovery-after-crash (16305ms)
[PASS] T32-undo-inventory-owner-not-requester (27890ms)
[PASS] T31-version-subcommand (94ms)
[FAIL] T30-multiblock-partner-capture (23232ms)
       lower half restored
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25071ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (113947ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 197, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797086793163, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797086794164, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086795166, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797086796166, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797086797167, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086798170, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797086799171, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086800174, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797086801177, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797086802179, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797086803180, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086804181, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}], 'teleports': [{'atMs': 1797086753378, 'dir': 'in', 'teleportId': 16, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086753378, 'dir': 'out', 'confirmId': 16}, {'atMs': 1797086753380, 'dir': 'in', 'teleportId': 17, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086753380, 'dir': 'out', 'confirmId': 17}, {'atMs': 1797086753380, 'dir': 'in', 'teleportId': 18, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086753380, 'dir': 'out', 'confirmId': 18}, {'atMs': 1797086769644, 'dir': 'in', 'teleportId': 19, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086769644, 'dir': 'out', 'confirmId': 19}, {'atMs': 1797086778452, 'dir': 'in', 'teleportId': 20, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778452, 'dir': 'out', 'confirmId': 20}, {'atMs': 1797086778455, 'dir': 'in', 'teleportId': 21, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778455, 'dir': 'out', 'confirmId': 21}, {'atMs': 1797086778456, 'dir': 'in', 'teleportId': 22, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778456, 'dir': 'out', 'confirmId': 22}, {'atMs': 1797086778457, 'dir': 'in', 'teleportId': 23, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778457, 'dir': 'out', 'confirmId': 23}, {'atMs': 1797086778458, 'dir': 'in', 'teleportId': 24, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778458, 'dir': 'out', 'confirmId': 24}, {'atMs': 1797086778458, 'dir': 'in', 'teleportId': 25, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778458, 'dir': 'out', 'confirmId': 25}, {'atMs': 1797086778458, 'dir': 'in', 'teleportId': 26, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778458, 'dir': 'out', 'confirmId': 26}, {'atMs': 1797086778459, 'dir': 'in', 'teleportId': 27, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778459, 'dir': 'out', 'confirmId': 27}, {'atMs': 1797086778459, 'dir': 'in', 'teleportId': 28, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778459, 'dir': 'out', 'confirmId': 28}, {'atMs': 1797086778460, 'dir': 'in', 'teleportId': 29, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778460, 'dir': 'out', 'confirmId': 29}, {'atMs': 1797086778460, 'dir': 'in', 'teleportId': 30, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778460, 'dir': 'out', 'confirmId': 30}, {'atMs': 1797086778461, 'dir': 'in', 'teleportId': 31, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086778461, 'dir': 'out', 'confirmId': 31}, {'atMs': 1797086779222, 'dir': 'in', 'teleportId': 32, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086779222, 'dir': 'out', 'confirmId': 32}, {'atMs': 1797086787962, 'dir': 'in', 'teleportId': 33, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086787962, 'dir': 'out', 'confirmId': 33}, {'atMs': 1797086789240, 'dir': 'in', 'teleportId': 34, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086789240, 'dir': 'out', 'confirmId': 34}, {'atMs': 1797086790640, 'dir': 'in', 'teleportId': 35, 'x': -7.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086790640, 'dir': 'out', 'confirmId': 35}], 'client_now': {'x': -7.5, 'y': -60, 'z': 5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797086825692, 'packet': 'position_look', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797086825720, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 28}, {'atMs': 1797086825770, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797086826722, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 952}, {'atMs': 1797086827724, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797086828725, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086829729, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797086830730, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086831733, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797086832734, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086833735, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086834736, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086835738, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797086836740, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}], 'teleports': [{'atMs': 1797086822123, 'dir': 'in', 'teleportId': 151, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822123, 'dir': 'out', 'confirmId': 151}, {'atMs': 1797086822124, 'dir': 'in', 'teleportId': 152, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822124, 'dir': 'out', 'confirmId': 152}, {'atMs': 1797086822124, 'dir': 'in', 'teleportId': 153, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822124, 'dir': 'out', 'confirmId': 153}, {'atMs': 1797086822125, 'dir': 'in', 'teleportId': 154, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822125, 'dir': 'out', 'confirmId': 154}, {'atMs': 1797086822125, 'dir': 'in', 'teleportId': 155, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822125, 'dir': 'out', 'confirmId': 155}, {'atMs': 1797086822126, 'dir': 'in', 'teleportId': 156, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822126, 'dir': 'out', 'confirmId': 156}, {'atMs': 1797086822126, 'dir': 'in', 'teleportId': 157, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822126, 'dir': 'out', 'confirmId': 157}, {'atMs': 1797086822126, 'dir': 'in', 'teleportId': 158, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822126, 'dir': 'out', 'confirmId': 158}, {'atMs': 1797086822127, 'dir': 'in', 'teleportId': 159, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822127, 'dir': 'out', 'confirmId': 159}, {'atMs': 1797086822127, 'dir': 'in', 'teleportId': 160, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822127, 'dir': 'out', 'confirmId': 160}, {'atMs': 1797086822127, 'dir': 'in', 'teleportId': 161, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822127, 'dir': 'out', 'confirmId': 161}, {'atMs': 1797086822128, 'dir': 'in', 'teleportId': 162, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822128, 'dir': 'out', 'confirmId': 162}, {'atMs': 1797086822128, 'dir': 'in', 'teleportId': 163, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822128, 'dir': 'out', 'confirmId': 163}, {'atMs': 1797086822128, 'dir': 'in', 'teleportId': 164, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822128, 'dir': 'out', 'confirmId': 164}, {'atMs': 1797086822129, 'dir': 'in', 'teleportId': 165, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822129, 'dir': 'out', 'confirmId': 165}, {'atMs': 1797086822129, 'dir': 'in', 'teleportId': 166, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822129, 'dir': 'out', 'confirmId': 166}, {'atMs': 1797086822129, 'dir': 'in', 'teleportId': 167, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822129, 'dir': 'out', 'confirmId': 167}, {'atMs': 1797086822130, 'dir': 'in', 'teleportId': 168, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822130, 'dir': 'out', 'confirmId': 168}, {'atMs': 1797086822130, 'dir': 'in', 'teleportId': 169, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086822130, 'dir': 'out', 'confirmId': 169}, {'atMs': 1797086824192, 'dir': 'in', 'teleportId': 170, 'x': 1.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086824192, 'dir': 'out', 'confirmId': 170}], 'client_now': {'x': 1.5, 'y': -60, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797086855082, 'dir': 'out', 'confirmId': 241}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57828ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35987ms)
[PASS] T36-concurrent-actors-attribution (32579ms)
[PASS] T37-perf-counters-reconcile (581ms)
       queue depth at stop=0 peak=2853 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62447ms)
[PASS] T39-db-unavailable-spill-and-replay (160198ms)
[PASS] T40-worker-exception-spill-and-replay (84530ms)
[PASS] T41-disk-full-fails-visibly (88352ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91573ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 11520/27648 processed, 11520 applied, 0 skipped.', '[Chronicle] Progress: 27136/27648 processed, 27136 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (100951ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17102ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 ROLLBACK PENDING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (96549ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (79783ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (52875ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3883 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4188 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4188 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=4188 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.835 us/event over 21640 samples
[PASS] T55-api-flood-backpressure (139884ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(111446, 3, 5), (111449, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=6537 seq=6537 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111448 seq=106945 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #111449 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 111446, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111449, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 111446 (x=9 z=9): []
       [refusal] first recovery later events at same x/z as 111449 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': -3.7128750000000004, 'y': -59.724875, 'z': 7.4515} deaths=20 lastDeath={'atMs': 1797088061788, 'pos': {'x': 10.002009730337235, 'y': -63, 'z': 13.7}}
[FAIL] T56-unsupported-recovery-is-refused (74490ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5630}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': -5.5, 'y': -63, 'z': -2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797088091366, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088101990, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088112351, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088120206, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088128924, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088137092, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797088120031, 'dir': 'in', 'teleportId': 362, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088120031, 'dir': 'out', 'confirmId': 362}, {'atMs': 1797088128855, 'dir': 'in', 'teleportId': 363, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088128855, 'dir': 'out', 'confirmId': 363}, {'atMs': 1797088135541, 'dir': 'in', 'teleportId': 364, 'x': -5.5, 'y': -63, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088135541, 'dir': 'out', 'confirmId': 364}]
            last moves: [{'atMs': 1797088140047, 'packet': 'position', 'x': -5.5, 'y': -63, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088141051, 'packet': 'position', 'x': -5.5, 'y': -63, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088142053, 'packet': 'position', 'x': -5.5, 'y': -63, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088143055, 'packet': 'position', 'x': -5.5, 'y': -63, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088144056, 'packet': 'position', 'x': -5.5, 'y': -63, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=bone mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797088168731, 'dir': 'out', 'confirmId': 469}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=bone mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4433}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 7.5, 'y': -60, 'z': 2.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}
            aim=1 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797088120206, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088128924, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088137092, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088169033, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088184656, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797088168731, 'dir': 'in', 'teleportId': 469, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088168731, 'dir': 'out', 'confirmId': 469}, {'atMs': 1797088177602, 'dir': 'in', 'teleportId': 470, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088177603, 'dir': 'out', 'confirmId': 470}, {'atMs': 1797088183091, 'dir': 'in', 'teleportId': 471, 'x': 5.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088183091, 'dir': 'out', 'confirmId': 471}]
            last moves: [{'atMs': 1797088193414, 'packet': 'position', 'x': 2.312, 'y': -60, 'z': -0.597, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088193464, 'packet': 'position', 'x': 2.264, 'y': -60, 'z': -0.635, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088193514, 'packet': 'position', 'x': 2.237, 'y': -60, 'z': -0.656, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088193565, 'packet': 'position', 'x': 2.223, 'y': -60, 'z': -0.668, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088193615, 'packet': 'position', 'x': 2.215, 'y': -60, 'z': -0.674, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 4.5, 'y': -60, 'z': -2.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}
            teleport handshake: [{'atMs': 1797088217465, 'dir': 'in', 'teleportId': 495, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088217465, 'dir': 'out', 'confirmId': 495}, {'atMs': 1797088217791, 'dir': 'in', 'teleportId': 496, 'x': -1.5, 'y': -60, 'z': 7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088217791, 'dir': 'out', 'confirmId': 496}, {'atMs': 1797088233992, 'dir': 'in', 'teleportId': 497, 'x': 4.5, 'y': -60, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088233992, 'dir': 'out', 'confirmId': 497}]
            last moves: [{'atMs': 1797088233491, 'packet': 'position', 'x': 5.692, 'y': -60, 'z': 6.694, 'onGround': True, 'finite': True, 'dx': 0.061, 'dy': 0, 'dz': 0.004, 'gapMs': 49}, {'atMs': 1797088233542, 'packet': 'position', 'x': 5.726, 'y': -60, 'z': 6.694, 'onGround': True, 'finite': True, 'dx': 0.034, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797088233591, 'packet': 'position', 'x': 5.744, 'y': -60, 'z': 6.694, 'onGround': True, 'finite': True, 'dx': 0.018, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797088233642, 'packet': 'position', 'x': 5.754, 'y': -60, 'z': 6.694, 'onGround': True, 'finite': True, 'dx': 0.01, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797088233691, 'packet': 'position', 'x': 5.759, 'y': -60, 'z': 6.694, 'onGround': True, 'finite': True, 'dx': 0.005, 'dy': 0, 'dz': 0, 'gapMs': 49}]
         #3 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797088251431, 'dir': 'out', 'confirmId': 523}]
[FAIL] T59-nonfinite-movement-never-teleported (192143ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1800.4s (engine=mysql)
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
       [interaction] T30 door: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 8.5, 'y': -63, 'z': 8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797088260628, 'dir': 'in', 'teleportId': 528, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088260628, 'dir': 'out', 'confirmId': 528}, {'atMs': 1797088261835, 'dir': 'in', 'teleportId': 529, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088261835, 'dir': 'out', 'confirmId': 529}, {'atMs': 1797088266591, 'dir': 'in', 'teleportId': 530, 'x': 8.5, 'y': -63, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088266591, 'dir': 'out', 'confirmId': 530}]
            last moves: [{'atMs': 1797088273103, 'packet': 'position', 'x': 8.5, 'y': -63, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088274105, 'packet': 'position', 'x': 8.5, 'y': -63, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797088275106, 'packet': 'position', 'x': 8.5, 'y': -63, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088276107, 'packet': 'position', 'x': 8.5, 'y': -63, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088277108, 'packet': 'position', 'x': 8.5, 'y': -63, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_door observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=4550 held=dirt mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4550}]
            clientPos={'x': 372.5, 'y': -59, 'z': 374.5} now={'x': 372.5, 'y': -59, 'z': 374.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797088294731, 'dir': 'out', 'confirmId': 826}]
[PASS] T30-multiblock-partner-capture (48183ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (80117ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 344, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797088312520, 'packet': 'position', 'x': 401.137, 'y': -58.418, 'z': 399.504, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797088312570, 'packet': 'position', 'x': 401.248, 'y': -58.696, 'z': 399.523, 'onGround': False, 'finite': True, 'dx': 0.111, 'dy': -0.278, 'dz': 0.019, 'gapMs': 50}, {'atMs': 1797088314090, 'packet': 'position_look', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': False, 'finite': True, 'dx': -400.748, 'dy': -1.304, 'dz': -398.023, 'gapMs': 1520}, {'atMs': 1797088314126, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 36}, {'atMs': 1797088314176, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797088315127, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 951}, {'atMs': 1797088316127, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797088317128, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088318129, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088319130, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088320130, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797088321132, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797088322132, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797088323133, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088324134, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}], 'teleports': [{'atMs': 1797088294727, 'dir': 'in', 'teleportId': 814, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294727, 'dir': 'out', 'confirmId': 814}, {'atMs': 1797088294728, 'dir': 'in', 'teleportId': 815, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294728, 'dir': 'out', 'confirmId': 815}, {'atMs': 1797088294728, 'dir': 'in', 'teleportId': 816, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294728, 'dir': 'out', 'confirmId': 816}, {'atMs': 1797088294728, 'dir': 'in', 'teleportId': 817, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294728, 'dir': 'out', 'confirmId': 817}, {'atMs': 1797088294729, 'dir': 'in', 'teleportId': 818, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294729, 'dir': 'out', 'confirmId': 818}, {'atMs': 1797088294729, 'dir': 'in', 'teleportId': 819, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294729, 'dir': 'out', 'confirmId': 819}, {'atMs': 1797088294729, 'dir': 'in', 'teleportId': 820, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294729, 'dir': 'out', 'confirmId': 820}, {'atMs': 1797088294729, 'dir': 'in', 'teleportId': 821, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294729, 'dir': 'out', 'confirmId': 821}, {'atMs': 1797088294730, 'dir': 'in', 'teleportId': 822, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294730, 'dir': 'out', 'confirmId': 822}, {'atMs': 1797088294730, 'dir': 'in', 'teleportId': 823, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294730, 'dir': 'out', 'confirmId': 823}, {'atMs': 1797088294730, 'dir': 'in', 'teleportId': 824, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294730, 'dir': 'out', 'confirmId': 824}, {'atMs': 1797088294731, 'dir': 'in', 'teleportId': 825, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294731, 'dir': 'out', 'confirmId': 825}, {'atMs': 1797088294731, 'dir': 'in', 'teleportId': 826, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088294731, 'dir': 'out', 'confirmId': 826}, {'atMs': 1797088301864, 'dir': 'in', 'teleportId': 827, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088301864, 'dir': 'out', 'confirmId': 827}, {'atMs': 1797088308661, 'dir': 'in', 'teleportId': 828, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088308661, 'dir': 'out', 'confirmId': 828}, {'atMs': 1797088308663, 'dir': 'in', 'teleportId': 829, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088308663, 'dir': 'out', 'confirmId': 829}, {'atMs': 1797088308663, 'dir': 'in', 'teleportId': 830, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088308663, 'dir': 'out', 'confirmId': 830}, {'atMs': 1797088308664, 'dir': 'in', 'teleportId': 831, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088308664, 'dir': 'out', 'confirmId': 831}, {'atMs': 1797088309415, 'dir': 'in', 'teleportId': 832, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088309415, 'dir': 'out', 'confirmId': 832}, {'atMs': 1797088312590, 'dir': 'in', 'teleportId': 833, 'x': 0.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088312590, 'dir': 'out', 'confirmId': 833}], 'client_now': {'x': 0.5, 'y': -60, 'z': 1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797088341931, 'dir': 'out', 'confirmId': 980}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 48, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(111446, 3, 5), (111449, 4, -4), (111508, 3, 5), (111573, 3, 16), (111871, 3, 16), (111873, 3, 1), (111982, 4, -4)]
       [t56] dropped entities before the recovery: 0
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=6537 seq=6537 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111448 seq=106945 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111981 seq=107478 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #111982 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 111446, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111449, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 111508, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111573, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111871, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111873, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111982, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 111446 (x=9 z=9): []
       [refusal] first recovery later events at same x/z as 111449 (x=72000 z=72002): [{'id': 111981, 'seq': 107478, 'category': 2, 'action': 4, 'reverted': 0, 'cause': 'click:left', 'actor': 'TestBotB', 'y': -59, 'z': 72002}, {'id': 111982, 'seq': 107479, 'category': 3, 'action': 4, 'reverted': 0, 'cause': 'drop', 'actor': 'TestBotB', 'y': -58, 'z': 72002}]
       [refusal] first recovery later events at same x/z as 111508 (x=9 z=11): [{'id': 111510, 'seq': 107007, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'entity_explosion', 'actor': '#creeper', 'y': -63, 'z': 11}]
       [refusal] first recovery later events at same x/z as 111573 (x=10 z=7): []
       [refusal] first recovery later events at same x/z as 111871 (x=6 z=2): []
       [refusal] first recovery later events at same x/z as 111873 (x=12 z=2): [{'id': 111952, 'seq': 107449, 'category': 0, 'action': 2, 'reverted': 0, 'cause': 'spread', 'actor': '#growth', 'y': -62, 'z': 2}]
       [refusal] first recovery later events at same x/z as 111982 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=39 lastDeath={'atMs': 1797088305087, 'pos': {'x': -7.709634418128474, 'y': -60, 'z': 3.2479768796850084}}
[FAIL] T56-unsupported-recovery-is-refused (74505ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (26671ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 229.5s (engine=mysql)
  [real-client] 2/4 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[14:40:10 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:40:12 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2284ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:40:21 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[14:40:23 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@5c7945e5]
[14:40:24 INFO]: [WorldEdit] Default configuration file written: config.yml
[14:40:24 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:40:24 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[14:40:32 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:40:32 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[14:40:32 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[14:40:33 INFO]: [Chronicle] WorldEdit integration attached.
[14:40:33 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 799ms (backend=mysql, server-id=server-1, locale=en_US)
[14:42:51 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[14:42:54 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[14:44:32] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:59:28] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:59:46] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[14:59:56] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[14:59:56] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
[15:00:07] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[15:01:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:01:43] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[15:01:54] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[15:01:54] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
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
[15:18:59] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:15] [RCON Client /127.0.0.1 #924/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
```


## Server-side disconnects and movement diagnostics

```
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:16:52] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:17:29] [Server thread/WARN]: TestBot moved too quickly! -60.0,0.0,-74.0
[15:18:28] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:28] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:28] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:28] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:28] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:19:14] [Server thread/INFO]: TestBotB lost connection: Server closed
[15:19:14] [Server thread/INFO]: TestBot lost connection: Server closed
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:46] [Server thread/WARN]: TestBot moved too quickly! 409.0,41.0,601.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[15:43:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 14:39 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (10473ms)
[PASS] T02-block-break-capture (2639ms)
[PASS] T03-blockstate-fidelity (3401ms)
[PASS] T04-rollback-basic (9485ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (10271ms)
[PASS] T52-conflict-skip-is-reported (17046ms)
[PASS] T08-container-transactions (6305ms)
[PASS] T09-lookup-filters (36ms)
[PASS] T10-undo-journal (16004ms)
[PASS] T11-sign-text (3540ms)
[PASS] T12-multiblock-door (3583ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3288ms)
[PASS] T16-dashboard-security (26ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3615ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (4203ms)
[PASS] T22-worldedit-integration (18479ms)
[PASS] T24-hash-chain-tamper-detection (9595ms)
[PASS] T25-overwrite-permission-gate (3788ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64282ms)
[PASS] T29-recovery-after-crash (16305ms)
[PASS] T32-undo-inventory-owner-not-requester (27890ms)
[PASS] T31-version-subcommand (94ms)
[FAIL] T30-multiblock-partner-capture (23232ms)
[PASS] T57-interaction-ack-is-authoritative (25071ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (113947ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57828ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35987ms)
[PASS] T36-concurrent-actors-attribution (32579ms)
[PASS] T37-perf-counters-reconcile (581ms)
[PASS] T38-shutdown-under-load-durability (62447ms)
[PASS] T39-db-unavailable-spill-and-replay (160198ms)
[PASS] T40-worker-exception-spill-and-replay (84530ms)
[PASS] T41-disk-full-fails-visibly (88352ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91573ms)
[PASS] T49-resume-after-crash (100951ms)
[PASS] T50-resume-idempotent (17102ms)
[PASS] T51-resume-refuses-conflict (96549ms)
[PASS] T53-unloaded-chunks-during-operation (79783ms)
[PASS] T54-concurrent-rollback-requests (52875ms)
[PASS] T55-api-flood-backpressure (139884ms)
[FAIL] T56-unsupported-recovery-is-refused (74490ms)
[FAIL] T59-nonfinite-movement-never-teleported (192143ms)
retrying failed tests: T30 T56 T58 T59
[PASS] T30-multiblock-partner-capture (48183ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (80117ms)
[FAIL] T56-unsupported-recovery-is-refused (74505ms)
[PASS] T59-nonfinite-movement-never-teleported (26671ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T30-multiblock-partner-capture#run3",
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
