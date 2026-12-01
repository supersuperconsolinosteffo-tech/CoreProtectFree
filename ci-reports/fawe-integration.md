# FAWE real-server integration evidence

Run: 46661845393  Commit: a2fd062c863df03a2e54ba5c43ccb5471fa99eef
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7397ms)
[PASS] T43-fawe-capture-basic (21857ms)
[PASS] T44-fawe-large-cuboid (29052ms)
[PASS] T45-fawe-replace (24954ms)
[PASS] T46-fawe-multiplayer-attribution (23678ms)
[PASS] T47-fawe-no-double-logging (13675ms)
[PASS] T48-fawe-container-safety (41588ms)
------------------------------------------------------------------------
7/7 passed in 162.2s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[13:58:04 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.1.jar'...
[13:58:06 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.1.jar' in 2281ms.
 - Chronicle (1.1.1), FastAsyncWorldEdit (2.16.3+44adc13)
[13:58:17 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[13:58:22 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:58:22 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[13:58:36 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:58:37 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:58:37 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[13:58:37 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[13:58:37 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 620ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:59:18 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[13:59:18] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 13:57 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 13:57 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7397ms)
[PASS] T43-fawe-capture-basic (21857ms)
[PASS] T44-fawe-large-cuboid (29052ms)
[PASS] T45-fawe-replace (24954ms)
[PASS] T46-fawe-multiplayer-attribution (23678ms)
[PASS] T47-fawe-no-double-logging (13675ms)
[PASS] T48-fawe-container-safety (41588ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "467c8ede73640cd026a710be21ca4647e02652d2c833c36fc546ecbfb1b56cb3"
  ]
}
```
