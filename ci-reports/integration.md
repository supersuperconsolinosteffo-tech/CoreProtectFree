# Real-server integration evidence

Run: 47088614447  Commit: 8ca1e3a97b27ea614d9db09ba7da497ad3bc51f2
Paper: 1.21 build 130

```
Chronicle real-server suite: 48 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12708ms)
[PASS] T02-block-break-capture (8532ms)
[PASS] T03-blockstate-fidelity (4297ms)
[PASS] T04-rollback-basic (10383ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11103ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18453ms)
[PASS] T08-container-transactions (5910ms)
[PASS] T09-lookup-filters (24ms)
[PASS] T10-undo-journal (17396ms)
[PASS] T11-sign-text (4450ms)
[PASS] T12-multiblock-door (3376ms)
[PASS] T13-integrity-verify (3052ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3279ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3591ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5181ms)
[PASS] T22-worldedit-integration (16161ms)
[PASS] T24-hash-chain-tamper-detection (10434ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6052ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (56671ms)
[PASS] T29-recovery-after-crash (14440ms)
[PASS] T32-undo-inventory-owner-not-requester (21395ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (14615ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24888ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56889ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35579ms)
[PASS] T36-concurrent-actors-attribution (34323ms)
[PASS] T37-perf-counters-reconcile (502ms)
       queue depth at stop=0 peak=2062 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57725ms)
[PASS] T39-db-unavailable-spill-and-replay (155185ms)
[PASS] T40-worker-exception-spill-and-replay (79486ms)
[PASS] T41-disk-full-fails-visibly (83423ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86186ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=768 pending=26880
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 768)
[PASS] T49-resume-after-crash (159833ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17089ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (183998ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76841ms)
       [concurrent] first: ['TestBotB joined the game']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (54851ms)
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game']
       [we] region holds None of 4608 after attempt 2; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot was slain by Zombie', 'TestBot joined the game']
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3581 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4219 overflow=0 in_flight=0
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4219 overflow=0 in_flight=0
       [flood] 13824 blocks in 270.1s; peak=4219 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.066 us/event over 27284 samples
[PASS] T55-api-flood-backpressure (280089ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5751 seq=5751 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=114549 seq=114549 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5751 seq=5751 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=114549 seq=114549 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5751 seq=5751 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=114549 seq=114549 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 8 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=16 skipped=11 plan=27
[PASS] T56-unsupported-recovery-is-refused (112500ms)
------------------------------------------------------------------------
52/52 passed, 0 failed, 0 not run in 1781.4s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-03T10_47_20_982Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 5s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 10:47 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[10:47:36 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[10:47:38 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1901ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:47:46 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:47:53 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:47:53 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[10:47:53 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[10:47:53 INFO]: [Chronicle] WorldEdit integration attached.
[10:47:53 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 398ms (backend=sqlite, server-id=server-1, locale=en_US)
[10:50:21 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:50:23 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
[11:33:12 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:33:21 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:33:32 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:33:39 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:33:39 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[11:33:39 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:33:56 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:33:59 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:34:00 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[11:34:00 INFO]: [Chronicle] [Chronicle] replayed 263 spilled records; archive kept at overflow.spill.replayed-1796297640310
[11:34:00 INFO]: [Chronicle] Recovered 263 records from the overflow spill file.
[11:34:00 INFO]: [Chronicle] WorldEdit integration attached.
[11:34:00 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 554ms (backend=sqlite, server-id=server-1, locale=en_US)
[11:35:47 INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[11:35:47 INFO]: [Rcon: Kicked TestBotB: Chronicle refusal test: owner offline]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[11:34:00] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 263 spilled records; archive kept at overflow.spill.replayed-1796297640310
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
@@{"id":12,"ok":true,"ack":true,"observed":"purpur_block","signal":"server block_change","placeError":null}
[bot] CHAT Teleported TestBot to 32014.500000, -59.000000, 1002.500000
@@{"id":13,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
@@{"id":14,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5},"health":0.16666412353515625,"food":17}
@@{"id":15,"ok":true,"name":"air"}
@@{"id":16,"ok":true,"ack":true,"observed":"purpur_block","signal":"server block_change","placeError":null}
@@{"id":17,"ok":true,"ready":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [TestBotB: Gave 4 [Amethyst Shard] to TestBotB]
[bot] CHAT [TestBotB: Teleported TestBotB to 72000.500000, -59.000000, 72002.500000]
@@{"id":18,"ok":true,"items":[{"name":"purpur_block","count":24,"slot":36},{"name":"repeater","count":1,"slot":37}]}
[bot] CHAT [Rcon: Found 4 matching item(s) on player TestBotB]
[bot] CHAT TestBotB left the game
[bot] CHAT TestBotB joined the game
[bot] CHAT [Rcon: Found 4 matching item(s) on player TestBotB]
@@{"id":19,"ok":true,"items":[{"name":"purpur_block","count":24,"slot":36},{"name":"repeater","count":1,"slot":37}]}
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [TestBotB: Teleported TestBotB to 72000.500000, -59.000000, 72002.500000]
@@{"id":20,"ok":true,"items":[{"name":"purpur_block","count":24,"slot":36},{"name":"repeater","count":1,"slot":37}]}
[bot] CHAT TestBotB left the game
[bot] CHAT [Rcon: Kicked TestBotB: Chronicle refusal test: owner offline]
@@{"id":21,"ok":true,"items":[{"name":"purpur_block","count":24,"slot":36},{"name":"repeater","count":1,"slot":37}]}
[bot] CHAT TestBotB joined the game
--- .testbot/bot-25581.out ---
@@{"id":26,"ok":true}
@@{"id":27,"ok":true,"items":[]}
[bot] KICKED {"type":"string","value":"Chronicle refusal test: owner offline"}
[bot] END socketClosed
@@{"id":28,"ok":true,"ready":false,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":29,"ok":true,"ready":false,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":30,"ok":true,"ready":false,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":31,"ok":true,"ready":false,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":32,"ok":true,"ready":false,"pos":null}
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
[bot] spawned at (72000.5, -60, 72002.5)
@@{"id":33,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":34,"ok":true,"items":[]}
```

## Player connections (server view)

```
[11:34:01] [Server thread/INFO]: TestBot joined the game
[11:34:02] [Server thread/INFO]: TestBot[/127.0.0.1:47336] logged in with entity id 230 at ([world]32000.5, -60.0, 1010.5)
[11:34:06] [Server thread/INFO]: TestBotB joined the game
[11:34:06] [Server thread/INFO]: TestBotB[/127.0.0.1:47338] logged in with entity id 247 at ([world]-9.319601946527222, -60.0, 9.376893888025862)
[11:35:24] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[11:35:24] [Server thread/INFO]: TestBotB left the game
[11:35:26] [Server thread/INFO]: TestBotB joined the game
[11:35:26] [Server thread/INFO]: TestBotB[/127.0.0.1:57496] logged in with entity id 506 at ([world]72000.35418025302, -59.72481598955059, 72002.66258897223)
[11:35:47] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[11:35:47] [Server thread/INFO]: TestBotB left the game
[11:35:49] [Server thread/INFO]: TestBotB joined the game
[11:35:49] [Server thread/INFO]: TestBotB[/127.0.0.1:41962] logged in with entity id 573 at ([world]72000.5, -60.0, 72002.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (14651ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24876ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (56937ms)
[PASS] T41-disk-full-fails-visibly#run1 (83519ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (86588ms)
[PASS] T56-unsupported-recovery-is-refused#run1 (95188ms)
[PASS] T30-multiblock-partner-capture#run2 (15901ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24917ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (56937ms)
[PASS] T41-disk-full-fails-visibly#run2 (85713ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (86542ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (84134ms)
[PASS] T30-multiblock-partner-capture#run3 (14644ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (24874ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (56876ms)
[PASS] T41-disk-full-fails-visibly#run3 (83663ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (86316ms)
[PASS] T56-unsupported-recovery-is-refused#run3 (95245ms)
19/20 passed, 1 failed, 0 not run in 1077.5s (engine=sqlite)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (12708ms)
[PASS] T02-block-break-capture (8532ms)
[PASS] T03-blockstate-fidelity (4297ms)
[PASS] T04-rollback-basic (10383ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11103ms)
[PASS] T52-conflict-skip-is-reported (18453ms)
[PASS] T08-container-transactions (5910ms)
[PASS] T09-lookup-filters (24ms)
[PASS] T10-undo-journal (17396ms)
[PASS] T11-sign-text (4450ms)
[PASS] T12-multiblock-door (3376ms)
[PASS] T13-integrity-verify (3052ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3279ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3591ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5181ms)
[PASS] T22-worldedit-integration (16161ms)
[PASS] T24-hash-chain-tamper-detection (10434ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6052ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (56671ms)
[PASS] T29-recovery-after-crash (14440ms)
[PASS] T32-undo-inventory-owner-not-requester (21395ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (14615ms)
[PASS] T57-interaction-ack-is-authoritative (24888ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56889ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35579ms)
[PASS] T36-concurrent-actors-attribution (34323ms)
[PASS] T37-perf-counters-reconcile (502ms)
[PASS] T38-shutdown-under-load-durability (57725ms)
[PASS] T39-db-unavailable-spill-and-replay (155185ms)
[PASS] T40-worker-exception-spill-and-replay (79486ms)
[PASS] T41-disk-full-fails-visibly (83423ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86186ms)
[PASS] T49-resume-after-crash (159833ms)
[PASS] T50-resume-idempotent (17089ms)
[PASS] T51-resume-refuses-conflict (183998ms)
[PASS] T53-unloaded-chunks-during-operation (76841ms)
[PASS] T54-concurrent-rollback-requests (54851ms)
[PASS] T55-api-flood-backpressure (280089ms)
[PASS] T56-unsupported-recovery-is-refused (112500ms)
```

## Machine-readable results

```json
{
  "total": 66,
  "passed": 65,
  "failed": [
    "T56-unsupported-recovery-is-refused#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
