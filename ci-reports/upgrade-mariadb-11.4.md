# Upgrade regression evidence (1.2.0 -> current)

Run: 46999513043  Commit: d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 242 rows, schema=4, checksum=c8852761ef8318b7
[PASS] U01-upgrade-seed-populated-history (160291ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (39683ms)
       [upgrade] 242 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (63ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18676ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33471ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 252.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 00:04 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 00:00 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:00:54] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:01:00] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:01:02] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[00:01:02] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[00:01:02] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:01:02] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1356ms (backend=mysql, server-id=server-1, locale=en_US)
[00:04:14] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:04:14] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:04:33] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:04:40] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:04:40] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[00:04:40] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[00:04:40] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[00:04:41] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:04:41] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 571ms (backend=mysql, server-id=server-1, locale=en_US)
[00:05:13] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:05:13] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:05:30] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:05:33] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:05:33] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[00:05:34] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:05:34] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 515ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
