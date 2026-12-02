# Upgrade regression evidence (1.2.0 -> current)

Run: 46952336829  Commit: 476adb5d61e74daec935777c10b005998eb5efcf
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 242 rows, schema=4, checksum=8a5a8e1c8be8264f
[PASS] U01-upgrade-seed-populated-history (161369ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (44169ms)
[FAIL] U02-upgrade-preserves-history-exactly (30ms)
       the upgrade must land on the version this build declares: expected 5, got '5'
[PASS] U03-upgrade-rollback-and-restore-old-records (18734ms)
[FAIL] U04-upgrade-restart-rechecks-cleanly (41784ms)
       a restart must not change the schema version again: expected '4', got '5'
------------------------------------------------------------------------
3/5 passed, 2 failed, 0 not run in 266.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  2 19:34 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 19:30 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:30:38] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:30:45] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:30:46] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[19:30:46] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[19:30:46] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:30:46] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 750ms (backend=mysql, server-id=server-1, locale=en_US)
[19:34:02] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:34:02] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:34:23] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:34:32] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:34:32] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[19:34:32] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[19:34:32] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[19:34:32] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:34:32] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 593ms (backend=mysql, server-id=server-1, locale=en_US)
[19:35:04] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:35:04] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:35:24] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:35:33] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:35:33] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[19:35:33] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:35:33] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 499ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
