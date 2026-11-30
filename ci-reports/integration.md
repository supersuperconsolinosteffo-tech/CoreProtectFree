# Real-server integration evidence

Run: 46484246676  Commit: 08e215ee212a5d7d3094c8b2da1cc643c49e4efd
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13169ms)
[PASS] T02-block-break-capture (9048ms)
[PASS] T03-blockstate-fidelity (5115ms)
[PASS] T04-rollback-basic (10806ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (11624ms)
[PASS] T08-container-transactions (7631ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17321ms)
[PASS] T11-sign-text (4875ms)
[PASS] T12-multiblock-door (3005ms)
[PASS] T13-integrity-verify (3074ms)
[PASS] T14-checkpoint-roundtrip (16437ms)
[PASS] T15-permission-separation (3302ms)
[PASS] T16-dashboard-security (34ms)
[PASS] T17-i18n-completeness (44ms)
[PASS] T18-italian-locale-live (3618ms)
[PASS] T19-inventory-restore (2132ms)
[PASS] T21-multi-click-no-double-count (5249ms)
[PASS] T22-worldedit-integration (16180ms)
[PASS] T24-hash-chain-tamper-detection (9856ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6032ms)
[PASS] T27-unbounded-query-refusal (2046ms)
[PASS] T28-crash-recovery (64051ms)
[PASS] T29-recovery-after-crash (11153ms)
[PASS] T32-undo-inventory-owner-not-requester (21480ms)
[PASS] T31-version-subcommand (103ms)
[FAIL] T30-multiblock-partner-capture (2182ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (12236ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[PASS] T34-payload-format-coexistence (12155ms)
       [harness] TestBot is not in the world; reconnecting
[FAIL] T35-burst-no-loss-and-ordering (13235ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T36-concurrent-actors-attribution (12138ms)
       second bot not running on 25581 (<urlopen error [Errno 111] Connection refused>); start BOT_NAME=TestBotB
       [harness] TestBot is not in the world; reconnecting
[PASS] T37-perf-counters-reconcile (12611ms)
       [harness] TestBot is not in the world; reconnecting
[FAIL] T38-shutdown-under-load-durability (13164ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T39-db-unavailable-spill-and-replay (13136ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T40-worker-exception-spill-and-replay (13147ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T41-disk-full-fails-visibly (13148ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T42-sequence-monotonic-across-spill-replay (13202ms)
       URLError: <urlopen error [Errno 111] Connection refused>
------------------------------------------------------------------------
32/41 passed in 388.1s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T18_26_55_570Z-debug-0.log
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
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Nov 30 18:26 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[18:27:16 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[18:27:18 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 2759ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[18:27:30 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[18:27:41 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[18:27:42 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[18:27:43 INFO]: [Chronicle] WorldEdit integration attached.
[18:27:43 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 1262ms (backend=sqlite, server-id=server-1, locale=en_US)
[18:29:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:30:00 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[18:31:26 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[18:31:36 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[18:31:36 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Use /chronicle history to inspect and undo them.
[18:31:36 INFO]: [Chronicle] WorldEdit integration attached.
[18:31:36 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 433ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
```

## Bot client logs

```
--- .testbot/bot.out ---
[bot] CHAT [Chronicle] Refusing to purge records younger than one day. Retention is not a rollback tool.
@@{"id":146,"ok":true,"messages":["[Chronicle] Refusing to purge records younger than one day. Retention is not a rollback tool."]}
[bot] CHAT [Chronicle] This permanently deletes history older than 180d. This cannot be undone.
[bot] CHAT [permanently delete]
@@{"id":147,"ok":true,"messages":["[Chronicle] This permanently deletes history older than 180d. This cannot be undone.","[permanently delete]"]}
@@{"id":148,"ok":true,"ready":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
[bot] CHAT [Chronicle] That lookup is unbounded. Add a time, player, world or radius filter, or set query.require-bounded to false.
@@{"id":149,"ok":true,"messages":["[Chronicle] That lookup is unbounded. Add a time, player, world or radius filter, or set query.require-bounded to false."]}
@@{"id":150,"ok":true,"ready":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
[bot] CHAT [Rcon: Marked 25 chunks in minecraft:overworld from [30, 30] to [34, 34] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 1600 block(s)]
[bot] CHAT Teleported TestBot to 500.500000, -59.000000, 500.500000
@@{"id":151,"ok":true,"pos":{"x":500.5,"y":-59,"z":500.5}}
[bot] CHAT First position set to (500, -59, 500) (12168).
@@{"id":152,"ok":true,"messages":["First position set to (500, -59, 500) (12168)."]}
[bot] CHAT Second position set to (539, -57, 539) (4800).
@@{"id":153,"ok":true,"messages":["Second position set to (539, -57, 539) (4800)."]}
[bot] CHAT Operation completed (4800 blocks affected).
@@{"id":154,"ok":true,"messages":["Operation completed (4800 blocks affected)."]}
[bot] CHAT [Chronicle] Planning rollback...
@@{"id":155,"ok":true,"messages":["[Chronicle] Planning rollback..."]}
[bot] CHAT [Chronicle] Plan: rollback: 4804 to apply, 38 other skips
[bot] CHAT [Chronicle]   block: 4842
[bot] CHAT [Chronicle] Operation 7 started (4804 changes queued).
[bot] END socketClosed
--- .testbot/bot-b.out ---
@@{"id":19,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":0.5}}
[bot] CHAT [TestBot: Gave 8 [Bread] to TestBot]
@@{"id":20,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":0.5}}
[bot] CHAT [TestBot: Changed the block at 320, -59, 322]
[bot] CHAT [TestBot: Gave 32 [Carrot] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 320.500000, -59.000000, 324.500000]
@@{"id":21,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":0.5}}
[bot] CHAT [Rcon: Marked 9 chunks in minecraft:overworld from [25, 25] to [27, 27] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 121 block(s)]
[bot] CHAT [TestBot: Teleported TestBot to 420.500000, -59.000000, 426.500000]
@@{"id":22,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":0.5}}
[bot] CHAT [TestBot: Changed the block at 330, -59, 330]
[bot] CHAT [TestBot: Gave 4 [Block of Quartz] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 330.500000, -59.000000, 332.500000]
[bot] CHAT [TestBot: Teleported TestBot to 330.500000, -59.000000, 332.500000]
@@{"id":23,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":0.5}}
[bot] CHAT [Rcon: Made TestBot no longer a server operator]
[bot] CHAT [Rcon: Made TestBot a server operator]
@@{"id":24,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":0.5}}
@@{"id":25,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":0.5}}
@@{"id":26,"ok":true,"ready":true,"pos":{"x":4.5,"y":-60,"z":0.5}}
[bot] CHAT [Rcon: Marked 25 chunks in minecraft:overworld from [30, 30] to [34, 34] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 1600 block(s)]
[bot] CHAT [TestBot: Teleported TestBot to 500.500000, -59.000000, 500.500000]
[bot] END socketClosed
--- .testbot/bot-25580.out ---
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
[bot] spawned at (372.22592024220324, -59.72481598955059, 374.5472504224318)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":372.22592024220324,"y":-60,"z":374.5472504224318}}
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
[bot] control API on 25580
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
[bot] spawned at (372.04895209287497, -59.72481598955059, 374.4388486817237)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":372.04895209287497,"y":-60,"z":374.4388486817237}}
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
--- .testbot/bot-25581.out ---
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (340.12351476862983, -59.72481598955059, 347.01165406872184)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":340.12351476862983,"y":-60,"z":347.01165406872184}}
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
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
[bot] spawned at (340.2845273691, -59.72481598955059, 347.1728239444619)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":340.2845273691,"y":-60,"z":347.1728239444619}}
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
```

## Player connections (server view)

```
[18:33:46] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[18:33:46] [Server thread/INFO]: TestBot left the game
[18:33:48] [Server thread/INFO]: TestBotB joined the game
[18:33:48] [Server thread/INFO]: TestBotB[/127.0.0.1:42794] logged in with entity id 253 at ([world]340.38051399915804, -59.72481598955059, 346.5915072789017)
[18:33:51] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:33:51] [Server thread/INFO]: TestBotB left the game
[18:33:56] [Server thread/INFO]: TestBot joined the game
[18:33:56] [Server thread/INFO]: TestBot[/127.0.0.1:42802] logged in with entity id 254 at ([world]372.0587598923915, -59.72481598955059, 374.60312600858475)
[18:33:59] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[18:33:59] [Server thread/INFO]: TestBot left the game
[18:34:01] [Server thread/INFO]: TestBotB joined the game
[18:34:01] [Server thread/INFO]: TestBotB[/127.0.0.1:57272] logged in with entity id 258 at ([world]340.26321271716404, -59.72481598955059, 346.8437759710513)
[18:34:05] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:34:05] [Server thread/INFO]: TestBotB left the game
[18:34:09] [Server thread/INFO]: TestBot joined the game
[18:34:09] [Server thread/INFO]: TestBot[/127.0.0.1:59794] logged in with entity id 262 at ([world]372.22592024220324, -59.72481598955059, 374.5472504224318)
[18:34:12] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[18:34:12] [Server thread/INFO]: TestBot left the game
[18:34:14] [Server thread/INFO]: TestBotB joined the game
[18:34:14] [Server thread/INFO]: TestBotB[/127.0.0.1:59802] logged in with entity id 270 at ([world]340.12351476862983, -59.72481598955059, 347.01165406872184)
[18:34:17] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:34:17] [Server thread/INFO]: TestBotB left the game
[18:34:23] [Server thread/INFO]: TestBot joined the game
[18:34:23] [Server thread/INFO]: TestBot[/127.0.0.1:46160] logged in with entity id 271 at ([world]372.04895209287497, -59.72481598955059, 374.4388486817237)
[18:34:26] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[18:34:26] [Server thread/INFO]: TestBot left the game
[18:34:28] [Server thread/INFO]: TestBotB joined the game
[18:34:28] [Server thread/INFO]: TestBotB[/127.0.0.1:43616] logged in with entity id 274 at ([world]340.2845273691, -59.72481598955059, 347.1728239444619)
[18:34:31] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:34:31] [Server thread/INFO]: TestBotB left the game
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 30,
  "failed": [
    "T30-multiblock-partner-capture",
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T35-burst-no-loss-and-ordering",
    "T36-concurrent-actors-attribution",
    "T38-shutdown-under-load-durability",
    "T39-db-unavailable-spill-and-replay",
    "T40-worker-exception-spill-and-replay",
    "T41-disk-full-fails-visibly",
    "T42-sequence-monotonic-across-spill-replay"
  ],
  "jar_sha256": [
    "02b21ab1d2594901eb9f31aa32249436462964baded1d7414e42b03c299a594a"
  ]
}
```
