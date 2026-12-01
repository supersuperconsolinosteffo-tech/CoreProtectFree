# Real-server integration evidence

Run: 46689249727  Commit: 99a7ac50770ce2f43f9af6645dd3926b47f956fb
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T16_18_15_205Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 16:18 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[16:18:33 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:18:36 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2763ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:18:47 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:18:55 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:18:56 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:18:56 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:18:56 INFO]: [Chronicle] WorldEdit integration attached.
[16:18:56 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 517ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:20:55 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:20:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:22:24 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:22:33 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:22:33 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:22:33 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:22:34 INFO]: [Chronicle] WorldEdit integration attached.
[16:22:34 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 482ms (backend=sqlite, server-id=server-1, locale=en_US)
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
@@{"id":51,"ok":true,"name":"oak_log"}
@@{"id":52,"ok":true}
[bot] CHAT Teleported TestBot to 348.500000, -59.000000, 322.500000
@@{"id":53,"ok":true,"pos":{"x":348.5,"y":-60,"z":322.5}}
@@{"id":54,"ok":true,"pos":{"x":348.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":55,"ok":true,"name":"dispenser"}
@@{"id":56,"ok":true}
[bot] CHAT Teleported TestBot to 350.500000, -59.000000, 322.500000
@@{"id":57,"ok":true,"pos":{"x":350.5,"y":-60,"z":322.5}}
@@{"id":58,"ok":true,"pos":{"x":350.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":59,"ok":true,"name":"oak_stairs"}
@@{"id":60,"ok":true}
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
[bot] CHAT Teleported TestBot to 346.500000, -59.000000, 324.500000
@@{"id":61,"ok":true,"pos":{"x":346.5,"y":-60,"z":324.5}}
--- .testbot/bot-25581.out ---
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
```

## Player connections (server view)

```
[16:22:36] [Server thread/INFO]: TestBot joined the game
[16:22:36] [Server thread/INFO]: TestBot[/127.0.0.1:60000] logged in with entity id 21 at ([world]-2.5, -60.0, -6.5)
[16:22:41] [Server thread/INFO]: TestBotB joined the game
[16:22:41] [Server thread/INFO]: TestBotB[/127.0.0.1:60002] logged in with entity id 29 at ([world]3.5, -60.0, 6.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
