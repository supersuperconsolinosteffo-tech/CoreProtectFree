# Real-server integration evidence

Run: 46954222549  Commit: 9a0545d26f0dd3447ecb6adaae17c2d5a65687e6
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T19_39_55_449Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  2 19:39 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[19:40:09 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[19:40:11 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1861ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:40:19 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:40:25 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:40:25 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:40:25 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[19:40:25 INFO]: [Chronicle] WorldEdit integration attached.
[19:40:25 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 698ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:42:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[19:43:01 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
[19:44:32 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:44:32 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:44:32 INFO]: [Chronicle] Released 4804 record claim(s) abandoned by a previous run; those records can be rolled back again
[19:44:32 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[19:44:32 INFO]: [Chronicle] WorldEdit integration attached.
[19:44:32 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 287ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:48:13 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:48:13 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:48:33 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:48:36 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:48:36 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:48:37 INFO]: [Chronicle] WorldEdit integration attached.
[19:48:37 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 407ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:49:00 WARN]: [Chronicle] rollback failed
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:206) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
[19:49:10 WARN]: [Chronicle] rollback failed
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:206) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
[19:49:20 WARN]: [Chronicle] rollback failed
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:206) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
[19:49:20 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:195) ~[Chronicle-1.2.0.jar:?]
[19:49:30 WARN]: [Chronicle] rollback failed
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:206) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[19:49:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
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
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
[bot] spawned at (28000.5, -60, 1026.5)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":28000.5,"y":-60,"z":1026.5}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":28000.5,"y":-60,"z":1026.5}}
[bot] CHAT TestBotB joined the game
@@{"id":3,"ok":true,"ready":true,"pos":{"x":28000.5,"y":-60,"z":1026.5}}
[bot] CHAT [Rcon: Marked 9 chunks in minecraft:overworld from [1812, 62] to [1814, 64] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 256 block(s)]
@@{"id":4,"ok":true,"ready":true,"pos":{"x":28000.5,"y":-60,"z":1026.5}}
[bot] CHAT Teleported TestBot to 29000.500000, -59.000000, 1018.500000
@@{"id":5,"ok":true,"pos":{"x":29000.5,"y":-60,"z":1018.5}}
[bot] CHAT First position set to (29000, -59, 1000).
@@{"id":6,"ok":true,"messages":["First position set to (29000, -59, 1000)."]}
[bot] CHAT Second position set to (29015, -56, 1015) (1024).
@@{"id":7,"ok":true,"messages":["Second position set to (29015, -56, 1015) (1024)."]}
[bot] CHAT Operation completed (1024 blocks affected).
[bot] CHAT TestBotB left the game
@@{"id":8,"ok":true,"messages":["Operation completed (1024 blocks affected).","TestBotB left the game"]}
[bot] CHAT TestBotB joined the game
--- .testbot/bot-25581.out ---
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (27024.672420443178, -60, 1034.3659486543295)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.672420443178,"y":-60,"z":1034.3659486543295}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.672420443178,"y":-60,"z":1034.3659486543295}}
@@{"id":3,"ok":true,"ready":true,"pos":{"x":27024.672420443178,"y":-60,"z":1034.3659486543295}}
[bot] CHAT [Rcon: Marked 9 chunks in minecraft:overworld from [1812, 62] to [1814, 64] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 256 block(s)]
[bot] CHAT [TestBot: Teleported TestBot to 29000.500000, -59.000000, 1018.500000]
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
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
[bot] spawned at (27024.651814535893, -59.72481598955059, 1034.1485228759886)
```

## Player connections (server view)

```
[19:48:39] [Server thread/INFO]: TestBot joined the game
[19:48:39] [Server thread/INFO]: TestBot[/127.0.0.1:60252] logged in with entity id 135 at ([world]28000.5, -60.0, 1026.5)
[19:48:44] [Server thread/INFO]: TestBotB joined the game
[19:48:44] [Server thread/INFO]: TestBotB[/127.0.0.1:54214] logged in with entity id 157 at ([world]27024.672420443178, -60.0, 1034.3659486543295)
[19:49:16] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[19:49:16] [Server thread/INFO]: TestBotB left the game
[19:49:18] [Server thread/INFO]: TestBotB joined the game
[19:49:18] [Server thread/INFO]: TestBotB[/127.0.0.1:55420] logged in with entity id 329 at ([world]27024.651814535893, -59.72481598955059, 1034.1485228759886)
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
