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
generated_at=2026-12-12T17:18:00Z
```
# Database end-to-end world evidence

Run: 48996621217  Commit: fe4fac7d490a562408dded9b1710345c163184f9
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5469ms)
[PASS] T02-block-break-capture (2639ms)
[PASS] T03-blockstate-fidelity (3362ms)
[PASS] T04-rollback-basic (9473ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10165ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16892ms)
[PASS] T08-container-transactions (6331ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (15937ms)
[PASS] T11-sign-text (3484ms)
[PASS] T12-multiblock-door (3490ms)
[PASS] T13-integrity-verify (3056ms)
[PASS] T14-checkpoint-roundtrip (15920ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3590ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (4188ms)
[PASS] T22-worldedit-integration (16665ms)
[PASS] T24-hash-chain-tamper-detection (9538ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (55717ms)
[PASS] T29-recovery-after-crash (16116ms)
[FAIL] T32-undo-inventory-owner-not-requester (35812ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (65ms)
[PASS] T30-multiblock-partner-capture (15074ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24967ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47298ms)
       [interaction] T33 minecraft:repeater@344,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 5.5, 'y': -60, 'z': 10.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797092707906, 'dir': 'in', 'teleportId': 58, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092707906, 'dir': 'out', 'confirmId': 58}, {'atMs': 1797092720450, 'dir': 'in', 'teleportId': 59, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092720450, 'dir': 'out', 'confirmId': 59}, {'atMs': 1797092724756, 'dir': 'in', 'teleportId': 60, 'x': 5.5, 'y': -60, 'z': 10.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797092724756, 'dir': 'out', 'confirmId': 60}]
            last moves: [{'atMs': 1797092731304, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797092732305, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797092733307, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797092734309, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797092735313, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}]
         #2 client_ok=True server_ack=True signal=server block_change before=repeater observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=0 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 1}]
            clientPos={'x': 344.5, 'y': -59, 'z': 322.5} now={'x': 344.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=1 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797092753097, 'dir': 'out', 'confirmId': 331}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (98674ms)
[PASS] T34-payload-format-coexistence (29ms)
[PASS] T35-burst-no-loss-and-ordering (35650ms)
[PASS] T36-concurrent-actors-attribution (32381ms)
[PASS] T37-perf-counters-reconcile (512ms)
       queue depth at stop=0 peak=2958 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57629ms)
[PASS] T39-db-unavailable-spill-and-replay (153077ms)
[PASS] T40-worker-exception-spill-and-replay (77470ms)
[PASS] T41-disk-full-fails-visibly (80100ms)
[PASS] T42-sequence-monotonic-across-spill-replay (83066ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (82931ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17077ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (81580ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75989ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50586ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4395 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.970 us/event over 21771 samples
[PASS] T55-api-flood-backpressure (139184ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110490, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=6090 seq=6090 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110489 seq=105986 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #110490 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 110490, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 11.859902608305465, 'y': -60, 'z': 1.9015065965340843} deaths=20
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] #91004 TestBotB item/add  -> minecraft:rotten_flesh @ world 3,-62,-3 UNSUPPORTED category item is not reversible', '[Chronicle] #91001 TestBotB item/add  -> minecraft:dirt @ world -6,-63,-9 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie']
       [refusal] repeat recovery selected records: [{'id': 110490, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 10.5, 'y': -62, 'z': -1.5} deaths=23
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 59 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=68 skipped=54 plan=122
[PASS] T56-unsupported-recovery-is-refused (75048ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 2.5, 'y': -63, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797093862426, 'dir': 'in', 'teleportId': 664, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093862426, 'dir': 'out', 'confirmId': 664}, {'atMs': 1797093871248, 'dir': 'in', 'teleportId': 665, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093871248, 'dir': 'out', 'confirmId': 665}, {'atMs': 1797093878477, 'dir': 'in', 'teleportId': 666, 'x': 2.5, 'y': -63, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093878477, 'dir': 'out', 'confirmId': 666}]
            last moves: [{'atMs': 1797093882014, 'packet': 'position', 'x': 2.5, 'y': -63, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797093883016, 'packet': 'position', 'x': 2.5, 'y': -63, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797093884018, 'packet': 'position', 'x': 2.5, 'y': -63, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797093885018, 'packet': 'position', 'x': 2.5, 'y': -63, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797093886019, 'packet': 'position', 'x': 2.5, 'y': -63, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 406.319584359165, 'y': -59, 'z': 406.91821978224743, 'onGround': True, 'velocity': {'x': 0.02996364460508779, 'y': -0.0784000015258789, 'z': 0.015289931758637347}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797093903915, 'dir': 'out', 'confirmId': 1094}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -9.5, 'y': -61, 'z': -4.5, 'onGround': False, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797093913520, 'dir': 'in', 'teleportId': 1095, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093913520, 'dir': 'out', 'confirmId': 1095}, {'atMs': 1797093917724, 'dir': 'in', 'teleportId': 1096, 'x': 10.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093917724, 'dir': 'out', 'confirmId': 1096}, {'atMs': 1797093927425, 'dir': 'in', 'teleportId': 1097, 'x': -9.5, 'y': -61, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093927425, 'dir': 'out', 'confirmId': 1097}]
            last moves: [{'atMs': 1797093927178, 'packet': 'position', 'x': 10.913, 'y': -62, 'z': -0.325, 'onGround': True, 'finite': True, 'dx': 0.013, 'dy': 0, 'dz': -0.017, 'gapMs': 51}, {'atMs': 1797093927228, 'packet': 'position', 'x': 10.92, 'y': -62, 'z': -0.334, 'onGround': True, 'finite': True, 'dx': 0.007, 'dy': 0, 'dz': -0.009, 'gapMs': 50}, {'atMs': 1797093927278, 'packet': 'position', 'x': 10.924, 'y': -62, 'z': -0.339, 'onGround': True, 'finite': True, 'dx': 0.004, 'dy': 0, 'dz': -0.005, 'gapMs': 50}, {'atMs': 1797093928926, 'packet': 'position_look', 'x': -9.5, 'y': -61, 'z': -4.5, 'onGround': False, 'finite': True, 'dx': -20.424, 'dy': 1, 'dz': -4.161, 'gapMs': 1648}, {'atMs': 1797093928930, 'packet': 'position', 'x': -9.5, 'y': -61, 'z': -4.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 4}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -1.5, 'y': -60, 'z': 4.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797093946165, 'dir': 'in', 'teleportId': 1256, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093946165, 'dir': 'out', 'confirmId': 1256}, {'atMs': 1797093946470, 'dir': 'in', 'teleportId': 1257, 'x': -7.5, 'y': -60, 'z': 7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093946470, 'dir': 'out', 'confirmId': 1257}, {'atMs': 1797093959674, 'dir': 'in', 'teleportId': 1258, 'x': -1.5, 'y': -60, 'z': 4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093959674, 'dir': 'out', 'confirmId': 1258}]
            last moves: [{'atMs': 1797093959158, 'packet': 'position', 'x': 0.155, 'y': -63, 'z': 2.428, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.006, 'gapMs': 50}, {'atMs': 1797093959209, 'packet': 'position', 'x': 0.155, 'y': -63, 'z': 2.431, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.003, 'gapMs': 51}, {'atMs': 1797093961175, 'packet': 'position_look', 'x': -1.5, 'y': -60, 'z': 4.5, 'onGround': False, 'finite': True, 'dx': -1.655, 'dy': 3, 'dz': 2.069, 'gapMs': 1966}, {'atMs': 1797093961210, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': 4.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 35}, {'atMs': 1797093961260, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}]
         #3 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 8.5, 'y': -62, 'z': -9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797093979364, 'dir': 'in', 'teleportId': 1456, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093979364, 'dir': 'out', 'confirmId': 1456}, {'atMs': 1797093979364, 'dir': 'in', 'teleportId': 1457, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093979364, 'dir': 'out', 'confirmId': 1457}, {'atMs': 1797093979670, 'dir': 'in', 'teleportId': 1458, 'x': 8.5, 'y': -62, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797093979670, 'dir': 'out', 'confirmId': 1458}]
            last moves: [{'atMs': 1797093990228, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797093991231, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797093992232, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797093993236, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797093994239, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}]
         #4 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797094012015, 'dir': 'out', 'confirmId': 2167}]
[FAIL] T59-nonfinite-movement-never-teleported (180130ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
52/54 passed, 2 failed, 0 not run in 1670.3s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T32-undo-inventory-owner-not-requester T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
retrying failed tests: T32 T59
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T32-undo-inventory-owner-not-requester (21868ms)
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
[PASS] T59-nonfinite-movement-never-teleported (26437ms)
------------------------------------------------------------------------
2/2 passed, 0 failed, 0 not run in 48.3s (engine=mysql)
  [real-client] 2/2 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[16:18:29 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:18:31 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1602ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:18:36 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:18:38 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@6e40a660]
[16:18:38 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:18:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:18:38 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:18:43 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:18:44 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:18:44 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[16:18:44 INFO]: [Chronicle] WorldEdit integration attached.
[16:18:44 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 540ms (backend=mysql, server-id=server-1, locale=en_US)
[16:20:56 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:20:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:22:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:36:04] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:36:20] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[16:36:41] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[16:37:47] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:38:02] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[16:51:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:51:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:51:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:51:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:51:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:52:06] [RCON Client /127.0.0.1 #736/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:17:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
```


## Server-side disconnects and movement diagnostics

```
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:50:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:51:19] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:52:05] [Server thread/INFO]: TestBotB lost connection: Server closed
[16:52:05] [Server thread/INFO]: TestBot lost connection: Server closed
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:32] [Server thread/WARN]: TestBot moved too quickly! 403.6694046350819,41.0,597.0699639204921
[17:17:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[17:17:33] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 16:18 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5469ms)
[PASS] T02-block-break-capture (2639ms)
[PASS] T03-blockstate-fidelity (3362ms)
[PASS] T04-rollback-basic (9473ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10165ms)
[PASS] T52-conflict-skip-is-reported (16892ms)
[PASS] T08-container-transactions (6331ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (15937ms)
[PASS] T11-sign-text (3484ms)
[PASS] T12-multiblock-door (3490ms)
[PASS] T13-integrity-verify (3056ms)
[PASS] T14-checkpoint-roundtrip (15920ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3590ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (4188ms)
[PASS] T22-worldedit-integration (16665ms)
[PASS] T24-hash-chain-tamper-detection (9538ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (55717ms)
[PASS] T29-recovery-after-crash (16116ms)
[FAIL] T32-undo-inventory-owner-not-requester (35812ms)
[PASS] T31-version-subcommand (65ms)
[PASS] T30-multiblock-partner-capture (15074ms)
[PASS] T57-interaction-ack-is-authoritative (24967ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47298ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (98674ms)
[PASS] T34-payload-format-coexistence (29ms)
[PASS] T35-burst-no-loss-and-ordering (35650ms)
[PASS] T36-concurrent-actors-attribution (32381ms)
[PASS] T37-perf-counters-reconcile (512ms)
[PASS] T38-shutdown-under-load-durability (57629ms)
[PASS] T39-db-unavailable-spill-and-replay (153077ms)
[PASS] T40-worker-exception-spill-and-replay (77470ms)
[PASS] T41-disk-full-fails-visibly (80100ms)
[PASS] T42-sequence-monotonic-across-spill-replay (83066ms)
[PASS] T49-resume-after-crash (82931ms)
[PASS] T50-resume-idempotent (17077ms)
[PASS] T51-resume-refuses-conflict (81580ms)
[PASS] T53-unloaded-chunks-during-operation (75989ms)
[PASS] T54-concurrent-rollback-requests (50586ms)
[PASS] T55-api-flood-backpressure (139184ms)
[PASS] T56-unsupported-recovery-is-refused (75048ms)
[FAIL] T59-nonfinite-movement-never-teleported (180130ms)
retrying failed tests: T32 T59
[PASS] T32-undo-inventory-owner-not-requester (21868ms)
[PASS] T59-nonfinite-movement-never-teleported (26437ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 67,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T57-interaction-ack-is-authoritative#run1",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
