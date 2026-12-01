# Real-server integration evidence

Run: 46660461209  Commit: e2cae18997d3cac349f3ef3b36d8929be978ab13
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T13_50_07_298Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 13:50 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[13:50:31 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.1.jar'...
[13:50:35 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.1.jar' in 3430ms.
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[13:50:49 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:51:02 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:51:02 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:51:02 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[13:51:02 INFO]: [Chronicle] WorldEdit integration attached.
[13:51:02 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 548ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:53:14 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:53:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[13:54:49 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:55:02 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:55:03 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:55:03 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:55:03 INFO]: [Chronicle] WorldEdit integration attached.
[13:55:03 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 719ms (backend=sqlite, server-id=server-1, locale=en_US)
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
[bot] spawned at (340.6708761811082, -59.72481598955059, 322.6205203424807)
[bot] CHAT TestBot was slain by Slime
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
[bot] spawned at (-3.5, -60, 0.5)
@@{"id":135,"ok":true}
@@{"id":136,"ok":true,"ready":true,"pos":{"x":-3.5,"y":-60,"z":0.5}}
@@{"id":137,"ok":true,"ready":true,"pos":{"x":-3.5,"y":-60,"z":0.5}}
[bot] CHAT [Rcon: Marked 20 chunks in minecraft:overworld from [1624, 62] to [1628, 65] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 1024 block(s)]
[bot] CHAT Teleported TestBot to 26000.500000, -59.000000, 1034.500000
@@{"id":138,"ok":true,"pos":{"x":26000.5,"y":-60,"z":1034.5}}
--- .testbot/bot-25581.out ---
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -19.000000, 520.500000]
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -59.000000, 322.500000]
[bot] CHAT TestBot fell from a high place
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -19.000000, 520.500000]
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -59.000000, 322.500000]
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
@@{"id":17,"ok":true,"ready":true,"pos":{"x":340.5,"y":-60,"z":346.5}}
@@{"id":18,"ok":true,"ready":true,"pos":{"x":340.5,"y":-60,"z":346.5}}
[bot] CHAT [Rcon: Marked 20 chunks in minecraft:overworld from [1624, 62] to [1628, 65] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 1024 block(s)]
[bot] CHAT [TestBot: Teleported TestBot to 26000.500000, -59.000000, 1034.500000]
```

## Player connections (server view)

```
[13:56:10] [Server thread/INFO]: TestBot joined the game
[13:56:10] [Server thread/INFO]: TestBot[/127.0.0.1:44894] logged in with entity id 239 at ([world]340.57274737273843, -59.72481598955059, 324.7059281240186)
[13:56:13] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:56:13] [Server thread/INFO]: TestBot left the game
[13:56:15] [Server thread/INFO]: TestBot joined the game
[13:56:15] [Server thread/INFO]: TestBot[/127.0.0.1:55704] logged in with entity id 245 at ([world]340.57274737273843, -59.72481598955059, 324.9243256401527)
[13:56:18] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:56:18] [Server thread/INFO]: TestBot left the game
[13:56:20] [Server thread/INFO]: TestBot joined the game
[13:56:20] [Server thread/INFO]: TestBot[/127.0.0.1:55710] logged in with entity id 250 at ([world]340.48738383944163, -59.72481598955059, 325.12147935352573)
[13:56:23] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:56:23] [Server thread/INFO]: TestBot left the game
[13:56:25] [Server thread/INFO]: TestBot joined the game
[13:56:25] [Server thread/INFO]: TestBot[/127.0.0.1:37696] logged in with entity id 254 at ([world]340.6522036400041, -59.72481598955059, 324.9781859278402)
[13:56:47] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:56:47] [Server thread/INFO]: TestBot left the game
[13:56:49] [Server thread/INFO]: TestBot joined the game
[13:56:49] [Server thread/INFO]: TestBot[/127.0.0.1:46812] logged in with entity id 342 at ([world]340.5, -59.30431682745754, 322.5)
[13:56:49] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:56:49] [Server thread/INFO]: TestBot left the game
[13:56:51] [Server thread/INFO]: TestBot joined the game
[13:56:51] [Server thread/INFO]: TestBot[/127.0.0.1:46828] logged in with entity id 344 at ([world]340.5362681701211, -60.0, 322.4485341340794)
[13:56:54] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:56:54] [Server thread/INFO]: TestBot left the game
[13:56:57] [Server thread/INFO]: TestBot joined the game
[13:56:57] [Server thread/INFO]: TestBot[/127.0.0.1:50124] logged in with entity id 349 at ([world]340.6708761811082, -59.72481598955059, 322.6205203424807)
[13:57:00] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:57:00] [Server thread/INFO]: TestBot left the game
[13:57:02] [Server thread/INFO]: TestBot joined the game
[13:57:02] [Server thread/INFO]: TestBot[/127.0.0.1:50130] logged in with entity id 355 at ([world]-3.5, -60.0, 0.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
