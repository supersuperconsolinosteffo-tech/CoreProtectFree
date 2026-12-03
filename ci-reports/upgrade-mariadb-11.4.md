# Upgrade regression evidence (1.2.0 -> current)

Run: 47078951698  Commit: 38fa811d55a952599ac490ad9295f81b80c92a9e
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 244 rows, schema=4, checksum=7ea4a027762f1f73
[PASS] U01-upgrade-seed-populated-history (161387ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37622ms)
       [upgrade] 244 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (43ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18653ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33436ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 251.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 09:48 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 09:45 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:45:23] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:45:30] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:45:30] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[09:45:30] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[09:45:31] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[09:45:31] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 747ms (backend=mysql, server-id=server-1, locale=en_US)
[09:48:44] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[09:48:44] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:49:03] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:49:09] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:49:09] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[09:49:09] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[09:49:10] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[09:49:10] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[09:49:10] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 624ms (backend=mysql, server-id=server-1, locale=en_US)
[09:49:40] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[09:49:40] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:49:57] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:50:01] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:50:01] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[09:50:01] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[09:50:01] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 442ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
