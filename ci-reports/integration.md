# Real-server integration evidence

Run: 46759990397  Commit: 307bdf6c369a0dde4579ba4bf35925ae1ef1fe32
Paper: 1.21 build 130

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7064ms)
[PASS] T02-block-break-capture (3507ms)
[PASS] T03-blockstate-fidelity (4821ms)
[PASS] T04-rollback-basic (10603ms)
[PASS] T05-restore-basic (6536ms)
[PASS] T07-conflict-skip-policy (11316ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
[FAIL] T52-conflict-skip-is-reported (17017ms)
       the rollback must be journalled
[PASS] T08-container-transactions (6491ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17137ms)
[PASS] T11-sign-text (4726ms)
[PASS] T12-multiblock-door (3623ms)
[PASS] T13-integrity-verify (3072ms)
[PASS] T14-checkpoint-roundtrip (15960ms)
[PASS] T15-permission-separation (3311ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3642ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (5167ms)
[PASS] T22-worldedit-integration (16250ms)
[PASS] T24-hash-chain-tamper-detection (9657ms)
[PASS] T25-overwrite-permission-gate (3799ms)
[PASS] T26-purge-safety (6064ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (73799ms)
[PASS] T29-recovery-after-crash (11128ms)
[PASS] T32-undo-inventory-owner-not-requester (21659ms)
[PASS] T31-version-subcommand (101ms)
[PASS] T30-multiblock-partner-capture (15292ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (162764ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 113, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (25791ms)
[PASS] T36-concurrent-actors-attribution (34070ms)
[PASS] T37-perf-counters-reconcile (554ms)
       queue depth at stop=0 peak=2240 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (74041ms)
[PASS] T39-db-unavailable-spill-and-replay (169713ms)
[PASS] T40-worker-exception-spill-and-replay (77314ms)
[PASS] T41-disk-full-fails-visibly (81717ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92139ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=12 plan=27648 applied=3584 pending=24064
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32507, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['TestBot joined the game']
[FAIL] T49-resume-after-crash (216461ms)
       the resume never reached a terminal state. operations: #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796163443702 w:world r:104 a:[block]'; #11 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796164432905 w:world r:12 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796164348013 w:world a:[inventory]'; #8 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796164395926 w:world r:12 a:[block]'; #7 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796164213237 a:[block]'
[FAIL] T50-resume-idempotent (40ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 13 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 60155 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 13.', 'TestBot joined the game', 'TestBot joined the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (99931ms)
------------------------------------------------------------------------
42/46 passed, 4 failed, 0 not run in 1320.6s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T33 T49 T50 T52
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[FAIL] T52-conflict-skip-is-reported (9938ms)
       place failed: {'id': 54, 'ok': False, 'error': 'no reference block'}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58754ms)
       [crash] //set gave no completion reply (attempt 1/3): ['Make a region selection first.', 'TestBot joined the game']
       [crash] //set gave no completion reply (attempt 2/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] //set gave no completion reply (attempt 3/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game', 'TestBotB left the game']
       [resume] op=15 plan=24064 applied=8192 pending=15872
       [coverage] region events=27648 plan rows=24064 uncovered=3584 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 48272, 'seq': 48649, 'time': 1796165222808, 'x': 773, 'y': -58, 'z': 741, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48273, 'seq': 48650, 'time': 1796165222808, 'x': 774, 'y': -57, 'z': 745, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48274, 'seq': 48651, 'time': 1796165222808, 'x': 795, 'y': -59, 'z': 706, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48275, 'seq': 48652, 'time': 1796165222808, 'x': 771, 'y': -57, 'z': 736, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48276, 'seq': 48653, 'time': 1796165222808, 'x': 792, 'y': -57, 'z': 712, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48277, 'seq': 48654, 'time': 1796165222808, 'x': 790, 'y': -58, 'z': 751, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48278, 'seq': 48655, 'time': 1796165222808, 'x': 780, 'y': -57, 'z': 738, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48279, 'seq': 48656, 'time': 1796165222808, 'x': 791, 'y': -59, 'z': 739, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48280, 'seq': 48657, 'time': 1796165222808, 'x': 781, 'y': -58, 'z': 746, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48281, 'seq': 48658, 'time': 1796165222808, 'x': 784, 'y': -57, 'z': 716, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48282, 'seq': 48659, 'time': 1796165222808, 'x': 771, 'y': -57, 'z': 711, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
       [coverage] uncovered {'id': 48283, 'seq': 48660, 'time': 1796165222808, 'x': 776, 'y': -59, 'z': 730, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: []
[FAIL] T49-resume-after-crash (108833ms)
       an edit the plan skipped with no superseding event is a selection defect: [{'id': 48272, 'seq': 48649, 'time': 1796165222808, 'x': 773, 'y': -58, 'z': 741, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 48273, 'seq': 48650, 'time': 1796165222808, 'x': 774, 'y': -57, 'z': 745, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 48274, 'seq': 48651, 'time': 1796165222808, 'x': 795, 'y': -59, 'z': 706, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 48275, 'seq': 48652, 'time': 1796165222808, 'x': 771, 'y': -57, 'z': 736, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 48276, 'seq': 48653, 'time': 1796165222808, 'x': 792, 'y': -57, 'z': 712, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 48277, 'seq': 48654, 'time': 1796165222808, 'x': 790, 'y': -58, 'z': 751, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}]: expected 0, got 3584
[FAIL] T50-resume-idempotent (34ms)
       T49 must have completed a resume for this test to mean anything
------------------------------------------------------------------------
2/5 passed, 3 failed, 0 not run in 177.6s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T22_28_48_384Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 11s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 22:28 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[22:29:16 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:29:19 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3157ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:29:35 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:29:49 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:29:49 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:29:49 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[22:29:50 INFO]: [Chronicle] WorldEdit integration attached.
[22:29:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 612ms (backend=sqlite, server-id=server-1, locale=en_US)
[22:32:07 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:32:10 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:45:51 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:45:51 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:45:51 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:46:17 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:46:25 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:46:26 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:46:26 INFO]: [Chronicle] [Chronicle] replayed 341 spilled records; archive kept at overflow.spill.replayed-1796165186557
[22:46:26 INFO]: [Chronicle] Recovered 341 records from the overflow spill file.
[22:46:27 INFO]: [Chronicle] WorldEdit integration attached.
[22:46:27 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1426ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:47:57 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:48:05 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:48:05 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:48:05 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:48:06 INFO]: [Chronicle] WorldEdit integration attached.
[22:48:06 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 881ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:51:27 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:51:35 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:51:35 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:51:36 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:51:36 INFO]: [Chronicle] WorldEdit integration attached.
[22:51:36 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1210ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:54:41 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:54:49 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:54:49 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:54:49 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:54:50 INFO]: [Chronicle] WorldEdit integration attached.
[22:54:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 878ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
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
[bot] CHAT TestBot joined the game
[bot] spawned at (748.5, -59, 748.5)
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
@@{"id":4,"ok":true,"ready":false,"pos":{"x":null,"y":-59,"z":null}}
@@{"id":5,"ok":true,"ready":false,"pos":{"x":null,"y":-59,"z":null}}
@@{"id":6,"ok":true,"ready":false,"pos":{"x":null,"y":-59,"z":null}}
@@{"id":7,"ok":true,"ready":false,"pos":{"x":null,"y":-59,"z":null}}
[bot] login as TestBot
PartialReadError: Read error for undefined : Missing characters in string, found size is 108271 expected size was 114625
    at new ExtendableError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:63:13)
    at new PartialReadError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:70:5)
    at Object.string (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:106:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
@@{"id":8,"ok":true,"ready":false,"pos":{"x":0,"y":0,"z":0}}
[bot] CHAT TestBot joined the game
[bot] spawned at (748.5, -59, 748.5)
@@{"id":9,"ok":true,"ready":true,"pos":{"x":748.5,"y":-59,"z":748.5}}
@@{"id":10,"ok":true,"ready":true,"pos":{"x":748.5,"y":-59,"z":748.5}}
--- .testbot/bot-25581.out ---
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
[bot] control API on 25581
[bot] login as TestBotB
PartialReadError: Read error for undefined : Missing characters in string, found size is 108271 expected size was 114625
    at new ExtendableError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:63:13)
    at new PartialReadError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:70:5)
    at Object.string (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:106:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (0.08383427881131264, -59.72481598955059, -6.600084123728821)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":0.08383427881131264,"y":-60,"z":-6.600084123728821}}
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
@@{"id":2,"ok":true,"ready":true,"pos":{"x":0.08383427881131264,"y":-60,"z":-6.600084123728821}}
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
@@{"id":3,"ok":true,"ready":true,"pos":{"x":0.08383427881131264,"y":-60,"z":-6.600084123728821}}
```

## Player connections (server view)

```
[22:54:52] [Server thread/INFO]: TestBot joined the game
[22:54:53] [Server thread/INFO]: TestBot[/127.0.0.1:48778] logged in with entity id 220 at ([world]748.5, -59.0, 748.5)
[22:54:55] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:54:55] [Server thread/INFO]: TestBot left the game
[22:54:57] [Server thread/INFO]: TestBot joined the game
[22:54:57] [Server thread/INFO]: TestBot[/127.0.0.1:50276] logged in with entity id 291 at ([world]748.5, -59.0, 748.5)
[22:54:59] [Server thread/INFO]: TestBotB joined the game
[22:54:59] [Server thread/INFO]: TestBotB[/127.0.0.1:50278] logged in with entity id 292 at ([world]0.08383427881131264, -59.72481598955059, -6.600084123728821)
[22:55:00] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:55:01] [Server thread/INFO]: TestBot left the game
[22:55:03] [Server thread/INFO]: TestBot joined the game
[22:55:03] [Server thread/INFO]: TestBot[/127.0.0.1:36246] logged in with entity id 347 at ([world]748.5, -59.0, 748.5)
[22:55:06] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:55:06] [Server thread/INFO]: TestBot left the game
[22:55:08] [Server thread/INFO]: TestBot joined the game
[22:55:08] [Server thread/INFO]: TestBot[/127.0.0.1:36260] logged in with entity id 420 at ([world]748.5, -59.0, 748.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (7064ms)
[PASS] T02-block-break-capture (3507ms)
[PASS] T03-blockstate-fidelity (4821ms)
[PASS] T04-rollback-basic (10603ms)
[PASS] T05-restore-basic (6536ms)
[PASS] T07-conflict-skip-policy (11316ms)
[FAIL] T52-conflict-skip-is-reported (17017ms)
[PASS] T08-container-transactions (6491ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17137ms)
[PASS] T11-sign-text (4726ms)
[PASS] T12-multiblock-door (3623ms)
[PASS] T13-integrity-verify (3072ms)
[PASS] T14-checkpoint-roundtrip (15960ms)
[PASS] T15-permission-separation (3311ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3642ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (5167ms)
[PASS] T22-worldedit-integration (16250ms)
[PASS] T24-hash-chain-tamper-detection (9657ms)
[PASS] T25-overwrite-permission-gate (3799ms)
[PASS] T26-purge-safety (6064ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (73799ms)
[PASS] T29-recovery-after-crash (11128ms)
[PASS] T32-undo-inventory-owner-not-requester (21659ms)
[PASS] T31-version-subcommand (101ms)
[PASS] T30-multiblock-partner-capture (15292ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (162764ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (25791ms)
[PASS] T36-concurrent-actors-attribution (34070ms)
[PASS] T37-perf-counters-reconcile (554ms)
[PASS] T38-shutdown-under-load-durability (74041ms)
[PASS] T39-db-unavailable-spill-and-replay (169713ms)
[PASS] T40-worker-exception-spill-and-replay (77314ms)
[PASS] T41-disk-full-fails-visibly (81717ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92139ms)
[FAIL] T49-resume-after-crash (216461ms)
[FAIL] T50-resume-idempotent (40ms)
[PASS] T51-resume-refuses-conflict (99931ms)
retrying failed tests: T33 T49 T50 T52
[FAIL] T52-conflict-skip-is-reported (9938ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58754ms)
[FAIL] T49-resume-after-crash (108833ms)
[FAIL] T50-resume-idempotent (34ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 40,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T52-conflict-skip-is-reported"
  ],
  "jar_sha256": [
    "c0393b57f5481a35d04bd9efe6e779feaebfd821d6bf12ce26c134b89c1f39b7"
  ]
}
```
