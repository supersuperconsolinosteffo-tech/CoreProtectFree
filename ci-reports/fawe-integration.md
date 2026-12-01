# FAWE real-server integration evidence

Run: 46754106981  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6874ms)
[PASS] T43-fawe-capture-basic (21285ms)
[PASS] T44-fawe-large-cuboid (33773ms)
[PASS] T45-fawe-replace (24859ms)
[PASS] T46-fawe-multiplayer-attribution (23316ms)
[PASS] T47-fawe-no-double-logging (12376ms)
[PASS] T48-fawe-container-safety (50510ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 173.0s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[21:55:57 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:55:59 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1923ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[21:56:08 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[21:56:11 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:56:11 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[21:56:21 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:56:22 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:56:22 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[21:56:22 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[21:56:22 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 565ms (backend=sqlite, server-id=server-1, locale=en_US)
[21:57:03 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[21:57:03] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 21:55 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 21:55 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6874ms)
[PASS] T43-fawe-capture-basic (21285ms)
[PASS] T44-fawe-large-cuboid (33773ms)
[PASS] T45-fawe-replace (24859ms)
[PASS] T46-fawe-multiplayer-attribution (23316ms)
[PASS] T47-fawe-no-double-logging (12376ms)
[PASS] T48-fawe-container-safety (50510ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "fd9bf93fc9bd675ba4061086c5e80236aa75d71007a1c8a105eb8d3c3ab59f5e"
  ]
}
```
