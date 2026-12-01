# FAWE real-server integration evidence

Run: 46660461437  Commit: e2cae18997d3cac349f3ef3b36d8929be978ab13
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11634ms)
[PASS] T43-fawe-capture-basic (21126ms)
[FAIL] T44-fawe-large-cuboid (18491ms)
       the edit must span multiple chunks, saw 1
[PASS] T45-fawe-replace (24435ms)
[PASS] T46-fawe-multiplayer-attribution (24696ms)
[FAIL] T47-fawe-no-double-logging (14943ms)
       status must report the FAWE integration: '[Chronicle] Chronicle 1.1.1 backend=sqlite server=server-1\n[Chronicle] submitted=1645 written=1645 queue=0 overflow=0 dropped=0 spilled=0 replayed=0\n[Chronicle] rate=2.09/s lastBatch=0.43ms mspt=0.76 heap=911/2048MB\n[Chronicle] filtered=0 failedBatches=0 pool=1\n[Chronicle]   block: 1643\n[Chronicle]   session: 2\n[Chronicle] running operations=0 active inspectors=0'
[PASS] T48-fawe-container-safety (41582ms)
------------------------------------------------------------------------
5/7 passed in 156.9s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
retrying failed tests: T44 T47
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[FAIL] T44-fawe-large-cuboid (20691ms)
       the edit must span multiple chunks, saw 1
[FAIL] T47-fawe-no-double-logging (12423ms)
       status must report the FAWE integration: '[Chronicle] Chronicle 1.1.1 backend=sqlite server=server-1\n[Chronicle] submitted=2616 written=2616 queue=0 overflow=0 dropped=0 spilled=0 replayed=0\n[Chronicle] rate=1.09/s lastBatch=0.41ms mspt=0.68 heap=871/2048MB\n[Chronicle] filtered=0 failedBatches=0 pool=1\n[Chronicle]   block: 2614\n[Chronicle]   session: 2\n[Chronicle] running operations=0 active inspectors=0'
------------------------------------------------------------------------
0/2 passed in 33.1s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[13:50:41 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.1.jar'...
[13:50:43 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.1.jar' in 2293ms.
 - Chronicle (1.1.1), FastAsyncWorldEdit (2.16.3+44adc13)
[13:50:55 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[13:50:59 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:50:59 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[13:51:11 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:51:11 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:51:11 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[13:51:11 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[13:51:11 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 550ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:51:57 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[13:51:57] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 13:50 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 13:50 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11634ms)
[PASS] T43-fawe-capture-basic (21126ms)
[FAIL] T44-fawe-large-cuboid (18491ms)
[PASS] T45-fawe-replace (24435ms)
[PASS] T46-fawe-multiplayer-attribution (24696ms)
[FAIL] T47-fawe-no-double-logging (14943ms)
[PASS] T48-fawe-container-safety (41582ms)
retrying failed tests: T44 T47
[FAIL] T44-fawe-large-cuboid (20691ms)
[FAIL] T47-fawe-no-double-logging (12423ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 5,
  "failed": [
    "T44-fawe-large-cuboid",
    "T47-fawe-no-double-logging"
  ],
  "jar_sha256": [
    "af84a287ca4291637829fd591de60c9eafc52e8c87f6de990d45cdc759044e20"
  ]
}
```
