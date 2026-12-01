# FAWE real-server integration evidence

Run: 46657139522  Commit: f8733720eb67efa49795431051dd4f6c2d4eef6a
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13717ms)
[FAIL] T43-fawe-capture-basic (18814ms)
       one record per block in the 4x2x4 FAWE selection: expected 32, got 0
[FAIL] T44-fawe-large-cuboid (19003ms)
       every block of the multi-chunk cuboid must be captured: expected 768, got 0
[FAIL] T45-fawe-replace (18873ms)
       only the 63 stone blocks match the mask, not the gold control: expected 63, got 0
[FAIL] T46-fawe-multiplayer-attribution (23905ms)
       two 4x1x4 edits produce exactly 32 records: expected 32, got 0
[FAIL] T47-fawe-no-double-logging (17163ms)
       exactly one record per block: expected 16, got 0
[FAIL] T48-fawe-container-safety (15064ms)
       the single overwritten chest must be captured: expected 1, got 0
------------------------------------------------------------------------
1/7 passed in 126.5s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
retrying failed tests: T43 T44 T45 T46 T47 T48
Chronicle real-server suite: 6 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[FAIL] T43-fawe-capture-basic (18686ms)
       one record per block in the 4x2x4 FAWE selection: expected 32, got 0
[FAIL] T44-fawe-large-cuboid (15416ms)
       every block of the multi-chunk cuboid must be captured: expected 768, got 0
[FAIL] T45-fawe-replace (16999ms)
       only the 63 stone blocks match the mask, not the gold control: expected 63, got 0
[FAIL] T46-fawe-multiplayer-attribution (22813ms)
       two 4x1x4 edits produce exactly 32 records: expected 32, got 0
[FAIL] T47-fawe-no-double-logging (12881ms)
       exactly one record per block: expected 16, got 0
[FAIL] T48-fawe-container-safety (13264ms)
       the single overwritten chest must be captured: expected 1, got 0
------------------------------------------------------------------------
0/6 passed in 100.1s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[13:32:01 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.1.jar'...
[13:32:03 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.1.jar' in 2210ms.
 - Chronicle (1.1.1), FastAsyncWorldEdit (2.16.3+44adc13)
[13:32:14 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[13:32:18 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:32:18 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[13:32:29 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:32:29 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:32:29 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[13:32:30 WARN]: [Chronicle] FAWE integration: 1 palette states have no Bukkit material and will be recorded as unresolvable rather than guessed
[13:32:30 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[13:32:30 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 581ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:33:18 WARN]: [Chronicle] FAWE integration: extent com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent cannot hold a batch processor; edits through it are not captured (is FAWE in world-native access mode?)
```

## FAWE extent / processor diagnostics

```
[13:32:30] [Server thread/WARN]: [Chronicle] FAWE integration: 1 palette states have no Bukkit material and will be recorded as unresolvable rather than guessed
[13:33:18] [AsyncNotifyKeyedQueue - 0/WARN]: [Chronicle] FAWE integration: extent com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent cannot hold a batch processor; edits through it are not captured (is FAWE in world-native access mode?)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 13:31 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 13:31 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13717ms)
[FAIL] T43-fawe-capture-basic (18814ms)
[FAIL] T44-fawe-large-cuboid (19003ms)
[FAIL] T45-fawe-replace (18873ms)
[FAIL] T46-fawe-multiplayer-attribution (23905ms)
[FAIL] T47-fawe-no-double-logging (17163ms)
[FAIL] T48-fawe-container-safety (15064ms)
retrying failed tests: T43 T44 T45 T46 T47 T48
[FAIL] T43-fawe-capture-basic (18686ms)
[FAIL] T44-fawe-large-cuboid (15416ms)
[FAIL] T45-fawe-replace (16999ms)
[FAIL] T46-fawe-multiplayer-attribution (22813ms)
[FAIL] T47-fawe-no-double-logging (12881ms)
[FAIL] T48-fawe-container-safety (13264ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 1,
  "failed": [
    "T43-fawe-capture-basic",
    "T44-fawe-large-cuboid",
    "T45-fawe-replace",
    "T46-fawe-multiplayer-attribution",
    "T47-fawe-no-double-logging",
    "T48-fawe-container-safety"
  ],
  "jar_sha256": [
    "91229676ae7747e955c9070c9ecbe95cf8be09536bec424540b048d065241f42"
  ]
}
```
