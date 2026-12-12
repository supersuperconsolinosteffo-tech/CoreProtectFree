## Provenance

```
commit=6b10411eb783352273b53bab4fdc2624e4a83343
run_id=48977589884
workflow=FAWE integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T13:08:51Z
```
# FAWE real-server integration evidence

Run: 48977589884  Commit: 6b10411eb783352273b53bab4fdc2624e4a83343
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11439ms)
[PASS] T43-fawe-capture-basic (20936ms)
[PASS] T44-fawe-large-cuboid (33684ms)
[PASS] T45-fawe-replace (30021ms)
[PASS] T46-fawe-multiplayer-attribution (22971ms)
[PASS] T47-fawe-no-double-logging (12350ms)
[PASS] T48-fawe-container-safety (43898ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 175.3s (engine=sqlite)
  [real-client] 7/7 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[13:05:15 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:05:16 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1517ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[13:05:22 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[13:05:24 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:05:24 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
	at FastAsyncWorldEdit-Paper-2.16.3.jar/com.fastasyncworldedit.core.util.UpdateNotification.lambda$checkLatestRelease$0(UpdateNotification.java:103) ~[FastAsyncWorldEdit-Paper-2.16.3.jar:?]
[13:05:29 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:05:29 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:05:29 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[13:05:29 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[13:05:29 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 309ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:06:14 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[13:06:14] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec 12 13:05 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 13:05 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11439ms)
[PASS] T43-fawe-capture-basic (20936ms)
[PASS] T44-fawe-large-cuboid (33684ms)
[PASS] T45-fawe-replace (30021ms)
[PASS] T46-fawe-multiplayer-attribution (22971ms)
[PASS] T47-fawe-no-double-logging (12350ms)
[PASS] T48-fawe-container-safety (43898ms)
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
