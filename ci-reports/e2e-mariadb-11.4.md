# Database end-to-end world evidence

Run: 46754107225  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13308ms)
[PASS] T02-block-break-capture (9048ms)
[PASS] T03-blockstate-fidelity (6026ms)
[PASS] T04-rollback-basic (10631ms)
[PASS] T05-restore-basic (6536ms)
[PASS] T07-conflict-skip-policy (11372ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply', '[Chronicle]   block: 1', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 3']
[FAIL] T52-conflict-skip-is-reported (13695ms)
       a conflicting position must not be overwritten by the default SKIP policy
[PASS] T08-container-transactions (7527ms)
[PASS] T09-lookup-filters (40ms)
[PASS] T10-undo-journal (17113ms)
[PASS] T11-sign-text (4716ms)
[PASS] T12-multiblock-door (3599ms)
[PASS] T13-integrity-verify (3084ms)
[PASS] T14-checkpoint-roundtrip (15980ms)
[PASS] T15-permission-separation (3321ms)
[PASS] T16-dashboard-security (34ms)
[PASS] T17-i18n-completeness (40ms)
[PASS] T18-italian-locale-live (3659ms)
[PASS] T19-inventory-restore (2178ms)
[PASS] T21-multi-click-no-double-count (5194ms)
[PASS] T22-worldedit-integration (16338ms)
[PASS] T24-hash-chain-tamper-detection (9667ms)
[PASS] T25-overwrite-permission-gate (3813ms)
[PASS] T26-purge-safety (6077ms)
[PASS] T27-unbounded-query-refusal (2034ms)
[PASS] T28-crash-recovery (80483ms)
[PASS] T29-recovery-after-crash (17595ms)
[PASS] T32-undo-inventory-owner-not-requester (27320ms)
[PASS] T31-version-subcommand (95ms)
[PASS] T30-multiblock-partner-capture (16324ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58543ms)
[PASS] T34-payload-format-coexistence (65ms)
[PASS] T35-burst-no-loss-and-ordering (36224ms)
[PASS] T36-concurrent-actors-attribution (32863ms)
[PASS] T37-perf-counters-reconcile (575ms)
       queue depth at stop=0 peak=2876 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (75590ms)
[PASS] T39-db-unavailable-spill-and-replay (173658ms)
[PASS] T40-worker-exception-spill-and-replay (76987ms)
[PASS] T41-disk-full-fails-visibly (88316ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91909ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27640 applied=512 pending=27128
       [coverage] region events=27648 plan rows=27640 uncovered=8 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 32024, 'seq': 27911, 'time': 1796163214765, 'x': 702, 'y': -59, 'z': 747, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 57095, 'seq': 52982, 'time': 1796163216072, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 42331, 'seq': 38218, 'time': 1796163215060, 'x': 748, 'y': -59, 'z': 748, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 59624, 'seq': 55511, 'time': 1796163248581, 'category': 4, 'action': 6, 'cause': 'player-death:suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 59328, 'seq': 55215, 'time': 1796163245622, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}, {'id': 59320, 'seq': 55207, 'time': 1796163243506, 'category': 8, 'action': 12, 'cause': 'quit', 'reverted': 0, 'actor': 'TestBot'}, {'id': 59008, 'seq': 54895, 'time': 1796163240504, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}]
       [coverage] uncovered {'id': 44141, 'seq': 40028, 'time': 1796163215107, 'x': 727, 'y': -59, 'z': 723, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 57435, 'seq': 53322, 'time': 1796163217610, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 57420, 'seq': 53307, 'time': 1796163217579, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 57297, 'seq': 53184, 'time': 1796163217109, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 44168, 'seq': 40055, 'time': 1796163215107, 'x': 729, 'y': -59, 'z': 731, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 57427, 'seq': 53314, 'time': 1796163217607, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 57418, 'seq': 53305, 'time': 1796163217572, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 57295, 'seq': 53182, 'time': 1796163217102, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 44866, 'seq': 40753, 'time': 1796163215134, 'x': 728, 'y': -59, 'z': 728, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 57433, 'seq': 53320, 'time': 1796163217609, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 57432, 'seq': 53319, 'time': 1796163217609, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 57431, 'seq': 53318, 'time': 1796163217609, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 57430, 'seq': 53317, 'time': 1796163217609, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 45694, 'seq': 41581, 'time': 1796163215167, 'x': 730, 'y': -59, 'z': 731, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 57428, 'seq': 53315, 'time': 1796163217608, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 45878, 'seq': 41765, 'time': 1796163215170, 'x': 726, 'y': -59, 'z': 723, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 57434, 'seq': 53321, 'time': 1796163217610, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 51628, 'seq': 47515, 'time': 1796163215295, 'x': 729, 'y': -59, 'z': 732, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 57429, 'seq': 53316, 'time': 1796163217608, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [resume] region fully air=False centre still bricks=False
       [resume] genuinely pending example: {'id': 32505, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
       [resume] resume applied=27640 of plan=27640 (flags at crash: 512)
[PASS] T49-resume-after-crash (137304ms)
       [idempotent] resume replies: []
[FAIL] T50-resume-idempotent (10915ms)
       the refusal must be explained to the operator, got: []
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27640 applied=27640 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27640 applied=27640 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27640 applied=27640 centre=True
       [crash] newest op #16 ROLLBACK PENDING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27641 uncovered=7 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 60394, 'seq': 56281, 'time': 1796163360433, 'x': 1210, 'y': -58, 'z': 1212, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 88017, 'seq': 83904, 'time': 1796163363732, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 87885, 'seq': 83772, 'time': 1796163363403, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 60430, 'seq': 56317, 'time': 1796163360442, 'x': 1213, 'y': -59, 'z': 1210, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 87710, 'seq': 83597, 'time': 1796163362781, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 60492, 'seq': 56379, 'time': 1796163360456, 'x': 1210, 'y': -58, 'z': 1211, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 88030, 'seq': 83917, 'time': 1796163363755, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 60805, 'seq': 56692, 'time': 1796163360494, 'x': 1209, 'y': -58, 'z': 1211, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 88029, 'seq': 83916, 'time': 1796163363754, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 64693, 'seq': 60580, 'time': 1796163360722, 'x': 1208, 'y': -59, 'z': 1256, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 88028, 'seq': 83915, 'time': 1796163363754, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 88027, 'seq': 83914, 'time': 1796163363754, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 88026, 'seq': 83913, 'time': 1796163363753, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 88025, 'seq': 83912, 'time': 1796163363751, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 64847, 'seq': 60734, 'time': 1796163360731, 'x': 1215, 'y': -59, 'z': 1260, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 87708, 'seq': 83595, 'time': 1796163362777, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 65572, 'seq': 61459, 'time': 1796163360776, 'x': 1214, 'y': -59, 'z': 1253, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 87709, 'seq': 83596, 'time': 1796163362779, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [cmd] no answer to '/chronicle resume 16 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 16 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 16 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (148358ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161579907 w:world r:104 a:[block]'; #15 RESUME COMPLETED applied=27640 skipped=0 conflicts=0 params='resume-of:14'; #14 ROLLBACK COMPLETED applied=27392 skipped=0 conflicts=0 params='u:TestBot since:1796161437460 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796162439946 w:world r:24 a:[block]'; #12 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796162506977 w:world r:12 a:[block]'; #11 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:10'
------------------------------------------------------------------------
43/46 passed, 3 failed, 0 not run in 1248.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T50 T51 T52
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply', '[Chronicle]   block: 1', '[Chronicle] Operation 17 started (1 changes queued).', '[Chronicle] Operation 17 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 17']
[FAIL] T52-conflict-skip-is-reported (17297ms)
       a conflicting position must not be overwritten by the default SKIP policy
       [idempotent] resume replies: []
[FAIL] T50-resume-idempotent (10354ms)
       the refusal must be explained to the operator, got: []
       [crash] //set gave no completion reply (attempt 1/3): ['Make a region selection first.', 'TestBot joined the game', 'TestBot suffocated in a wall']
       [crash] //set gave no completion reply (attempt 2/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] //set gave no completion reply (attempt 3/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #17 ROLLBACK COMPLETED plan=1 applied=1 centre=True
       [crash] newest op #17 ROLLBACK COMPLETED plan=1 applied=1 centre=True
       [coverage] region events=27648 plan rows=27384 uncovered=264 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 60394, 'seq': 56281, 'time': 1796163360433, 'x': 1210, 'y': -58, 'z': 1212, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 88017, 'seq': 83904, 'time': 1796163363732, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 87885, 'seq': 83772, 'time': 1796163363403, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 60430, 'seq': 56317, 'time': 1796163360442, 'x': 1213, 'y': -59, 'z': 1210, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 87710, 'seq': 83597, 'time': 1796163362781, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 60492, 'seq': 56379, 'time': 1796163360456, 'x': 1210, 'y': -58, 'z': 1211, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 88030, 'seq': 83917, 'time': 1796163363755, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 60805, 'seq': 56692, 'time': 1796163360494, 'x': 1209, 'y': -58, 'z': 1211, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 88029, 'seq': 83916, 'time': 1796163363754, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 64693, 'seq': 60580, 'time': 1796163360722, 'x': 1208, 'y': -59, 'z': 1256, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 88028, 'seq': 83915, 'time': 1796163363754, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 88027, 'seq': 83914, 'time': 1796163363754, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 88026, 'seq': 83913, 'time': 1796163363753, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 88025, 'seq': 83912, 'time': 1796163363751, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 64847, 'seq': 60734, 'time': 1796163360731, 'x': 1215, 'y': -59, 'z': 1260, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 87708, 'seq': 83595, 'time': 1796163362777, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 65572, 'seq': 61459, 'time': 1796163360776, 'x': 1214, 'y': -59, 'z': 1253, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 87709, 'seq': 83596, 'time': 1796163362779, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 83429, 'seq': 79316, 'time': 1796163361579, 'x': 1248, 'y': -59, 'z': 1248, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 95608, 'seq': 91495, 'time': 1796163656329, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}, {'id': 95604, 'seq': 91491, 'time': 1796163654222, 'category': 8, 'action': 12, 'cause': 'quit', 'reverted': 0, 'actor': 'TestBot'}, {'id': 95423, 'seq': 91310, 'time': 1796163651185, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}, {'id': 95422, 'seq': 91309, 'time': 1796163649041, 'category': 8, 'action': 12, 'cause': 'quit', 'reverted': 0, 'actor': 'TestBot'}]
       [coverage] uncovered {'id': 87195, 'seq': 83082, 'time': 1796163361682, 'x': 1294, 'y': -57, 'z': 1232, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 87196, 'seq': 83083, 'time': 1796163361682, 'x': 1293, 'y': -57, 'z': 1232, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 87197, 'seq': 83084, 'time': 1796163361682, 'x': 1288, 'y': -57, 'z': 1248, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 87198, 'seq': 83085, 'time': 1796163361682, 'x': 1290, 'y': -57, 'z': 1228, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (165817ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #18 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161777584 w:world r:104 a:[block]'; #17 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796163393329 w:world r:4 a:[block]'; #16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161579907 w:world r:104 a:[block]'; #15 RESUME COMPLETED applied=27640 skipped=0 conflicts=0 params='resume-of:14'; #14 ROLLBACK COMPLETED applied=27392 skipped=0 conflicts=0 params='u:TestBot since:1796161437460 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796162439946 w:world r:24 a:[block]'
------------------------------------------------------------------------
0/3 passed, 3 failed, 0 not run in 193.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[21:56:31 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:56:35 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3371ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:56:48 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:56:53 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@15911d3a]
[21:56:53 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:56:53 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:56:53 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:57:06 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:57:07 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[21:57:07 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:57:07 INFO]: [Chronicle] WorldEdit integration attached.
[21:57:07 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1403ms (backend=mysql, server-id=server-1, locale=en_US)
[21:59:41 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:59:44 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:01:38] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:14:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:15:21] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:15:31] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:15:31] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:15:44] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:15:54] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:15:54] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:17:22] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:17:43] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[22:17:53] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:17:53] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:17:57] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[22:18:08] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:18:08] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:18:10] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[22:18:41] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:18:51] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:18:51] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:20:36] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:20:59] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
[22:21:09] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:21:09] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:21:11] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
[22:21:21] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:21:21] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:21:23] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
[22:21:34] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:21:34] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:23] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:12:52] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:12:52] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:12:52] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:12:52] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:12:55] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 1232dbdd-c8fa-43c8-8310-3c9118981ef3, mapped to Chicken['Chicken'/11, uuid='1232dbdd-c8fa-43c8-8310-3c9118981ef3', l='ServerLevel[world]', x=27050.87, y=-60.00, z=1002.13, cpos=[1690, 62], tl=4843, v=true], can't add Chicken['Chicken'/15, uuid='1232dbdd-c8fa-43c8-8310-3c9118981ef3', l='ServerLevel[world]', x=27058.20, y=-60.00, z=994.10, cpos=[1691, 62], tl=4036, v=false]
[22:14:53] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:14:53] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:14:53] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:14:53] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:14:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:15:33] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 12213ms or 244 ticks behind
[22:15:56] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7867ms or 157 ticks behind
[22:17:16] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:17:16] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:17:16] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:17:16] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:17:22] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:17:55] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 11605ms or 232 ticks behind
[22:18:20] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9882ms or 197 ticks behind
[22:18:51] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9960ms or 199 ticks behind
[22:20:31] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:20:31] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:20:31] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:20:31] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:20:36] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:21:10] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10602ms or 212 ticks behind
[22:21:34] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9457ms or 189 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 21:56 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13308ms)
[PASS] T02-block-break-capture (9048ms)
[PASS] T03-blockstate-fidelity (6026ms)
[PASS] T04-rollback-basic (10631ms)
[PASS] T05-restore-basic (6536ms)
[PASS] T07-conflict-skip-policy (11372ms)
[FAIL] T52-conflict-skip-is-reported (13695ms)
[PASS] T08-container-transactions (7527ms)
[PASS] T09-lookup-filters (40ms)
[PASS] T10-undo-journal (17113ms)
[PASS] T11-sign-text (4716ms)
[PASS] T12-multiblock-door (3599ms)
[PASS] T13-integrity-verify (3084ms)
[PASS] T14-checkpoint-roundtrip (15980ms)
[PASS] T15-permission-separation (3321ms)
[PASS] T16-dashboard-security (34ms)
[PASS] T17-i18n-completeness (40ms)
[PASS] T18-italian-locale-live (3659ms)
[PASS] T19-inventory-restore (2178ms)
[PASS] T21-multi-click-no-double-count (5194ms)
[PASS] T22-worldedit-integration (16338ms)
[PASS] T24-hash-chain-tamper-detection (9667ms)
[PASS] T25-overwrite-permission-gate (3813ms)
[PASS] T26-purge-safety (6077ms)
[PASS] T27-unbounded-query-refusal (2034ms)
[PASS] T28-crash-recovery (80483ms)
[PASS] T29-recovery-after-crash (17595ms)
[PASS] T32-undo-inventory-owner-not-requester (27320ms)
[PASS] T31-version-subcommand (95ms)
[PASS] T30-multiblock-partner-capture (16324ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58543ms)
[PASS] T34-payload-format-coexistence (65ms)
[PASS] T35-burst-no-loss-and-ordering (36224ms)
[PASS] T36-concurrent-actors-attribution (32863ms)
[PASS] T37-perf-counters-reconcile (575ms)
[PASS] T38-shutdown-under-load-durability (75590ms)
[PASS] T39-db-unavailable-spill-and-replay (173658ms)
[PASS] T40-worker-exception-spill-and-replay (76987ms)
[PASS] T41-disk-full-fails-visibly (88316ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91909ms)
[PASS] T49-resume-after-crash (137304ms)
[FAIL] T50-resume-idempotent (10915ms)
[FAIL] T51-resume-refuses-conflict (148358ms)
retrying failed tests: T50 T51 T52
[FAIL] T52-conflict-skip-is-reported (17297ms)
[FAIL] T50-resume-idempotent (10354ms)
[FAIL] T51-resume-refuses-conflict (165817ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 40,
  "failed": [
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict",
    "T52-conflict-skip-is-reported"
  ],
  "jar_sha256": [
    "fd9bf93fc9bd675ba4061086c5e80236aa75d71007a1c8a105eb8d3c3ab59f5e"
  ]
}
```
