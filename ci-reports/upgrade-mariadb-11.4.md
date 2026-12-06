# Upgrade regression evidence (1.2.0 -> current)

Run: 47673147934  Commit: ce35fd33db107b8f4f5dae569f1f66ccd4b9076a
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 252 rows, schema=4, checksum=6c6332ffba88a09c
[PASS] U01-upgrade-seed-populated-history (159905ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (33032ms)
       [upgrade] 252 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (31ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18614ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (30990ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 242.6s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  6 16:31 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 16:28 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:28:33] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:28:38] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:28:39] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:28:39] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:28:39] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:28:39] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 671ms (backend=mysql, server-id=server-1, locale=en_US)
[16:31:51] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:31:51] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:32:08] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:32:11] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:32:11] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:32:11] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[16:32:11] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[16:32:11] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:32:11] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 423ms (backend=mysql, server-id=server-1, locale=en_US)
[16:32:43] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:32:43] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:32:58] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:33:00] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:33:00] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:33:01] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:33:01] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 315ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
