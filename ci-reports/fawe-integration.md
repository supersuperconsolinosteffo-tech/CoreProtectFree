# FAWE real-server integration evidence

Run: 47691743046  Commit: 21b077eb828a8a82f5057d953e80d8a9a039a12a
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12798ms)
[PASS] T43-fawe-capture-basic (21015ms)
[PASS] T44-fawe-large-cuboid (28737ms)
[PASS] T45-fawe-replace (24099ms)
[PASS] T46-fawe-multiplayer-attribution (23553ms)
[PASS] T47-fawe-no-double-logging (13397ms)
[PASS] T48-fawe-container-safety (40739ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 164.3s (engine=sqlite)
  [real-client] 7/7 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[19:30:19 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[19:30:21 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1910ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[19:30:28 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[19:30:31 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:30:31 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[19:30:38 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:30:39 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:30:39 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[19:30:39 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[19:30:39 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 677ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:31:26 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[19:31:26] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  6 19:30 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 19:30 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12798ms)
[PASS] T43-fawe-capture-basic (21015ms)
[PASS] T44-fawe-large-cuboid (28737ms)
[PASS] T45-fawe-replace (24099ms)
[PASS] T46-fawe-multiplayer-attribution (23553ms)
[PASS] T47-fawe-no-double-logging (13397ms)
[PASS] T48-fawe-container-safety (40739ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
