# FAWE real-server integration evidence

Run: 47061581564  Commit: f7436b02f81e8c1f1c290683da967173fa791756
Paper: 1.21 build 130
FAWE: 2.16.3 (sha256 ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce)

```
```

## Plugin attachment

```
[07:53:35 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[07:53:37 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2089ms.
 - Chronicle (1.2.0), FastAsyncWorldEdit (2.16.3+44adc13)
[07:53:45 INFO]: [FastAsyncWorldEdit] Loading server plugin FastAsyncWorldEdit v2.16.3+44adc13
[07:53:49 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[07:53:49 INFO]: [FastAsyncWorldEdit] Enabling FastAsyncWorldEdit v2.16.3+44adc13
[07:53:56 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[07:53:56 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[07:53:56 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[07:53:57 INFO]: [Chronicle] FAWE integration attached (batch-processor API).
[07:53:57 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 398ms (backend=sqlite, server-id=server-1, locale=en_US)
[07:54:43 INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## FAWE extent / processor diagnostics

```
[07:54:43] [AsyncNotifyKeyedQueue - 0/INFO]: [Chronicle] FAWE capture attached to SingleThreadQueueExtent via shared BatchProcessorHolder (extent ParallelQueueExtent)
```

## Download provenance

```
url=https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar
.testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar: OK
-rw-r--r-- 1 runner runner 15214397 Dec  3 07:53 .testserver/plugins/FastAsyncWorldEdit-Paper-2.16.3.jar
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 07:53 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
```

## Machine-readable results

```json
no results file
```
