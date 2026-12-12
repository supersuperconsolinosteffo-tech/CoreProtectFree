## Provenance

```
commit=6b10411eb783352273b53bab4fdc2624e4a83343
run_id=48977590168
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T14:01:19Z
```
# Real-server integration evidence

Run: 48977590168  Commit: 6b10411eb783352273b53bab4fdc2624e4a83343
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5380ms)
[PASS] T02-block-break-capture (2597ms)
[PASS] T03-blockstate-fidelity (3365ms)
[PASS] T04-rollback-basic (9445ms)
[PASS] T05-restore-basic (6524ms)
[PASS] T07-conflict-skip-policy (10192ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17166ms)
[PASS] T08-container-transactions (6227ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15931ms)
[PASS] T11-sign-text (3494ms)
[PASS] T12-multiblock-door (3466ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15911ms)
[PASS] T15-permission-separation (3272ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2149ms)
[PASS] T21-multi-click-no-double-count (4164ms)
[PASS] T22-worldedit-integration (17154ms)
[PASS] T24-hash-chain-tamper-detection (9499ms)
[PASS] T25-overwrite-permission-gate (3776ms)
[PASS] T26-purge-safety (6048ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (52129ms)
[PASS] T29-recovery-after-crash (9752ms)
[PASS] T32-undo-inventory-owner-not-requester (21472ms)
[PASS] T31-version-subcommand (63ms)
[PASS] T30-multiblock-partner-capture (14758ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24958ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47150ms)
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 2.5, 'y': -60, 'z': 3.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797081103971, 'dir': 'in', 'teleportId': 65, 'x': 343.271, 'y': -60, 'z': 321.3, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081103972, 'dir': 'out', 'confirmId': 65}, {'atMs': 1797081104474, 'dir': 'in', 'teleportId': 66, 'x': 343.271, 'y': -60, 'z': 321.3, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081104474, 'dir': 'out', 'confirmId': 66}, {'atMs': 1797081104909, 'dir': 'in', 'teleportId': 67, 'x': 2.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081104909, 'dir': 'out', 'confirmId': 67}]
            last moves: [{'atMs': 1797081110445, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797081111446, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797081112446, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797081113448, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797081114449, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_stairs observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3001}]
            clientPos={'x': 340.5, 'y': -59, 'z': 322.5} now={'x': 340.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797081132575, 'dir': 'out', 'confirmId': 301}]
       [interaction] T33 minecraft:oak_slab@342,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -5.5, 'y': -60, 'z': 0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797081132575, 'dir': 'in', 'teleportId': 301, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081132575, 'dir': 'out', 'confirmId': 301}, {'atMs': 1797081137014, 'dir': 'in', 'teleportId': 302, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081137014, 'dir': 'out', 'confirmId': 302}, {'atMs': 1797081139633, 'dir': 'in', 'teleportId': 303, 'x': -5.5, 'y': -60, 'z': 0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081139633, 'dir': 'out', 'confirmId': 303}]
            last moves: [{'atMs': 1797081148167, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797081149167, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797081150167, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797081151169, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797081152169, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_slab observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3000}]
            clientPos={'x': 342.5, 'y': -59, 'z': 322.5} now={'x': 342.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=1 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797081169575, 'dir': 'out', 'confirmId': 503}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (122312ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35561ms)
[PASS] T36-concurrent-actors-attribution (32301ms)
[PASS] T37-perf-counters-reconcile (498ms)
       queue depth at stop=0 peak=1569 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55367ms)
[PASS] T39-db-unavailable-spill-and-replay (153129ms)
[PASS] T40-worker-exception-spill-and-replay (79448ms)
[PASS] T41-disk-full-fails-visibly (82322ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82297ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14848/27648 processed, 14848 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBot was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (75708ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17071ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (74941ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (74608ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4352 to apply, 256 other skips', '[Chronicle]   block: 4608', '[Chronicle] Operation 20 started (4352 changes queued).', '[Chronicle] Operation 20 finished: aborted. 0 applied, 256 skipped, 0 conflicts. Reverse it with /chronicle undo 20', '[Chronicle] 4352 record(s) were not applied: they are owned by operation 19, which is applying them now. Nothing was overwritten.']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=256 conflicts=0
[PASS] T54-concurrent-rollback-requests (48551ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3469 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3958 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3958 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=3958 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.755 us/event over 21635 samples
[PASS] T55-api-flood-backpressure (139215ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(103529, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5245 seq=5245 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103528 seq=103834 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=256 conflicts=0 unavailable=4352
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 103529, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (72940ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (47988ms)
------------------------------------------------------------------------
52/53 passed, 1 failed, 0 not run in 1519.1s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 35/36 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 43, 'ok': True, 'ms': 300}
       [t56] dropped-item records present: [(103529, 4, -4), (103541, 3, 1), (103542, 3, 16), (103546, 3, 2), (103549, 3, 2), (103550, 3, 2), (103607, 3, 2), (103608, 3, 2), (103624, 3, 1), (103628, 3, 2), (103633, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5245 seq=5245 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103528 seq=103834 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=103632 seq=103938 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=256 conflicts=0 unavailable=4352
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 103529, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 103541, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103542, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103546, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103549, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103550, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103607, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103608, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103624, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103628, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103633, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (72895ms)
       the first inventory recovery must create an operation; nothing was journalled
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 72.9s (engine=sqlite)
  [real-client] 0/1 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-12T13_05_22_216Z-debug-0.log
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'mineflayer@4.39.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'minecraft-protocol@1.68.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 91 packages in 4s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 13:05 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[13:05:35 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:05:36 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1851ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:05:44 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:05:49 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:05:50 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:05:50 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[13:05:50 INFO]: [Chronicle] WorldEdit integration attached.
[13:05:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 295ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:07:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:08:00 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:58:07 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:58:08 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:58:25 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:58:26 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:58:39 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[13:58:39 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:58:55 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:58:59 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:58:59 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:58:59 INFO]: [Chronicle] [Chronicle] replayed 263 spilled records; archive kept at overflow.spill.replayed-1797083939382
[13:58:59 INFO]: [Chronicle] Recovered 263 records from the overflow spill file.
[13:58:59 INFO]: [Chronicle] WorldEdit integration attached.
[13:58:59 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 448ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[13:58:59] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 263 spilled records; archive kept at overflow.spill.replayed-1797083939382
```

## Bot client logs

```
--- .testbot/bot.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-b.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-25580.out ---
@@{"id":76,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":77,"ok":true,"name":"stone"}
@@{"id":78,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":79,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":80,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":17.499998092651367,"food":19}
@@{"id":81,"ok":true,"name":"stone"}
@@{"id":82,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7545,"serverAck":true,"serverObserved":"air"}}
@@{"id":83,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797084062385,"dir":"out","confirmId":150}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":84,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":85,"ok":true,"ready":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":86,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":87,"ok":true,"name":"stone"}
@@{"id":88,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":89,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":90,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":18.499998092651367,"food":17}
@@{"id":91,"ok":true,"name":"stone"}
@@{"id":92,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7540,"serverAck":true,"serverObserved":"air"}}
@@{"id":93,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797084071190,"dir":"out","confirmId":151}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":94,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":95,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":96,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797084071190,"dir":"out","confirmId":151}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":97,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
@@{"id":6,"ok":true,"items":[]}
[bot] CHAT Teleported TestBotB to 72000.500000, -59.000000, 72002.500000
@@{"id":7,"ok":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
@@{"id":8,"ok":true,"name":"chest"}
@@{"id":9,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":10,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":11,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":12,"ok":true,"ms":302}
@@{"id":13,"ok":true,"items":[]}
@@{"id":14,"ok":true,"items":[]}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 0 to apply, 1 other skips
[bot] CHAT [Chronicle]   item: 1
[bot] CHAT [Chronicle] Records matched but none can be applied. Use #verbose to see why.
@@{"id":15,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 0 to apply, 1 other skips","[Chronicle]   item: 1","[Chronicle] Records matched but none can be applied. Use #verbose to see why."]}
@@{"id":16,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
```

## Player connections (server view)

```
[13:59:02] [Server thread/INFO]: TestBot joined the game
[13:59:02] [Server thread/INFO]: TestBot[/127.0.0.1:33420] logged in with entity id 256 at ([world]3.3, -61.41764697795011, 12.7)
[13:59:06] [Server thread/INFO]: TestBotB joined the game
[13:59:06] [Server thread/INFO]: TestBotB[/127.0.0.1:34936] logged in with entity id 296 at ([world]3.5, -62.0, 10.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (14761ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24907ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (47049ms)
       [interaction] T33 minecraft:dispenser@348,-59,320: 2 attempt(s)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (98318ms)
[PASS] T41-disk-full-fails-visibly#run1 (82317ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (84605ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (72933ms)
       [interaction] T59 dig 1: 2 attempt(s)
[FAIL] T59-nonfinite-movement-never-teleported#run1 (87614ms)
[PASS] T30-multiblock-partner-capture#run2 (15756ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24940ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run2 (47048ms)
       [interaction] T33 minecraft:oak_slab@342,-59,320: 2 attempt(s)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (96671ms)
[PASS] T41-disk-full-fails-visibly#run2 (82301ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (84264ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (72959ms)
       [interaction] T59 dig 1: 3 attempt(s)
       [interaction] T59 dig 2: 3 attempt(s)
[FAIL] T59-nonfinite-movement-never-teleported#run2 (193578ms)
       [interaction] T30 door: 2 attempt(s)
[PASS] T30-multiblock-partner-capture#run3 (47645ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative#run3 (32393ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run3 (158709ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (57174ms)
[PASS] T41-disk-full-fails-visibly#run3 (83730ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (85000ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (72943ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48107ms)
17/24 passed, 7 failed, 0 not run in 1715.7s (engine=sqlite)
  [real-client] 17/24 passed, 7 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (5380ms)
[PASS] T02-block-break-capture (2597ms)
[PASS] T03-blockstate-fidelity (3365ms)
[PASS] T04-rollback-basic (9445ms)
[PASS] T05-restore-basic (6524ms)
[PASS] T07-conflict-skip-policy (10192ms)
[PASS] T52-conflict-skip-is-reported (17166ms)
[PASS] T08-container-transactions (6227ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15931ms)
[PASS] T11-sign-text (3494ms)
[PASS] T12-multiblock-door (3466ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15911ms)
[PASS] T15-permission-separation (3272ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2149ms)
[PASS] T21-multi-click-no-double-count (4164ms)
[PASS] T22-worldedit-integration (17154ms)
[PASS] T24-hash-chain-tamper-detection (9499ms)
[PASS] T25-overwrite-permission-gate (3776ms)
[PASS] T26-purge-safety (6048ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (52129ms)
[PASS] T29-recovery-after-crash (9752ms)
[PASS] T32-undo-inventory-owner-not-requester (21472ms)
[PASS] T31-version-subcommand (63ms)
[PASS] T30-multiblock-partner-capture (14758ms)
[PASS] T57-interaction-ack-is-authoritative (24958ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47150ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (122312ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35561ms)
[PASS] T36-concurrent-actors-attribution (32301ms)
[PASS] T37-perf-counters-reconcile (498ms)
[PASS] T38-shutdown-under-load-durability (55367ms)
[PASS] T39-db-unavailable-spill-and-replay (153129ms)
[PASS] T40-worker-exception-spill-and-replay (79448ms)
[PASS] T41-disk-full-fails-visibly (82322ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82297ms)
[PASS] T49-resume-after-crash (75708ms)
[PASS] T50-resume-idempotent (17071ms)
[PASS] T51-resume-refuses-conflict (74941ms)
[PASS] T53-unloaded-chunks-during-operation (74608ms)
[PASS] T54-concurrent-rollback-requests (48551ms)
[PASS] T55-api-flood-backpressure (139215ms)
[FAIL] T56-unsupported-recovery-is-refused (72940ms)
[PASS] T59-nonfinite-movement-never-teleported (47988ms)
retrying failed tests: T56
[FAIL] T56-unsupported-recovery-is-refused (72895ms)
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
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
