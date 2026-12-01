# Real-server integration evidence

Run: 46598869956  Commit: ed97fc1c6f6a57a6942b9198cdf13d7db6dde509
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T07_30_43_485Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 07:30 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[07:31:04 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[07:31:06 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 2210ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[07:31:15 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[07:31:23 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[07:31:23 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[07:31:23 INFO]: [Chronicle] WorldEdit integration attached.
[07:31:24 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 349ms (backend=sqlite, server-id=server-1, locale=en_US)
[07:33:29 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[07:33:31 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
```

## Bot client logs

```
--- .testbot/bot.out ---
@@{"id":120,"ok":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
@@{"id":121,"ok":true,"pos":{"x":330.5,"y":-60,"z":332.5},"health":20,"food":20}
@@{"id":122,"ok":true,"name":"air"}
@@{"id":123,"ok":true}
[bot] CHAT Teleported TestBot to 330.500000, -59.000000, 332.500000
@@{"id":124,"ok":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
@@{"id":125,"ok":true,"pos":{"x":330.5,"y":-60,"z":332.5},"health":20,"food":20}
@@{"id":126,"ok":true,"name":"quartz_block"}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 1 to apply
[bot] CHAT [Chronicle]   block: 1
[bot] CHAT [Chronicle] Operation 6 started (1 changes queued).
[bot] CHAT [Chronicle] Operation 6 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 6
@@{"id":127,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 1 to apply","[Chronicle]   block: 1","[Chronicle] Operation 6 started (1 changes queued).","[Chronicle] Operation 6 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 6"]}
@@{"id":128,"ok":true,"ready":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
[bot] CHAT [Chronicle] You do not have permission to do that.
@@{"id":129,"ok":true,"messages":["[Chronicle] You do not have permission to do that."]}
[bot] CHAT [Rcon: Made TestBot a server operator]
@@{"id":130,"ok":true,"ready":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
[bot] CHAT [Chronicle] Usage: /chronicle purge t:180d #confirm
@@{"id":131,"ok":true,"messages":["[Chronicle] Usage: /chronicle purge t:180d #confirm"]}
[bot] CHAT [Chronicle] Refusing to purge records younger than one day. Retention is not a rollback tool.
@@{"id":132,"ok":true,"messages":["[Chronicle] Refusing to purge records younger than one day. Retention is not a rollback tool."]}
[bot] CHAT [Chronicle] This permanently deletes history older than 180d. This cannot be undone.
[bot] CHAT [permanently delete]
--- .testbot/bot-b.out ---
@@{"id":15,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Made TestBot no longer a server operator]
[bot] CHAT [Rcon: Made TestBot a server operator]
@@{"id":16,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
@@{"id":17,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
@@{"id":18,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
@@{"id":19,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [TestBot: Gave 8 [Bread] to TestBot]
@@{"id":20,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Changed the block at 320, -59, 322]
[bot] CHAT [TestBot: Gave 32 [Carrot] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 320.500000, -59.000000, 324.500000]
@@{"id":21,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Marked 9 chunks in minecraft:overworld from [25, 25] to [27, 27] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 121 block(s)]
[bot] CHAT [TestBot: Teleported TestBot to 420.500000, -59.000000, 426.500000]
@@{"id":22,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [TestBot: Gave 4 [Block of Quartz] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 330.500000, -59.000000, 332.500000]
[bot] CHAT [TestBot: Teleported TestBot to 330.500000, -59.000000, 332.500000]
@@{"id":23,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Made TestBot no longer a server operator]
[bot] CHAT [Rcon: Made TestBot a server operator]
@@{"id":24,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
--- .testbot/bot-25580.out ---
(absent)
--- .testbot/bot-25581.out ---
(absent)
```

## Player connections (server view)

```
[07:31:26] [Server thread/INFO]: TestBot joined the game
[07:31:26] [Server thread/INFO]: TestBot[/127.0.0.1:47632] logged in with entity id 22 at ([world]-8.5, -60.0, -4.5)
[07:31:26] [Server thread/INFO]: TestBotB joined the game
[07:31:26] [Server thread/INFO]: TestBotB[/127.0.0.1:47618] logged in with entity id 21 at ([world]-4.5, -60.0, -4.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
```

## Machine-readable results

```json
no results file
```
