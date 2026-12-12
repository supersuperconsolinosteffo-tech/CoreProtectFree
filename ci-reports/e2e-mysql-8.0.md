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
generated_at=2026-12-12T14:05:04Z
```
# Database end-to-end world evidence

Run: 48977589883  Commit: 6b10411eb783352273b53bab4fdc2624e4a83343
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11754ms)
[PASS] T02-block-break-capture (4675ms)
[PASS] T03-blockstate-fidelity (3588ms)
[PASS] T04-rollback-basic (9479ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10194ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17137ms)
[PASS] T08-container-transactions (6246ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15964ms)
[PASS] T11-sign-text (3726ms)
[PASS] T12-multiblock-door (3689ms)
[PASS] T13-integrity-verify (3053ms)
[PASS] T14-checkpoint-roundtrip (15922ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3591ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4178ms)
[PASS] T22-worldedit-integration (16165ms)
[PASS] T24-hash-chain-tamper-detection (9562ms)
[PASS] T25-overwrite-permission-gate (3782ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (59964ms)
[PASS] T29-recovery-after-crash (15330ms)
[PASS] T32-undo-inventory-owner-not-requester (21482ms)
[PASS] T31-version-subcommand (71ms)
[PASS] T30-multiblock-partner-capture (14813ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
[FAIL] T57-interaction-ack-is-authoritative (55566ms)
       the client must hold the in-range control block before digging it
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
[PASS] T58-dig-after-teleport-is-acknowledged (47319ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57466ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35788ms)
[PASS] T36-concurrent-actors-attribution (32454ms)
[PASS] T37-perf-counters-reconcile (516ms)
       queue depth at stop=0 peak=3337 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57827ms)
[PASS] T39-db-unavailable-spill-and-replay (155828ms)
[PASS] T40-worker-exception-spill-and-replay (79478ms)
[PASS] T41-disk-full-fails-visibly (82874ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86977ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 10240/27648 processed, 10240 applied, 0 skipped.', '[Chronicle] Progress: 25856/27648 processed, 25856 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (93959ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17090ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (90474ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77032ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', 'TestBot was slain by Zombie']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51225ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.2s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.965 us/event over 21866 samples
[PASS] T55-api-flood-backpressure (139594ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 303}
       [t56] dropped-item records present: [(111520, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5790 seq=5790 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111519 seq=107016 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 111520, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73265ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6912}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 9.423816615042359, 'y': -59.533652496278286, 'z': -5.1192629724584355, 'onGround': False, 'velocity': {'x': 0.10508589, 'y': 0.10899805576868063, 'z': 0.026830440000000004}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797082337431, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082341941, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082350601, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797082341759, 'dir': 'in', 'teleportId': 395, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082341759, 'dir': 'out', 'confirmId': 395}, {'atMs': 1797082350550, 'dir': 'in', 'teleportId': 396, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082350550, 'dir': 'out', 'confirmId': 396}, {'atMs': 1797082358519, 'dir': 'in', 'teleportId': 397, 'x': 3.5, 'y': -62, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082358519, 'dir': 'out', 'confirmId': 397}]
            last moves: [{'atMs': 1797082365990, 'packet': 'position', 'x': 3.474, 'y': -61.396, 'z': -2.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082366040, 'packet': 'position', 'x': 3.474, 'y': -61.447, 'z': -2.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082366090, 'packet': 'position', 'x': 3.474, 'y': -61.575, 'z': -2.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082366140, 'packet': 'position', 'x': 3.474, 'y': -61.779, 'z': -2.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797082366190, 'packet': 'position', 'x': 3.474, 'y': -62, 'z': -2.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=dirt mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797082390316, 'dir': 'out', 'confirmId': 855}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=dirt mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7063}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 3.860286570225013, 'y': -61, 'z': 7.636588192679904, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797082390496, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082399118, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797082408734, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797082390316, 'dir': 'in', 'teleportId': 855, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082390316, 'dir': 'out', 'confirmId': 855}, {'atMs': 1797082399050, 'dir': 'in', 'teleportId': 856, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082399050, 'dir': 'out', 'confirmId': 856}, {'atMs': 1797082407168, 'dir': 'in', 'teleportId': 857, 'x': 3.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797082407168, 'dir': 'out', 'confirmId': 857}]
            last moves: [{'atMs': 1797082412398, 'packet': 'position', 'x': 3.215, 'y': -60, 'z': 8.571, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082412449, 'packet': 'position', 'x': 3.215, 'y': -60, 'z': 8.561, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082412499, 'packet': 'position', 'x': 3.215, 'y': -60, 'z': 8.556, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082413501, 'packet': 'position', 'x': 3.215, 'y': -60, 'z': 8.556, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797082414502, 'packet': 'position', 'x': 3.215, 'y': -60, 'z': 8.556, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=1 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797082438709, 'dir': 'out', 'confirmId': 1311}]
[FAIL] T59-nonfinite-movement-never-teleported (157684ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1667.0s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T57 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24990ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 44, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(111520, 4, -4), (111660, 3, 1), (111739, 3, 7), (111741, 3, 1), (111830, 3, 1), (111836, 3, 5), (111925, 3, 1), (111926, 3, 2), (111929, 3, 1), (111931, 3, 16), (111932, 3, 7), (111935, 3, 3), (111936, 3, 1), (111937, 3, 2), (111961, 3, 5), (111968, 3, 5), (111995, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5790 seq=5790 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111519 seq=107016 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111994 seq=107491 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 111520, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 111660, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111739, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111741, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111830, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111836, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111925, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111926, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111929, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111931, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111932, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111935, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111936, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111937, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111961, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111968, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111995, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73240ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48160ms)
------------------------------------------------------------------------
2/3 passed, 1 failed, 0 not run in 146.4s (engine=mysql)
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:05:36 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:05:38 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1931ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:05:44 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:05:46 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[13:05:46 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:05:46 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:05:46 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:05:52 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:05:53 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[13:05:53 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:05:53 INFO]: [Chronicle] WorldEdit integration attached.
[13:05:53 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 786ms (backend=mysql, server-id=server-1, locale=en_US)
[13:08:15 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:08:18 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:09:50] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:23:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:23:40] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:24:01] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:25:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:25:31] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[13:39:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:39:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:39:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:39:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:39:53] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:39:54] [RCON Client /127.0.0.1 #560/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
```


## Server-side disconnects and movement diagnostics

```
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:07] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:39:53] [Server thread/INFO]: TestBot lost connection: Server closed
[13:39:53] [Server thread/INFO]: TestBotB lost connection: Server closed
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:03:59] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
[14:04:30] [Server thread/WARN]: TestBot moved too quickly! 407.0,4.0,397.0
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
[PASS] T01-block-place-capture (11754ms)
[PASS] T02-block-break-capture (4675ms)
[PASS] T03-blockstate-fidelity (3588ms)
[PASS] T04-rollback-basic (9479ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10194ms)
[PASS] T52-conflict-skip-is-reported (17137ms)
[PASS] T08-container-transactions (6246ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15964ms)
[PASS] T11-sign-text (3726ms)
[PASS] T12-multiblock-door (3689ms)
[PASS] T13-integrity-verify (3053ms)
[PASS] T14-checkpoint-roundtrip (15922ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3591ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (4178ms)
[PASS] T22-worldedit-integration (16165ms)
[PASS] T24-hash-chain-tamper-detection (9562ms)
[PASS] T25-overwrite-permission-gate (3782ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (59964ms)
[PASS] T29-recovery-after-crash (15330ms)
[PASS] T32-undo-inventory-owner-not-requester (21482ms)
[PASS] T31-version-subcommand (71ms)
[PASS] T30-multiblock-partner-capture (14813ms)
[FAIL] T57-interaction-ack-is-authoritative (55566ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47319ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57466ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35788ms)
[PASS] T36-concurrent-actors-attribution (32454ms)
[PASS] T37-perf-counters-reconcile (516ms)
[PASS] T38-shutdown-under-load-durability (57827ms)
[PASS] T39-db-unavailable-spill-and-replay (155828ms)
[PASS] T40-worker-exception-spill-and-replay (79478ms)
[PASS] T41-disk-full-fails-visibly (82874ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86977ms)
[PASS] T49-resume-after-crash (93959ms)
[PASS] T50-resume-idempotent (17090ms)
[PASS] T51-resume-refuses-conflict (90474ms)
[PASS] T53-unloaded-chunks-during-operation (77032ms)
[PASS] T54-concurrent-rollback-requests (51225ms)
[PASS] T55-api-flood-backpressure (139594ms)
[FAIL] T56-unsupported-recovery-is-refused (73265ms)
[FAIL] T59-nonfinite-movement-never-teleported (157684ms)
retrying failed tests: T56 T57 T59
[PASS] T57-interaction-ack-is-authoritative (24990ms)
[FAIL] T56-unsupported-recovery-is-refused (73240ms)
[PASS] T59-nonfinite-movement-never-teleported (48160ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 62,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run3",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
