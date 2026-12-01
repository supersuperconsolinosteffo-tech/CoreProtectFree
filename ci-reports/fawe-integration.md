# FAWE real-server integration evidence

Run: 46663261390  Commit: 331d5d4504f67a95112c9a610894855c2f186afc
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6895ms)
[PASS] T43-fawe-capture-basic (21783ms)
[PASS] T44-fawe-large-cuboid (33771ms)
[PASS] T45-fawe-replace (24625ms)
[PASS] T46-fawe-multiplayer-attribution (22884ms)
[PASS] T47-fawe-no-double-logging (14672ms)
[PASS] T48-fawe-container-safety (43499ms)
------------------------------------------------------------------------
7/7 passed in 168.1s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[14:05:37 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:05:39 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2036ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[14:05:48 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[14:05:52 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:05:52 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[14:06:03 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:06:03 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:06:03 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[14:06:03 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[14:06:03 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 454ms (backend=sqlite, server-id=server-1, locale=en_US)
[14:06:44 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[14:06:44] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  1 14:05 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 14:05 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6895ms)
[PASS] T43-fawe-capture-basic (21783ms)
[PASS] T44-fawe-large-cuboid (33771ms)
[PASS] T45-fawe-replace (24625ms)
[PASS] T46-fawe-multiplayer-attribution (22884ms)
[PASS] T47-fawe-no-double-logging (14672ms)
[PASS] T48-fawe-container-safety (43499ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "deb07cfca3d814692cce614903bf8f7ebe3d5c17042f4141337df4285650701f"
  ]
}
```
