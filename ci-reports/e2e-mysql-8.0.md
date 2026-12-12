## Provenance

```
commit=76d1273ec21b8ba1de3fa48614ef8e03ef9d177d
run_id=48981747924
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T14:50:55Z
```
# Database end-to-end world evidence

Run: 48981747924  Commit: 76d1273ec21b8ba1de3fa48614ef8e03ef9d177d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11788ms)
[PASS] T02-block-break-capture (8898ms)
[PASS] T03-blockstate-fidelity (3344ms)
[PASS] T04-rollback-basic (9445ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10195ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16895ms)
[PASS] T08-container-transactions (6292ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15959ms)
[PASS] T11-sign-text (3503ms)
[PASS] T12-multiblock-door (3460ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3307ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4192ms)
[PASS] T22-worldedit-integration (16928ms)
[PASS] T24-hash-chain-tamper-detection (9561ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6057ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (56634ms)
[PASS] T29-recovery-after-crash (9776ms)
[PASS] T32-undo-inventory-owner-not-requester (21734ms)
[PASS] T31-version-subcommand (72ms)
[PASS] T30-multiblock-partner-capture (15011ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24964ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (79951ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 112, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797083733013, 'packet': 'position', 'x': 391.021, 'y': -60, 'z': 395.482, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797083733064, 'packet': 'position', 'x': 391.014, 'y': -60, 'z': 395.478, 'onGround': True, 'finite': True, 'dx': -0.007, 'dy': 0, 'dz': -0.004, 'gapMs': 51}, {'atMs': 1797083733113, 'packet': 'position', 'x': 391.01, 'y': -60, 'z': 395.478, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797083734757, 'packet': 'position_look', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': False, 'finite': True, 'dx': -387.51, 'dy': 0, 'dz': -384.978, 'gapMs': 1644}, {'atMs': 1797083734767, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 10}, {'atMs': 1797083734818, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 51}, {'atMs': 1797083735772, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 954}, {'atMs': 1797083736779, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1007}, {'atMs': 1797083737781, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797083738783, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797083739784, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797083740786, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797083741789, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797083742790, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797083743790, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797083744791, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}], 'teleports': [{'atMs': 1797083687659, 'dir': 'in', 'teleportId': 75, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083687659, 'dir': 'out', 'confirmId': 75}, {'atMs': 1797083694394, 'dir': 'in', 'teleportId': 76, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083694394, 'dir': 'out', 'confirmId': 76}, {'atMs': 1797083694396, 'dir': 'in', 'teleportId': 77, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083694396, 'dir': 'out', 'confirmId': 77}, {'atMs': 1797083710633, 'dir': 'in', 'teleportId': 78, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083710633, 'dir': 'out', 'confirmId': 78}, {'atMs': 1797083719374, 'dir': 'in', 'teleportId': 79, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719374, 'dir': 'out', 'confirmId': 79}, {'atMs': 1797083719376, 'dir': 'in', 'teleportId': 80, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719376, 'dir': 'out', 'confirmId': 80}, {'atMs': 1797083719376, 'dir': 'in', 'teleportId': 81, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719376, 'dir': 'out', 'confirmId': 81}, {'atMs': 1797083719377, 'dir': 'in', 'teleportId': 82, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719377, 'dir': 'out', 'confirmId': 82}, {'atMs': 1797083719378, 'dir': 'in', 'teleportId': 83, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719378, 'dir': 'out', 'confirmId': 83}, {'atMs': 1797083719378, 'dir': 'in', 'teleportId': 84, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719378, 'dir': 'out', 'confirmId': 84}, {'atMs': 1797083719378, 'dir': 'in', 'teleportId': 85, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719378, 'dir': 'out', 'confirmId': 85}, {'atMs': 1797083719378, 'dir': 'in', 'teleportId': 86, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719378, 'dir': 'out', 'confirmId': 86}, {'atMs': 1797083719379, 'dir': 'in', 'teleportId': 87, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719379, 'dir': 'out', 'confirmId': 87}, {'atMs': 1797083719379, 'dir': 'in', 'teleportId': 88, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719379, 'dir': 'out', 'confirmId': 88}, {'atMs': 1797083719379, 'dir': 'in', 'teleportId': 89, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719379, 'dir': 'out', 'confirmId': 89}, {'atMs': 1797083719380, 'dir': 'in', 'teleportId': 90, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083719380, 'dir': 'out', 'confirmId': 90}, {'atMs': 1797083720107, 'dir': 'in', 'teleportId': 91, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083720107, 'dir': 'out', 'confirmId': 91}, {'atMs': 1797083728832, 'dir': 'in', 'teleportId': 92, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083728832, 'dir': 'out', 'confirmId': 92}, {'atMs': 1797083729567, 'dir': 'in', 'teleportId': 93, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083729567, 'dir': 'out', 'confirmId': 93}, {'atMs': 1797083733256, 'dir': 'in', 'teleportId': 94, 'x': 3.5, 'y': -60, 'z': 10.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083733256, 'dir': 'out', 'confirmId': 94}], 'client_now': {'x': 3.5, 'y': -60, 'z': 10.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797083762193, 'dir': 'out', 'confirmId': 175}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57505ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35754ms)
[PASS] T36-concurrent-actors-attribution (32452ms)
[FAIL] T37-perf-counters-reconcile (86ms)
       queue must be drained when idle: expected 0, got 1
       queue depth at stop=1 peak=6424 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57762ms)
[PASS] T39-db-unavailable-spill-and-replay (155355ms)
[PASS] T40-worker-exception-spill-and-replay (79556ms)
[PASS] T41-disk-full-fails-visibly (82355ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86501ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 11520/27648 processed, 11520 applied, 0 skipped.', '[Chronicle] Progress: 27136/27648 processed, 27136 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (93576ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17101ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (88301ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (78770ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', 'TestBot was slain by Zombie']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (54045ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4506 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4506 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4506 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.0s; peak=4506 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.291 us/event over 21732 samples
[PASS] T55-api-flood-backpressure (139392ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(110741, 3, 2), (111027, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5683 seq=5683 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111026 seq=106523 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110741, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111027, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 110741 (x=10 z=-9): []
       [refusal] first recovery later events at same x/z as 111027 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 2.430458668520884, 'y': -62, 'z': -1.4540044666301593} deaths=18 lastDeath={'atMs': 1797084920400, 'pos': {'x': 5.2639519413196405, 'y': -60, 'z': 14.083407747616059}}
[FAIL] T56-unsupported-recovery-is-refused (74838ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4474}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': -10.297739153912245, 'y': -60, 'z': -10.081767249734725, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797084938286, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084946345, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084954558, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084963336, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084970396, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797084954481, 'dir': 'in', 'teleportId': 341, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084954481, 'dir': 'out', 'confirmId': 341}, {'atMs': 1797084963276, 'dir': 'in', 'teleportId': 342, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084963276, 'dir': 'out', 'confirmId': 342}, {'atMs': 1797084968804, 'dir': 'in', 'teleportId': 343, 'x': -2.5, 'y': -63, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084968804, 'dir': 'out', 'confirmId': 343}]
            last moves: [{'atMs': 1797084979107, 'packet': 'position', 'x': -4.7, 'y': -62.396, 'z': -9.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797084979157, 'packet': 'position', 'x': -4.7, 'y': -62.447, 'z': -9.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797084979208, 'packet': 'position', 'x': -4.7, 'y': -62.575, 'z': -9.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797084979257, 'packet': 'position', 'x': -4.7, 'y': -62.779, 'z': -9.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797084979307, 'packet': 'position', 'x': -4.7, 'y': -63, 'z': -9.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797085002945, 'dir': 'out', 'confirmId': 770}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1371}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 1.5, 'y': -60.533652496278286, 'z': -1.3, 'onGround': False, 'velocity': {'x': 0, 'y': 0.10899805576868063, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797085003234, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085011852, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085015759, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797085002945, 'dir': 'in', 'teleportId': 770, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085002945, 'dir': 'out', 'confirmId': 770}, {'atMs': 1797085011779, 'dir': 'in', 'teleportId': 771, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085011779, 'dir': 'out', 'confirmId': 771}, {'atMs': 1797085014205, 'dir': 'in', 'teleportId': 772, 'x': 1.5, 'y': -61, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085014205, 'dir': 'out', 'confirmId': 772}]
            last moves: [{'atMs': 1797085027621, 'packet': 'position', 'x': 1.5, 'y': -60.534, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085027671, 'packet': 'position', 'x': 1.5, 'y': -60.425, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085027721, 'packet': 'position', 'x': 1.5, 'y': -60.396, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085027771, 'packet': 'position', 'x': 1.5, 'y': -60.447, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085027821, 'packet': 'position', 'x': 1.5, 'y': -60.575, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 404.71899340345493, 'y': -59, 'z': 405.7541885776671, 'onGround': True, 'velocity': {'x': -0.0031336028951441217, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797085051445, 'dir': 'out', 'confirmId': 1180}]
[FAIL] T59-nonfinite-movement-never-teleported (127514ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1636.0s (engine=mysql)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T37-perf-counters-reconcile
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T37 T56 T58 T59
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1025}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6336}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5480}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (166283ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 138, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1025}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797085051740, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085060463, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085061214, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085064770, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085077093, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797085074140, 'packet': 'position', 'x': -5.404, 'y': -59.534, 'z': 9.187, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074190, 'packet': 'position', 'x': -5.506, 'y': -59.425, 'z': 9.093, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074241, 'packet': 'position', 'x': -5.599, 'y': -59.396, 'z': 9.007, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074291, 'packet': 'position', 'x': -5.683, 'y': -59.447, 'z': 8.929, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074341, 'packet': 'position', 'x': -5.76, 'y': -59.575, 'z': 8.858, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074391, 'packet': 'position', 'x': -5.829, 'y': -59.779, 'z': 8.793, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074441, 'packet': 'position', 'x': -5.893, 'y': -60, 'z': 8.735, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085074491, 'packet': 'position', 'x': -5.951, 'y': -60, 'z': 8.681, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085074542, 'packet': 'position', 'x': -5.982, 'y': -60, 'z': 8.652, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085074592, 'packet': 'position', 'x': -5.882, 'y': -59.725, 'z': 8.453, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074642, 'packet': 'position', 'x': -5.827, 'y': -59.534, 'z': 8.344, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074693, 'packet': 'position', 'x': -5.777, 'y': -59.425, 'z': 8.246, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074743, 'packet': 'position', 'x': -5.732, 'y': -59.396, 'z': 8.156, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074793, 'packet': 'position', 'x': -5.69, 'y': -59.447, 'z': 8.074, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074843, 'packet': 'position', 'x': -5.653, 'y': -59.575, 'z': 7.999, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074893, 'packet': 'position', 'x': -5.618, 'y': -59.779, 'z': 7.932, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085074943, 'packet': 'position', 'x': -5.587, 'y': -60, 'z': 7.87, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085074993, 'packet': 'position', 'x': -5.559, 'y': -60, 'z': 7.814, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085075043, 'packet': 'position', 'x': -5.543, 'y': -60, 'z': 7.783, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085075093, 'packet': 'position', 'x': -5.535, 'y': -60, 'z': 7.767, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085075143, 'packet': 'position', 'x': -5.53, 'y': -60, 'z': 7.757, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085075193, 'packet': 'position', 'x': -5.53, 'y': -60, 'z': 7.752, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085077002, 'packet': 'position_look', 'x': -0.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085077043, 'packet': 'position', 'x': -0.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085077093, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1797085051444, 'dir': 'in', 'teleportId': 1176, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085051444, 'dir': 'out', 'confirmId': 1176}, {'atMs': 1797085051444, 'dir': 'in', 'teleportId': 1177, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085051444, 'dir': 'out', 'confirmId': 1177}, {'atMs': 1797085051445, 'dir': 'in', 'teleportId': 1178, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085051445, 'dir': 'out', 'confirmId': 1178}, {'atMs': 1797085051445, 'dir': 'in', 'teleportId': 1179, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085051445, 'dir': 'out', 'confirmId': 1179}, {'atMs': 1797085051445, 'dir': 'in', 'teleportId': 1180, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085051445, 'dir': 'out', 'confirmId': 1180}, {'atMs': 1797085060395, 'dir': 'in', 'teleportId': 1181, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085060395, 'dir': 'out', 'confirmId': 1181}, {'atMs': 1797085060396, 'dir': 'in', 'teleportId': 1182, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085060396, 'dir': 'out', 'confirmId': 1182}, {'atMs': 1797085061125, 'dir': 'in', 'teleportId': 1183, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085061125, 'dir': 'out', 'confirmId': 1183}, {'atMs': 1797085063203, 'dir': 'in', 'teleportId': 1184, 'x': 1.5, 'y': -60, 'z': 7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085063203, 'dir': 'out', 'confirmId': 1184}, {'atMs': 1797085075502, 'dir': 'in', 'teleportId': 1185, 'x': -0.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085075502, 'dir': 'out', 'confirmId': 1185}], 'client_now': {'x': 2.3, 'y': -62, 'z': -3.7, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797085100745, 'dir': 'out', 'confirmId': 1556}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (1, {'ok': True, 'id': 155, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6336}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797085101033, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085109543, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085110293, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085119163, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797085124769, 'packet': 'position', 'x': 9.155, 'y': -59.534, 'z': 10.053, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085124819, 'packet': 'position', 'x': 9.078, 'y': -59.425, 'z': 10.089, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085124869, 'packet': 'position', 'x': 9.008, 'y': -59.396, 'z': 10.123, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085124919, 'packet': 'position', 'x': 8.944, 'y': -59.447, 'z': 10.154, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085124969, 'packet': 'position', 'x': 8.886, 'y': -59.575, 'z': 10.182, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125019, 'packet': 'position', 'x': 8.833, 'y': -59.779, 'z': 10.207, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125069, 'packet': 'position', 'x': 8.785, 'y': -60, 'z': 10.23, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085125119, 'packet': 'position', 'x': 8.742, 'y': -60, 'z': 10.251, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085125169, 'packet': 'position', 'x': 8.718, 'y': -60, 'z': 10.262, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085125219, 'packet': 'position', 'x': 8.705, 'y': -60, 'z': 10.269, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085125269, 'packet': 'position', 'x': 8.698, 'y': -60, 'z': 10.272, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085125319, 'packet': 'position', 'x': 8.694, 'y': -60, 'z': 10.272, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085125619, 'packet': 'position', 'x': 8.548, 'y': -59.725, 'z': 10.435, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125669, 'packet': 'position', 'x': 8.468, 'y': -59.534, 'z': 10.525, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125719, 'packet': 'position', 'x': 8.396, 'y': -59.425, 'z': 10.606, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125769, 'packet': 'position', 'x': 8.33, 'y': -59.396, 'z': 10.68, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125819, 'packet': 'position', 'x': 8.27, 'y': -59.447, 'z': 10.747, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125869, 'packet': 'position', 'x': 8.215, 'y': -59.575, 'z': 10.808, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125919, 'packet': 'position', 'x': 8.165, 'y': -59.779, 'z': 10.864, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085125969, 'packet': 'position', 'x': 8.12, 'y': -60, 'z': 10.914, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085126019, 'packet': 'position', 'x': 8.079, 'y': -60, 'z': 10.96, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085126069, 'packet': 'position', 'x': 8.056, 'y': -60, 'z': 10.986, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085126119, 'packet': 'position', 'x': 8.044, 'y': -60, 'z': 10.999, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085126169, 'packet': 'position', 'x': 7.946, 'y': -59.725, 'z': 11.21, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085126219, 'packet': 'position', 'x': 7.892, 'y': -59.534, 'z': 11.325, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}], 'teleports': [{'atMs': 1797085100744, 'dir': 'in', 'teleportId': 1550, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085100744, 'dir': 'out', 'confirmId': 1550}, {'atMs': 1797085100744, 'dir': 'in', 'teleportId': 1551, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085100744, 'dir': 'out', 'confirmId': 1551}, {'atMs': 1797085100745, 'dir': 'in', 'teleportId': 1552, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085100745, 'dir': 'out', 'confirmId': 1552}, {'atMs': 1797085100745, 'dir': 'in', 'teleportId': 1553, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085100745, 'dir': 'out', 'confirmId': 1553}, {'atMs': 1797085100745, 'dir': 'in', 'teleportId': 1554, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085100745, 'dir': 'out', 'confirmId': 1554}, {'atMs': 1797085100745, 'dir': 'in', 'teleportId': 1555, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085100745, 'dir': 'out', 'confirmId': 1555}, {'atMs': 1797085100745, 'dir': 'in', 'teleportId': 1556, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085100745, 'dir': 'out', 'confirmId': 1556}, {'atMs': 1797085109476, 'dir': 'in', 'teleportId': 1557, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085109476, 'dir': 'out', 'confirmId': 1557}, {'atMs': 1797085110212, 'dir': 'in', 'teleportId': 1558, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085110212, 'dir': 'out', 'confirmId': 1558}, {'atMs': 1797085117602, 'dir': 'in', 'teleportId': 1559, 'x': 9.5, 'y': -60, 'z': 4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085117602, 'dir': 'out', 'confirmId': 1559}], 'client_now': {'x': 7.5, 'y': -60, 'z': -8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 1, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797085149845, 'dir': 'out', 'confirmId': 1837}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (2, {'ok': True, 'id': 172, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5480}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797085150111, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085158675, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085159375, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797085167434, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797085170891, 'packet': 'position', 'x': -5.587, 'y': -61.425, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085170941, 'packet': 'position', 'x': -5.606, 'y': -61.396, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085170992, 'packet': 'position', 'x': -5.623, 'y': -61.447, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085171041, 'packet': 'position', 'x': -5.639, 'y': -61.575, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085171091, 'packet': 'position', 'x': -5.653, 'y': -61.779, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085171141, 'packet': 'position', 'x': -5.667, 'y': -62, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085171191, 'packet': 'position', 'x': -5.679, 'y': -62, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085171241, 'packet': 'position', 'x': -5.685, 'y': -62, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085171291, 'packet': 'position', 'x': -5.689, 'y': -62, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085172142, 'packet': 'position', 'x': -5.689, 'y': -61.725, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085172192, 'packet': 'position', 'x': -5.689, 'y': -61.534, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085172242, 'packet': 'position', 'x': -5.689, 'y': -61.425, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085172292, 'packet': 'position', 'x': -5.689, 'y': -61.396, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085172342, 'packet': 'position', 'x': -5.689, 'y': -61.447, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085172392, 'packet': 'position', 'x': -5.689, 'y': -61.575, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085172442, 'packet': 'position', 'x': -5.689, 'y': -61.779, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085172492, 'packet': 'position', 'x': -5.689, 'y': -62, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797085173145, 'packet': 'position', 'x': -5.689, 'y': -61.725, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085173195, 'packet': 'position', 'x': -5.689, 'y': -61.534, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085173246, 'packet': 'position', 'x': -5.689, 'y': -61.425, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085173297, 'packet': 'position', 'x': -5.689, 'y': -61.396, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085173346, 'packet': 'position', 'x': -5.689, 'y': -61.447, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085173396, 'packet': 'position', 'x': -5.689, 'y': -61.575, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085173446, 'packet': 'position', 'x': -5.689, 'y': -61.779, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797085173496, 'packet': 'position', 'x': -5.689, 'y': -62, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797085149845, 'dir': 'in', 'teleportId': 1832, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085149845, 'dir': 'out', 'confirmId': 1832}, {'atMs': 1797085149845, 'dir': 'in', 'teleportId': 1833, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085149845, 'dir': 'out', 'confirmId': 1833}, {'atMs': 1797085149845, 'dir': 'in', 'teleportId': 1834, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085149845, 'dir': 'out', 'confirmId': 1834}, {'atMs': 1797085149845, 'dir': 'in', 'teleportId': 1835, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085149845, 'dir': 'out', 'confirmId': 1835}, {'atMs': 1797085149845, 'dir': 'in', 'teleportId': 1836, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085149845, 'dir': 'out', 'confirmId': 1836}, {'atMs': 1797085149845, 'dir': 'in', 'teleportId': 1837, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085149845, 'dir': 'out', 'confirmId': 1837}, {'atMs': 1797085158590, 'dir': 'in', 'teleportId': 1838, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085158590, 'dir': 'out', 'confirmId': 1838}, {'atMs': 1797085159318, 'dir': 'in', 'teleportId': 1839, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085159318, 'dir': 'out', 'confirmId': 1839}, {'atMs': 1797085165854, 'dir': 'in', 'teleportId': 1840, 'x': -5.5, 'y': -62, 'z': -3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085165854, 'dir': 'out', 'confirmId': 1840}, {'atMs': 1797085174352, 'dir': 'in', 'teleportId': 1841, 'x': 6.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085174352, 'dir': 'out', 'confirmId': 1841}], 'client_now': {'x': 3.491307066103888, 'y': -62, 'z': -4.7, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797085198995, 'dir': 'out', 'confirmId': 2093}], 'client_now': {'x': 398.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 3
[PASS] T37-perf-counters-reconcile (556ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 48, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(110741, 3, 2), (111027, 4, -4), (111031, 3, 15), (111129, 3, 16), (111315, 3, 1), (111316, 3, 15), (111372, 3, 16), (111460, 3, 2), (111487, 3, 1), (111488, 3, 2), (111490, 3, 7), (111491, 3, 1), (111571, 3, 2), (111572, 3, 2), (111573, 3, 2), (111574, 3, 15), (111586, 3, 2), (111653, 3, 25), (111750, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5683 seq=5683 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111026 seq=106523 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111749 seq=107246 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110741, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111027, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 111031, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111129, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111315, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111316, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111372, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111460, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111487, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111488, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111490, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111491, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111571, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111572, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111573, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111574, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111586, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111653, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111750, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 110741 (x=10 z=-9): []
       [refusal] first recovery later events at same x/z as 111027 (x=72000 z=72002): [{'id': 111029, 'seq': 106526, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -59, 'z': 72002}, {'id': 111749, 'seq': 107246, 'category': 2, 'action': 4, 'reverted': 0, 'cause': 'click:left', 'actor': 'TestBotB', 'y': -59, 'z': 72002}, {'id': 111750, 'seq': 107247, 'category': 3, 'action': 4, 'reverted': 0, 'cause': 'drop', 'actor': 'TestBotB', 'y': -58, 'z': 72002}]
       [refusal] first recovery later events at same x/z as 111031 (x=-3 z=-4): [{'id': 111044, 'seq': 106541, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -63, 'z': -4}]
       [refusal] first recovery later events at same x/z as 111129 (x=-2 z=-8): []
       [refusal] first recovery later events at same x/z as 111315 (x=1 z=-4): [{'id': 111464, 'seq': 106961, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -60, 'z': -4}]
       [refusal] first recovery later events at same x/z as 111316 (x=2 z=-1): [{'id': 111574, 'seq': 107071, 'category': 3, 'action': 3, 'reverted': 0, 'cause': 'pickup', 'actor': 'TestBotB', 'y': -62, 'z': -1}]
       [refusal] first recovery later events at same x/z as 111372 (x=4 z=9): []
       [refusal] first recovery later events at same x/z as 111460 (x=0 z=-4): []
       [refusal] first recovery later events at same x/z as 111487 (x=5 z=-4): [{'id': 111493, 'seq': 106990, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -63, 'z': -4}]
       [refusal] first recovery later events at same x/z as 111488 (x=6 z=-3): []
       [refusal] first recovery later events at same x/z as 111490 (x=4 z=-2): []
       [refusal] first recovery later events at same x/z as 111491 (x=6 z=-2): []
       [refusal] first recovery later events at same x/z as 111571 (x=3 z=-1): [{'id': 111572, 'seq': 107069, 'category': 3, 'action': 3, 'reverted': 0, 'cause': 'pickup', 'actor': 'TestBotB', 'y': -62, 'z': -1}, {'id': 111578, 'seq': 107075, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -63, 'z': -1}]
       [refusal] first recovery later events at same x/z as 111572 (x=3 z=-1): [{'id': 111578, 'seq': 107075, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -63, 'z': -1}]
       [refusal] first recovery later events at same x/z as 111573 (x=4 z=-1): []
       [refusal] first recovery later events at same x/z as 111574 (x=2 z=-1): []
       [refusal] first recovery later events at same x/z as 111586 (x=6 z=-4): []
       [refusal] first recovery later events at same x/z as 111653 (x=-4 z=-10): []
       [refusal] first recovery later events at same x/z as 111750 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 4.5, 'y': -60, 'z': -8.5} deaths=44 lastDeath={'atMs': 1797085295599, 'pos': {'x': 71996.06782128428, 'y': -60, 'z': 72006.49149254018}}
[FAIL] T56-unsupported-recovery-is-refused (74864ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48126ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 289.8s (engine=mysql)
  [deterministic] 1/1 passed, 0 failed, 0 not run
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:49:40 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:49:42 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1924ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:49:48 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:49:49 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@60d478ca]
[13:49:49 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:49:49 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:49:49 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:49:56 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:49:56 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[13:49:56 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:49:56 INFO]: [Chronicle] WorldEdit integration attached.
[13:49:56 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 627ms (backend=mysql, server-id=server-1, locale=en_US)
[13:52:22 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:52:25 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:53:55] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:07:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:07:40] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[14:08:00] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[14:09:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:09:28] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[14:26:05] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:26:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:26:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:26:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:26:25] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:26:29] [RCON Client /127.0.0.1 #847/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:25:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:26:28] [Server thread/INFO]: TestBot lost connection: Server closed
[14:26:28] [Server thread/INFO]: TestBotB lost connection: Server closed
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:50:28] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 13:49 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11788ms)
[PASS] T02-block-break-capture (8898ms)
[PASS] T03-blockstate-fidelity (3344ms)
[PASS] T04-rollback-basic (9445ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10195ms)
[PASS] T52-conflict-skip-is-reported (16895ms)
[PASS] T08-container-transactions (6292ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15959ms)
[PASS] T11-sign-text (3503ms)
[PASS] T12-multiblock-door (3460ms)
[PASS] T13-integrity-verify (3055ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3307ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4192ms)
[PASS] T22-worldedit-integration (16928ms)
[PASS] T24-hash-chain-tamper-detection (9561ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6057ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (56634ms)
[PASS] T29-recovery-after-crash (9776ms)
[PASS] T32-undo-inventory-owner-not-requester (21734ms)
[PASS] T31-version-subcommand (72ms)
[PASS] T30-multiblock-partner-capture (15011ms)
[PASS] T57-interaction-ack-is-authoritative (24964ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (79951ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57505ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35754ms)
[PASS] T36-concurrent-actors-attribution (32452ms)
[FAIL] T37-perf-counters-reconcile (86ms)
[PASS] T38-shutdown-under-load-durability (57762ms)
[PASS] T39-db-unavailable-spill-and-replay (155355ms)
[PASS] T40-worker-exception-spill-and-replay (79556ms)
[PASS] T41-disk-full-fails-visibly (82355ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86501ms)
[PASS] T49-resume-after-crash (93576ms)
[PASS] T50-resume-idempotent (17101ms)
[PASS] T51-resume-refuses-conflict (88301ms)
[PASS] T53-unloaded-chunks-during-operation (78770ms)
[PASS] T54-concurrent-rollback-requests (54045ms)
[PASS] T55-api-flood-backpressure (139392ms)
[FAIL] T56-unsupported-recovery-is-refused (74838ms)
[FAIL] T59-nonfinite-movement-never-teleported (127514ms)
retrying failed tests: T37 T56 T58 T59
[FAIL] T58-dig-after-teleport-is-acknowledged (166283ms)
[PASS] T37-perf-counters-reconcile (556ms)
[FAIL] T56-unsupported-recovery-is-refused (74864ms)
[PASS] T59-nonfinite-movement-never-teleported (48126ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
