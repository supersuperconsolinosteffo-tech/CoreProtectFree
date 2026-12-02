# FAWE real-server integration evidence

Run: 46937604971  Commit: 4dd8620efe75210032909a66fa495e7b4dffd9bd
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6957ms)
[PASS] T43-fawe-capture-basic (21036ms)
[PASS] T44-fawe-large-cuboid (33791ms)
[PASS] T45-fawe-replace (25622ms)
[PASS] T46-fawe-multiplayer-attribution (23582ms)
[PASS] T47-fawe-no-double-logging (13430ms)
[PASS] T48-fawe-container-safety (40782ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 165.2s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[18:16:35 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[18:16:37 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1853ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[18:16:46 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[18:16:49 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:16:49 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[18:16:57 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:16:57 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[18:16:57 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[18:16:57 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[18:16:57 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 441ms (backend=sqlite, server-id=server-1, locale=en_US)
[18:17:38 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[18:17:38] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  2 18:16 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 18:16 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6957ms)
[PASS] T43-fawe-capture-basic (21036ms)
[PASS] T44-fawe-large-cuboid (33791ms)
[PASS] T45-fawe-replace (25622ms)
[PASS] T46-fawe-multiplayer-attribution (23582ms)
[PASS] T47-fawe-no-double-logging (13430ms)
[PASS] T48-fawe-container-safety (40782ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a"
  ]
}
```
