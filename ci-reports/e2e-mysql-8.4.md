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
generated_at=2026-12-12T14:08:07Z
```
# Database end-to-end world evidence

Run: 48977589883  Commit: 6b10411eb783352273b53bab4fdc2624e4a83343
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11975ms)
[PASS] T02-block-break-capture (8247ms)
[PASS] T03-blockstate-fidelity (3476ms)
[PASS] T04-rollback-basic (9517ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (10266ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17036ms)
[PASS] T08-container-transactions (7088ms)
[PASS] T09-lookup-filters (38ms)
[PASS] T10-undo-journal (16008ms)
[PASS] T11-sign-text (3552ms)
[PASS] T12-multiblock-door (3587ms)
[PASS] T13-integrity-verify (3070ms)
[PASS] T14-checkpoint-roundtrip (15954ms)
[PASS] T15-permission-separation (3296ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (56ms)
[PASS] T18-italian-locale-live (3623ms)
[PASS] T19-inventory-restore (2177ms)
[PASS] T21-multi-click-no-double-count (4219ms)
[PASS] T22-worldedit-integration (17743ms)
[PASS] T24-hash-chain-tamper-detection (9616ms)
[PASS] T25-overwrite-permission-gate (3799ms)
[PASS] T26-purge-safety (6069ms)
[PASS] T27-unbounded-query-refusal (2033ms)
[PASS] T28-crash-recovery (64595ms)
[PASS] T29-recovery-after-crash (16368ms)
[FAIL] T32-undo-inventory-owner-not-requester (21570ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (93ms)
[PASS] T30-multiblock-partner-capture (15033ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25088ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7319}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (87300ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 66, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7319}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797081033403, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081049714, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081050214, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081051171, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081058091, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081064860, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081081176, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081089995, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081090797, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081100638, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797081098265, 'packet': 'position', 'x': 400.74, 'y': -59.064, 'z': 391.073, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081098316, 'packet': 'position', 'x': 400.806, 'y': -59.035, 'z': 390.922, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081098365, 'packet': 'position', 'x': 400.865, 'y': -59.086, 'z': 390.785, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081098415, 'packet': 'position', 'x': 400.919, 'y': -59.214, 'z': 390.66, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081098466, 'packet': 'position', 'x': 400.969, 'y': -59.418, 'z': 390.546, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081098517, 'packet': 'position', 'x': 401.013, 'y': -59.696, 'z': 390.442, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081098567, 'packet': 'position', 'x': 401.054, 'y': -60, 'z': 390.348, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081098617, 'packet': 'position', 'x': 400.623, 'y': -60, 'z': 390.092, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081098667, 'packet': 'position', 'x': 400.388, 'y': -60, 'z': 389.952, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081098717, 'packet': 'position', 'x': 400.259, 'y': -60, 'z': 389.876, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081098767, 'packet': 'position', 'x': 400.189, 'y': -60, 'z': 389.834, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081098817, 'packet': 'position', 'x': 400.15, 'y': -60, 'z': 389.812, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081098868, 'packet': 'position', 'x': 400.13, 'y': -60, 'z': 389.799, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081098918, 'packet': 'position', 'x': 400.118, 'y': -60, 'z': 389.792, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081098968, 'packet': 'position', 'x': 400.112, 'y': -60, 'z': 389.789, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081099018, 'packet': 'position', 'x': 400.108, 'y': -60, 'z': 389.789, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081100577, 'packet': 'position_look', 'x': -3.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081100589, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081100638, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081101589, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081102591, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081103593, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081104593, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081105599, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081106599, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797081089910, 'dir': 'in', 'teleportId': 88, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081089910, 'dir': 'out', 'confirmId': 88}, {'atMs': 1797081089910, 'dir': 'in', 'teleportId': 89, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081089910, 'dir': 'out', 'confirmId': 89}, {'atMs': 1797081089911, 'dir': 'in', 'teleportId': 90, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081089911, 'dir': 'out', 'confirmId': 90}, {'atMs': 1797081089911, 'dir': 'in', 'teleportId': 91, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081089911, 'dir': 'out', 'confirmId': 91}, {'atMs': 1797081089911, 'dir': 'in', 'teleportId': 92, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081089911, 'dir': 'out', 'confirmId': 92}, {'atMs': 1797081089912, 'dir': 'in', 'teleportId': 93, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081089912, 'dir': 'out', 'confirmId': 93}, {'atMs': 1797081089912, 'dir': 'in', 'teleportId': 94, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081089912, 'dir': 'out', 'confirmId': 94}, {'atMs': 1797081089913, 'dir': 'in', 'teleportId': 95, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081089913, 'dir': 'out', 'confirmId': 95}, {'atMs': 1797081090703, 'dir': 'in', 'teleportId': 96, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081090703, 'dir': 'out', 'confirmId': 96}, {'atMs': 1797081099077, 'dir': 'in', 'teleportId': 97, 'x': -3.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081099077, 'dir': 'out', 'confirmId': 97}], 'client_now': {'x': -3.5, 'y': -60, 'z': 2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797081130214, 'dir': 'out', 'confirmId': 147}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [interaction] T33 minecraft:repeater@344,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=repeater observed=None server_removed=False err=no server block_change packet
            grounded(server)=True onGround(client)=True computedDigMs=0 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 2}]
            clientPos={'x': 351.3361183283704, 'y': -60, 'z': 322.57002905013667} now={'x': 7.5, 'y': -60, 'z': -4.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=1.278 pitch=-0.016
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797081148653, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081149455, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081158162, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081158915, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081167728, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081168480, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081180743, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081185301, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081189855, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081202342, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797081185220, 'dir': 'in', 'teleportId': 158, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081185220, 'dir': 'out', 'confirmId': 158}, {'atMs': 1797081189781, 'dir': 'in', 'teleportId': 159, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081189781, 'dir': 'out', 'confirmId': 159}, {'atMs': 1797081200778, 'dir': 'in', 'teleportId': 160, 'x': 7.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081200778, 'dir': 'out', 'confirmId': 160}]
            last moves: [{'atMs': 1797081209293, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081210293, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081211294, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081212294, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081213294, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=repeater observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=0 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 2}]
            clientPos={'x': 344.5, 'y': -59, 'z': 322.5} now={'x': 344.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797081236964, 'dir': 'out', 'confirmId': 259}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (105330ms)
[PASS] T34-payload-format-coexistence (43ms)
[PASS] T35-burst-no-loss-and-ordering (35914ms)
[PASS] T36-concurrent-actors-attribution (32585ms)
[PASS] T37-perf-counters-reconcile (552ms)
       queue depth at stop=0 peak=3442 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62662ms)
[PASS] T39-db-unavailable-spill-and-replay (160044ms)
[PASS] T40-worker-exception-spill-and-replay (87035ms)
[PASS] T41-disk-full-fails-visibly (87609ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91801ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 11264/27648 processed, 11264 applied, 0 skipped.', '[Chronicle] Progress: 26880/27648 processed, 26880 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (105626ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17112ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (99221ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (80148ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (52901ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4106 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4106 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4552 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.5s; peak=4552 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.316 us/event over 21534 samples
[PASS] T55-api-flood-backpressure (140752ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(111750, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=6412 seq=6412 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111749 seq=107246 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 111750, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73425ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 0: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=string mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6164}]
            clientPos={'x': 404.5, 'y': -59, 'z': 406.5} now={'x': -1.5, 'y': -60, 'z': -4.5, 'onGround': False, 'velocity': {'x': -0.207375, 'y': 0.275125, 'z': -0.09275}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797082424937, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082431854, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797082431069, 'dir': 'in', 'teleportId': 293, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082431069, 'dir': 'out', 'confirmId': 293}, {'atMs': 1797082431757, 'dir': 'in', 'teleportId': 294, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082431757, 'dir': 'out', 'confirmId': 294}, {'atMs': 1797082438981, 'dir': 'in', 'teleportId': 295, 'x': -3.5, 'y': -60, 'z': 0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082438981, 'dir': 'out', 'confirmId': 295}]
            last moves: [{'atMs': 1797082446741, 'packet': 'position', 'x': -0.837, 'y': -60, 'z': -3.1, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082446792, 'packet': 'position', 'x': -0.807, 'y': -60, 'z': -3.128, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082446841, 'packet': 'position', 'x': -0.791, 'y': -60, 'z': -3.144, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082446892, 'packet': 'position', 'x': -0.782, 'y': -60, 'z': -3.152, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082446942, 'packet': 'position', 'x': -0.778, 'y': -60, 'z': -3.157, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 404.5, 'y': -59, 'z': 406.5} now={'x': 404.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797082471266, 'dir': 'out', 'confirmId': 501}]
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7207}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': -2.3955949614639485, 'y': -59.533652496278286, 'z': 4.437924214569752, 'onGround': False, 'velocity': {'x': -0.023041882500000003, 'y': 0.10899805576868063, 'z': -0.10601750250000001}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797082471569, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082489989, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797082471266, 'dir': 'in', 'teleportId': 501, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082471266, 'dir': 'out', 'confirmId': 501}, {'atMs': 1797082480165, 'dir': 'in', 'teleportId': 502, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082480165, 'dir': 'out', 'confirmId': 502}, {'atMs': 1797082488432, 'dir': 'in', 'teleportId': 503, 'x': -6.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082488432, 'dir': 'out', 'confirmId': 503}]
            last moves: [{'atMs': 1797082491947, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082492949, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082493951, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082494953, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082495954, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797082519317, 'dir': 'out', 'confirmId': 640}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=string mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7304}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': -5.5, 'y': -62, 'z': -5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797082506739, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082515662, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082519618, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082538150, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797082519317, 'dir': 'in', 'teleportId': 640, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082519317, 'dir': 'out', 'confirmId': 640}, {'atMs': 1797082528216, 'dir': 'in', 'teleportId': 641, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082528216, 'dir': 'out', 'confirmId': 641}, {'atMs': 1797082536576, 'dir': 'in', 'teleportId': 642, 'x': -5.5, 'y': -62, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082536576, 'dir': 'out', 'confirmId': 642}]
            last moves: [{'atMs': 1797082540101, 'packet': 'position', 'x': -5.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082541102, 'packet': 'position', 'x': -5.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082542106, 'packet': 'position', 'x': -5.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082543108, 'packet': 'position', 'x': -5.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082544109, 'packet': 'position', 'x': -5.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=arrow mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 404.4682690411528, 'y': -59, 'z': 406.10899645893716, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797082567317, 'dir': 'out', 'confirmId': 905}]
[FAIL] T59-nonfinite-movement-never-teleported (166190ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 0
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1798.0s (engine=mysql)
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
[PASS] T32-undo-inventory-owner-not-requester (21675ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (48026ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 50, 'ok': True, 'ms': 300}
       [t56] dropped-item records present: [(111750, 4, -4), (111863, 3, 4), (111867, 3, 2), (111972, 3, 1), (111973, 3, 2), (111982, 3, 2), (111989, 3, 1), (111990, 3, 1), (111992, 3, 2), (111997, 3, 2), (112091, 3, 2), (112100, 3, 11), (112101, 3, 1), (112149, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 4
         id=6412 seq=6412 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111749 seq=107246 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=112110 seq=107607 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}, {'op': 22, 'applied': 1}] claim=[]
         id=112148 seq=107645 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=22 UNDO COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 111750, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 111863, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111867, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111972, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111973, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111982, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111989, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111990, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111992, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111997, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 112091, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 112100, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 112101, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 112149, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73353ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (26647ms)
------------------------------------------------------------------------
3/4 passed, 1 failed, 0 not run in 169.7s (engine=mysql)
  [real-client] 3/4 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:05:29 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:05:31 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2218ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:05:39 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:05:41 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1ff5a714]
[13:05:41 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:05:41 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:05:41 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:05:50 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:05:50 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[13:05:50 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:05:50 INFO]: [Chronicle] WorldEdit integration attached.
[13:05:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 761ms (backend=mysql, server-id=server-1, locale=en_US)
[13:08:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:08:20 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:09:59] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:25:07] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:25:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:25:46] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:27:09] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:27:25] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[13:43:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:43:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:43:17] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:43:18] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:43:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:43:22] [RCON Client /127.0.0.1 #777/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[13:41:55] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:41:55] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:41:55] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:41:55] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:41:55] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:41:55] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:41:55] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:42:36] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:43:21] [Server thread/INFO]: TestBotB lost connection: Server closed
[13:43:21] [Server thread/INFO]: TestBot lost connection: Server closed
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:07:49] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 13:05 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11975ms)
[PASS] T02-block-break-capture (8247ms)
[PASS] T03-blockstate-fidelity (3476ms)
[PASS] T04-rollback-basic (9517ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (10266ms)
[PASS] T52-conflict-skip-is-reported (17036ms)
[PASS] T08-container-transactions (7088ms)
[PASS] T09-lookup-filters (38ms)
[PASS] T10-undo-journal (16008ms)
[PASS] T11-sign-text (3552ms)
[PASS] T12-multiblock-door (3587ms)
[PASS] T13-integrity-verify (3070ms)
[PASS] T14-checkpoint-roundtrip (15954ms)
[PASS] T15-permission-separation (3296ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (56ms)
[PASS] T18-italian-locale-live (3623ms)
[PASS] T19-inventory-restore (2177ms)
[PASS] T21-multi-click-no-double-count (4219ms)
[PASS] T22-worldedit-integration (17743ms)
[PASS] T24-hash-chain-tamper-detection (9616ms)
[PASS] T25-overwrite-permission-gate (3799ms)
[PASS] T26-purge-safety (6069ms)
[PASS] T27-unbounded-query-refusal (2033ms)
[PASS] T28-crash-recovery (64595ms)
[PASS] T29-recovery-after-crash (16368ms)
[FAIL] T32-undo-inventory-owner-not-requester (21570ms)
[PASS] T31-version-subcommand (93ms)
[PASS] T30-multiblock-partner-capture (15033ms)
[PASS] T57-interaction-ack-is-authoritative (25088ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (87300ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (105330ms)
[PASS] T34-payload-format-coexistence (43ms)
[PASS] T35-burst-no-loss-and-ordering (35914ms)
[PASS] T36-concurrent-actors-attribution (32585ms)
[PASS] T37-perf-counters-reconcile (552ms)
[PASS] T38-shutdown-under-load-durability (62662ms)
[PASS] T39-db-unavailable-spill-and-replay (160044ms)
[PASS] T40-worker-exception-spill-and-replay (87035ms)
[PASS] T41-disk-full-fails-visibly (87609ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91801ms)
[PASS] T49-resume-after-crash (105626ms)
[PASS] T50-resume-idempotent (17112ms)
[PASS] T51-resume-refuses-conflict (99221ms)
[PASS] T53-unloaded-chunks-during-operation (80148ms)
[PASS] T54-concurrent-rollback-requests (52901ms)
[PASS] T55-api-flood-backpressure (140752ms)
[FAIL] T56-unsupported-recovery-is-refused (73425ms)
[FAIL] T59-nonfinite-movement-never-teleported (166190ms)
retrying failed tests: T32 T56 T58 T59
[PASS] T32-undo-inventory-owner-not-requester (21675ms)
[PASS] T58-dig-after-teleport-is-acknowledged (48026ms)
[FAIL] T56-unsupported-recovery-is-refused (73353ms)
[PASS] T59-nonfinite-movement-never-teleported (26647ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T30-multiblock-partner-capture#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run1",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
