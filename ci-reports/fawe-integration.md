# FAWE real-server integration evidence

Run: 46929537664  Commit: 48c299a3e025fd5d5411df9c9ef8d1c5815e9ec3
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (8152ms)
[PASS] T43-fawe-capture-basic (21090ms)
[PASS] T44-fawe-large-cuboid (33801ms)
[PASS] T45-fawe-replace (25898ms)
[PASS] T46-fawe-multiplayer-attribution (22845ms)
[PASS] T47-fawe-no-double-logging (13178ms)
[PASS] T48-fawe-container-safety (48092ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 173.1s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[16:54:11 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:54:13 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2218ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[16:54:22 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[16:54:25 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:54:25 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[16:54:34 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:54:34 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:54:34 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:54:34 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[16:54:34 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 475ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:55:16 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[16:55:16] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  2 16:53 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 16:53 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (8152ms)
[PASS] T43-fawe-capture-basic (21090ms)
[PASS] T44-fawe-large-cuboid (33801ms)
[PASS] T45-fawe-replace (25898ms)
[PASS] T46-fawe-multiplayer-attribution (22845ms)
[PASS] T47-fawe-no-double-logging (13178ms)
[PASS] T48-fawe-container-safety (48092ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525"
  ]
}
```
