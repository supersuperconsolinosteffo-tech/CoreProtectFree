# Upgrade regression evidence (1.2.0 -> current)

Run: 47664248610  Commit: 7de0addb98b7bb654819bc89ff3a25257d3c89c0
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 256 rows, schema=4, checksum=15d63a93d2027b1f
[PASS] U01-upgrade-seed-populated-history (159911ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (35270ms)
       [upgrade] 256 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (41ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18639ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (32781ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 246.6s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  6 15:05 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 15:01 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:01:44] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:01:50] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:01:50] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[15:01:50] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[15:01:50] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:01:50] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 564ms (backend=mysql, server-id=server-1, locale=en_US)
[15:05:02] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:05:02] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:05:19] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:05:24] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:05:24] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[15:05:24] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[15:05:24] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[15:05:24] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:05:24] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 387ms (backend=mysql, server-id=server-1, locale=en_US)
[15:05:57] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:05:57] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:06:13] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:06:16] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:06:16] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[15:06:17] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:06:17] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 484ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
