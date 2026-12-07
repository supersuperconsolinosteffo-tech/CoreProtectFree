## Provenance

```
commit=11f6c470d1b6d9ba2094b82fbe6833188f0f9b76
run_id=47795996586
workflow=Crash resume
engine=sqlite
engine_version=not recorded by this workflow
category=real-client
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-07T10:07:00Z
```
# Crash-resume real-server evidence

Run: 47795996586  Commit: 11f6c470d1b6d9ba2094b82fbe6833188f0f9b76
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)

```
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5650ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=1 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 27648, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 1 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 2, applying 27648 verified change(s) from operation 1.', '[Chronicle] Progress: 14080/27648 processed, 14080 applied, 0 skipped.', '[Chronicle] Operation 2 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 2']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (90554ms)
       [idempotent] resume replies: ['Operation 1 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 1 to inspect it.']
[PASS] T50-resume-idempotent (17103ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 3 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 82944 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 3.']
[PASS] T51-resume-refuses-conflict (87872ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 201.2s (engine=sqlite)
  [deterministic] 3/3 passed, 0 failed, 0 not run
  [real-client] 1/1 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Plugin attachment

```
[10:02:50 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[10:02:52 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2244ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:03:00 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[10:03:03 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[10:03:03 INFO]: [WorldEdit] Default configuration file written: config.yml
[10:03:03 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:03:03 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[10:03:12 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:03:12 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[10:03:12 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[10:03:12 INFO]: [Chronicle] WorldEdit integration attached.
[10:03:12 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 387ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Recovery / resume diagnostics

```
[10:04:39] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:04:55] [Server thread/INFO]: TestBot issued server command: /chronicle resume 1 #confirm
[10:05:15] [Server thread/INFO]: TestBot issued server command: /chronicle resume 1 #confirm
[10:06:27] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:06:43] [Server thread/INFO]: TestBot issued server command: /chronicle resume 3 #confirm
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  7 10:02 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5650ms)
[PASS] T49-resume-after-crash (90554ms)
[PASS] T50-resume-idempotent (17103ms)
[PASS] T51-resume-refuses-conflict (87872ms)
```

## Machine-readable results

```json
{
  "total": 4,
  "passed": 4,
  "failed": [],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
