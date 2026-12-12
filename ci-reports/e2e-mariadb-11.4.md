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
generated_at=2026-12-12T15:37:05Z
```
# Database end-to-end world evidence

Run: 48986621101  Commit: e9356faf758d3ded69d219c2bd75753f9c89200d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5349ms)
[PASS] T02-block-break-capture (2619ms)
[PASS] T03-blockstate-fidelity (3342ms)
[PASS] T04-rollback-basic (9451ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10150ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17182ms)
[PASS] T08-container-transactions (6528ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (16172ms)
[PASS] T11-sign-text (3500ms)
[PASS] T12-multiblock-door (3456ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4173ms)
[PASS] T22-worldedit-integration (18920ms)
[PASS] T24-hash-chain-tamper-detection (9504ms)
[PASS] T25-overwrite-permission-gate (3769ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55948ms)
[PASS] T29-recovery-after-crash (14838ms)
[FAIL] T32-undo-inventory-owner-not-requester (21506ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (64ms)
[PASS] T30-multiblock-partner-capture (14778ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24941ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47251ms)
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797086776271, 'dir': 'in', 'teleportId': 65, 'x': 340.5, 'y': -59, 'z': 324.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086776271, 'dir': 'out', 'confirmId': 65}, {'atMs': 1797086779556, 'dir': 'in', 'teleportId': 66, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086779556, 'dir': 'out', 'confirmId': 66}, {'atMs': 1797086784010, 'dir': 'in', 'teleportId': 67, 'x': 7.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086784010, 'dir': 'out', 'confirmId': 67}]
            last moves: [{'atMs': 1797086790524, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797086791525, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086792526, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797086793530, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797086794532, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_stairs observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 2999}]
            clientPos={'x': 340.5, 'y': -59, 'z': 322.5} now={'x': 340.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797086812099, 'dir': 'out', 'confirmId': 85}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (89751ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (35675ms)
[PASS] T36-concurrent-actors-attribution (32407ms)
[PASS] T37-perf-counters-reconcile (501ms)
       queue depth at stop=0 peak=3301 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55431ms)
[PASS] T39-db-unavailable-spill-and-replay (155122ms)
[PASS] T40-worker-exception-spill-and-replay (77395ms)
[PASS] T41-disk-full-fails-visibly (80410ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82003ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', 'TestBot was slain by Zombie', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBotB was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (85951ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was blown up by Creeper']
[PASS] T50-resume-idempotent (17071ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', 'TestBotB was slain by Zombie']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (81584ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75770ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50594ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4375 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4375 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4558 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=4558 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.667 us/event over 21622 samples
[PASS] T55-api-flood-backpressure (138989ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(105865, 3, 16), (110829, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5596 seq=5596 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110828 seq=106321 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #110829 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was blown up by Creeper']
       [refusal] first recovery selected records: [{'id': 105865, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110829, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 105865 (x=6 z=9): []
       [refusal] first recovery later events at same x/z as 110829 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 4.5, 'y': -62, 'z': 9.5} deaths=19 lastDeath={'atMs': 1797087872674, 'pos': {'x': 3.7, 'y': -62, 'z': -0.3951021425989583}}
[FAIL] T56-unsupported-recovery-is-refused (74172ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=False first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3299}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 1.0627173799005423, 'y': -60, 'z': 4.365945871951752, 'onGround': True, 'velocity': {'x': 0.0403829358089512, 'y': -0.0784000015258789, 'z': 0.062143871524342385}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797087931054, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797087945669, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797087930957, 'dir': 'in', 'teleportId': 767, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797087930957, 'dir': 'out', 'confirmId': 767}, {'atMs': 1797087939723, 'dir': 'in', 'teleportId': 768, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797087939723, 'dir': 'out', 'confirmId': 768}, {'atMs': 1797087944076, 'dir': 'in', 'teleportId': 769, 'x': -5.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797087944077, 'dir': 'out', 'confirmId': 769}]
            last moves: [{'atMs': 1797087955530, 'packet': 'position', 'x': -0.585, 'y': -59.725, 'z': -12.476, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797087955579, 'packet': 'position', 'x': -0.639, 'y': -59.534, 'z': -12.595, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797087955630, 'packet': 'position', 'x': -0.688, 'y': -59.425, 'z': -12.702, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797087955680, 'packet': 'position', 'x': -0.732, 'y': -59.396, 'z': -12.8, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797087955730, 'packet': 'position', 'x': -0.773, 'y': -59.447, 'z': -12.889, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -3.81066286986065, 'y': -60, 'z': -5.710391061649649, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797087979195, 'dir': 'in', 'teleportId': 864, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797087979195, 'dir': 'out', 'confirmId': 864}, {'atMs': 1797087979524, 'dir': 'in', 'teleportId': 865, 'x': -5.5, 'y': -60, 'z': 0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797087979524, 'dir': 'out', 'confirmId': 865}, {'atMs': 1797087986676, 'dir': 'in', 'teleportId': 866, 'x': -4.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797087986676, 'dir': 'out', 'confirmId': 866}]
            last moves: [{'atMs': 1797087994166, 'packet': 'position', 'x': -3.841, 'y': -60, 'z': -5.65, 'onGround': True, 'finite': True, 'dx': 0.03, 'dy': 0, 'dz': -0.056, 'gapMs': 50}, {'atMs': 1797087994216, 'packet': 'position', 'x': -3.825, 'y': -60, 'z': -5.68, 'onGround': True, 'finite': True, 'dx': 0.016, 'dy': 0, 'dz': -0.03, 'gapMs': 50}, {'atMs': 1797087994266, 'packet': 'position', 'x': -3.816, 'y': -60, 'z': -5.696, 'onGround': True, 'finite': True, 'dx': 0.009, 'dy': 0, 'dz': -0.016, 'gapMs': 50}, {'atMs': 1797087994316, 'packet': 'position', 'x': -3.811, 'y': -60, 'z': -5.705, 'onGround': True, 'finite': True, 'dx': 0.005, 'dy': 0, 'dz': -0.009, 'gapMs': 50}, {'atMs': 1797087994367, 'packet': 'position', 'x': -3.811, 'y': -60, 'z': -5.71, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.005, 'gapMs': 51}]
         #3 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 3.5, 'y': -63, 'z': 10.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797088011769, 'dir': 'in', 'teleportId': 1446, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088011769, 'dir': 'out', 'confirmId': 1446}, {'atMs': 1797088012073, 'dir': 'in', 'teleportId': 1447, 'x': -7.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088012073, 'dir': 'out', 'confirmId': 1447}, {'atMs': 1797088023830, 'dir': 'in', 'teleportId': 1448, 'x': 3.5, 'y': -63, 'z': 10.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088023830, 'dir': 'out', 'confirmId': 1448}]
            last moves: [{'atMs': 1797088023670, 'packet': 'position', 'x': 1.378, 'y': -60, 'z': 1.299, 'onGround': True, 'finite': True, 'dx': 0.003, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797088025329, 'packet': 'position_look', 'x': 3.5, 'y': -63, 'z': 10.5, 'onGround': False, 'finite': True, 'dx': 2.122, 'dy': -3, 'dz': 9.201, 'gapMs': 1659}, {'atMs': 1797088025374, 'packet': 'position', 'x': 3.5, 'y': -63, 'z': 10.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 45}, {'atMs': 1797088025424, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797088026376, 'packet': 'position', 'x': 3.5, 'y': -63, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 952}]
         #4 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -1.5, 'y': -60, 'z': 8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797088044268, 'dir': 'in', 'teleportId': 1900, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088044268, 'dir': 'out', 'confirmId': 1900}, {'atMs': 1797088044270, 'dir': 'in', 'teleportId': 1901, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088044270, 'dir': 'out', 'confirmId': 1901}, {'atMs': 1797088044573, 'dir': 'in', 'teleportId': 1902, 'x': -1.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088044573, 'dir': 'out', 'confirmId': 1902}]
            last moves: [{'atMs': 1797088055117, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797088056119, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797088057120, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088058120, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797088059121, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (181863ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1650.8s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T32-undo-inventory-owner-not-requester T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T32 T56 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T32-undo-inventory-owner-not-requester (21581ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 52, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110829, 4, -4), (110967, 3, 1), (110968, 3, 1), (111058, 3, 1), (111181, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 4
         id=5596 seq=5596 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110828 seq=106321 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111173 seq=106666 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}, {'op': 22, 'applied': 1}] claim=[]
         id=111180 seq=106673 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=22 UNDO COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] #111181 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] #110829 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110829, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 110967, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110968, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111058, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111181, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 110829 (x=72000 z=72002): [{'id': 111180, 'seq': 106673, 'category': 2, 'action': 4, 'reverted': 0, 'cause': 'click:left', 'actor': 'TestBotB', 'y': -59, 'z': 72002}, {'id': 111181, 'seq': 106674, 'category': 3, 'action': 4, 'reverted': 0, 'cause': 'drop', 'actor': 'TestBotB', 'y': -58, 'z': 72002}]
       [refusal] first recovery later events at same x/z as 110967 (x=3 z=9): [{'id': 111000, 'seq': 106493, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -63, 'z': 9}]
       [refusal] first recovery later events at same x/z as 110968 (x=5 z=11): [{'id': 110970, 'seq': 106463, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_explosion', 'actor': '#creeper', 'y': -63, 'z': 11}, {'id': 110972, 'seq': 106465, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'entity_explosion', 'actor': '#creeper', 'y': -63, 'z': 11}]
       [refusal] first recovery later events at same x/z as 111058 (x=3 z=11): []
       [refusal] first recovery later events at same x/z as 111181 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=27 lastDeath={'atMs': 1797088069773, 'pos': {'x': 1.0009924514745296, 'y': -60, 'z': 22.439551922794575}}
[FAIL] T56-unsupported-recovery-is-refused (75449ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (47986ms)
------------------------------------------------------------------------
2/3 passed, 1 failed, 0 not run in 145.0s (engine=mysql)
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[14:39:58 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:40:00 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1783ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:40:05 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[14:40:07 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@b560679]
[14:40:07 INFO]: [WorldEdit] Default configuration file written: config.yml
[14:40:07 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:40:07 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[14:40:13 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:40:13 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[14:40:13 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[14:40:13 INFO]: [Chronicle] WorldEdit integration attached.
[14:40:13 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 455ms (backend=mysql, server-id=server-1, locale=en_US)
[14:42:26 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[14:42:29 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[14:43:59] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:57:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:57:30] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[14:57:50] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[14:58:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:59:12] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[15:13:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:13:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:13:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:13:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:13:52] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:13:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:12] [Server thread/WARN]: TestBot moved too quickly! 30644.92369884163,1.0,688.2835957438158
[15:13:37] [Server thread/WARN]: TestBotB moved wrongly!
[15:13:57] [Server thread/INFO]: TestBotB lost connection: Server closed
[15:13:57] [Server thread/INFO]: TestBot lost connection: Server closed
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:36:38] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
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
[PASS] T01-block-place-capture (5349ms)
[PASS] T02-block-break-capture (2619ms)
[PASS] T03-blockstate-fidelity (3342ms)
[PASS] T04-rollback-basic (9451ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10150ms)
[PASS] T52-conflict-skip-is-reported (17182ms)
[PASS] T08-container-transactions (6528ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (16172ms)
[PASS] T11-sign-text (3500ms)
[PASS] T12-multiblock-door (3456ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4173ms)
[PASS] T22-worldedit-integration (18920ms)
[PASS] T24-hash-chain-tamper-detection (9504ms)
[PASS] T25-overwrite-permission-gate (3769ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55948ms)
[PASS] T29-recovery-after-crash (14838ms)
[FAIL] T32-undo-inventory-owner-not-requester (21506ms)
[PASS] T31-version-subcommand (64ms)
[PASS] T30-multiblock-partner-capture (14778ms)
[PASS] T57-interaction-ack-is-authoritative (24941ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47251ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (89751ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (35675ms)
[PASS] T36-concurrent-actors-attribution (32407ms)
[PASS] T37-perf-counters-reconcile (501ms)
[PASS] T38-shutdown-under-load-durability (55431ms)
[PASS] T39-db-unavailable-spill-and-replay (155122ms)
[PASS] T40-worker-exception-spill-and-replay (77395ms)
[PASS] T41-disk-full-fails-visibly (80410ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82003ms)
[PASS] T49-resume-after-crash (85951ms)
[PASS] T50-resume-idempotent (17071ms)
[PASS] T51-resume-refuses-conflict (81584ms)
[PASS] T53-unloaded-chunks-during-operation (75770ms)
[PASS] T54-concurrent-rollback-requests (50594ms)
[PASS] T55-api-flood-backpressure (138989ms)
[FAIL] T56-unsupported-recovery-is-refused (74172ms)
[FAIL] T59-nonfinite-movement-never-teleported (181863ms)
retrying failed tests: T32 T56 T59
[PASS] T32-undo-inventory-owner-not-requester (21581ms)
[FAIL] T56-unsupported-recovery-is-refused (75449ms)
[PASS] T59-nonfinite-movement-never-teleported (47986ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 66,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run3",
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
