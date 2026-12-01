# FAWE real-server integration evidence

Run: 46670715689  Commit: a8de192699560d2b0f435616b6d3460cdb4ca6db
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (10585ms)
[PASS] T43-fawe-capture-basic (21119ms)
[PASS] T44-fawe-large-cuboid (28113ms)
[PASS] T45-fawe-replace (24620ms)
[PASS] T46-fawe-multiplayer-attribution (23462ms)
[PASS] T47-fawe-no-double-logging (13703ms)
[PASS] T48-fawe-container-safety (41078ms)
------------------------------------------------------------------------
7/7 passed in 162.7s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[14:44:47 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:44:49 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2135ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[14:45:01 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[14:45:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:45:06 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[14:45:20 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:45:20 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:45:20 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[14:45:20 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[14:45:20 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 608ms (backend=sqlite, server-id=server-1, locale=en_US)
[14:46:05 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[14:46:05] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 14:44 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 14:44 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (10585ms)
[PASS] T43-fawe-capture-basic (21119ms)
[PASS] T44-fawe-large-cuboid (28113ms)
[PASS] T45-fawe-replace (24620ms)
[PASS] T46-fawe-multiplayer-attribution (23462ms)
[PASS] T47-fawe-no-double-logging (13703ms)
[PASS] T48-fawe-container-safety (41078ms)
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
