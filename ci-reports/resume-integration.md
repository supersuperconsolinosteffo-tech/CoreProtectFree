# Crash-resume real-server evidence

Run: 46697814423  Commit: 48657c645c90bb993573cbf95672cb8a011eb7a5
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)

```
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6837ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=1 plan=27648 applied=1024 pending=26624
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 27648, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 1 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 2, applying 27648 verified change(s) from operation 1.', '[Chronicle] Progress: 14336/27648 processed, 14336 applied, 0 skipped.']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 1024)
[PASS] T49-resume-after-crash (85193ms)
       [idempotent] resume replies: ['Operation 1 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 1 to inspect it.']
[PASS] T50-resume-idempotent (7121ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [conflict] resume replies: ['Operation 3 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 82944 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 3.']
[PASS] T51-resume-refuses-conflict (86868ms)
------------------------------------------------------------------------
5/5 passed in 186.0s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Plugin attachment

```
[17:00:40 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:00:44 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3319ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:00:55 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[17:00:59 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@15911d3a]
[17:00:59 INFO]: [WorldEdit] Default configuration file written: config.yml
[17:00:59 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:00:59 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[17:01:10 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:01:10 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:01:10 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[17:01:10 INFO]: [Chronicle] WorldEdit integration attached.
[17:01:10 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 531ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Recovery / resume diagnostics

```
[17:02:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:03:02] [Server thread/INFO]: TestBot issued server command: /chronicle resume 1 #confirm
[17:03:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 1 #confirm
[17:04:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:04:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 3 #confirm
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 17:00 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6837ms)
[PASS] T49-resume-after-crash (85193ms)
[PASS] T50-resume-idempotent (7121ms)
[PASS] T51-resume-refuses-conflict (86868ms)
```

## Machine-readable results

```json
{
  "total": 4,
  "passed": 4,
  "failed": [],
  "jar_sha256": [
    "57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399"
  ]
}
```
