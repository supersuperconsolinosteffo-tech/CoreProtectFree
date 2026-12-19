## Provenance

```
commit=481d4c581ee5424d647abf887d27d5c16524d9cf
run_id=50502977763
workflow=FAWE integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-19T15:15:21Z
```
# FAWE real-server integration evidence

Run: 50502977763  Commit: 481d4c581ee5424d647abf887d27d5c16524d9cf
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
Chronicle real-server suite: 8 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11141ms)
[PASS] T43-fawe-capture-basic (21780ms)
[PASS] T44-fawe-large-cuboid (33788ms)
[PASS] T45-fawe-replace (24614ms)
[PASS] T46-fawe-multiplayer-attribution (23839ms)
[PASS] T47-fawe-no-double-logging (12899ms)
[PASS] T48-fawe-container-safety (42264ms)
       [fawe-parallel] A=60.00s B=60.00s dispatch_delta=0.000s
       [fawe-parallel] replies A=['(FAWE) Operation completed (8192).'] B=['(FAWE) Operation completed (8192).']
       [fawe-parallel] pre-shutdown counters={'written': 19988, 'dropped': 0, 'spilled': 0, 'replayed': 0, 'replay_failed': 0, 'failed_batches': 0, 'queue_depth': 0, 'queue_peak': 8727, 'overflow_depth': 0, 'in_flight': 0, 'submitted': 19988, 'idle': True, 'batches': 2311, 'enqueue_us': 2.199, 'enqueue_samples': 19988, 'enqueue_nanos': 43946476, 'batch_ms': {'count': 2311, 'mean': 0.623, 'p50': 0.328, 'p95': 0.688, 'p99': 11.796, 'max': 40.366}, 'persist_ms': {'count': 2311, 'mean': 2.273, 'p50': 1.016, 'p95': 1.016, 'p99': 79.692, 'max': 184.0}, 'alloc': {'supported': True, 'capture_bytes': 892716512, 'writer_bytes': 19812920, 'total_bytes': 912529432}, 'schema': 5}
[FAIL] T60-fawe-parallel-large-capture-shutdown-rollback (123668ms)
       second FAWE worker must retain the second actor through shutdown
------------------------------------------------------------------------
7/8 passed, 1 failed, 0 not run in 294.0s (engine=sqlite)
  [real-client] 7/8 passed, 1 failed, 0 not run
    failed: T60-fawe-parallel-large-capture-shutdown-rollback
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (8 total recorded)
```

## Plugin attachment

```
[15:09:39 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[15:09:41 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 2085ms.
 - Chronicle (1.3.0), FastAsyncWorldEdit (2.16.3+44adc13)
[15:09:48 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[15:09:51 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[15:09:51 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[15:09:59 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[15:10:00 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:10:00 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[15:10:00 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[15:10:00 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 690ms (backend=sqlite, server-id=server-1, locale=en_US)
[15:10:45 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
[15:14:39 INFO]: [Chronicle] Disabling Chronicle v1.3.0
[15:14:39 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
[15:14:39 INFO]: [FastAsyncWorldEdit] Disabling FastAsyncWorldEdit v2.16.3+44adc13
```

## FAWE extent / processor diagnostics

```
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec 19 15:09 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 19 15:09 .testserver/paper.jar
```

## Attempts per test (single attempt; retries disabled)

```
[PASS] T01-block-place-capture (11141ms)
[PASS] T43-fawe-capture-basic (21780ms)
[PASS] T44-fawe-large-cuboid (33788ms)
[PASS] T45-fawe-replace (24614ms)
[PASS] T46-fawe-multiplayer-attribution (23839ms)
[PASS] T47-fawe-no-double-logging (12899ms)
[PASS] T48-fawe-container-safety (42264ms)
[FAIL] T60-fawe-parallel-large-capture-shutdown-rollback (123668ms)
```

## Machine-readable results

```json
{
  "total": 8,
  "passed": 7,
  "failed": [
    "T60-fawe-parallel-large-capture-shutdown-rollback"
  ],
  "jar_sha256": [
    "d502bea7051028bee4e35fc2c58073aa4465468000a757cd75d346d4efc024dc"
  ]
}
```
