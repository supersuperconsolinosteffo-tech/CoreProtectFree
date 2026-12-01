# Crash-resume real-server evidence

Run: 46690723725  Commit: a5b4577bc09f9383589c9e99c418bd5b2681faea
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)

```
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7182ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=1 plan=27648 applied=768 pending=26880
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 27648, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 1 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 2, applying 27648 verified change(s) from operation 1.', '[Chronicle] Progress: 13824/27648 processed, 13824 applied, 0 skipped.']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 768)
[PASS] T49-resume-after-crash (91838ms)
[FAIL] T50-resume-idempotent (7123ms)
       the refusal must be explained to the operator, not silently ignored
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [conflict] resume replies: ['Operation 3 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 82944 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 3.']
[FAIL] T51-resume-refuses-conflict (86286ms)
       a conflicting position must refuse the resume with an explanation. operations: #3 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796142326524 w:world r:104 a:[block]'; #2 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 params='resume-of:1'; #1 ROLLBACK COMPLETED applied=27648 skipped=0 conflicts=0 params='u:TestBot since:1796142227122 w:world r:104 a:[block]'
------------------------------------------------------------------------
3/5 passed in 192.4s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
retrying failed tests: T50 T51
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[FAIL] T50-resume-idempotent (7142ms)
       the refusal must be explained to the operator, not silently ignored
       [crash] region 1200,1200 span=96 logged=27649 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [conflict] resume replies: ['Operation 4 (INTERRUPTED): 27135 pending, 1 already applied, 1 conflicts, 0 not verifiable', '  - record 110081 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 4.']
[FAIL] T51-resume-refuses-conflict (85857ms)
       a conflicting position must refuse the resume with an explanation. operations: #4 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796142419785 w:world r:104 a:[block]'; #3 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796142326524 w:world r:104 a:[block]'; #2 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 params='resume-of:1'; #1 ROLLBACK COMPLETED applied=27648 skipped=0 conflicts=0 params='u:TestBot since:1796142227122 w:world r:104 a:[block]'
------------------------------------------------------------------------
0/2 passed in 93.0s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Plugin attachment

```
[16:25:17 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:25:20 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3339ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:25:33 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:25:36 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@15911d3a]
[16:25:36 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:25:36 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:25:36 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:25:50 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:25:50 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:25:50 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:25:50 INFO]: [Chronicle] WorldEdit integration attached.
[16:25:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 640ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Recovery / resume diagnostics

```
[16:27:29] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:27:49] [Server thread/INFO]: TestBot issued server command: /chronicle resume 1 #confirm
[16:27:56] [Server thread/INFO]: TestBot issued server command: /chronicle resume 1 #confirm
[16:29:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:29:23] [Server thread/INFO]: TestBot issued server command: /chronicle resume 3 #confirm
[16:29:30] [Server thread/INFO]: TestBot issued server command: /chronicle resume 1 #confirm
[16:30:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:30:56] [Server thread/INFO]: TestBot issued server command: /chronicle resume 4 #confirm
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 16:24 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7182ms)
[PASS] T49-resume-after-crash (91838ms)
[FAIL] T50-resume-idempotent (7123ms)
[FAIL] T51-resume-refuses-conflict (86286ms)
retrying failed tests: T50 T51
[FAIL] T50-resume-idempotent (7142ms)
[FAIL] T51-resume-refuses-conflict (85857ms)
```

## Machine-readable results

```json
{
  "total": 4,
  "passed": 2,
  "failed": [
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict"
  ],
  "jar_sha256": [
    "57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399"
  ]
}
```
