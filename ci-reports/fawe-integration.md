# FAWE real-server integration evidence

Run: 46697814421  Commit: 48657c645c90bb993573cbf95672cb8a011eb7a5
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7379ms)
[PASS] T43-fawe-capture-basic (21130ms)
[PASS] T44-fawe-large-cuboid (31852ms)
[PASS] T45-fawe-replace (26271ms)
[PASS] T46-fawe-multiplayer-attribution (23138ms)
[PASS] T47-fawe-no-double-logging (14955ms)
[PASS] T48-fawe-container-safety (42093ms)
------------------------------------------------------------------------
7/7 passed in 166.8s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[17:00:40 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:00:42 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2343ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[17:00:54 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[17:01:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:01:00 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[17:01:14 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:01:14 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:01:14 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[17:01:14 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[17:01:14 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 624ms (backend=sqlite, server-id=server-1, locale=en_US)
[17:01:58 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[17:01:58] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 17:00 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 17:00 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7379ms)
[PASS] T43-fawe-capture-basic (21130ms)
[PASS] T44-fawe-large-cuboid (31852ms)
[PASS] T45-fawe-replace (26271ms)
[PASS] T46-fawe-multiplayer-attribution (23138ms)
[PASS] T47-fawe-no-double-logging (14955ms)
[PASS] T48-fawe-container-safety (42093ms)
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
