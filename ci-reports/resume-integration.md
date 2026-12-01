# Crash-resume real-server evidence

Run: 46681776543  Commit: 3cfdf47df8f0029e980341644494e517e3d14711
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)

```
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7048ms)
       [crash] region 700,700 span=56 logged=9408 bricks confirmed
       [resume] op=1 plan=9409 applied=512 pending=8897
       [resume] region fully air=False centre still bricks=False
[FAIL] T49-resume-after-crash (79721ms)
       a pending position must still hold the pre-rollback state: {'id': 513, 'x': 700, 'y': -58, 'z': 743, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
[FAIL] T50-resume-idempotent (35ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 800,800 span=56 logged=9408 bricks confirmed
[FAIL] T51-resume-refuses-conflict (90797ms)
       a conflicting position must refuse the resume with an explanation. operations: #2 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796139636667 a:[block]'; #1 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796139556828 a:[block]'
------------------------------------------------------------------------
2/5 passed in 177.6s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
retrying failed tests: T49 T50 T51
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
       [crash] region 700,700 span=56 logged=18816 bricks confirmed
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
       [crash] newest op #2 ROLLBACK INTERRUPTED plan=18305 applied=18304 centre=True
[FAIL] T49-resume-after-crash (135693ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #2 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796139636667 a:[block]'; #1 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796139556828 a:[block]'
[FAIL] T50-resume-idempotent (45ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 800,800 span=56 logged=18816 bricks confirmed
[FAIL] T51-resume-refuses-conflict (76312ms)
       the unrelated edit must actually be in the world before resuming
------------------------------------------------------------------------
0/3 passed in 212.1s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Plugin attachment

```
[15:40:49 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[15:40:53 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3426ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:41:04 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[15:41:08 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@515d87dd]
[15:41:08 INFO]: [WorldEdit] Default configuration file written: config.yml
[15:41:08 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:41:08 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[15:41:23 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:41:23 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:41:23 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[15:41:24 INFO]: [Chronicle] WorldEdit integration attached.
[15:41:24 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 835ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Recovery / resume diagnostics

```
[15:48:05] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 15:40 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7048ms)
[FAIL] T49-resume-after-crash (79721ms)
[FAIL] T50-resume-idempotent (35ms)
[FAIL] T51-resume-refuses-conflict (90797ms)
retrying failed tests: T49 T50 T51
[FAIL] T49-resume-after-crash (135693ms)
[FAIL] T50-resume-idempotent (45ms)
[FAIL] T51-resume-refuses-conflict (76312ms)
```

## Machine-readable results

```json
{
  "total": 4,
  "passed": 1,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict"
  ],
  "jar_sha256": [
    "b060194486e765fc034828aadba010fa6c188dcfb98310d11eb1a8e4b522d891"
  ]
}
```
