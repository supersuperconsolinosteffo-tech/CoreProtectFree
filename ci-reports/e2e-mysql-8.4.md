# Database end-to-end world evidence

Run: 46754107225  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7248ms)
[PASS] T02-block-break-capture (2755ms)
[PASS] T03-blockstate-fidelity (4629ms)
[PASS] T04-rollback-basic (10615ms)
[PASS] T05-restore-basic (6536ms)
[PASS] T07-conflict-skip-policy (11326ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply', '[Chronicle]   block: 1', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 3']
[FAIL] T52-conflict-skip-is-reported (13621ms)
       a conflicting position must not be overwritten by the default SKIP policy
[PASS] T08-container-transactions (6498ms)
[PASS] T09-lookup-filters (48ms)
[PASS] T10-undo-journal (17119ms)
[PASS] T11-sign-text (4659ms)
[PASS] T12-multiblock-door (3575ms)
[PASS] T13-integrity-verify (3087ms)
[PASS] T14-checkpoint-roundtrip (15984ms)
[PASS] T15-permission-separation (3313ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3663ms)
[PASS] T19-inventory-restore (2177ms)
[PASS] T21-multi-click-no-double-count (5210ms)
[PASS] T22-worldedit-integration (16301ms)
[PASS] T24-hash-chain-tamper-detection (9668ms)
[PASS] T25-overwrite-permission-gate (3812ms)
[PASS] T26-purge-safety (6076ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (77453ms)
[PASS] T29-recovery-after-crash (17534ms)
[PASS] T32-undo-inventory-owner-not-requester (21494ms)
[PASS] T31-version-subcommand (2789ms)
[PASS] T30-multiblock-partner-capture (49452ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58374ms)
[PASS] T34-payload-format-coexistence (44ms)
[PASS] T35-burst-no-loss-and-ordering (29207ms)
[PASS] T36-concurrent-actors-attribution (33781ms)
[PASS] T37-perf-counters-reconcile (557ms)
       queue depth at stop=0 peak=2872 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (74393ms)
[PASS] T39-db-unavailable-spill-and-replay (172997ms)
[PASS] T40-worker-exception-spill-and-replay (74746ms)
[PASS] T41-disk-full-fails-visibly (85648ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92042ms)
       [crash] //set gave no completion reply (attempt 1/3): []
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['TestBot joined the game']
[FAIL] T49-resume-after-crash (238825ms)
       the resume never reached a terminal state. operations: #14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161430945 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796162446108 w:world r:24 a:[block]'; #12 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796162513346 w:world r:12 a:[block]'; #11 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:10'; #10 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796162391548 w:world a:[inventory]'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796162439692 w:world r:12 a:[block]'
[FAIL] T50-resume-idempotent (38ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 ROLLBACK INTERRUPTED plan=27648 applied=256 centre=True
       [crash] newest op #14 ROLLBACK INTERRUPTED plan=27648 applied=256 centre=True
       [crash] newest op #15 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27642 uncovered=6 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 69132, 'seq': 65069, 'time': 1796163444547, 'x': 1212, 'y': -59, 'z': 1276, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90495, 'seq': 86432, 'time': 1796163446503, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 90494, 'seq': 86431, 'time': 1796163446503, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 90485, 'seq': 86422, 'time': 1796163446491, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 90373, 'seq': 86310, 'time': 1796163446244, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 72020, 'seq': 67957, 'time': 1796163444612, 'x': 1266, 'y': -59, 'z': 1295, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90171, 'seq': 86108, 'time': 1796163445948, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 73125, 'seq': 69062, 'time': 1796163444645, 'x': 1269, 'y': -59, 'z': 1291, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90172, 'seq': 86109, 'time': 1796163445948, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 88486, 'seq': 84423, 'time': 1796163445165, 'x': 1280, 'y': -59, 'z': 1267, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90374, 'seq': 86311, 'time': 1796163446247, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 88511, 'seq': 84448, 'time': 1796163445165, 'x': 1280, 'y': -59, 'z': 1266, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90497, 'seq': 86434, 'time': 1796163446505, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 90496, 'seq': 86433, 'time': 1796163446504, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 90486, 'seq': 86423, 'time': 1796163446493, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}]
       [coverage] uncovered {'id': 89310, 'seq': 85247, 'time': 1796163445242, 'x': 1285, 'y': -59, 'z': 1273, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90170, 'seq': 86107, 'time': 1796163445946, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (145265ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161663057 w:world r:104 a:[block]'; #14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161430945 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796162446108 w:world r:24 a:[block]'; #12 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796162513346 w:world r:12 a:[block]'; #11 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:10'; #10 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796162391548 w:world a:[inventory]'
------------------------------------------------------------------------
42/46 passed, 4 failed, 0 not run in 1334.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T49 T50 T51 T52
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply', '[Chronicle]   block: 1', '[Chronicle] Operation 16 started (1 changes queued).', '[Chronicle] Operation 16 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 16']
[FAIL] T52-conflict-skip-is-reported (16435ms)
       a conflicting position must not be overwritten by the default SKIP policy
       [crash] //set gave no completion reply (attempt 1/3): ['Make a region selection first.', 'TestBot joined the game']
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #16 ROLLBACK COMPLETED plan=1 applied=1 centre=True
       [crash] newest op #16 ROLLBACK COMPLETED plan=1 applied=1 centre=True
       [crash] newest op #17 ROLLBACK RUNNING plan=27391 applied=0 centre=True
       [resume] op=17 plan=27391 applied=512 pending=26879
       [coverage] region events=27648 plan rows=27391 uncovered=257 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 42026, 'seq': 37963, 'time': 1796163209682, 'x': 748, 'y': -59, 'z': 748, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 97421, 'seq': 93358, 'time': 1796163710671, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}, {'id': 97420, 'seq': 93357, 'time': 1796163708573, 'category': 8, 'action': 12, 'cause': 'quit', 'reverted': 0, 'actor': 'TestBot'}, {'id': 97234, 'seq': 93171, 'time': 1796163705532, 'category': 8, 'action': 11, 'cause': 'join', 'reverted': 0, 'actor': 'TestBot'}, {'id': 97233, 'seq': 93170, 'time': 1796163703395, 'category': 8, 'action': 12, 'cause': 'quit', 'reverted': 0, 'actor': 'TestBot'}]
       [coverage] uncovered {'id': 56521, 'seq': 52458, 'time': 1796163210168, 'x': 777, 'y': -58, 'z': 736, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56522, 'seq': 52459, 'time': 1796163210168, 'x': 784, 'y': -57, 'z': 747, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56523, 'seq': 52460, 'time': 1796163210168, 'x': 781, 'y': -57, 'z': 714, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56524, 'seq': 52461, 'time': 1796163210168, 'x': 787, 'y': -59, 'z': 745, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56525, 'seq': 52462, 'time': 1796163210168, 'x': 782, 'y': -58, 'z': 706, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56526, 'seq': 52463, 'time': 1796163210168, 'x': 785, 'y': -58, 'z': 744, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56527, 'seq': 52464, 'time': 1796163210168, 'x': 773, 'y': -57, 'z': 709, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56528, 'seq': 52465, 'time': 1796163210168, 'x': 772, 'y': -59, 'z': 736, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56529, 'seq': 52466, 'time': 1796163210168, 'x': 793, 'y': -58, 'z': 749, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56530, 'seq': 52467, 'time': 1796163210168, 'x': 771, 'y': -59, 'z': 729, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 56531, 'seq': 52468, 'time': 1796163210168, 'x': 792, 'y': -58, 'z': 743, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
[FAIL] T49-resume-after-crash (111210ms)
       an edit the plan skipped with no superseding event is a selection defect: [{'id': 56521, 'seq': 52458, 'time': 1796163210168, 'x': 777, 'y': -58, 'z': 736, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 56522, 'seq': 52459, 'time': 1796163210168, 'x': 784, 'y': -57, 'z': 747, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 56523, 'seq': 52460, 'time': 1796163210168, 'x': 781, 'y': -57, 'z': 714, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 56524, 'seq': 52461, 'time': 1796163210168, 'x': 787, 'y': -59, 'z': 745, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 56525, 'seq': 52462, 'time': 1796163210168, 'x': 782, 'y': -58, 'z': 706, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 56526, 'seq': 52463, 'time': 1796163210168, 'x': 785, 'y': -58, 'z': 744, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}]: expected 0, got 256
[FAIL] T50-resume-idempotent (48ms)
       T49 must have completed a resume for this test to mean anything
       [crash] //set gave no completion reply (attempt 1/3): ['Make a region selection first.', 'TestBot joined the game']
       [crash] //set gave no completion reply (attempt 2/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] //set gave no completion reply (attempt 3/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #17 ROLLBACK INTERRUPTED plan=27391 applied=512 centre=True
       [crash] newest op #17 ROLLBACK INTERRUPTED plan=27391 applied=512 centre=True
       [crash] newest op #18 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27642 uncovered=6 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 69132, 'seq': 65069, 'time': 1796163444547, 'x': 1212, 'y': -59, 'z': 1276, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90495, 'seq': 86432, 'time': 1796163446503, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 90494, 'seq': 86431, 'time': 1796163446503, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 90485, 'seq': 86422, 'time': 1796163446491, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 90373, 'seq': 86310, 'time': 1796163446244, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 72020, 'seq': 67957, 'time': 1796163444612, 'x': 1266, 'y': -59, 'z': 1295, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90171, 'seq': 86108, 'time': 1796163445948, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 73125, 'seq': 69062, 'time': 1796163444645, 'x': 1269, 'y': -59, 'z': 1291, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90172, 'seq': 86109, 'time': 1796163445948, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 88486, 'seq': 84423, 'time': 1796163445165, 'x': 1280, 'y': -59, 'z': 1267, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90374, 'seq': 86311, 'time': 1796163446247, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 88511, 'seq': 84448, 'time': 1796163445165, 'x': 1280, 'y': -59, 'z': 1266, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90497, 'seq': 86434, 'time': 1796163446505, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 90496, 'seq': 86433, 'time': 1796163446504, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}, {'id': 90486, 'seq': 86423, 'time': 1796163446493, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}]
       [coverage] uncovered {'id': 89310, 'seq': 85247, 'time': 1796163445242, 'x': 1285, 'y': -59, 'z': 1273, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 90170, 'seq': 86107, 'time': 1796163445946, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 18 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (160319ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #18 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161958715 w:world r:104 a:[block]'; #17 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161834443 w:world r:104 a:[block]'; #16 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796163473403 w:world r:4 a:[block]'; #15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161663057 w:world r:104 a:[block]'; #14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796161430945 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796162446108 w:world r:24 a:[block]'
------------------------------------------------------------------------
1/5 passed, 4 failed, 0 not run in 288.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[21:56:28 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:56:31 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3357ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:56:44 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:56:48 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@68fe8b50]
[21:56:48 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:56:48 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:56:48 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:57:01 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:57:02 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[21:57:02 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:57:03 INFO]: [Chronicle] WorldEdit integration attached.
[21:57:03 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1276ms (backend=mysql, server-id=server-1, locale=en_US)
[21:59:21 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:59:23 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:21:32] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:01:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:14:50] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:18:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:19:02] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[22:19:13] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:19:13] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:19:17] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[22:19:27] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:19:27] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:19:31] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[22:19:41] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:19:41] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:23:39] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:23:57] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
[22:24:07] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:317)
[22:24:07] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:294)
[22:24:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
[22:24:20] [Server thread/INFO]: TestBot issued server command: /chronicle resume 18 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:12:16] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:12:45] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:12:45] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:12:45] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:12:45] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:12:47] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: f61650d8-ef28-4b07-b287-dee75b064680, mapped to Cow['Cow'/2, uuid='f61650d8-ef28-4b07-b287-dee75b064680', l='ServerLevel[world]', x=15.87, y=-60.00, z=29.13, cpos=[0, 1], tl=5532, v=true], can't add Cow['Cow'/3, uuid='f61650d8-ef28-4b07-b287-dee75b064680', l='ServerLevel[world]', x=18.83, y=-60.00, z=26.24, cpos=[1, 1], tl=4537, v=false]
[22:12:47] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 3cabc4aa-5d2e-4c95-a6f7-0c620b2e52ec, mapped to Pig['Pig'/51, uuid='3cabc4aa-5d2e-4c95-a6f7-0c620b2e52ec', l='ServerLevel[world]', x=26979.21, y=-60.00, z=1034.25, cpos=[1686, 64], tl=1780, v=true], can't add Pig['Pig'/65, uuid='3cabc4aa-5d2e-4c95-a6f7-0c620b2e52ec', l='ServerLevel[world]', x=26971.84, y=-60.00, z=1032.82, cpos=[1685, 64], tl=937, v=false]
[22:12:52] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: ce972da5-9823-4266-a1c5-c3e261299359, mapped to Slime['Slime'/67, uuid='ce972da5-9823-4266-a1c5-c3e261299359', l='ServerLevel[world]', x=27066.30, y=-60.00, z=1053.86, cpos=[1691, 65], tl=1381, v=true], can't add Slime['Slime'/181, uuid='ce972da5-9823-4266-a1c5-c3e261299359', l='ServerLevel[world]', x=27063.63, y=-60.00, z=1056.00, cpos=[1691, 66], tl=757, v=false]
[22:13:30] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 2624ms or 52 ticks behind
[22:14:45] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:14:45] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:14:45] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:14:45] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:14:50] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:18:37] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:18:37] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:18:37] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:18:37] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:18:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:19:14] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 11473ms or 229 ticks behind
[22:19:41] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10293ms or 205 ticks behind
[22:23:33] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:23:33] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:23:33] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:23:33] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:23:39] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:24:08] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10437ms or 208 ticks behind
[22:24:30] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 6983ms or 139 ticks behind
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
[PASS] T01-block-place-capture (7248ms)
[PASS] T02-block-break-capture (2755ms)
[PASS] T03-blockstate-fidelity (4629ms)
[PASS] T04-rollback-basic (10615ms)
[PASS] T05-restore-basic (6536ms)
[PASS] T07-conflict-skip-policy (11326ms)
[FAIL] T52-conflict-skip-is-reported (13621ms)
[PASS] T08-container-transactions (6498ms)
[PASS] T09-lookup-filters (48ms)
[PASS] T10-undo-journal (17119ms)
[PASS] T11-sign-text (4659ms)
[PASS] T12-multiblock-door (3575ms)
[PASS] T13-integrity-verify (3087ms)
[PASS] T14-checkpoint-roundtrip (15984ms)
[PASS] T15-permission-separation (3313ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3663ms)
[PASS] T19-inventory-restore (2177ms)
[PASS] T21-multi-click-no-double-count (5210ms)
[PASS] T22-worldedit-integration (16301ms)
[PASS] T24-hash-chain-tamper-detection (9668ms)
[PASS] T25-overwrite-permission-gate (3812ms)
[PASS] T26-purge-safety (6076ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (77453ms)
[PASS] T29-recovery-after-crash (17534ms)
[PASS] T32-undo-inventory-owner-not-requester (21494ms)
[PASS] T31-version-subcommand (2789ms)
[PASS] T30-multiblock-partner-capture (49452ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58374ms)
[PASS] T34-payload-format-coexistence (44ms)
[PASS] T35-burst-no-loss-and-ordering (29207ms)
[PASS] T36-concurrent-actors-attribution (33781ms)
[PASS] T37-perf-counters-reconcile (557ms)
[PASS] T38-shutdown-under-load-durability (74393ms)
[PASS] T39-db-unavailable-spill-and-replay (172997ms)
[PASS] T40-worker-exception-spill-and-replay (74746ms)
[PASS] T41-disk-full-fails-visibly (85648ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92042ms)
[FAIL] T49-resume-after-crash (238825ms)
[FAIL] T50-resume-idempotent (38ms)
[FAIL] T51-resume-refuses-conflict (145265ms)
retrying failed tests: T49 T50 T51 T52
[FAIL] T52-conflict-skip-is-reported (16435ms)
[FAIL] T49-resume-after-crash (111210ms)
[FAIL] T50-resume-idempotent (48ms)
[FAIL] T51-resume-refuses-conflict (160319ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 39,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict",
    "T52-conflict-skip-is-reported"
  ],
  "jar_sha256": [
    "fd9bf93fc9bd675ba4061086c5e80236aa75d71007a1c8a105eb8d3c3ab59f5e"
  ]
}
```
