# Crash-resume real-server evidence

Run: 46686613469  Commit: a41c148af3def10dd0a34752e4a3e0e702da2601
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)

```
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7004ms)
       [crash] region 700,700 span=56 logged=9408 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 9408 to apply', '[Chronicle]   block: 9408', '[Chronicle] Operation 1 started (9408 changes queued).']
       [resume] op=1 plan=9408 applied=768 pending=8640
       [resume] region fully air=True centre still bricks=False
[FAIL] T49-resume-after-crash (71110ms)
       the region must NOT be fully rolled back yet, or resume has nothing to do
[FAIL] T50-resume-idempotent (44ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 800,800 span=56 logged=9408 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
[FAIL] T51-resume-refuses-conflict (155951ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #1 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796140986786 w:world r:56 a:[block]'
------------------------------------------------------------------------
2/5 passed in 234.1s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
retrying failed tests: T49 T50 T51
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
       [crash] region 700,700 span=56 logged=18816 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] No records matched; nothing to do.']
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
[FAIL] T49-resume-after-crash (158899ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #1 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796140986786 w:world r:56 a:[block]'
[FAIL] T50-resume-idempotent (35ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 800,800 span=56 logged=18816 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
       [crash] newest op #1 ROLLBACK INTERRUPTED plan=9408 applied=768 centre=True
[FAIL] T51-resume-refuses-conflict (156473ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #1 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796140986786 w:world r:56 a:[block]'
------------------------------------------------------------------------
0/3 passed in 315.4s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Plugin attachment

```
[16:04:46 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:04:49 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2665ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:04:58 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:05:00 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@15911d3a]
[16:05:00 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:05:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:05:00 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:05:12 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:05:13 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:05:13 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:05:13 INFO]: [Chronicle] WorldEdit integration attached.
[16:05:13 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 710ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Recovery / resume diagnostics

```
[16:06:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 16:04 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7004ms)
[FAIL] T49-resume-after-crash (71110ms)
[FAIL] T50-resume-idempotent (44ms)
[FAIL] T51-resume-refuses-conflict (155951ms)
retrying failed tests: T49 T50 T51
[FAIL] T49-resume-after-crash (158899ms)
[FAIL] T50-resume-idempotent (35ms)
[FAIL] T51-resume-refuses-conflict (156473ms)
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
