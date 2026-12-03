# Upgrade regression evidence (1.2.0 -> current)

Run: 47132546786  Commit: 8cb294b00033eedf409bcdaff3555aaec0385882
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 256 rows, schema=4, checksum=f147a484c9860a35
[PASS] U01-upgrade-seed-populated-history (161070ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (44364ms)
       [upgrade] 256 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (46ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18760ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (40011ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 264.3s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 15:01 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 14:57 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:58:05] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:58:13] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:58:14] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[14:58:14] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[14:58:14] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[14:58:14] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1718ms (backend=mysql, server-id=server-1, locale=en_US)
[15:01:28] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:01:28] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:01:50] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:01:58] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:01:58] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[15:01:58] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[15:01:58] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[15:01:58] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:01:58] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 615ms (backend=mysql, server-id=server-1, locale=en_US)
[15:02:31] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:02:31] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:02:50] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:02:58] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:02:58] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[15:02:59] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:02:59] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 530ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
