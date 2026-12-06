# Upgrade regression evidence (1.2.0 -> current)

Run: 47676166000  Commit: 14b2db15eb39dcad62ac347df705feb322aa684b
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] U01-upgrade-seed-populated-history (90403ms)
       seed chest could not be opened: {'id': 72, 'ok': False, 'error': 'Event windowOpen did not fire within timeout of 20000ms'}
[FAIL] U10-upgrade-swap-to-new-build (28ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U02-upgrade-preserves-history-exactly (24ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U03-upgrade-rollback-and-restore-old-records (24ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U04-upgrade-restart-rechecks-cleanly (24ms)
       no upgrade marker: the seed phase must run under the old build first
------------------------------------------------------------------------
0/5 passed, 5 failed, 0 not run in 90.5s (engine=mysql)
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
-rw-r--r-- 1 runner runner 13237711 Dec  6 16:58 .testserver/plugins/chronicle-old.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 16:58 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:58:36] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:58:43] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:58:43] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:58:43] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:58:44] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:58:44] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 763ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
```
