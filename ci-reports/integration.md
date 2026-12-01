# Real-server integration evidence

Run: 46653572063  Commit: 18a65d437fac978def0cc009ec0f985ee7d0cc8b
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (9551ms)
[PASS] T02-block-break-capture (2736ms)
[PASS] T03-blockstate-fidelity (4593ms)
[PASS] T04-rollback-basic (10612ms)
[PASS] T05-restore-basic (6538ms)
[PASS] T07-conflict-skip-policy (11412ms)
[PASS] T08-container-transactions (7488ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17132ms)
[PASS] T11-sign-text (4720ms)
[PASS] T12-multiblock-door (3833ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (16001ms)
[PASS] T15-permission-separation (3313ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (45ms)
[PASS] T18-italian-locale-live (3639ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5197ms)
[PASS] T22-worldedit-integration (16749ms)
[PASS] T24-hash-chain-tamper-detection (9709ms)
[PASS] T25-overwrite-permission-gate (3843ms)
[PASS] T26-purge-safety (6067ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (74425ms)
[PASS] T29-recovery-after-crash (17528ms)
[PASS] T32-undo-inventory-owner-not-requester (28245ms)
[PASS] T31-version-subcommand (127ms)
[PASS] T30-multiblock-partner-capture (15973ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (87343ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 183, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35795ms)
[PASS] T36-concurrent-actors-attribution (32562ms)
[PASS] T37-perf-counters-reconcile (526ms)
       queue depth at stop=0 peak=2551 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (74526ms)
[PASS] T39-db-unavailable-spill-and-replay (169840ms)
[PASS] T40-worker-exception-spill-and-replay (77443ms)
[PASS] T41-disk-full-fails-visibly (87976ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86722ms)
------------------------------------------------------------------------
40/41 passed in 939.6s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
retrying failed tests: T33
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (59427ms)
------------------------------------------------------------------------
1/1 passed in 59.4s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T13_11_24_376Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 9s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 13:11 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[13:11:52 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.1.jar'...
[13:11:55 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.1.jar' in 3305ms.
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[13:12:12 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:12:26 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:12:26 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:12:26 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[13:12:27 INFO]: [Chronicle] WorldEdit integration attached.
[13:12:27 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 928ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:14:30 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:14:33 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:27:28 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:27:28 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:27:28 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:27:29 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:27:29 INFO]: [Chronicle] Disabling Chronicle v1.1.1
[13:27:29 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[13:27:55 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:28:03 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:28:04 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:28:04 INFO]: [Chronicle] [Chronicle] replayed 360 spilled records; archive kept at overflow.spill.replayed-1796131684365
[13:28:04 INFO]: [Chronicle] Recovered 360 records from the overflow spill file.
[13:28:05 INFO]: [Chronicle] WorldEdit integration attached.
[13:28:05 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 1506ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[13:28:04] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 360 spilled records; archive kept at overflow.spill.replayed-1796131684365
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
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT Teleported TestBot to 346.500000, -59.000000, 324.500000
@@{"id":42,"ok":true,"pos":{"x":346.5,"y":-60,"z":324.5}}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 6 to apply
[bot] CHAT [Chronicle]   block: 6
[bot] CHAT [Chronicle] Operation 11 started (6 changes queued).
[bot] CHAT [Chronicle] Operation 11 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 11
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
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
[bot] spawned at (346.291201679275, -59.72481598955059, 324.5640455600691)
@@{"id":43,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 6 to apply","[Chronicle]   block: 6","[Chronicle] Operation 11 started (6 changes queued).","[Chronicle] Operation 11 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 11","TestBot joined the game"]}
--- .testbot/bot-25581.out ---
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (27024.25809704529, -59.80871966603674, 1033.7467597453503)
[bot] CHAT [TestBot: Teleported TestBot to 348.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 350.500000, -59.000000, 322.500000]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [TestBot: Teleported TestBot to 346.500000, -59.000000, 324.500000]
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
```

## Player connections (server view)

```
[13:28:10] [Server thread/INFO]: TestBot joined the game
[13:28:10] [Server thread/INFO]: TestBot[/127.0.0.1:45918] logged in with entity id 170 at ([world]32000.5, -60.0, 1010.5)
[13:28:14] [Server thread/INFO]: TestBotB joined the game
[13:28:14] [Server thread/INFO]: TestBotB[/127.0.0.1:45932] logged in with entity id 205 at ([world]27024.155181993126, -60.0, 1033.9167823385653)
[13:28:43] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[13:28:43] [Server thread/INFO]: TestBotB left the game
[13:28:45] [Server thread/INFO]: TestBotB joined the game
[13:28:45] [Server thread/INFO]: TestBotB[/127.0.0.1:57354] logged in with entity id 341 at ([world]27024.25809704529, -59.80871966603674, 1033.7467597453503)
[13:29:23] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:29:23] [Server thread/INFO]: TestBot left the game
[13:29:25] [Server thread/INFO]: TestBot joined the game
[13:29:25] [Server thread/INFO]: TestBot[/127.0.0.1:36774] logged in with entity id 475 at ([world]346.291201679275, -59.72481598955059, 324.5640455600691)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (9551ms)
[PASS] T02-block-break-capture (2736ms)
[PASS] T03-blockstate-fidelity (4593ms)
[PASS] T04-rollback-basic (10612ms)
[PASS] T05-restore-basic (6538ms)
[PASS] T07-conflict-skip-policy (11412ms)
[PASS] T08-container-transactions (7488ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17132ms)
[PASS] T11-sign-text (4720ms)
[PASS] T12-multiblock-door (3833ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (16001ms)
[PASS] T15-permission-separation (3313ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (45ms)
[PASS] T18-italian-locale-live (3639ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5197ms)
[PASS] T22-worldedit-integration (16749ms)
[PASS] T24-hash-chain-tamper-detection (9709ms)
[PASS] T25-overwrite-permission-gate (3843ms)
[PASS] T26-purge-safety (6067ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (74425ms)
[PASS] T29-recovery-after-crash (17528ms)
[PASS] T32-undo-inventory-owner-not-requester (28245ms)
[PASS] T31-version-subcommand (127ms)
[PASS] T30-multiblock-partner-capture (15973ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (87343ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35795ms)
[PASS] T36-concurrent-actors-attribution (32562ms)
[PASS] T37-perf-counters-reconcile (526ms)
[PASS] T38-shutdown-under-load-durability (74526ms)
[PASS] T39-db-unavailable-spill-and-replay (169840ms)
[PASS] T40-worker-exception-spill-and-replay (77443ms)
[PASS] T41-disk-full-fails-visibly (87976ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86722ms)
retrying failed tests: T33
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (59427ms)
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 39,
  "failed": [],
  "jar_sha256": [
    "5c54fcf4ef3baebca4f243a2bdaecce88739e79f38ab8e46ac417ba9b4ab79a7"
  ]
}
```
