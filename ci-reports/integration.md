# Real-server integration evidence

Run: 46690723770  Commit: a5b4577bc09f9383589c9e99c418bd5b2681faea
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T16_25_19_707Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 16:25 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[16:25:46 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:25:49 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3222ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:26:05 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:26:22 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:26:22 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:26:22 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:26:22 INFO]: [Chronicle] WorldEdit integration attached.
[16:26:22 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 664ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:28:23 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:28:25 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:30:01 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:30:16 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:30:16 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:30:16 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:30:17 INFO]: [Chronicle] WorldEdit integration attached.
[16:30:17 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 780ms (backend=sqlite, server-id=server-1, locale=en_US)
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
[bot] CHAT [Rcon: Changed the block at 350, -59, 320]
[bot] CHAT Teleported TestBot to 340.500000, -59.000000, 322.500000
@@{"id":52,"ok":true,"pos":{"x":340.5,"y":-60,"z":322.5}}
@@{"id":53,"ok":true,"pos":{"x":340.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":54,"ok":true,"name":"oak_stairs"}
@@{"id":55,"ok":true}
[bot] CHAT Teleported TestBot to 342.500000, -59.000000, 322.500000
@@{"id":56,"ok":true,"pos":{"x":342.5,"y":-60,"z":322.5}}
@@{"id":57,"ok":true,"pos":{"x":342.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":58,"ok":true,"name":"oak_slab"}
@@{"id":59,"ok":true}
[bot] CHAT Teleported TestBot to 344.500000, -59.000000, 322.500000
@@{"id":60,"ok":true,"pos":{"x":344.5,"y":-60,"z":322.5}}
@@{"id":61,"ok":true,"pos":{"x":344.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":62,"ok":true,"name":"repeater"}
@@{"id":63,"ok":true}
[bot] CHAT Teleported TestBot to 346.500000, -59.000000, 322.500000
@@{"id":64,"ok":true,"pos":{"x":346.5,"y":-60,"z":322.5}}
@@{"id":65,"ok":true,"pos":{"x":346.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":66,"ok":true,"name":"oak_log"}
@@{"id":67,"ok":true}
[bot] CHAT Teleported TestBot to 348.500000, -59.000000, 322.500000
@@{"id":68,"ok":true,"pos":{"x":348.5,"y":-60,"z":322.5}}
@@{"id":69,"ok":true,"pos":{"x":348.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":70,"ok":true,"name":"dispenser"}
--- .testbot/bot-25581.out ---
[bot] CHAT [TestBot: Teleported TestBot to 372.500000, -19.000000, 572.500000]
[bot] CHAT [TestBot: Teleported TestBot to 372.500000, -59.000000, 374.500000]
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot fell from a high place
@@{"id":12,"ok":true,"ready":true,"pos":{"x":340.5,"y":-60,"z":346.5}}
[bot] CHAT [Rcon: Marked 10 chunks in minecraft:overworld from [20, 19] to [23, 22] to be force loaded]
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -59.000000, 324.500000]
[bot] CHAT [Rcon: Changed the block at 340, -60, 320]
[bot] CHAT [Rcon: Changed the block at 340, -59, 320]
[bot] CHAT [Rcon: Changed the block at 342, -60, 320]
[bot] CHAT [Rcon: Changed the block at 342, -59, 320]
[bot] CHAT [Rcon: Changed the block at 344, -60, 320]
[bot] CHAT [Rcon: Changed the block at 344, -59, 320]
[bot] CHAT [Rcon: Changed the block at 346, -60, 320]
[bot] CHAT [Rcon: Changed the block at 346, -59, 320]
[bot] CHAT [Rcon: Changed the block at 348, -60, 320]
[bot] CHAT [Rcon: Changed the block at 348, -59, 320]
[bot] CHAT [Rcon: Changed the block at 350, -60, 320]
[bot] CHAT [Rcon: Changed the block at 350, -59, 320]
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 342.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 344.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 346.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 348.500000, -59.000000, 322.500000]
```

## Player connections (server view)

```
[16:30:25] [Server thread/INFO]: TestBotB joined the game
[16:30:25] [Server thread/INFO]: TestBotB[/127.0.0.1:40438] logged in with entity id 39 at ([world]8.5, -60.0, -2.5)
[16:30:34] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[16:30:34] [Server thread/INFO]: TestBotB left the game
[16:30:37] [Server thread/INFO]: TestBotB joined the game
[16:30:37] [Server thread/INFO]: TestBotB[/127.0.0.1:42724] logged in with entity id 81 at ([world]8.354572666548266, -59.72481598955059, -2.3370599398942224)
[16:31:16] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:31:16] [Server thread/INFO]: TestBot left the game
[16:31:19] [Server thread/INFO]: TestBot joined the game
[16:31:19] [Server thread/INFO]: TestBot[/127.0.0.1:42038] logged in with entity id 251 at ([world]372.34581243988185, -59.72481598955059, 374.6546763356398)
[16:31:22] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:31:22] [Server thread/INFO]: TestBot left the game
[16:31:24] [Server thread/INFO]: TestBot joined the game
[16:31:24] [Server thread/INFO]: TestBot[/127.0.0.1:57112] logged in with entity id 259 at ([world]372.19536077800984, -59.72481598955059, 374.70180810780175)
[16:31:27] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:31:27] [Server thread/INFO]: TestBot left the game
[16:31:29] [Server thread/INFO]: TestBot joined the game
[16:31:29] [Server thread/INFO]: TestBot[/127.0.0.1:57118] logged in with entity id 263 at ([world]372.31154554883517, -59.72481598955059, 374.8390648302779)
[16:31:32] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:31:32] [Server thread/INFO]: TestBot left the game
[16:31:34] [Server thread/INFO]: TestBot joined the game
[16:31:34] [Server thread/INFO]: TestBot[/127.0.0.1:40126] logged in with entity id 268 at ([world]372.38181679189756, -59.72481598955059, 374.99081282454)
[16:31:37] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:31:37] [Server thread/INFO]: TestBot left the game
[16:31:39] [Server thread/INFO]: TestBot joined the game
[16:31:39] [Server thread/INFO]: TestBot[/127.0.0.1:40140] logged in with entity id 272 at ([world]372.52374605051386, -59.72481598955059, 375.10263654578677)
[16:31:43] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:31:43] [Server thread/INFO]: TestBot left the game
[16:31:45] [Server thread/INFO]: TestBot joined the game
[16:31:45] [Server thread/INFO]: TestBot[/127.0.0.1:57020] logged in with entity id 281 at ([world]372.46913794449205, -59.30431682745754, 374.58702523735377)
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
