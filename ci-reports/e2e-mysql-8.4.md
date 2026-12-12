## Provenance

```
commit=fe4fac7d490a562408dded9b1710345c163184f9
run_id=48996621217
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T17:16:34Z
```
# Database end-to-end world evidence

Run: 48996621217  Commit: fe4fac7d490a562408dded9b1710345c163184f9
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6374ms)
[PASS] T02-block-break-capture (2581ms)
[PASS] T03-blockstate-fidelity (3328ms)
[PASS] T04-rollback-basic (9407ms)
[PASS] T05-restore-basic (6520ms)
[PASS] T07-conflict-skip-policy (10126ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16814ms)
[PASS] T08-container-transactions (6199ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15920ms)
[PASS] T11-sign-text (3932ms)
[PASS] T12-multiblock-door (3407ms)
[PASS] T13-integrity-verify (3042ms)
[PASS] T14-checkpoint-roundtrip (15891ms)
[PASS] T15-permission-separation (3261ms)
[PASS] T16-dashboard-security (18ms)
[PASS] T17-i18n-completeness (21ms)
[PASS] T18-italian-locale-live (3569ms)
[PASS] T19-inventory-restore (2143ms)
[PASS] T21-multi-click-no-double-count (4151ms)
[PASS] T22-worldedit-integration (16888ms)
[PASS] T24-hash-chain-tamper-detection (9506ms)
[PASS] T25-overwrite-permission-gate (3758ms)
[PASS] T26-purge-safety (6043ms)
[PASS] T27-unbounded-query-refusal (2018ms)
[PASS] T28-crash-recovery (51105ms)
[PASS] T29-recovery-after-crash (9636ms)
[PASS] T32-undo-inventory-owner-not-requester (21450ms)
[PASS] T31-version-subcommand (53ms)
[PASS] T30-multiblock-partner-capture (14943ms)
[FAIL] T57-interaction-ack-is-authoritative (39247ms)
       the client must hold the control block before the rejected dig
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (86262ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 165, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': 'air', 'client_error': 'no server block_change packet', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797092674884, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092681856, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092698096, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092727915, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092728517, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092737182, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092737882, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797092750257, 'packet': 'position', 'x': 388.335, 'y': -60, 'z': 404.579, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092750308, 'packet': 'position', 'x': 388.329, 'y': -60, 'z': 404.584, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092750357, 'packet': 'position', 'x': 388.325, 'y': -60, 'z': 404.584, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092751360, 'packet': 'position', 'x': 388.325, 'y': -60, 'z': 404.584, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092751510, 'packet': 'position', 'x': 388.002, 'y': -59.639, 'z': 404.819, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751560, 'packet': 'position', 'x': 387.825, 'y': -59.364, 'z': 404.948, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751610, 'packet': 'position', 'x': 387.664, 'y': -59.173, 'z': 405.065, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751660, 'packet': 'position', 'x': 387.518, 'y': -59.064, 'z': 405.171, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751710, 'packet': 'position', 'x': 387.385, 'y': -59.035, 'z': 405.268, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751760, 'packet': 'position', 'x': 387.264, 'y': -59.086, 'z': 405.356, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751810, 'packet': 'position', 'x': 387.154, 'y': -59.214, 'z': 405.436, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751860, 'packet': 'position', 'x': 387.054, 'y': -59.418, 'z': 405.509, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751911, 'packet': 'position', 'x': 386.962, 'y': -59.696, 'z': 405.575, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092751961, 'packet': 'position', 'x': 386.879, 'y': -60, 'z': 405.636, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092752011, 'packet': 'position', 'x': 386.804, 'y': -60, 'z': 405.691, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092752062, 'packet': 'position', 'x': 386.762, 'y': -60, 'z': 405.721, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092752111, 'packet': 'position', 'x': 386.74, 'y': -60, 'z': 405.737, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092752161, 'packet': 'position', 'x': 386.728, 'y': -60, 'z': 405.746, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092752211, 'packet': 'position', 'x': 386.721, 'y': -60, 'z': 405.751, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092752262, 'packet': 'position', 'x': 386.717, 'y': -60, 'z': 405.751, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092753264, 'packet': 'position', 'x': 386.717, 'y': -60, 'z': 405.751, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092753665, 'packet': 'position', 'x': 386.396, 'y': -59.639, 'z': 405.989, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092753715, 'packet': 'position', 'x': 386.22, 'y': -59.364, 'z': 406.118, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092753765, 'packet': 'position', 'x': 386.06, 'y': -59.173, 'z': 406.237, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797092753815, 'packet': 'position', 'x': 385.915, 'y': -59.064, 'z': 406.344, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}], 'teleports': [{'atMs': 1797092727758, 'dir': 'in', 'teleportId': 160, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092727758, 'dir': 'out', 'confirmId': 160}, {'atMs': 1797092727759, 'dir': 'in', 'teleportId': 161, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092727759, 'dir': 'out', 'confirmId': 161}, {'atMs': 1797092727759, 'dir': 'in', 'teleportId': 162, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092727759, 'dir': 'out', 'confirmId': 162}, {'atMs': 1797092727759, 'dir': 'in', 'teleportId': 163, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092727759, 'dir': 'out', 'confirmId': 163}, {'atMs': 1797092727759, 'dir': 'in', 'teleportId': 164, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092727759, 'dir': 'out', 'confirmId': 164}, {'atMs': 1797092727759, 'dir': 'in', 'teleportId': 165, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092727759, 'dir': 'out', 'confirmId': 165}, {'atMs': 1797092727759, 'dir': 'in', 'teleportId': 166, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092727759, 'dir': 'out', 'confirmId': 166}, {'atMs': 1797092728431, 'dir': 'in', 'teleportId': 167, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092728431, 'dir': 'out', 'confirmId': 167}, {'atMs': 1797092737112, 'dir': 'in', 'teleportId': 168, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092737112, 'dir': 'out', 'confirmId': 168}, {'atMs': 1797092737807, 'dir': 'in', 'teleportId': 169, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092737807, 'dir': 'out', 'confirmId': 169}], 'client_now': {'x': 381.9222037074657, 'y': -60, 'z': 409.2908310985692, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797092777159, 'dir': 'out', 'confirmId': 488}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56893ms)
[PASS] T34-payload-format-coexistence (24ms)
[PASS] T35-burst-no-loss-and-ordering (35608ms)
[PASS] T36-concurrent-actors-attribution (32312ms)
[PASS] T37-perf-counters-reconcile (486ms)
       queue depth at stop=0 peak=3441 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (53220ms)
[PASS] T39-db-unavailable-spill-and-replay (150748ms)
[PASS] T40-worker-exception-spill-and-replay (75402ms)
[PASS] T41-disk-full-fails-visibly (77997ms)
[PASS] T42-sequence-monotonic-across-spill-replay (79960ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', 'TestBot was slain by Zombie', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBot was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (79083ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17075ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #16 ROLLBACK PENDING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (78773ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76686ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (49981ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4540 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4540 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4540 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.6s; peak=4540 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.553 us/event over 22083 samples
[PASS] T55-api-flood-backpressure (138809ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110347, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5555 seq=5555 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110346 seq=105843 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #110347 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 110347, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 0.33383616718637676, 'y': -60, 'z': 2.6450815477280423} deaths=21
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 4 other skips', '[Chronicle]   item: 4', '[Chronicle] #105015 TestBotB item/add  -> minecraft:string @ world 8,-61,5 UNSUPPORTED category item is not reversible', '[Chronicle] #100181 TestBotB item/add  -> minecraft:dirt @ world -4,-62,-4 UNSUPPORTED category item is not reversible', '[Chronicle] #100095 TestBotB item/add  -> minecraft:string @ world 8,-62,4 UNSUPPORTED category item is not reversible', '[Chronicle] #100078 TestBotB item/add  -> minecraft:dirt @ world 10,-62,2 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBotB was slain by Spider', 'TestBot was slain by Zombie']
       [refusal] repeat recovery selected records: [{'id': 110347, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 6.727560008671588, 'y': -61, 'z': -4.515125031748027} deaths=25
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 300}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 60 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=68 skipped=64 plan=132
[PASS] T56-unsupported-recovery-is-refused (75193ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 4.5, 'y': -60, 'z': 8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797093913967, 'dir': 'in', 'teleportId': 1293, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093913967, 'dir': 'out', 'confirmId': 1293}, {'atMs': 1797093922709, 'dir': 'in', 'teleportId': 1294, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093922709, 'dir': 'out', 'confirmId': 1294}, {'atMs': 1797093928398, 'dir': 'in', 'teleportId': 1295, 'x': 4.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093928398, 'dir': 'out', 'confirmId': 1295}]
            last moves: [{'atMs': 1797093933923, 'packet': 'position', 'x': 4.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797093934924, 'packet': 'position', 'x': 4.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797093935926, 'packet': 'position', 'x': 4.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797093936926, 'packet': 'position', 'x': 4.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797093937928, 'packet': 'position', 'x': 4.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797093955042, 'dir': 'out', 'confirmId': 1611}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (80272ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
51/54 passed, 3 failed, 0 not run in 1536.2s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T58-dig-after-teleport-is-acknowledged T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
retrying failed tests: T57 T58 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24891ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (46898ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4790}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': -1.5, 'y': -60, 'z': 0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797094007638, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094016346, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094017047, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094025720, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094026421, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094035053, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094035754, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094044572, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094053290, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094060647, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797094044486, 'dir': 'in', 'teleportId': 1648, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797094044486, 'dir': 'out', 'confirmId': 1648}, {'atMs': 1797094053204, 'dir': 'in', 'teleportId': 1649, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797094053204, 'dir': 'out', 'confirmId': 1649}, {'atMs': 1797094059052, 'dir': 'in', 'teleportId': 1650, 'x': -1.5, 'y': -60, 'z': 0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797094059052, 'dir': 'out', 'confirmId': 1650}]
            last moves: [{'atMs': 1797094064600, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797094065600, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797094066602, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797094067602, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797094068603, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797094092492, 'dir': 'out', 'confirmId': 2013}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (65551ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
2/3 passed, 1 failed, 0 not run in 137.3s (engine=mysql)
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[16:19:58 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:19:59 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1381ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:20:03 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:20:05 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@5928f059]
[16:20:05 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:20:05 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:20:05 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:20:09 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:20:10 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[16:20:10 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[16:20:10 INFO]: [Chronicle] WorldEdit integration attached.
[16:20:10 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 507ms (backend=mysql, server-id=server-1, locale=en_US)
[16:22:23 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:22:25 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:23:50] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:37:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:37:15] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[16:37:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[16:38:38] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:38:54] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:52:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:52:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:52:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:52:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:52:18] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:52:19] [RCON Client /127.0.0.1 #688/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
```


## Server-side disconnects and movement diagnostics

```
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:33] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:52:18] [Server thread/INFO]: TestBot lost connection: Server closed
[16:52:18] [Server thread/INFO]: TestBotB lost connection: Server closed
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:06] [Server thread/WARN]: TestBot moved too quickly! 410.0,41.0,602.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:16:08] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 16:19 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6374ms)
[PASS] T02-block-break-capture (2581ms)
[PASS] T03-blockstate-fidelity (3328ms)
[PASS] T04-rollback-basic (9407ms)
[PASS] T05-restore-basic (6520ms)
[PASS] T07-conflict-skip-policy (10126ms)
[PASS] T52-conflict-skip-is-reported (16814ms)
[PASS] T08-container-transactions (6199ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15920ms)
[PASS] T11-sign-text (3932ms)
[PASS] T12-multiblock-door (3407ms)
[PASS] T13-integrity-verify (3042ms)
[PASS] T14-checkpoint-roundtrip (15891ms)
[PASS] T15-permission-separation (3261ms)
[PASS] T16-dashboard-security (18ms)
[PASS] T17-i18n-completeness (21ms)
[PASS] T18-italian-locale-live (3569ms)
[PASS] T19-inventory-restore (2143ms)
[PASS] T21-multi-click-no-double-count (4151ms)
[PASS] T22-worldedit-integration (16888ms)
[PASS] T24-hash-chain-tamper-detection (9506ms)
[PASS] T25-overwrite-permission-gate (3758ms)
[PASS] T26-purge-safety (6043ms)
[PASS] T27-unbounded-query-refusal (2018ms)
[PASS] T28-crash-recovery (51105ms)
[PASS] T29-recovery-after-crash (9636ms)
[PASS] T32-undo-inventory-owner-not-requester (21450ms)
[PASS] T31-version-subcommand (53ms)
[PASS] T30-multiblock-partner-capture (14943ms)
[FAIL] T57-interaction-ack-is-authoritative (39247ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (86262ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56893ms)
[PASS] T34-payload-format-coexistence (24ms)
[PASS] T35-burst-no-loss-and-ordering (35608ms)
[PASS] T36-concurrent-actors-attribution (32312ms)
[PASS] T37-perf-counters-reconcile (486ms)
[PASS] T38-shutdown-under-load-durability (53220ms)
[PASS] T39-db-unavailable-spill-and-replay (150748ms)
[PASS] T40-worker-exception-spill-and-replay (75402ms)
[PASS] T41-disk-full-fails-visibly (77997ms)
[PASS] T42-sequence-monotonic-across-spill-replay (79960ms)
[PASS] T49-resume-after-crash (79083ms)
[PASS] T50-resume-idempotent (17075ms)
[PASS] T51-resume-refuses-conflict (78773ms)
[PASS] T53-unloaded-chunks-during-operation (76686ms)
[PASS] T54-concurrent-rollback-requests (49981ms)
[PASS] T55-api-flood-backpressure (138809ms)
[PASS] T56-unsupported-recovery-is-refused (75193ms)
[FAIL] T59-nonfinite-movement-never-teleported (80272ms)
retrying failed tests: T57 T58 T59
[PASS] T57-interaction-ack-is-authoritative (24891ms)
[PASS] T58-dig-after-teleport-is-acknowledged (46898ms)
[FAIL] T59-nonfinite-movement-never-teleported (65551ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 67,
  "failed": [
    "T56-unsupported-recovery-is-refused#run1",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
