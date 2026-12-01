# Real-server integration evidence

Run: 46661845583  Commit: a2fd062c863df03a2e54ba5c43ccb5471fa99eef
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T13_58_14_878Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 13:58 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[13:58:35 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.1.jar'...
[13:58:37 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.1.jar' in 1915ms.
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[13:58:46 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:58:53 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:58:53 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:58:53 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[13:58:54 INFO]: [Chronicle] WorldEdit integration attached.
[13:58:54 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 450ms (backend=sqlite, server-id=server-1, locale=en_US)
[14:01:06 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[14:01:08 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[14:02:34 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[14:02:43 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[14:02:43 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:02:43 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:02:43 INFO]: [Chronicle] WorldEdit integration attached.
[14:02:43 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 374ms (backend=sqlite, server-id=server-1, locale=en_US)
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
@@{"id":95,"ok":true,"name":null}
@@{"id":96,"ok":true,"pos":{"x":340.5,"y":-60,"z":322.5},"health":1,"food":20}
@@{"id":97,"ok":true,"name":null}
@@{"id":98,"ok":true,"pos":{"x":340.5,"y":-60,"z":322.5},"health":1.8333332538604736,"food":20}
@@{"id":99,"ok":true,"name":"oak_stairs"}
@@{"id":100,"ok":true}
[bot] CHAT Teleported TestBot to 342.500000, -59.000000, 322.500000
@@{"id":101,"ok":true,"pos":{"x":342.5,"y":-60,"z":322.5}}
@@{"id":102,"ok":true,"pos":{"x":342.5,"y":-60,"z":322.5},"health":4.3333330154418945,"food":20}
@@{"id":103,"ok":true,"name":"oak_slab"}
@@{"id":104,"ok":true}
[bot] CHAT Teleported TestBot to 344.500000, -59.000000, 322.500000
@@{"id":105,"ok":true,"pos":{"x":344.5,"y":-60,"z":322.5}}
@@{"id":106,"ok":true,"pos":{"x":344.5,"y":-60,"z":322.5},"health":5.3333330154418945,"food":19}
@@{"id":107,"ok":true,"name":"repeater"}
@@{"id":108,"ok":true}
[bot] CHAT Teleported TestBot to 346.500000, -59.000000, 322.500000
@@{"id":109,"ok":true,"pos":{"x":346.5,"y":-60,"z":322.5}}
@@{"id":110,"ok":true,"pos":{"x":346.5,"y":-60,"z":322.5},"health":5.3333330154418945,"food":19}
@@{"id":111,"ok":true,"name":"oak_log"}
@@{"id":112,"ok":true}
[bot] CHAT Teleported TestBot to 348.500000, -59.000000, 322.500000
@@{"id":113,"ok":true,"pos":{"x":348.5,"y":-60,"z":322.5}}
@@{"id":114,"ok":true,"pos":{"x":348.5,"y":-60,"z":322.5},"health":6.3333330154418945,"food":17}
@@{"id":115,"ok":true,"name":"dispenser"}
--- .testbot/bot-25581.out ---
[bot] CHAT TestBotB was slain by Slime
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
[bot] spawned at (-1.5, -60, 4.5)
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -19.000000, 520.500000]
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -59.000000, 322.500000]
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT [TestBot: Teleported TestBot to 342.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 344.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 346.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 348.500000, -59.000000, 322.500000]
```

## Player connections (server view)

```
[14:03:48] [Server thread/INFO]: TestBotB joined the game
[14:03:48] [Server thread/INFO]: TestBotB[/127.0.0.1:37166] logged in with entity id 279 at ([world]340.61029545885845, -59.72481598955059, 346.74632635320694)
[14:03:51] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[14:03:51] [Server thread/INFO]: TestBotB left the game
[14:03:53] [Server thread/INFO]: TestBotB joined the game
[14:03:53] [Server thread/INFO]: TestBotB[/127.0.0.1:38050] logged in with entity id 288 at ([world]340.8069405356171, -59.72481598955059, 346.8413489099434)
[14:03:56] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[14:03:56] [Server thread/INFO]: TestBot left the game
[14:03:56] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[14:03:56] [Server thread/INFO]: TestBotB left the game
[14:03:58] [Server thread/INFO]: TestBot joined the game
[14:03:58] [Server thread/INFO]: TestBot[/127.0.0.1:38066] logged in with entity id 289 at ([world]340.23730607694506, -59.72481598955059, 322.54690562494005)
[14:03:58] [Server thread/INFO]: TestBotB joined the game
[14:03:58] [Server thread/INFO]: TestBotB[/127.0.0.1:38082] logged in with entity id 290 at ([world]341.0057149651548, -59.72481598955059, 346.75086521713564)
[14:04:01] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[14:04:02] [Server thread/INFO]: TestBot left the game
[14:04:02] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[14:04:02] [Server thread/INFO]: TestBotB left the game
[14:04:04] [Server thread/INFO]: TestBot joined the game
[14:04:04] [Server thread/INFO]: TestBot[/127.0.0.1:33964] logged in with entity id 292 at ([world]340.0223057395491, -59.72481598955059, 322.5852908749951)
[14:04:04] [Server thread/INFO]: TestBotB joined the game
[14:04:04] [Server thread/INFO]: TestBotB[/127.0.0.1:33966] logged in with entity id 293 at ([world]341.09327782903637, -59.80871966603674, 346.49227757902577)
[14:04:07] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[14:04:07] [Server thread/INFO]: TestBotB left the game
[14:04:09] [Server thread/INFO]: TestBotB joined the game
[14:04:09] [Server thread/INFO]: TestBotB[/127.0.0.1:33982] logged in with entity id 312 at ([world]-1.5, -60.0, 4.5)
[14:04:23] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[14:04:23] [Server thread/INFO]: TestBot left the game
[14:04:25] [Server thread/INFO]: TestBot joined the game
[14:04:25] [Server thread/INFO]: TestBot[/127.0.0.1:41854] logged in with entity id 388 at ([world]340.5, -60.0, 322.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
