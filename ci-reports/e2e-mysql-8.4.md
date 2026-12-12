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
generated_at=2026-12-12T12:44:59Z
```
# Database end-to-end world evidence

Run: 48970149172  Commit: 2e2beee1caf64e4f7a670242127f4c7ca4bcd3e2
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11741ms)
[PASS] T02-block-break-capture (3105ms)
[PASS] T03-blockstate-fidelity (3383ms)
[PASS] T04-rollback-basic (9459ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10177ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16929ms)
[PASS] T08-container-transactions (6265ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16459ms)
[PASS] T11-sign-text (3531ms)
[PASS] T12-multiblock-door (3527ms)
[PASS] T13-integrity-verify (3061ms)
[PASS] T14-checkpoint-roundtrip (15928ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3601ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (4178ms)
[PASS] T22-worldedit-integration (16673ms)
[PASS] T24-hash-chain-tamper-detection (9517ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (56524ms)
[PASS] T29-recovery-after-crash (16139ms)
[PASS] T32-undo-inventory-owner-not-requester (21492ms)
[PASS] T31-version-subcommand (67ms)
[PASS] T30-multiblock-partner-capture (14810ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24983ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7439}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (94951ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(4, {'ok': True, 'id': 136, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7439}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 404.653221611821, 'y': -60, 'z': 392.3122063626847}, 'aim_ms': 0, 'yaw_after_aim': 2.361, 'pitch_after_aim': -0.021, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797076219493, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076220244, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076228917, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076229669, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076238390, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076239092, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076247808, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076248560, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076257267, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076276062, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797076272603, 'packet': 'position', 'x': 406.022, 'y': -59.364, 'z': 390.099, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076272654, 'packet': 'position', 'x': 406.141, 'y': -59.173, 'z': 389.94, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076272705, 'packet': 'position', 'x': 406.249, 'y': -59.064, 'z': 389.795, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076272755, 'packet': 'position', 'x': 406.348, 'y': -59.035, 'z': 389.663, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076272806, 'packet': 'position', 'x': 406.437, 'y': -59.086, 'z': 389.543, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076272856, 'packet': 'position', 'x': 406.519, 'y': -59.214, 'z': 389.434, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076272906, 'packet': 'position', 'x': 406.593, 'y': -59.418, 'z': 389.335, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076272956, 'packet': 'position', 'x': 406.661, 'y': -59.696, 'z': 389.245, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076273007, 'packet': 'position', 'x': 406.722, 'y': -60, 'z': 389.162, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076273057, 'packet': 'position', 'x': 406.778, 'y': -60, 'z': 389.087, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076273107, 'packet': 'position', 'x': 406.809, 'y': -60, 'z': 389.047, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076273157, 'packet': 'position', 'x': 406.825, 'y': -60, 'z': 389.024, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076273207, 'packet': 'position', 'x': 406.834, 'y': -60, 'z': 389.012, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076273258, 'packet': 'position', 'x': 406.839, 'y': -60, 'z': 389.005, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076273308, 'packet': 'position', 'x': 406.839, 'y': -60, 'z': 389.002, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076274309, 'packet': 'position', 'x': 406.839, 'y': -60, 'z': 389.002, 'yaw': 44.7, 'pitch': 1.2, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076275973, 'packet': 'position_look', 'x': -8.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076276012, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076276062, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076277012, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076278014, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076279015, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076280016, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076281017, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076282020, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797076220146, 'dir': 'in', 'teleportId': 94, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076220146, 'dir': 'out', 'confirmId': 94}, {'atMs': 1797076228848, 'dir': 'in', 'teleportId': 95, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076228848, 'dir': 'out', 'confirmId': 95}, {'atMs': 1797076229574, 'dir': 'in', 'teleportId': 96, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076229574, 'dir': 'out', 'confirmId': 96}, {'atMs': 1797076238300, 'dir': 'in', 'teleportId': 97, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076238300, 'dir': 'out', 'confirmId': 97}, {'atMs': 1797076239026, 'dir': 'in', 'teleportId': 98, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076239026, 'dir': 'out', 'confirmId': 98}, {'atMs': 1797076247755, 'dir': 'in', 'teleportId': 99, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076247755, 'dir': 'out', 'confirmId': 99}, {'atMs': 1797076248480, 'dir': 'in', 'teleportId': 100, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076248480, 'dir': 'out', 'confirmId': 100}, {'atMs': 1797076257197, 'dir': 'in', 'teleportId': 101, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076257197, 'dir': 'out', 'confirmId': 101}, {'atMs': 1797076257933, 'dir': 'in', 'teleportId': 102, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076257933, 'dir': 'out', 'confirmId': 102}, {'atMs': 1797076274473, 'dir': 'in', 'teleportId': 103, 'x': -8.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076274473, 'dir': 'out', 'confirmId': 103}], 'client_now': {'x': -8.5, 'y': -60, 'z': 2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 400.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797076305566, 'dir': 'out', 'confirmId': 106}], 'client_now': {'x': 400.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [interaction] T33 minecraft:oak_slab@342,-59,320: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797076317588, 'dir': 'in', 'teleportId': 117, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076317588, 'dir': 'out', 'confirmId': 117}, {'atMs': 1797076322066, 'dir': 'in', 'teleportId': 118, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076322066, 'dir': 'out', 'confirmId': 118}, {'atMs': 1797076325474, 'dir': 'in', 'teleportId': 119, 'x': 1.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076325474, 'dir': 'out', 'confirmId': 119}]
            last moves: [{'atMs': 1797076333019, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797076334019, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797076335020, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797076336020, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797076337020, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 7.5, 'y': -60, 'z': 6.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797076354713, 'dir': 'in', 'teleportId': 171, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076354713, 'dir': 'out', 'confirmId': 171}, {'atMs': 1797076354714, 'dir': 'in', 'teleportId': 172, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076354714, 'dir': 'out', 'confirmId': 172}, {'atMs': 1797076359779, 'dir': 'in', 'teleportId': 173, 'x': 7.5, 'y': -60, 'z': 6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076359779, 'dir': 'out', 'confirmId': 173}]
            last moves: [{'atMs': 1797076365313, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797076366315, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797076367317, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797076368319, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797076369320, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}]
         #3 client_ok=True server_ack=True signal=server block_change before=oak_slab observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3001}]
            clientPos={'x': 342.5, 'y': -59, 'z': 322.5} now={'x': 340.43646272268273, 'y': -60, 'z': 326.11991108034647, 'onGround': True, 'velocity': {'x': -0.004114101707455965, 'y': -0.0784000015258789, 'z': 0.007213305138813962}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797076387364, 'dir': 'out', 'confirmId': 252}]
       [interaction] T33 minecraft:oak_log@346,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_log observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1239}]
            clientPos={'x': 346.5, 'y': -59, 'z': 322.5} now={'x': -4.5, 'y': -60, 'z': -8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797076327060, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076355000, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076361355, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076387645, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076391953, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076393455, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076397259, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797076391873, 'dir': 'in', 'teleportId': 253, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076391873, 'dir': 'out', 'confirmId': 253}, {'atMs': 1797076393377, 'dir': 'in', 'teleportId': 254, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076393377, 'dir': 'out', 'confirmId': 254}, {'atMs': 1797076395671, 'dir': 'in', 'teleportId': 255, 'x': -4.5, 'y': -60, 'z': -8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076395671, 'dir': 'out', 'confirmId': 255}]
            last moves: [{'atMs': 1797076405220, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076406222, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076407223, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076408223, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076409225, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': -8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_log observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3000}]
            clientPos={'x': 346.5, 'y': -59, 'z': 322.5} now={'x': 344.520693395302, 'y': -59, 'z': 322.68239975554013, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797076433014, 'dir': 'out', 'confirmId': 556}]
       [interaction] T33 minecraft:dispenser@348,-59,320: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=dispenser observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=17500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4759}]
            clientPos={'x': 348.5, 'y': -59, 'z': 322.5} now={'x': 10.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797076433277, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076438086, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076445393, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797076433014, 'dir': 'in', 'teleportId': 556, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433014, 'dir': 'out', 'confirmId': 556}, {'atMs': 1797076438012, 'dir': 'in', 'teleportId': 557, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076438012, 'dir': 'out', 'confirmId': 557}, {'atMs': 1797076443831, 'dir': 'in', 'teleportId': 558, 'x': 10.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076443831, 'dir': 'out', 'confirmId': 558}]
            last moves: [{'atMs': 1797076449349, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076450351, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076451351, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076452352, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076453356, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=False server_ack=False signal=no server block_change packet before=dispenser observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=17500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 13261}]
            clientPos={'x': 348.5, 'y': -59, 'z': 322.5} now={'x': -0.5, 'y': -60, 'z': 8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=1 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797076433277, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076438086, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076445393, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076477856, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076493475, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797076477563, 'dir': 'in', 'teleportId': 745, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076477563, 'dir': 'out', 'confirmId': 745}, {'atMs': 1797076477566, 'dir': 'in', 'teleportId': 746, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076477566, 'dir': 'out', 'confirmId': 746}, {'atMs': 1797076491924, 'dir': 'in', 'teleportId': 747, 'x': -0.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076491924, 'dir': 'out', 'confirmId': 747}]
            last moves: [{'atMs': 1797076491220, 'packet': 'position', 'x': 340.563, 'y': -59, 'z': 322.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076491269, 'packet': 'position', 'x': 340.559, 'y': -59, 'z': 322.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076493425, 'packet': 'position_look', 'x': -0.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076493425, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076493475, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
         #3 client_ok=False server_ack=False signal=no server block_change packet before=dispenser observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=17500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 13420}]
            clientPos={'x': 348.5, 'y': -59, 'z': 322.5} now={'x': 2.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797076477856, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076493475, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076517424, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076533235, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797076517164, 'dir': 'in', 'teleportId': 786, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517164, 'dir': 'out', 'confirmId': 786}, {'atMs': 1797076517164, 'dir': 'in', 'teleportId': 787, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517164, 'dir': 'out', 'confirmId': 787}, {'atMs': 1797076531671, 'dir': 'in', 'teleportId': 788, 'x': 2.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076531671, 'dir': 'out', 'confirmId': 788}]
            last moves: [{'atMs': 1797076530032, 'packet': 'position', 'x': 349.3, 'y': -60, 'z': 322.43, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076531033, 'packet': 'position', 'x': 349.3, 'y': -60, 'z': 322.43, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076533171, 'packet': 'position_look', 'x': 2.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076533184, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076533235, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
         #4 client_ok=False server_ack=False signal=no server block_change packet before=dispenser observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=17500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6782}]
            clientPos={'x': 348.5, 'y': -59, 'z': 322.5} now={'x': 2.5, 'y': -60, 'z': -9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797076517424, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076533235, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076557036, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076566195, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797076556763, 'dir': 'in', 'teleportId': 952, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 952}, {'atMs': 1797076556764, 'dir': 'in', 'teleportId': 953, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556764, 'dir': 'out', 'confirmId': 953}, {'atMs': 1797076564621, 'dir': 'in', 'teleportId': 954, 'x': 2.5, 'y': -60, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076564621, 'dir': 'out', 'confirmId': 954}]
            last moves: [{'atMs': 1797076568148, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076569150, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076570151, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076571152, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076572152, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (265790ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 303, 'ok': False, 'ack': False, 'before': 'dispenser', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 348, 'y': -59, 'z': 320}, 'aimMs': 0, 'aimTook': True, 'yawAfterAim': 0, 'pitchAfterAim': -0.511, 'clientOnGround': True, 'clientPos': {'x': 348.5, 'y': -59, 'z': 322.5}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 17500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6782}], 'elapsedMs': 15001, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1797076562839, 'packet': 'position', 'x': 351.972, 'y': -59.364, 'z': 321.005, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076562889, 'packet': 'position', 'x': 352.161, 'y': -59.173, 'z': 320.91, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076562940, 'packet': 'position', 'x': 352.333, 'y': -59.064, 'z': 320.824, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076562990, 'packet': 'position', 'x': 352.49, 'y': -59.035, 'z': 320.745, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563040, 'packet': 'position', 'x': 352.633, 'y': -59.086, 'z': 320.674, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563090, 'packet': 'position', 'x': 352.763, 'y': -59.214, 'z': 320.609, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563140, 'packet': 'position', 'x': 352.881, 'y': -59.418, 'z': 320.55, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563190, 'packet': 'position', 'x': 352.989, 'y': -59.696, 'z': 320.496, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563240, 'packet': 'position', 'x': 353.086, 'y': -60, 'z': 320.447, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563290, 'packet': 'position', 'x': 353.175, 'y': -60, 'z': 320.402, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563340, 'packet': 'position', 'x': 353.224, 'y': -60, 'z': 320.378, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563389, 'packet': 'position', 'x': 353.251, 'y': -60, 'z': 320.364, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563440, 'packet': 'position', 'x': 353.265, 'y': -60, 'z': 320.357, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563490, 'packet': 'position', 'x': 353.273, 'y': -60, 'z': 320.353, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563540, 'packet': 'position', 'x': 353.277, 'y': -60, 'z': 320.353, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076564540, 'packet': 'position', 'x': 353.277, 'y': -60, 'z': 320.353, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076566121, 'packet': 'position_look', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076566144, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076566195, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076567146, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076568148, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076569150, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076570151, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076571152, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076572152, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1797076517424, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076533235, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076557036, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076566195, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1797076556762, 'dir': 'in', 'teleportId': 945, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556762, 'dir': 'out', 'confirmId': 945}, {'atMs': 1797076556762, 'dir': 'in', 'teleportId': 946, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556762, 'dir': 'out', 'confirmId': 946}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 947, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 947}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 948, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 948}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 949, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 949}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 950, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 950}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 951, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 951}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 952, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 952}, {'atMs': 1797076556764, 'dir': 'in', 'teleportId': 953, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556764, 'dir': 'out', 'confirmId': 953}, {'atMs': 1797076564621, 'dir': 'in', 'teleportId': 954, 'x': 2.5, 'y': -60, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076564621, 'dir': 'out', 'confirmId': 954}], 'nanDrops': 0, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 17500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4759}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'dispenser', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 348.5, 'y': -59, 'z': 322.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797076433277, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076438086, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076445393, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797076441689, 'packet': 'position', 'x': 351.002, 'y': -59.064, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076441739, 'packet': 'position', 'x': 351.133, 'y': -59.035, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076441789, 'packet': 'position', 'x': 351.253, 'y': -59.086, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076441839, 'packet': 'position', 'x': 351.362, 'y': -59.214, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076441889, 'packet': 'position', 'x': 351.461, 'y': -59.418, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076441939, 'packet': 'position', 'x': 351.551, 'y': -59.696, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076441989, 'packet': 'position', 'x': 351.634, 'y': -60, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076442039, 'packet': 'position', 'x': 351.708, 'y': -60, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076442089, 'packet': 'position', 'x': 351.749, 'y': -60, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076442139, 'packet': 'position', 'x': 351.771, 'y': -60, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076442189, 'packet': 'position', 'x': 351.783, 'y': -60, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076442239, 'packet': 'position', 'x': 351.79, 'y': -60, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076442289, 'packet': 'position', 'x': 351.794, 'y': -60, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076443290, 'packet': 'position', 'x': 351.794, 'y': -60, 'z': 321.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076445332, 'packet': 'position_look', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076445342, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076445393, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076446346, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076447348, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076448349, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076449349, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076450351, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076451351, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076452352, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076453356, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797076433012, 'dir': 'in', 'teleportId': 549, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433012, 'dir': 'out', 'confirmId': 549}, {'atMs': 1797076433012, 'dir': 'in', 'teleportId': 550, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433012, 'dir': 'out', 'confirmId': 550}, {'atMs': 1797076433013, 'dir': 'in', 'teleportId': 551, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433013, 'dir': 'out', 'confirmId': 551}, {'atMs': 1797076433013, 'dir': 'in', 'teleportId': 552, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433013, 'dir': 'out', 'confirmId': 552}, {'atMs': 1797076433013, 'dir': 'in', 'teleportId': 553, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433013, 'dir': 'out', 'confirmId': 553}, {'atMs': 1797076433013, 'dir': 'in', 'teleportId': 554, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433013, 'dir': 'out', 'confirmId': 554}, {'atMs': 1797076433013, 'dir': 'in', 'teleportId': 555, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433013, 'dir': 'out', 'confirmId': 555}, {'atMs': 1797076433014, 'dir': 'in', 'teleportId': 556, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076433014, 'dir': 'out', 'confirmId': 556}, {'atMs': 1797076438012, 'dir': 'in', 'teleportId': 557, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076438012, 'dir': 'out', 'confirmId': 557}, {'atMs': 1797076443831, 'dir': 'in', 'teleportId': 558, 'x': 10.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076443831, 'dir': 'out', 'confirmId': 558}], 'client_now': {'x': 10.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 17500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 13261}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'dispenser', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 348.5, 'y': -59, 'z': 322.5}, 'aim_ms': 1, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797076433277, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076438086, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076445393, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076477856, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076493475, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797076490068, 'packet': 'position', 'x': 342.652, 'y': -59, 'z': 322.812, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076490118, 'packet': 'position', 'x': 342.601, 'y': -59, 'z': 322.812, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076490169, 'packet': 'position', 'x': 342.573, 'y': -59, 'z': 322.812, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076490218, 'packet': 'position', 'x': 342.558, 'y': -59, 'z': 322.812, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076490269, 'packet': 'position', 'x': 342.55, 'y': -59, 'z': 322.812, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076490318, 'packet': 'position', 'x': 342.545, 'y': -59, 'z': 322.812, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076490519, 'packet': 'position', 'x': 342.146, 'y': -58.639, 'z': 322.828, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490569, 'packet': 'position', 'x': 341.927, 'y': -58.364, 'z': 322.836, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490619, 'packet': 'position', 'x': 341.729, 'y': -58.173, 'z': 322.844, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490669, 'packet': 'position', 'x': 341.548, 'y': -58.064, 'z': 322.851, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490719, 'packet': 'position', 'x': 341.384, 'y': -58.035, 'z': 322.858, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490770, 'packet': 'position', 'x': 341.234, 'y': -58.086, 'z': 322.864, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490820, 'packet': 'position', 'x': 341.098, 'y': -58.214, 'z': 322.869, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490869, 'packet': 'position', 'x': 340.974, 'y': -58.418, 'z': 322.874, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490919, 'packet': 'position', 'x': 340.861, 'y': -58.696, 'z': 322.879, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076490970, 'packet': 'position', 'x': 340.759, 'y': -59, 'z': 322.883, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076491020, 'packet': 'position', 'x': 340.665, 'y': -59, 'z': 322.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076491070, 'packet': 'position', 'x': 340.614, 'y': -59, 'z': 322.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076491119, 'packet': 'position', 'x': 340.587, 'y': -59, 'z': 322.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076491169, 'packet': 'position', 'x': 340.571, 'y': -59, 'z': 322.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076491220, 'packet': 'position', 'x': 340.563, 'y': -59, 'z': 322.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076491269, 'packet': 'position', 'x': 340.559, 'y': -59, 'z': 322.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076493425, 'packet': 'position_look', 'x': -0.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076493425, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076493475, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1797076476462, 'dir': 'in', 'teleportId': 738, 'x': 348.5, 'y': -19, 'z': 520.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076476462, 'dir': 'out', 'confirmId': 738}, {'atMs': 1797076476462, 'dir': 'in', 'teleportId': 739, 'x': 348.5, 'y': -19, 'z': 520.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076476462, 'dir': 'out', 'confirmId': 739}, {'atMs': 1797076476462, 'dir': 'in', 'teleportId': 740, 'x': 348.5, 'y': -19, 'z': 520.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076476462, 'dir': 'out', 'confirmId': 740}, {'atMs': 1797076476462, 'dir': 'in', 'teleportId': 741, 'x': 348.5, 'y': -19, 'z': 520.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076476462, 'dir': 'out', 'confirmId': 741}, {'atMs': 1797076476463, 'dir': 'in', 'teleportId': 742, 'x': 348.5, 'y': -19, 'z': 520.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076476463, 'dir': 'out', 'confirmId': 742}, {'atMs': 1797076476463, 'dir': 'in', 'teleportId': 743, 'x': 348.5, 'y': -19, 'z': 520.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076476463, 'dir': 'out', 'confirmId': 743}, {'atMs': 1797076476464, 'dir': 'in', 'teleportId': 744, 'x': 348.5, 'y': -19, 'z': 520.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076476464, 'dir': 'out', 'confirmId': 744}, {'atMs': 1797076477563, 'dir': 'in', 'teleportId': 745, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076477563, 'dir': 'out', 'confirmId': 745}, {'atMs': 1797076477566, 'dir': 'in', 'teleportId': 746, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076477566, 'dir': 'out', 'confirmId': 746}, {'atMs': 1797076491924, 'dir': 'in', 'teleportId': 747, 'x': -0.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076491924, 'dir': 'out', 'confirmId': 747}], 'client_now': {'x': -0.5, 'y': -60, 'z': 8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 17500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 13420}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'dispenser', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 348.5, 'y': -59, 'z': 322.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797076477856, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076493475, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076517424, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076533235, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797076528533, 'packet': 'position', 'x': 350.711, 'y': -60, 'z': 321.715, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076528583, 'packet': 'position', 'x': 350.621, 'y': -60, 'z': 321.748, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076528633, 'packet': 'position', 'x': 350.572, 'y': -60, 'z': 321.766, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076528683, 'packet': 'position', 'x': 350.545, 'y': -60, 'z': 321.775, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076528733, 'packet': 'position', 'x': 350.53, 'y': -60, 'z': 321.781, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076528783, 'packet': 'position', 'x': 350.522, 'y': -60, 'z': 321.781, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076528833, 'packet': 'position', 'x': 350.518, 'y': -60, 'z': 321.781, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076529383, 'packet': 'position', 'x': 350.14, 'y': -59.639, 'z': 321.912, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529433, 'packet': 'position', 'x': 349.934, 'y': -59.364, 'z': 321.984, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529483, 'packet': 'position', 'x': 349.746, 'y': -59.173, 'z': 322.049, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529532, 'packet': 'position', 'x': 349.575, 'y': -59.064, 'z': 322.108, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529583, 'packet': 'position', 'x': 349.42, 'y': -59.035, 'z': 322.163, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529633, 'packet': 'position', 'x': 349.3, 'y': -59.086, 'z': 322.212, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529683, 'packet': 'position', 'x': 349.3, 'y': -59.214, 'z': 322.256, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529733, 'packet': 'position', 'x': 349.3, 'y': -59.418, 'z': 322.297, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529783, 'packet': 'position', 'x': 349.3, 'y': -59.696, 'z': 322.334, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076529832, 'packet': 'position', 'x': 349.3, 'y': -60, 'z': 322.368, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076529883, 'packet': 'position', 'x': 349.3, 'y': -60, 'z': 322.399, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076529933, 'packet': 'position', 'x': 349.3, 'y': -60, 'z': 322.415, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076529983, 'packet': 'position', 'x': 349.3, 'y': -60, 'z': 322.425, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076530032, 'packet': 'position', 'x': 349.3, 'y': -60, 'z': 322.43, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076531033, 'packet': 'position', 'x': 349.3, 'y': -60, 'z': 322.43, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076533171, 'packet': 'position_look', 'x': 2.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076533184, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076533235, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1797076517162, 'dir': 'in', 'teleportId': 779, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517162, 'dir': 'out', 'confirmId': 779}, {'atMs': 1797076517163, 'dir': 'in', 'teleportId': 780, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517163, 'dir': 'out', 'confirmId': 780}, {'atMs': 1797076517163, 'dir': 'in', 'teleportId': 781, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517163, 'dir': 'out', 'confirmId': 781}, {'atMs': 1797076517163, 'dir': 'in', 'teleportId': 782, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517163, 'dir': 'out', 'confirmId': 782}, {'atMs': 1797076517163, 'dir': 'in', 'teleportId': 783, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517163, 'dir': 'out', 'confirmId': 783}, {'atMs': 1797076517163, 'dir': 'in', 'teleportId': 784, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517163, 'dir': 'out', 'confirmId': 784}, {'atMs': 1797076517163, 'dir': 'in', 'teleportId': 785, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517163, 'dir': 'out', 'confirmId': 785}, {'atMs': 1797076517164, 'dir': 'in', 'teleportId': 786, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517164, 'dir': 'out', 'confirmId': 786}, {'atMs': 1797076517164, 'dir': 'in', 'teleportId': 787, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076517164, 'dir': 'out', 'confirmId': 787}, {'atMs': 1797076531671, 'dir': 'in', 'teleportId': 788, 'x': 2.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076531671, 'dir': 'out', 'confirmId': 788}], 'client_now': {'x': 2.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 17500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6782}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'dispenser', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 348.5, 'y': -59, 'z': 322.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797076517424, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076533235, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076557036, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076566195, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797076562839, 'packet': 'position', 'x': 351.972, 'y': -59.364, 'z': 321.005, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076562889, 'packet': 'position', 'x': 352.161, 'y': -59.173, 'z': 320.91, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076562940, 'packet': 'position', 'x': 352.333, 'y': -59.064, 'z': 320.824, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076562990, 'packet': 'position', 'x': 352.49, 'y': -59.035, 'z': 320.745, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563040, 'packet': 'position', 'x': 352.633, 'y': -59.086, 'z': 320.674, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563090, 'packet': 'position', 'x': 352.763, 'y': -59.214, 'z': 320.609, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563140, 'packet': 'position', 'x': 352.881, 'y': -59.418, 'z': 320.55, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563190, 'packet': 'position', 'x': 352.989, 'y': -59.696, 'z': 320.496, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076563240, 'packet': 'position', 'x': 353.086, 'y': -60, 'z': 320.447, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563290, 'packet': 'position', 'x': 353.175, 'y': -60, 'z': 320.402, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563340, 'packet': 'position', 'x': 353.224, 'y': -60, 'z': 320.378, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563389, 'packet': 'position', 'x': 353.251, 'y': -60, 'z': 320.364, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563440, 'packet': 'position', 'x': 353.265, 'y': -60, 'z': 320.357, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563490, 'packet': 'position', 'x': 353.273, 'y': -60, 'z': 320.353, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076563540, 'packet': 'position', 'x': 353.277, 'y': -60, 'z': 320.353, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076564540, 'packet': 'position', 'x': 353.277, 'y': -60, 'z': 320.353, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076566121, 'packet': 'position_look', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076566144, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076566195, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076567146, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076568148, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076569150, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076570151, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076571152, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076572152, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797076556762, 'dir': 'in', 'teleportId': 945, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556762, 'dir': 'out', 'confirmId': 945}, {'atMs': 1797076556762, 'dir': 'in', 'teleportId': 946, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556762, 'dir': 'out', 'confirmId': 946}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 947, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 947}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 948, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 948}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 949, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 949}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 950, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 950}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 951, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 951}, {'atMs': 1797076556763, 'dir': 'in', 'teleportId': 952, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556763, 'dir': 'out', 'confirmId': 952}, {'atMs': 1797076556764, 'dir': 'in', 'teleportId': 953, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076556764, 'dir': 'out', 'confirmId': 953}, {'atMs': 1797076564621, 'dir': 'in', 'teleportId': 954, 'x': 2.5, 'y': -60, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076564621, 'dir': 'out', 'confirmId': 954}], 'client_now': {'x': 2.5, 'y': -60, 'z': -9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}], 'first_attempt': False}
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35964ms)
[PASS] T36-concurrent-actors-attribution (32418ms)
[PASS] T37-perf-counters-reconcile (521ms)
       queue depth at stop=0 peak=2956 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57734ms)
[PASS] T39-db-unavailable-spill-and-replay (155446ms)
[PASS] T40-worker-exception-spill-and-replay (79524ms)
[PASS] T41-disk-full-fails-visibly (82729ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84511ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32509, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12544/27648 processed, 12544 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBot was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (90643ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBotB was shot by Skeleton']
[PASS] T50-resume-idempotent (17104ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', 'TestBotB was slain by Zombie']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87805 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (87281ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75917ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51142ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4216 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4216 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4216 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=4216 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.064 us/event over 21769 samples
[PASS] T55-api-flood-backpressure (139278ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(106678, 3, 1), (111647, 3, 4), (111648, 3, 1), (111673, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=6030 seq=6030 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111672 seq=107169 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (72110ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48088ms)
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1766.7s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T33-nondefault-blockstate-fidelity-and-rollback T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T33 T56 T58
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47299ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57670ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(111647, 3, 4), (111648, 3, 1), (111673, 4, -4), (111753, 3, 19), (111754, 3, 1), (111822, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=6030 seq=6030 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111672 seq=107169 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111821 seq=107318 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (72087ms)
       the first inventory recovery must create an operation; nothing was journalled
------------------------------------------------------------------------
2/3 passed, 1 failed, 0 not run in 177.1s (engine=mysql)
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[11:44:40 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[11:44:42 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1918ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:44:48 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[11:44:50 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@4a155d7b]
[11:44:50 INFO]: [WorldEdit] Default configuration file written: config.yml
[11:44:50 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:44:50 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[11:44:56 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:44:57 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[11:44:57 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[11:44:57 INFO]: [Chronicle] WorldEdit integration attached.
[11:44:57 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 664ms (backend=mysql, server-id=server-1, locale=en_US)
[11:47:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[11:47:19 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[11:48:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:06:02] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:06:19] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[12:06:39] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[12:07:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:08:06] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[12:21:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:33] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:21:38] [RCON Client /127.0.0.1 #614/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:20:52] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[12:21:37] [Server thread/INFO]: TestBot lost connection: Server closed
[12:21:38] [Server thread/INFO]: TestBotB lost connection: Server closed
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:32] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:44:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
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
[PASS] T01-block-place-capture (11741ms)
[PASS] T02-block-break-capture (3105ms)
[PASS] T03-blockstate-fidelity (3383ms)
[PASS] T04-rollback-basic (9459ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10177ms)
[PASS] T52-conflict-skip-is-reported (16929ms)
[PASS] T08-container-transactions (6265ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16459ms)
[PASS] T11-sign-text (3531ms)
[PASS] T12-multiblock-door (3527ms)
[PASS] T13-integrity-verify (3061ms)
[PASS] T14-checkpoint-roundtrip (15928ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3601ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (4178ms)
[PASS] T22-worldedit-integration (16673ms)
[PASS] T24-hash-chain-tamper-detection (9517ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (56524ms)
[PASS] T29-recovery-after-crash (16139ms)
[PASS] T32-undo-inventory-owner-not-requester (21492ms)
[PASS] T31-version-subcommand (67ms)
[PASS] T30-multiblock-partner-capture (14810ms)
[PASS] T57-interaction-ack-is-authoritative (24983ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (94951ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (265790ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35964ms)
[PASS] T36-concurrent-actors-attribution (32418ms)
[PASS] T37-perf-counters-reconcile (521ms)
[PASS] T38-shutdown-under-load-durability (57734ms)
[PASS] T39-db-unavailable-spill-and-replay (155446ms)
[PASS] T40-worker-exception-spill-and-replay (79524ms)
[PASS] T41-disk-full-fails-visibly (82729ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84511ms)
[PASS] T49-resume-after-crash (90643ms)
[PASS] T50-resume-idempotent (17104ms)
[PASS] T51-resume-refuses-conflict (87281ms)
[PASS] T53-unloaded-chunks-during-operation (75917ms)
[PASS] T54-concurrent-rollback-requests (51142ms)
[PASS] T55-api-flood-backpressure (139278ms)
[FAIL] T56-unsupported-recovery-is-refused (72110ms)
[PASS] T59-nonfinite-movement-never-teleported (48088ms)
retrying failed tests: T33 T56 T58
[PASS] T58-dig-after-teleport-is-acknowledged (47299ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57670ms)
[FAIL] T56-unsupported-recovery-is-refused (72087ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 67,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
