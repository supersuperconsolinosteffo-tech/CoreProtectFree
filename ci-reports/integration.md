# Real-server integration evidence

Run: 46961271238  Commit: 62e1602d8c54edf57760af18d3146dd8013efac0
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T20_16_53_420Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  2 20:16 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[20:17:12 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:17:14 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2190ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:17:25 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:17:33 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:17:33 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:17:33 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[20:17:34 INFO]: [Chronicle] WorldEdit integration attached.
[20:17:34 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 388ms (backend=sqlite, server-id=server-1, locale=en_US)
[20:19:52 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:19:54 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[20:29:46 ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:348) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
[20:29:47 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[20:29:47 ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:348) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
[20:29:47 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[20:29:47 ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 2 records lost
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:348) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[20:29:42] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:42] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:42] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:43] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:43] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:43] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:43] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:43] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:43] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:44] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:44] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:45] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:45] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:45] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:46] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[20:29:47] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
[20:29:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
[20:29:47] [Chronicle-Spill/ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 2 records lost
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
[bot] spawned at (30000.5, -60, 1014.5)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":30000.5,"y":-60,"z":1014.5}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":30000.5,"y":-60,"z":1014.5}}
[bot] CHAT TestBotB joined the game
@@{"id":3,"ok":true,"ready":true,"pos":{"x":30000.5,"y":-60,"z":1014.5}}
[bot] CHAT [Rcon: Marked 4 chunks in minecraft:overworld from [1937, 62] to [1938, 63] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 64 block(s)]
@@{"id":4,"ok":true,"ready":true,"pos":{"x":30000.5,"y":-60,"z":1014.5}}
[bot] CHAT Teleported TestBot to 31000.500000, -59.000000, 1010.500000
@@{"id":5,"ok":true,"pos":{"x":31000.5,"y":-60,"z":1010.5}}
[bot] CHAT First position set to (31000, -59, 1000).
@@{"id":6,"ok":true,"messages":["First position set to (31000, -59, 1000)."]}
[bot] CHAT Second position set to (31007, -56, 1007) (256).
@@{"id":7,"ok":true,"messages":["Second position set to (31007, -56, 1007) (256)."]}
--- .testbot/bot-25581.out ---
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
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
[bot] spawned at (27024.3073226089, -60, 1034.3971700653474)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.3073226089,"y":-60,"z":1034.3971700653474}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.3073226089,"y":-60,"z":1034.3971700653474}}
@@{"id":3,"ok":true,"ready":true,"pos":{"x":27024.3073226089,"y":-60,"z":1034.3971700653474}}
[bot] CHAT [Rcon: Marked 4 chunks in minecraft:overworld from [1937, 62] to [1938, 63] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 64 block(s)]
[bot] CHAT [TestBot: Teleported TestBot to 31000.500000, -59.000000, 1010.500000]
```

## Player connections (server view)

```
[20:29:31] [Server thread/INFO]: TestBot joined the game
[20:29:31] [Server thread/INFO]: TestBot[/127.0.0.1:45550] logged in with entity id 180 at ([world]30000.5, -60.0, 1014.5)
[20:29:36] [Server thread/INFO]: TestBotB joined the game
[20:29:36] [Server thread/INFO]: TestBotB[/127.0.0.1:45566] logged in with entity id 214 at ([world]27024.3073226089, -60.0, 1034.3971700653474)
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
