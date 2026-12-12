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
generated_at=2026-12-12T17:22:06Z
```
# Database end-to-end world evidence

Run: 48996621217  Commit: fe4fac7d490a562408dded9b1710345c163184f9
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5446ms)
[PASS] T02-block-break-capture (2609ms)
[PASS] T03-blockstate-fidelity (3357ms)
[PASS] T04-rollback-basic (9452ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10164ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16926ms)
[PASS] T08-container-transactions (6254ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15926ms)
[PASS] T11-sign-text (3509ms)
[PASS] T12-multiblock-door (3440ms)
[PASS] T13-integrity-verify (3052ms)
[PASS] T14-checkpoint-roundtrip (15916ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3583ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (4176ms)
[PASS] T22-worldedit-integration (18684ms)
[PASS] T24-hash-chain-tamper-detection (9523ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6306ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (56406ms)
[PASS] T29-recovery-after-crash (9731ms)
[PASS] T32-undo-inventory-owner-not-requester (21506ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (15065ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24941ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47201ms)
       [interaction] T33 minecraft:dispenser@348,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 2.9266244919381803, 'y': -59.364114994645114, 'z': 0.845094364636791, 'onGround': False, 'velocity': {'x': -0.19843346250000002, 'y': 0.19123230896968849, 'z': 0.010558275000000002}}
            teleport handshake: [{'atMs': 1797092794225, 'dir': 'in', 'teleportId': 112, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092794225, 'dir': 'out', 'confirmId': 112}, {'atMs': 1797092798660, 'dir': 'in', 'teleportId': 113, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092798660, 'dir': 'out', 'confirmId': 113}, {'atMs': 1797092803991, 'dir': 'in', 'teleportId': 114, 'x': 9.5, 'y': -60, 'z': 0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092803991, 'dir': 'out', 'confirmId': 114}]
            last moves: [{'atMs': 1797092813494, 'packet': 'position', 'x': 3.557, 'y': -60, 'z': 0.812, 'onGround': True, 'finite': True, 'dx': -0.015, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797092813544, 'packet': 'position', 'x': 3.549, 'y': -60, 'z': 0.812, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092813595, 'packet': 'position', 'x': 3.544, 'y': -60, 'z': 0.812, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797092814045, 'packet': 'position', 'x': 3.145, 'y': -59.639, 'z': 0.833, 'onGround': False, 'finite': True, 'dx': -0.399, 'dy': 0.361, 'dz': 0.021, 'gapMs': 450}, {'atMs': 1797092814096, 'packet': 'position', 'x': 2.927, 'y': -59.364, 'z': 0.845, 'onGround': False, 'finite': True, 'dx': -0.218, 'dy': 0.275, 'dz': 0.012, 'gapMs': 51}]
         #2 client_ok=False server_ack=False signal=no server block_change packet before=dispenser observed=dispenser server_removed=True err=no server block_change packet
            grounded(server)=True onGround(client)=True computedDigMs=17500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 17501}]
            clientPos={'x': 348.5, 'y': -59, 'z': 322.5} now={'x': 348.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797092783795, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092788306, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092792817, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092794319, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092798726, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092805588, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092827564, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797092831522, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797092831222, 'dir': 'in', 'teleportId': 137, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092831222, 'dir': 'out', 'confirmId': 137}, {'atMs': 1797092831222, 'dir': 'in', 'teleportId': 138, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092831222, 'dir': 'out', 'confirmId': 138}, {'atMs': 1797092831223, 'dir': 'in', 'teleportId': 139, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092831223, 'dir': 'out', 'confirmId': 139}]
            last moves: [{'atMs': 1797092845195, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092846195, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092847195, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092848197, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797092849197, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (89859ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35736ms)
[PASS] T36-concurrent-actors-attribution (32404ms)
[PASS] T37-perf-counters-reconcile (501ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55550ms)
[PASS] T39-db-unavailable-spill-and-replay (154906ms)
[PASS] T40-worker-exception-spill-and-replay (79731ms)
[PASS] T41-disk-full-fails-visibly (80590ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84259ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=768 pending=26880
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 768)
[PASS] T49-resume-after-crash (87769ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17077ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (86122ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75828ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50172ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4309 overflow=0 in_flight=0
       [we] region holds 4607 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4607', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4398 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4606 overflow=0 in_flight=0
       [flood] 13824 blocks in 181.8s; peak=4606 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (182990ms)
       T55 flood round 2: every acknowledged block must be durable: expected 4608, got 4609
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110443, 3, 12), (110446, 3, 1), (110519, 3, 2), (110522, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5375 seq=5375 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110521 seq=106340 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #110522 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110443, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110446, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110519, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110522, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 9.5, 'y': -60, 'z': -0.5} deaths=20
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0, 0, 0, 0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 3 other skips', '[Chronicle]   item: 3', '[Chronicle] #110519 TestBotB item/add  -> minecraft:dirt @ world -2,-63,-3 UNSUPPORTED category item is not reversible', '[Chronicle] #110446 TestBotB item/add  -> minecraft:rotten_flesh @ world -4,-62,-3 UNSUPPORTED category item is not reversible', '[Chronicle] #110443 TestBotB item/add  -> minecraft:dirt @ world 6,-62,16 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBotB was slain by Zombie']
       [refusal] repeat recovery selected records: [{'id': 110443, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110446, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110519, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110522, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': -9.5, 'y': -60, 'z': -4.5} deaths=22
       [t56] after the repeat: dropped_entities=1 inventory_records=4 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 300}
       [refusal] offline reply: [Chronicle] Planning rollback...
[FAIL] T56-unsupported-recovery-is-refused (67910ms)
       an offline owner's recovery must never write the administrator's inventory: expected [('dirt', 12)], got []
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6807}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': -6.7, 'y': -63, 'z': 0.7000000000000001, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797093963398, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797093978891, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797093986355, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797093995126, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094004453, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797093986261, 'dir': 'in', 'teleportId': 509, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093986261, 'dir': 'out', 'confirmId': 509}, {'atMs': 1797093995038, 'dir': 'in', 'teleportId': 510, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093995038, 'dir': 'out', 'confirmId': 510}, {'atMs': 1797094002899, 'dir': 'in', 'teleportId': 511, 'x': -5.5, 'y': -63, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797094002899, 'dir': 'out', 'confirmId': 511}]
            last moves: [{'atMs': 1797094010864, 'packet': 'position', 'x': -6.276, 'y': -62.396, 'z': 0.42, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797094010914, 'packet': 'position', 'x': -6.314, 'y': -62.447, 'z': 0.42, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797094010964, 'packet': 'position', 'x': -6.348, 'y': -62.575, 'z': 0.42, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797094011015, 'packet': 'position', 'x': -6.38, 'y': -62.779, 'z': 0.42, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797094011064, 'packet': 'position', 'x': -6.408, 'y': -63, 'z': 0.42, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7196}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': -3.5, 'y': -63, 'z': -2.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797094034818, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797094044389, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797094034541, 'dir': 'in', 'teleportId': 817, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797094034541, 'dir': 'out', 'confirmId': 817}, {'atMs': 1797094034541, 'dir': 'in', 'teleportId': 818, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797094034541, 'dir': 'out', 'confirmId': 818}, {'atMs': 1797094042812, 'dir': 'in', 'teleportId': 819, 'x': 9.5, 'y': -60, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797094042812, 'dir': 'out', 'confirmId': 819}]
            last moves: [{'atMs': 1797094047747, 'packet': 'position', 'x': 8.823, 'y': -60, 'z': -4.765, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797094047798, 'packet': 'position', 'x': 8.823, 'y': -60, 'z': -4.758, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797094047848, 'packet': 'position', 'x': 8.823, 'y': -60, 'z': -4.754, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797094048847, 'packet': 'position', 'x': 8.823, 'y': -60, 'z': -4.754, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797094049849, 'packet': 'position', 'x': 8.823, 'y': -60, 'z': -4.754, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #3 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797094074090, 'dir': 'out', 'confirmId': 1565}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (129614ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1642.1s (engine=mysql)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T55-api-flood-backpressure
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T55 T56 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4606 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4606 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4606 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=4606 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.467 us/event over 37063 samples
[PASS] T55-api-flood-backpressure (139319ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 64, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(125543, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 4
         id=5375 seq=5375 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110521 seq=106340 action=remove amount=-4 slot=0 reverted=0 journal=[{'op': 21, 'applied': 0}] claim=[]
         id=110530 seq=106349 action=remove amount=-4 slot=0 reverted=0 journal=[{'op': 21, 'applied': 0}] claim=[]
         id=125542 seq=121361 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=21 ROLLBACK COMPLETED applied=0 skipped=2 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] #125543 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] #110531 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 125543, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=31
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #125543 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 125543, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 2.5, 'y': -60, 'z': 1.5} deaths=32
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 80, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 43 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=23 applied=40 skipped=89 plan=129
[PASS] T56-unsupported-recovery-is-refused (85106ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48039ms)
------------------------------------------------------------------------
4/4 passed, 0 failed, 0 not run in 272.5s (engine=mysql)
  [deterministic] 1/1 passed, 0 failed, 0 not run
  [real-client] 2/2 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[16:20:07 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:20:09 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1818ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:20:14 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:20:16 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@5c7945e5]
[16:20:16 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:20:16 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:20:16 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:20:22 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:20:22 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[16:20:22 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[16:20:22 INFO]: [Chronicle] WorldEdit integration attached.
[16:20:22 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 620ms (backend=mysql, server-id=server-1, locale=en_US)
[16:22:35 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:22:37 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:24:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:37:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:37:41] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[16:38:01] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[16:39:11] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:39:27] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[16:56:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:56:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:56:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:56:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:56:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:56:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
```


## Server-side disconnects and movement diagnostics

```
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:55:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:56:28] [Server thread/INFO]: TestBot lost connection: Server closed
[16:56:28] [Server thread/INFO]: TestBotB lost connection: Server closed
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
[17:21:57] [Server thread/WARN]: TestBot moved too quickly! 400.0,2.0,405.0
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
[PASS] T01-block-place-capture (5446ms)
[PASS] T02-block-break-capture (2609ms)
[PASS] T03-blockstate-fidelity (3357ms)
[PASS] T04-rollback-basic (9452ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10164ms)
[PASS] T52-conflict-skip-is-reported (16926ms)
[PASS] T08-container-transactions (6254ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15926ms)
[PASS] T11-sign-text (3509ms)
[PASS] T12-multiblock-door (3440ms)
[PASS] T13-integrity-verify (3052ms)
[PASS] T14-checkpoint-roundtrip (15916ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3583ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (4176ms)
[PASS] T22-worldedit-integration (18684ms)
[PASS] T24-hash-chain-tamper-detection (9523ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6306ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (56406ms)
[PASS] T29-recovery-after-crash (9731ms)
[PASS] T32-undo-inventory-owner-not-requester (21506ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (15065ms)
[PASS] T57-interaction-ack-is-authoritative (24941ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47201ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (89859ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35736ms)
[PASS] T36-concurrent-actors-attribution (32404ms)
[PASS] T37-perf-counters-reconcile (501ms)
[PASS] T38-shutdown-under-load-durability (55550ms)
[PASS] T39-db-unavailable-spill-and-replay (154906ms)
[PASS] T40-worker-exception-spill-and-replay (79731ms)
[PASS] T41-disk-full-fails-visibly (80590ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84259ms)
[PASS] T49-resume-after-crash (87769ms)
[PASS] T50-resume-idempotent (17077ms)
[PASS] T51-resume-refuses-conflict (86122ms)
[PASS] T53-unloaded-chunks-during-operation (75828ms)
[PASS] T54-concurrent-rollback-requests (50172ms)
[FAIL] T55-api-flood-backpressure (182990ms)
[FAIL] T56-unsupported-recovery-is-refused (67910ms)
[FAIL] T59-nonfinite-movement-never-teleported (129614ms)
retrying failed tests: T55 T56 T59
[PASS] T55-api-flood-backpressure (139319ms)
[PASS] T56-unsupported-recovery-is-refused (85106ms)
[PASS] T59-nonfinite-movement-never-teleported (48039ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 69,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run2",
    "T58-dig-after-teleport-is-acknowledged#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
