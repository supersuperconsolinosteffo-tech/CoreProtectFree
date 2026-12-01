# Crash-resume real-server evidence

Run: 46689248884  Commit: 99a7ac50770ce2f43f9af6645dd3926b47f956fb
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)

```
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13290ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 27648 to apply', '[Chronicle]   block: 27648', '[Chronicle] Operation 1 started (27648 changes queued).']
       [resume] op=1 plan=27648 applied=768 pending=26880
       [resume] region fully air=True centre still bricks=False
[FAIL] T49-resume-after-crash (87456ms)
       the region must NOT be fully rolled back yet, or resume has nothing to do
[FAIL] T50-resume-idempotent (46ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...']
[FAIL] T51-resume-refuses-conflict (19664ms)
       the rollback command was never accepted: ['[Chronicle] Planning rollback...']
------------------------------------------------------------------------
2/5 passed in 120.5s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
retrying failed tests: T49 T50 T51
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
       [crash] region 700,700 span=96 logged=55296 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...']
[FAIL] T49-resume-after-crash (17966ms)
       the rollback command was never accepted: ['[Chronicle] Planning rollback...']
[FAIL] T50-resume-idempotent (1059ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=55291 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...']
[FAIL] T51-resume-refuses-conflict (21395ms)
       the rollback command was never accepted: ['[Chronicle] Planning rollback...']
------------------------------------------------------------------------
0/3 passed in 40.4s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Plugin attachment

```
[16:18:07 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:18:11 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3538ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:18:23 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:18:26 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@15911d3a]
[16:18:26 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:18:26 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:18:26 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:18:40 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:18:40 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:18:40 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:18:41 INFO]: [Chronicle] WorldEdit integration attached.
[16:18:41 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 736ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Recovery / resume diagnostics

```
[16:20:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 16:17 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13290ms)
[FAIL] T49-resume-after-crash (87456ms)
[FAIL] T50-resume-idempotent (46ms)
[FAIL] T51-resume-refuses-conflict (19664ms)
retrying failed tests: T49 T50 T51
[FAIL] T49-resume-after-crash (17966ms)
[FAIL] T50-resume-idempotent (1059ms)
[FAIL] T51-resume-refuses-conflict (21395ms)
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
