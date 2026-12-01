# FAWE real-server integration evidence

Run: 46748158166  Commit: 8f6f0e831b48bef21be528a06124052627488177
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13881ms)
[PASS] T43-fawe-capture-basic (21163ms)
[PASS] T44-fawe-large-cuboid (30911ms)
[PASS] T45-fawe-replace (26295ms)
[PASS] T46-fawe-multiplayer-attribution (22905ms)
[PASS] T47-fawe-no-double-logging (13464ms)
[PASS] T48-fawe-container-safety (41182ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 169.8s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[21:23:43 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:23:45 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2412ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[21:23:57 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[21:24:02 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:24:02 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[21:24:14 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:24:14 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:24:14 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[21:24:15 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[21:24:15 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 651ms (backend=sqlite, server-id=server-1, locale=en_US)
[21:25:02 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[21:25:02] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 21:23 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 21:23 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13881ms)
[PASS] T43-fawe-capture-basic (21163ms)
[PASS] T44-fawe-large-cuboid (30911ms)
[PASS] T45-fawe-replace (26295ms)
[PASS] T46-fawe-multiplayer-attribution (22905ms)
[PASS] T47-fawe-no-double-logging (13464ms)
[PASS] T48-fawe-container-safety (41182ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "6cd352aa7c4f24cc532b65d06fd0642a6a68f2c0df1ac4b51028e497abb7ef06"
  ]
}
```
