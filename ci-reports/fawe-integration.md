# FAWE real-server integration evidence

Run: 47116587915  Commit: 2db1dd3b4bbce0850a0b126c8f7d3da8024a72a4
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6337ms)
[PASS] T43-fawe-capture-basic (20936ms)
[PASS] T44-fawe-large-cuboid (33735ms)
[PASS] T45-fawe-replace (24524ms)
[PASS] T46-fawe-multiplayer-attribution (22730ms)
[PASS] T47-fawe-no-double-logging (14855ms)
[PASS] T48-fawe-container-safety (41393ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 164.5s (engine=sqlite)
  [real-client] 7/7 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[13:32:35 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:32:37 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1334ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[13:32:42 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[13:32:44 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:32:44 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[13:32:50 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:32:50 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:32:50 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[13:32:50 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[13:32:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 326ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:33:29 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[13:33:29] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  3 13:32 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 13:32 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6337ms)
[PASS] T43-fawe-capture-basic (20936ms)
[PASS] T44-fawe-large-cuboid (33735ms)
[PASS] T45-fawe-replace (24524ms)
[PASS] T46-fawe-multiplayer-attribution (22730ms)
[PASS] T47-fawe-no-double-logging (14855ms)
[PASS] T48-fawe-container-safety (41393ms)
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
