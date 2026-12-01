# FAWE real-server integration evidence

Run: 46676286460  Commit: 8c0eb13de62242330a9c90f630877b204f9644ed
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13051ms)
[PASS] T43-fawe-capture-basic (21030ms)
[PASS] T44-fawe-large-cuboid (27836ms)
[PASS] T45-fawe-replace (24661ms)
[PASS] T46-fawe-multiplayer-attribution (23325ms)
[PASS] T47-fawe-no-double-logging (12646ms)
[PASS] T48-fawe-container-safety (47766ms)
------------------------------------------------------------------------
7/7 passed in 170.3s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[15:13:20 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[15:13:22 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1919ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[15:13:31 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[15:13:35 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:13:35 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[15:13:45 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:13:46 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:13:46 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[15:13:46 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[15:13:46 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 478ms (backend=sqlite, server-id=server-1, locale=en_US)
[15:14:32 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[15:14:32] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 15:12 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 15:12 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13051ms)
[PASS] T43-fawe-capture-basic (21030ms)
[PASS] T44-fawe-large-cuboid (27836ms)
[PASS] T45-fawe-replace (24661ms)
[PASS] T46-fawe-multiplayer-attribution (23325ms)
[PASS] T47-fawe-no-double-logging (12646ms)
[PASS] T48-fawe-container-safety (47766ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "b060194486e765fc034828aadba010fa6c188dcfb98310d11eb1a8e4b522d891"
  ]
}
```
