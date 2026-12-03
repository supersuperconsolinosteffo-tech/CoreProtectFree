# Upgrade regression evidence (1.2.0 -> current)

Run: 47066273641  Commit: acfe28cb96f3d25a2f803f232b8fff257a322609
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 236 rows, schema=4, checksum=a871028b68ee465f
[PASS] U01-upgrade-seed-populated-history (162069ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37528ms)
       [upgrade] 236 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (40ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18630ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33265ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 251.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 08:29 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 08:25 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[08:26:11] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[08:26:17] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[08:26:17] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[08:26:17] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[08:26:17] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[08:26:17] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 481ms (backend=mysql, server-id=server-1, locale=en_US)
[08:29:30] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[08:29:30] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[08:29:49] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[08:29:54] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[08:29:54] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[08:29:54] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[08:29:54] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[08:29:55] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[08:29:55] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 372ms (backend=mysql, server-id=server-1, locale=en_US)
[08:30:27] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[08:30:27] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[08:30:43] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[08:30:46] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[08:30:46] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[08:30:46] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[08:30:46] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 365ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
