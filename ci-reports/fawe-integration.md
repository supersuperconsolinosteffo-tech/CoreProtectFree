# FAWE real-server integration evidence

Run: 46692356885  Commit: db98f6b3c5d3c672e7d3f56abdf4466d6f3fb57a
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (10596ms)
[PASS] T43-fawe-capture-basic (21489ms)
[PASS] T44-fawe-large-cuboid (31769ms)
[PASS] T45-fawe-replace (24071ms)
[PASS] T46-fawe-multiplayer-attribution (24101ms)
[PASS] T47-fawe-no-double-logging (16174ms)
[PASS] T48-fawe-container-safety (44483ms)
------------------------------------------------------------------------
7/7 passed in 172.7s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[16:33:06 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:33:07 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1530ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[16:33:15 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[16:33:18 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:33:18 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[16:33:26 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:33:26 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:33:26 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:33:26 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[16:33:26 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 462ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:34:10 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[16:34:10] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 16:32 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 16:32 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (10596ms)
[PASS] T43-fawe-capture-basic (21489ms)
[PASS] T44-fawe-large-cuboid (31769ms)
[PASS] T45-fawe-replace (24071ms)
[PASS] T46-fawe-multiplayer-attribution (24101ms)
[PASS] T47-fawe-no-double-logging (16174ms)
[PASS] T48-fawe-container-safety (44483ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399"
  ]
}
```
