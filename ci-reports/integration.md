# Real-server integration evidence

Run: 46495900110  Commit: 8f5a3f8b470840095c504e7338453ce7bdab3b08
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7191ms)
[PASS] T02-block-break-capture (2767ms)
[PASS] T03-blockstate-fidelity (5107ms)
[PASS] T04-rollback-basic (10856ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11659ms)
[PASS] T08-container-transactions (7637ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (17310ms)
[PASS] T11-sign-text (4928ms)
[PASS] T12-multiblock-door (3039ms)
[PASS] T13-integrity-verify (3073ms)
[PASS] T14-checkpoint-roundtrip (16446ms)
[PASS] T15-permission-separation (3341ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3631ms)
[PASS] T19-inventory-restore (2136ms)
[PASS] T21-multi-click-no-double-count (5267ms)
[PASS] T22-worldedit-integration (18997ms)
[PASS] T24-hash-chain-tamper-detection (10862ms)
[PASS] T25-overwrite-permission-gate (3812ms)
[PASS] T26-purge-safety (6035ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (71934ms)
[PASS] T29-recovery-after-crash (17520ms)
[PASS] T32-undo-inventory-owner-not-requester (27738ms)
[PASS] T31-version-subcommand (92ms)
[FAIL] T30-multiblock-partner-capture (15557ms)
       lower half restored: expected 'oak_door', got None
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (59509ms)
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35836ms)
[PASS] T36-concurrent-actors-attribution (32478ms)
[PASS] T37-perf-counters-reconcile (515ms)
       queue depth at stop=0 peak=2359 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (74379ms)
[PASS] T39-db-unavailable-spill-and-replay (169716ms)
[PASS] T40-worker-exception-spill-and-replay (74762ms)
[PASS] T41-disk-full-fails-visibly (85364ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (171116ms)
       TimeoutError: timed out
------------------------------------------------------------------------
39/41 passed in 989.3s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T19_30_56_094Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Nov 30 19:30 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[19:31:24 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[19:31:27 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 3210ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[19:31:42 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[19:31:55 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[19:31:55 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[19:31:55 INFO]: [Chronicle] WorldEdit integration attached.
[19:31:55 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 620ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:33:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[19:34:00 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[19:46:22 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[19:46:22 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[19:46:22 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[19:46:23 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[19:46:23 INFO]: [Chronicle] Disabling Chronicle v1.1.0
[19:46:23 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[19:46:48 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[19:46:56 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[19:46:57 INFO]: [Chronicle] [Chronicle] replayed 414 spilled records; archive kept at overflow.spill.replayed-1796068017019
[19:46:57 INFO]: [Chronicle] Recovered 414 records from the overflow spill file.
[19:46:57 INFO]: [Chronicle] WorldEdit integration attached.
[19:46:57 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 1688ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[19:46:57] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 414 spilled records; archive kept at overflow.spill.replayed-1796068017019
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
@@{"id":11,"ok":true,"name":"air"}
@@{"id":12,"ok":true}
[bot] CHAT Teleported TestBot to 32013.500000, -59.000000, 1002.500000
@@{"id":13,"ok":true,"pos":{"x":32013.5,"y":-60,"z":1002.5}}
@@{"id":14,"ok":true,"name":"air"}
@@{"id":15,"ok":true}
[bot] CHAT Teleported TestBot to 32014.500000, -59.000000, 1002.500000
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
@@{"id":16,"ok":true,"pos":{"x":null,"y":null,"z":null}}
@@{"id":17,"ok":true,"name":"air"}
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
[bot] spawned at (32014.30246792991, -59.308927370438845, 1002.8057402375731)
--- .testbot/bot-25581.out ---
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
[bot] spawned at (27024.547209065997, -60, 1034.2867633319765)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.547209065997,"y":-60,"z":1034.2867633319765}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.547209065997,"y":-60,"z":1034.2867633319765}}
[bot] CHAT [TestBot: Changed the block at 32012, -60, 1000]
[bot] CHAT [TestBot: Changed the block at 32013, -60, 1000]
[bot] CHAT [TestBot: Changed the block at 32014, -60, 1000]
[bot] CHAT [TestBot: Gave 8 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 32012.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32013.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32014.500000, -59.000000, 1002.500000]
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
```

## Player connections (server view)

```
[19:47:01] [Server thread/INFO]: TestBot joined the game
[19:47:01] [Server thread/INFO]: TestBot[/127.0.0.1:58828] logged in with entity id 199 at ([world]32000.5, -60.0, 1010.5)
[19:47:05] [Server thread/INFO]: TestBotB joined the game
[19:47:05] [Server thread/INFO]: TestBotB[/127.0.0.1:58840] logged in with entity id 220 at ([world]27024.547209065997, -60.0, 1034.2867633319765)
[19:47:16] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:47:16] [Server thread/INFO]: TestBot left the game
[19:47:18] [Server thread/INFO]: TestBot joined the game
[19:47:18] [Server thread/INFO]: TestBot[/127.0.0.1:49920] logged in with entity id 259 at ([world]32014.30246792991, -59.308927370438845, 1002.8057402375731)
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 37,
  "failed": [
    "T30-multiblock-partner-capture",
    "T42-sequence-monotonic-across-spill-replay"
  ],
  "jar_sha256": [
    "cabe4defd845703d7eaeeca3263bb2ba3fa2675df2ddd13659b35430d4ac730e"
  ]
}
```
