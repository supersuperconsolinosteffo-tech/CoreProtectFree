# Real-server integration evidence

Run: 46948117957  Commit: 8bfd154fda2dfe7f61264cf761bb76390287d800
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T19_10_08_629Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  2 19:10 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[19:10:24 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[19:10:25 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1573ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:10:33 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:10:38 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:10:38 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:10:38 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[19:10:38 INFO]: [Chronicle] WorldEdit integration attached.
[19:10:38 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 263ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:13:07 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[19:13:10 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[19:24:20 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[19:24:20 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[19:24:20 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:24:20 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:24:35 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:24:38 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:24:38 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:24:38 INFO]: [Chronicle] [Chronicle] replayed 295 spilled records; archive kept at overflow.spill.replayed-1796239478936
[19:24:38 INFO]: [Chronicle] Recovered 295 records from the overflow spill file.
[19:24:39 INFO]: [Chronicle] WorldEdit integration attached.
[19:24:39 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 301ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:25:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:25:40 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:25:41 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:25:41 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[19:25:41 INFO]: [Chronicle] WorldEdit integration attached.
[19:25:41 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 269ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:28:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:28:08 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:28:08 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:28:09 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[19:28:09 INFO]: [Chronicle] WorldEdit integration attached.
[19:28:09 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 248ms (backend=sqlite, server-id=server-1, locale=en_US)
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
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
[bot] spawned at (1248.5, -59, 1248.5)
@@{"id":17,"ok":true,"ready":true,"pos":{"x":1248.5,"y":-59,"z":1248.5}}
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
@@{"id":18,"ok":true,"ready":false,"pos":{"x":null,"y":-59,"z":null}}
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
[bot] spawned at (1248.5, -59, 1248.5)
@@{"id":19,"ok":true,"ready":true,"pos":{"x":1248.5,"y":-59,"z":1248.5}}
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
@@{"id":20,"ok":true,"ready":false,"pos":{"x":null,"y":-59,"z":null}}
--- .testbot/bot-25581.out ---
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
```

## Player connections (server view)

```
[19:28:25] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:28:25] [Server thread/INFO]: TestBot left the game
[19:28:27] [Server thread/INFO]: TestBot joined the game
[19:28:27] [Server thread/INFO]: TestBot[/127.0.0.1:46258] logged in with entity id 272 at ([world]1248.5, -59.0, 1248.5)
[19:28:30] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:28:30] [Server thread/INFO]: TestBot left the game
[19:28:32] [Server thread/INFO]: TestBot joined the game
[19:28:32] [Server thread/INFO]: TestBot[/127.0.0.1:46274] logged in with entity id 273 at ([world]1248.5, -59.0, 1248.5)
[19:28:35] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:28:35] [Server thread/INFO]: TestBot left the game
[19:28:37] [Server thread/INFO]: TestBot joined the game
[19:28:37] [Server thread/INFO]: TestBot[/127.0.0.1:59518] logged in with entity id 274 at ([world]1248.5, -59.0, 1248.5)
[19:28:40] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:28:40] [Server thread/INFO]: TestBot left the game
[19:28:42] [Server thread/INFO]: TestBot joined the game
[19:28:42] [Server thread/INFO]: TestBot[/127.0.0.1:59532] logged in with entity id 275 at ([world]1248.5, -59.0, 1248.5)
[19:28:45] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:28:45] [Server thread/INFO]: TestBot left the game
[19:28:47] [Server thread/INFO]: TestBot joined the game
[19:28:47] [Server thread/INFO]: TestBot[/127.0.0.1:35642] logged in with entity id 283 at ([world]1248.5, -59.0, 1248.5)
[19:28:50] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:28:50] [Server thread/INFO]: TestBot left the game
[19:28:52] [Server thread/INFO]: TestBot joined the game
[19:28:52] [Server thread/INFO]: TestBot[/127.0.0.1:35652] logged in with entity id 287 at ([world]1248.5, -59.0, 1248.5)
[19:28:55] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:28:55] [Server thread/INFO]: TestBot left the game
[19:28:57] [Server thread/INFO]: TestBot joined the game
[19:28:57] [Server thread/INFO]: TestBot[/127.0.0.1:45336] logged in with entity id 289 at ([world]1248.5, -59.0, 1248.5)
[19:29:00] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[19:29:00] [Server thread/INFO]: TestBot left the game
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
