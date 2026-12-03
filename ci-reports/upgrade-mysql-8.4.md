# Upgrade regression evidence (1.2.0 -> current)

Run: 47006207942  Commit: 6fde61f2801ad6c32b24008d85e16740cbc55c1b
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 243 rows, schema=4, checksum=6a8ae7b317168f87
[PASS] U01-upgrade-seed-populated-history (161716ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (35123ms)
       [upgrade] 243 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (40ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18604ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (31169ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 246.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 00:52 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 00:48 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:49:02] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:49:07] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:49:07] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[00:49:07] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[00:49:08] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:49:08] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 752ms (backend=mysql, server-id=server-1, locale=en_US)
[00:52:22] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:52:22] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:52:38] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:52:43] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:52:43] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[00:52:43] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[00:52:43] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[00:52:43] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:52:43] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 355ms (backend=mysql, server-id=server-1, locale=en_US)
[00:53:15] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:53:15] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:53:30] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:53:33] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:53:33] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[00:53:33] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:53:33] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 356ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
