## Provenance

```
commit=5a0b49d652dc23806bad39662b935b2e0d83c291
run_id=50499045823
workflow=FAWE integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-19T14:33:45Z
```
# FAWE real-server integration evidence

Run: 50499045823  Commit: 5a0b49d652dc23806bad39662b935b2e0d83c291
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 7 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11756ms)
[PASS] T43-fawe-capture-basic (21698ms)
[PASS] T44-fawe-large-cuboid (33707ms)
[PASS] T45-fawe-replace (26783ms)
[PASS] T46-fawe-multiplayer-attribution (23249ms)
[PASS] T47-fawe-no-double-logging (13360ms)
[PASS] T48-fawe-container-safety (46683ms)
------------------------------------------------------------------------
7/7 passed, 0 failed, 0 not run in 177.2s (engine=sqlite)
  [real-client] 7/7 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (7 total recorded)
```

## Plugin attachment

```
[14:30:06 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[14:30:07 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 1683ms.
 - Chronicle (1.3.0), FastAsyncWorldEdit (2.16.3+44adc13)
[14:30:13 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[14:30:15 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[14:30:15 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
	at FastAsyncWorldEdit-Paper-2.16.3.jar/com.fastasyncworldedit.core.util.UpdateNotification.lambda$checkLatestRelease$0(UpdateNotification.java:103) ~[FastAsyncWorldEdit-Paper-2.16.3.jar:?]
[14:30:21 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[14:30:21 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:30:21 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[14:30:21 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[14:30:21 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 283ms (backend=sqlite, server-id=server-1, locale=en_US)
[14:31:05 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[14:31:05] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec 19 14:29 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 19 14:29 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11756ms)
[PASS] T43-fawe-capture-basic (21698ms)
[PASS] T44-fawe-large-cuboid (33707ms)
[PASS] T45-fawe-replace (26783ms)
[PASS] T46-fawe-multiplayer-attribution (23249ms)
[PASS] T47-fawe-no-double-logging (13360ms)
[PASS] T48-fawe-container-safety (46683ms)
```

## Machine-readable results

```json
{
  "total": 7,
  "passed": 7,
  "failed": [],
  "jar_sha256": [
    "d502bea7051028bee4e35fc2c58073aa4465468000a757cd75d346d4efc024dc"
  ]
}
```
