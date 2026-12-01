# FAWE real-server integration evidence

Run: 46689249184  Commit: 99a7ac50770ce2f43f9af6645dd3926b47f956fb
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13101ms)
[PASS] T43-fawe-capture-basic (21049ms)
[PASS] T44-fawe-large-cuboid (33761ms)
[PASS] T45-fawe-replace (27193ms)
[PASS] T46-fawe-multiplayer-attribution (23796ms)
[PASS] T47-fawe-no-double-logging (12377ms)
[PASS] T48-fawe-container-safety (47492ms)
------------------------------------------------------------------------
7/7 passed in 178.8s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[16:18:00 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:18:02 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1729ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[16:18:10 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[16:18:14 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:18:14 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
	at FastAsyncWorldEdit-Paper-2.16.3.jar/com.fastasyncworldedit.core.util.UpdateNotification.lambda$checkLatestRelease$0(UpdateNotification.java:103) ~[FastAsyncWorldEdit-Paper-2.16.3.jar:?]
[16:18:23 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:18:23 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:18:23 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:18:23 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[16:18:23 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 450ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:19:10 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[16:19:10] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 16:17 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 16:17 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (13101ms)
[PASS] T43-fawe-capture-basic (21049ms)
[PASS] T44-fawe-large-cuboid (33761ms)
[PASS] T45-fawe-replace (27193ms)
[PASS] T46-fawe-multiplayer-attribution (23796ms)
[PASS] T47-fawe-no-double-logging (12377ms)
[PASS] T48-fawe-container-safety (47492ms)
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
