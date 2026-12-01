# Real-server integration evidence

Run: 46748157861  Commit: 8f6f0e831b48bef21be528a06124052627488177
Paper: 1.21 build 130

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6642ms)
[PASS] T02-block-break-capture (2673ms)
[PASS] T03-blockstate-fidelity (4490ms)
[PASS] T04-rollback-basic (10551ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (11244ms)
[PASS] T08-container-transactions (7409ms)
[PASS] T09-lookup-filters (20ms)
[PASS] T10-undo-journal (17065ms)
[PASS] T11-sign-text (4600ms)
[PASS] T12-multiblock-door (3461ms)
[PASS] T13-integrity-verify (3045ms)
[PASS] T14-checkpoint-roundtrip (15905ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (20ms)
[PASS] T17-i18n-completeness (23ms)
[PASS] T18-italian-locale-live (3582ms)
[PASS] T19-inventory-restore (2142ms)
[PASS] T21-multi-click-no-double-count (5147ms)
[PASS] T22-worldedit-integration (16405ms)
[PASS] T24-hash-chain-tamper-detection (9633ms)
[PASS] T25-overwrite-permission-gate (3776ms)
[PASS] T26-purge-safety (6042ms)
[PASS] T27-unbounded-query-refusal (2019ms)
[PASS] T28-crash-recovery (56517ms)
[PASS] T29-recovery-after-crash (10903ms)
[PASS] T32-undo-inventory-owner-not-requester (16375ms)
[PASS] T31-version-subcommand (58ms)
[PASS] T30-multiblock-partner-capture (15137ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (89917ms)
[PASS] T34-payload-format-coexistence (21ms)
[PASS] T35-burst-no-loss-and-ordering (35522ms)
[PASS] T36-concurrent-actors-attribution (32308ms)
[PASS] T37-perf-counters-reconcile (476ms)
       queue depth at stop=0 peak=2956 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57824ms)
[PASS] T39-db-unavailable-spill-and-replay (155435ms)
[PASS] T40-worker-exception-spill-and-replay (60098ms)
[PASS] T41-disk-full-fails-visibly (64976ms)
[PASS] T42-sequence-monotonic-across-spill-replay (70109ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 14080/27648 processed, 14080 applied, 0 skipped.']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (73777ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (7069ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.']
[PASS] T51-resume-refuses-conflict (174411ms)
------------------------------------------------------------------------
45/45 passed, 0 failed, 0 not run in 1066.6s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T21_23_11_777Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 6s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 21:23 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[21:23:27 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:23:29 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2191ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:23:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:23:45 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:23:45 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:23:45 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[21:23:45 INFO]: [Chronicle] WorldEdit integration attached.
[21:23:45 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 414ms (backend=sqlite, server-id=server-1, locale=en_US)
[21:25:44 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:25:46 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[21:36:53 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[21:36:54 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[21:36:55 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[21:36:55 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:37:12 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:37:16 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:37:17 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:37:17 INFO]: [Chronicle] [Chronicle] replayed 300 spilled records; archive kept at overflow.spill.replayed-1796161037066
[21:37:17 INFO]: [Chronicle] Recovered 300 records from the overflow spill file.
[21:37:17 INFO]: [Chronicle] WorldEdit integration attached.
[21:37:17 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 549ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:38:20 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:38:25 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:38:25 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:38:25 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:38:25 INFO]: [Chronicle] WorldEdit integration attached.
[21:38:25 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 438ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:39:48 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:39:52 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:39:52 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:39:52 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:39:52 INFO]: [Chronicle] WorldEdit integration attached.
[21:39:52 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 464ms (backend=sqlite, server-id=server-1, locale=en_US)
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
@@{"id":39,"ok":true,"ready":false,"pos":{"x":null,"y":null,"z":null}}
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
[bot] CHAT TestBot joined the game
[bot] spawned at (3.5, -60, -6.5)
@@{"id":40,"ok":true,"ready":true,"pos":{"x":3.5,"y":-60,"z":-6.5}}
@@{"id":41,"ok":true,"ready":true,"pos":{"x":3.5,"y":-60,"z":-6.5}}
[bot] CHAT TestBotB joined the game
@@{"id":42,"ok":true,"ready":true,"pos":{"x":3.5,"y":-60,"z":-6.5}}
[bot] CHAT [Rcon: Changed the block at 1212, -57, 1200]
@@{"id":43,"ok":true,"ready":true,"pos":{"x":3.5,"y":-60,"z":-6.5}}
[bot] CHAT Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable
[bot] CHAT   - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air
[bot] CHAT Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.
@@{"id":44,"ok":true,"messages":["Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable","  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air","Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14."]}
--- .testbot/bot-25581.out ---
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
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
[bot] spawned at (27024.36477103386, -60, 1034.3285016057844)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.36477103386,"y":-60,"z":1034.3285016057844}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.36477103386,"y":-60,"z":1034.3285016057844}}
[bot] CHAT [Rcon: Changed the block at 1212, -57, 1200]
```

## Player connections (server view)

```
[21:41:00] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:41:00] [Server thread/INFO]: TestBot left the game
[21:41:02] [Server thread/INFO]: TestBot joined the game
[21:41:02] [Server thread/INFO]: TestBot[/127.0.0.1:47284] logged in with entity id 231 at ([world]1248.5, -59.0, 1248.5)
[21:41:05] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:41:05] [Server thread/INFO]: TestBot left the game
[21:41:07] [Server thread/INFO]: TestBot joined the game
[21:41:07] [Server thread/INFO]: TestBot[/127.0.0.1:47294] logged in with entity id 232 at ([world]1248.5, -59.0, 1248.5)
[21:41:10] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:41:10] [Server thread/INFO]: TestBot left the game
[21:41:12] [Server thread/INFO]: TestBot joined the game
[21:41:12] [Server thread/INFO]: TestBot[/127.0.0.1:43510] logged in with entity id 239 at ([world]1248.5, -59.0, 1248.5)
[21:41:15] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:41:15] [Server thread/INFO]: TestBot left the game
[21:41:17] [Server thread/INFO]: TestBot joined the game
[21:41:17] [Server thread/INFO]: TestBot[/127.0.0.1:43520] logged in with entity id 241 at ([world]1248.5, -59.0, 1248.5)
[21:41:20] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:41:20] [Server thread/INFO]: TestBot left the game
[21:41:22] [Server thread/INFO]: TestBot joined the game
[21:41:22] [Server thread/INFO]: TestBot[/127.0.0.1:34392] logged in with entity id 245 at ([world]1248.5, -59.0, 1248.5)
[21:41:25] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:41:25] [Server thread/INFO]: TestBot left the game
[21:41:27] [Server thread/INFO]: TestBot joined the game
[21:41:27] [Server thread/INFO]: TestBot[/127.0.0.1:42878] logged in with entity id 251 at ([world]1248.5, -59.0, 1248.5)
[21:41:30] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:41:30] [Server thread/INFO]: TestBot left the game
[21:41:33] [Server thread/INFO]: TestBot joined the game
[21:41:33] [Server thread/INFO]: TestBot[/127.0.0.1:42880] logged in with entity id 257 at ([world]3.5, -60.0, -6.5)
[21:41:37] [Server thread/INFO]: TestBotB joined the game
[21:41:37] [Server thread/INFO]: TestBotB[/127.0.0.1:48382] logged in with entity id 278 at ([world]27024.36477103386, -60.0, 1034.3285016057844)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6642ms)
[PASS] T02-block-break-capture (2673ms)
[PASS] T03-blockstate-fidelity (4490ms)
[PASS] T04-rollback-basic (10551ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (11244ms)
[PASS] T08-container-transactions (7409ms)
[PASS] T09-lookup-filters (20ms)
[PASS] T10-undo-journal (17065ms)
[PASS] T11-sign-text (4600ms)
[PASS] T12-multiblock-door (3461ms)
[PASS] T13-integrity-verify (3045ms)
[PASS] T14-checkpoint-roundtrip (15905ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (20ms)
[PASS] T17-i18n-completeness (23ms)
[PASS] T18-italian-locale-live (3582ms)
[PASS] T19-inventory-restore (2142ms)
[PASS] T21-multi-click-no-double-count (5147ms)
[PASS] T22-worldedit-integration (16405ms)
[PASS] T24-hash-chain-tamper-detection (9633ms)
[PASS] T25-overwrite-permission-gate (3776ms)
[PASS] T26-purge-safety (6042ms)
[PASS] T27-unbounded-query-refusal (2019ms)
[PASS] T28-crash-recovery (56517ms)
[PASS] T29-recovery-after-crash (10903ms)
[PASS] T32-undo-inventory-owner-not-requester (16375ms)
[PASS] T31-version-subcommand (58ms)
[PASS] T30-multiblock-partner-capture (15137ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (89917ms)
[PASS] T34-payload-format-coexistence (21ms)
[PASS] T35-burst-no-loss-and-ordering (35522ms)
[PASS] T36-concurrent-actors-attribution (32308ms)
[PASS] T37-perf-counters-reconcile (476ms)
[PASS] T38-shutdown-under-load-durability (57824ms)
[PASS] T39-db-unavailable-spill-and-replay (155435ms)
[PASS] T40-worker-exception-spill-and-replay (60098ms)
[PASS] T41-disk-full-fails-visibly (64976ms)
[PASS] T42-sequence-monotonic-across-spill-replay (70109ms)
[PASS] T49-resume-after-crash (73777ms)
[PASS] T50-resume-idempotent (7069ms)
[PASS] T51-resume-refuses-conflict (174411ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 42,
  "failed": [],
  "jar_sha256": [
    "6cd352aa7c4f24cc532b65d06fd0642a6a68f2c0df1ac4b51028e497abb7ef06"
  ]
}
```
