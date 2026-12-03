# FAWE real-server integration evidence

Run: 46999513159  Commit: d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12771ms)
[PASS] T43-fawe-capture-basic (21011ms)
[PASS] T44-fawe-large-cuboid (32786ms)
[PASS] T45-fawe-replace (23840ms)
[PASS] T46-fawe-multiplayer-attribution (23827ms)
[PASS] T47-fawe-no-double-logging (12896ms)
[PASS] T48-fawe-container-safety (43743ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 170.9s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[00:00:40 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:00:41 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1839ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[00:00:49 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[00:00:52 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:00:52 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[00:00:58 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:00:58 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:00:58 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[00:00:59 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[00:00:59 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 367ms (backend=sqlite, server-id=server-1, locale=en_US)
[00:01:46 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[00:01:46] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  3 00:00 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 00:00 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12771ms)
[PASS] T43-fawe-capture-basic (21011ms)
[PASS] T44-fawe-large-cuboid (32786ms)
[PASS] T45-fawe-replace (23840ms)
[PASS] T46-fawe-multiplayer-attribution (23827ms)
[PASS] T47-fawe-no-double-logging (12896ms)
[PASS] T48-fawe-container-safety (43743ms)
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
