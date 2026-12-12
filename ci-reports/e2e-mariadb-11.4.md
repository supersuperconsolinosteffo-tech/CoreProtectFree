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
generated_at=2026-12-12T16:50:00Z
```
# Database end-to-end world evidence

Run: 48994475494  Commit: 047d37e3b0ca6c964a67efbf4f9c382fc06cdb76
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11599ms)
[PASS] T02-block-break-capture (5849ms)
[PASS] T03-blockstate-fidelity (3316ms)
[PASS] T04-rollback-basic (9416ms)
[PASS] T05-restore-basic (6524ms)
[PASS] T07-conflict-skip-policy (10186ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16870ms)
[PASS] T08-container-transactions (6257ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15922ms)
[PASS] T11-sign-text (3431ms)
[PASS] T12-multiblock-door (3416ms)
[PASS] T13-integrity-verify (3045ms)
[PASS] T14-checkpoint-roundtrip (15902ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (19ms)
[PASS] T17-i18n-completeness (23ms)
[PASS] T18-italian-locale-live (3583ms)
[PASS] T19-inventory-restore (2149ms)
[PASS] T21-multi-click-no-double-count (4160ms)
[PASS] T22-worldedit-integration (17171ms)
[PASS] T24-hash-chain-tamper-detection (9497ms)
[PASS] T25-overwrite-permission-gate (3766ms)
[PASS] T26-purge-safety (6047ms)
[PASS] T27-unbounded-query-refusal (2020ms)
[PASS] T28-crash-recovery (53476ms)
[PASS] T29-recovery-after-crash (16005ms)
[PASS] T32-undo-inventory-owner-not-requester (34029ms)
[PASS] T31-version-subcommand (59ms)
[FAIL] T30-multiblock-partner-capture (8109ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-61, -59, -58]
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (55506ms)
       the client must hold the in-range control block before digging it
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
[PASS] T58-dig-after-teleport-is-acknowledged (47031ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56945ms)
[PASS] T34-payload-format-coexistence (25ms)
[PASS] T35-burst-no-loss-and-ordering (35610ms)
[PASS] T36-concurrent-actors-attribution (32325ms)
[PASS] T37-perf-counters-reconcile (487ms)
       queue depth at stop=0 peak=3162 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (53331ms)
[PASS] T39-db-unavailable-spill-and-replay (153005ms)
[PASS] T40-worker-exception-spill-and-replay (77330ms)
[PASS] T41-disk-full-fails-visibly (80576ms)
[PASS] T42-sequence-monotonic-across-spill-replay (79935ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', 'TestBotB was slain by Slime']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBot was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (81808ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBotB was slain by Slime', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17069ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', 'TestBotB was slain by Zombie']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBotB was blown up by Creeper']
[PASS] T51-resume-refuses-conflict (80139ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75793ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50525ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4577 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4577 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4577 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=4577 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.530 us/event over 22018 samples
[PASS] T55-api-flood-backpressure (139044ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 300}
       [t56] dropped-item records present: [(105820, 3, 1), (105830, 3, 1), (105831, 3, 16), (110794, 3, 2), (110797, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5735 seq=5735 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110796 seq=106293 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #110797 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 105820, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 105830, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 105831, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110794, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110797, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': -2.5, 'y': -60, 'z': -0.5} deaths=19
[FAIL] T56-unsupported-recovery-is-refused (33999ms)
       NameError: name 'once' is not defined
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -7.5, 'y': -60, 'z': 10.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}
            teleport handshake: [{'atMs': 1797092571109, 'dir': 'in', 'teleportId': 177, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092571109, 'dir': 'out', 'confirmId': 177}, {'atMs': 1797092571422, 'dir': 'in', 'teleportId': 178, 'x': -3.5, 'y': -61, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092571422, 'dir': 'out', 'confirmId': 178}, {'atMs': 1797092585520, 'dir': 'in', 'teleportId': 179, 'x': -7.5, 'y': -60, 'z': 10.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092585520, 'dir': 'out', 'confirmId': 179}]
            last moves: [{'atMs': 1797092585033, 'packet': 'position', 'x': -6.591, 'y': -61.396, 'z': -6.492, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.029, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092585083, 'packet': 'position', 'x': -6.591, 'y': -61.447, 'z': -6.492, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092585133, 'packet': 'position', 'x': -6.591, 'y': -61.575, 'z': -6.492, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': 0, 'gapMs': 50}, {'atMs': 1797092585184, 'packet': 'position', 'x': -6.591, 'y': -61.779, 'z': -6.492, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': 0, 'gapMs': 51}, {'atMs': 1797092585234, 'packet': 'position', 'x': -6.591, 'y': -62, 'z': -6.492, 'onGround': True, 'finite': True, 'dx': 0, 'dy': -0.221, 'dz': 0, 'gapMs': 50}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797092603521, 'dir': 'out', 'confirmId': 460}]
[FAIL] T59-nonfinite-movement-never-teleported (81290ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1506.9s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 32/36 passed, 4 failed, 0 not run
    failed: T30-multiblock-partner-capture T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T30 T56 T57 T59
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T30-multiblock-partner-capture (11564ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-62, -61, -60, -59, -58]
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24875ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 47, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110794, 3, 2), (110797, 4, -4), (110809, 3, 2), (110898, 3, 2), (110946, 3, 1), (111101, 3, 16), (111108, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5735 seq=5735 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110796 seq=106293 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111107 seq=106604 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] #111108 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] #110797 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110794, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110797, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 110809, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110898, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110946, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111101, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111108, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=28
[FAIL] T56-unsupported-recovery-is-refused (33959ms)
       NameError: name 'once' is not defined
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=dirt mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3933}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797091420082, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091428138, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091429742, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091458862, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091467579, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091474036, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797091458666, 'dir': 'in', 'teleportId': 1035, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091458666, 'dir': 'out', 'confirmId': 1035}, {'atMs': 1797091467488, 'dir': 'in', 'teleportId': 1036, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091467488, 'dir': 'out', 'confirmId': 1036}, {'atMs': 1797091472475, 'dir': 'in', 'teleportId': 1037, 'x': 1.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091472475, 'dir': 'out', 'confirmId': 1037}]
            last moves: [{'atMs': 1797091478990, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091479990, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091480992, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091481994, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091482995, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=rotten_flesh mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797091507266, 'dir': 'out', 'confirmId': 1541}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (47942ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 118.3s (engine=mysql)
  [real-client] 2/4 passed, 2 failed, 0 not run
    failed: T30-multiblock-partner-capture T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[15:57:45 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[15:57:47 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1420ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:57:51 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[15:57:53 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[15:57:53 INFO]: [WorldEdit] Default configuration file written: config.yml
[15:57:53 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:57:53 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[15:57:58 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:57:58 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[15:57:58 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[15:57:58 INFO]: [Chronicle] WorldEdit integration attached.
[15:57:58 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 600ms (backend=mysql, server-id=server-1, locale=en_US)
[16:00:20 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:00:22 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:01:48] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:14:57] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:15:14] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[16:15:34] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[16:16:38] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:16:54] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[16:29:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:29:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:29:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:29:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:29:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:29:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:28:42] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:29:28] [Server thread/INFO]: TestBot lost connection: Server closed
[16:29:28] [Server thread/INFO]: TestBotB lost connection: Server closed
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:49:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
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
[PASS] T01-block-place-capture (11599ms)
[PASS] T02-block-break-capture (5849ms)
[PASS] T03-blockstate-fidelity (3316ms)
[PASS] T04-rollback-basic (9416ms)
[PASS] T05-restore-basic (6524ms)
[PASS] T07-conflict-skip-policy (10186ms)
[PASS] T52-conflict-skip-is-reported (16870ms)
[PASS] T08-container-transactions (6257ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15922ms)
[PASS] T11-sign-text (3431ms)
[PASS] T12-multiblock-door (3416ms)
[PASS] T13-integrity-verify (3045ms)
[PASS] T14-checkpoint-roundtrip (15902ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (19ms)
[PASS] T17-i18n-completeness (23ms)
[PASS] T18-italian-locale-live (3583ms)
[PASS] T19-inventory-restore (2149ms)
[PASS] T21-multi-click-no-double-count (4160ms)
[PASS] T22-worldedit-integration (17171ms)
[PASS] T24-hash-chain-tamper-detection (9497ms)
[PASS] T25-overwrite-permission-gate (3766ms)
[PASS] T26-purge-safety (6047ms)
[PASS] T27-unbounded-query-refusal (2020ms)
[PASS] T28-crash-recovery (53476ms)
[PASS] T29-recovery-after-crash (16005ms)
[PASS] T32-undo-inventory-owner-not-requester (34029ms)
[PASS] T31-version-subcommand (59ms)
[FAIL] T30-multiblock-partner-capture (8109ms)
[FAIL] T57-interaction-ack-is-authoritative (55506ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47031ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56945ms)
[PASS] T34-payload-format-coexistence (25ms)
[PASS] T35-burst-no-loss-and-ordering (35610ms)
[PASS] T36-concurrent-actors-attribution (32325ms)
[PASS] T37-perf-counters-reconcile (487ms)
[PASS] T38-shutdown-under-load-durability (53331ms)
[PASS] T39-db-unavailable-spill-and-replay (153005ms)
[PASS] T40-worker-exception-spill-and-replay (77330ms)
[PASS] T41-disk-full-fails-visibly (80576ms)
[PASS] T42-sequence-monotonic-across-spill-replay (79935ms)
[PASS] T49-resume-after-crash (81808ms)
[PASS] T50-resume-idempotent (17069ms)
[PASS] T51-resume-refuses-conflict (80139ms)
[PASS] T53-unloaded-chunks-during-operation (75793ms)
[PASS] T54-concurrent-rollback-requests (50525ms)
[PASS] T55-api-flood-backpressure (139044ms)
[FAIL] T56-unsupported-recovery-is-refused (33999ms)
[FAIL] T59-nonfinite-movement-never-teleported (81290ms)
retrying failed tests: T30 T56 T57 T59
[FAIL] T30-multiblock-partner-capture (11564ms)
[PASS] T57-interaction-ack-is-authoritative (24875ms)
[FAIL] T56-unsupported-recovery-is-refused (33959ms)
[PASS] T59-nonfinite-movement-never-teleported (47942ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 65,
  "failed": [
    "T30-multiblock-partner-capture",
    "T30-multiblock-partner-capture#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
