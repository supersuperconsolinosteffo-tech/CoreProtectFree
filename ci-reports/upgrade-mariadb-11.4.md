# Upgrade regression evidence (1.2.0 -> current)

Run: 47684186711  Commit: f2f59b44efee8236f49372c806fa6d9e8bde172b
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] U01-upgrade-seed-populated-history (63533ms)
       seed deposit failed: {'id': 35, 'ok': False, 'error': 'item not held'}
[FAIL] U10-upgrade-swap-to-new-build (30ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U02-upgrade-preserves-history-exactly (27ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U03-upgrade-rollback-and-restore-old-records (26ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U04-upgrade-restart-rechecks-cleanly (28ms)
       no upgrade marker: the seed phase must run under the old build first
------------------------------------------------------------------------
0/5 passed, 5 failed, 0 not run in 63.6s (engine=mysql)
  [deterministic] 0/2 passed, 2 failed, 0 not run
    failed: U02-upgrade-preserves-history-exactly U04-upgrade-restart-rechecks-cleanly
  [real-client] 0/3 passed, 3 failed, 0 not run
    failed: U01-upgrade-seed-populated-history U10-upgrade-swap-to-new-build U03-upgrade-rollback-and-restore-old-records
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13237711 Dec  6 18:17 .testserver/plugins/chronicle-old.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 18:17 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:27] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:36] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:36] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[18:17:36] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[18:17:36] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:17:36] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 627ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
```
