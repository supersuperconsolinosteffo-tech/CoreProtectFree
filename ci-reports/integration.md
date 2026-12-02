# Real-server integration evidence

Run: 46980104779  Commit: 19e216981a02b9c0945348eef6868a921ed22d29
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T21_59_00_771Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 4s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 21:59 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[21:59:11 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:59:13 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1438ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:59:19 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:59:24 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:59:24 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:59:24 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[21:59:24 INFO]: [Chronicle] WorldEdit integration attached.
[21:59:24 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 394ms (backend=sqlite, server-id=server-1, locale=en_US)
[22:01:53 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:01:56 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:14:23 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:14:24 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:14:25 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:14:26 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:14:26 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:14:40 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:14:43 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:14:43 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:14:43 INFO]: [Chronicle] [Chronicle] replayed 300 spilled records; archive kept at overflow.spill.replayed-1796249683385
[22:14:43 INFO]: [Chronicle] Recovered 300 records from the overflow spill file.
[22:14:43 INFO]: [Chronicle] WorldEdit integration attached.
[22:14:43 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 316ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:15:41 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:15:44 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:15:44 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:15:44 INFO]: [Chronicle] Released 27648 record claim(s) abandoned by a previous run; those records can be rolled back again
[22:15:44 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:15:44 INFO]: [Chronicle] WorldEdit integration attached.
[22:15:44 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 344ms (backend=sqlite, server-id=server-1, locale=en_US)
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
@@{"id":44,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":6.5}}
@@{"id":45,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":6.5}}
[bot] CHAT TestBotB joined the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
@@{"id":46,"ok":true,"ready":false,"pos":{"x":null,"y":-60,"z":null}}
@@{"id":47,"ok":true,"ready":false,"pos":{"x":null,"y":-60,"z":null}}
@@{"id":48,"ok":true,"ready":false,"pos":{"x":null,"y":-60,"z":null}}
@@{"id":49,"ok":true,"ready":false,"pos":{"x":null,"y":-60,"z":null}}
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
[bot] spawned at (4.306479040987113, -59.80871966603674, 6.545263987766078)
@@{"id":50,"ok":true,"ready":true,"pos":{"x":4.306479040987113,"y":-59.80871966603674,"z":6.545263987766078}}
[bot] CHAT [Rcon: Marked 81 chunks in minecraft:overworld from [149, 149] to [157, 157] to be force loaded]
--- .testbot/bot-25581.out ---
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
[bot] spawned at (27024.5, -60, 1034.5)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT [Rcon: Marked 81 chunks in minecraft:overworld from [149, 149] to [157, 157] to be force loaded]
```

## Player connections (server view)

```
[22:17:05] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:17:05] [Server thread/INFO]: TestBot left the game
[22:17:07] [Server thread/INFO]: TestBot joined the game
[22:17:07] [Server thread/INFO]: TestBot[/127.0.0.1:48632] logged in with entity id 287 at ([world]748.5, -59.0, 748.5)
[22:17:10] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:17:10] [Server thread/INFO]: TestBot left the game
[22:17:12] [Server thread/INFO]: TestBot joined the game
[22:17:12] [Server thread/INFO]: TestBot[/127.0.0.1:48636] logged in with entity id 292 at ([world]748.5, -59.0, 748.5)
[22:17:15] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:17:15] [Server thread/INFO]: TestBot left the game
[22:17:17] [Server thread/INFO]: TestBot joined the game
[22:17:17] [Server thread/INFO]: TestBot[/127.0.0.1:38224] logged in with entity id 295 at ([world]748.5, -59.0, 748.5)
[22:17:20] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:17:20] [Server thread/INFO]: TestBot left the game
[22:17:22] [Server thread/INFO]: TestBot joined the game
[22:17:22] [Server thread/INFO]: TestBot[/127.0.0.1:38226] logged in with entity id 303 at ([world]748.5, -59.0, 748.5)
[22:17:25] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:17:25] [Server thread/INFO]: TestBot left the game
[22:17:27] [Server thread/INFO]: TestBot joined the game
[22:17:27] [Server thread/INFO]: TestBot[/127.0.0.1:45384] logged in with entity id 306 at ([world]748.5, -59.0, 748.5)
[22:17:30] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:17:30] [Server thread/INFO]: TestBot left the game
[22:17:33] [Server thread/INFO]: TestBot joined the game
[22:17:33] [Server thread/INFO]: TestBot[/127.0.0.1:45398] logged in with entity id 334 at ([world]4.5, -60.0, 6.5)
[22:17:38] [Server thread/INFO]: TestBotB joined the game
[22:17:38] [Server thread/INFO]: TestBotB[/127.0.0.1:57962] logged in with entity id 385 at ([world]27024.5, -60.0, 1034.5)
[22:17:45] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:17:45] [Server thread/INFO]: TestBot left the game
[22:17:47] [Server thread/INFO]: TestBot joined the game
[22:17:47] [Server thread/INFO]: TestBot[/127.0.0.1:60276] logged in with entity id 426 at ([world]4.306479040987113, -59.80871966603674, 6.545263987766078)
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
