## Provenance

```
commit=047d37e3b0ca6c964a67efbf4f9c382fc06cdb76
run_id=48994475495
workflow=Upgrade regression
engine=mariadb-11.4
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T16:04:12Z
```
# Upgrade regression evidence (1.2.0 -> current)

Run: 48994475495  Commit: 047d37e3b0ca6c964a67efbf4f9c382fc06cdb76
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [seed] apples: server=16 client=16
       [upgrade] seeded 217 rows, schema=4, checksum=fe6bb197de3f1413
[PASS] U01-upgrade-seed-populated-history (151864ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (33048ms)
       [upgrade] 217 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (36ms)
       [upgrade] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 6 to apply', '[Chronicle]   block: 6', '[Chronicle] Operation 1 started (6 changes queued).', '[Chronicle] Operation 1 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 1']
       [upgrade] rollback op=1 state=COMPLETED applied=6 skipped=0
       [upgrade] restore replies: ['[Chronicle] Planning restore...', '[Chronicle] No records matched; nothing to do.']
[FAIL] U03-upgrade-rollback-and-restore-old-records (65641ms)
       restore of a pre-upgrade record: the restore must create an operation
[PASS] U04-upgrade-restart-rechecks-cleanly (31158ms)
------------------------------------------------------------------------
4/5 passed, 1 failed, 0 not run in 281.7s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: U03-upgrade-rollback-and-restore-old-records
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec 12 16:02 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec 12 15:58 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:58:55] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:59:00] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:59:00] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[15:59:00] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[15:59:00] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:59:00] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 485ms (backend=mysql, server-id=server-1, locale=en_US)
[16:02:02] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:02:02] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:02:19] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:02:22] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:02:23] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:02:23] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[16:02:23] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[16:02:23] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:02:23] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 363ms (backend=mysql, server-id=server-1, locale=en_US)
[16:03:41] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:03:41] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:03:56] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:03:59] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:03:59] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:04:00] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:04:00] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 434ms (backend=mysql, server-id=server-1, locale=en_US)
```



## Build of the current jar

```
[WARNING] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/serialize/TileCodec.java:[280,64] valueOf(java.lang.String) in org.bukkit.block.banner.PatternType has been deprecated
[WARNING] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/serialize/TileCodec.java:[324,20] setName(java.lang.String) in org.bukkit.block.CommandBlock has been deprecated
[INFO] 
[INFO] --- resources:3.4.0:testResources (default-testResources) @ chronicle ---
[INFO] skip non existing resourceDirectory /home/runner/work/CoreProtectFree/CoreProtectFree/src/test/resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ chronicle ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 13 source files with javac [debug release 21] to target/test-classes
[INFO] Annotation processing is enabled because one or more processors were found
  on the class path. A future release of javac may disable annotation processing
  unless at least one processor is specified by name (-processor), or a search
  path is specified (--processor-path, --processor-module-path), or annotation
  processing is enabled explicitly (-proc:only, -proc:full).
  Use -Xlint:-options to suppress this message.
  Use -proc:none to disable annotation processing.
[WARNING] /home/runner/work/CoreProtectFree/CoreProtectFree/src/test/java/dev/chronicle/model/PayloadFormatCompatTest.java:[246,38] redundant cast to long
[INFO] 
[INFO] --- surefire:3.2.5:test (default-test) @ chronicle ---
[INFO] Tests are skipped.
[INFO] 
[INFO] --- jar:3.5.0:jar (default-jar) @ chronicle ---
[INFO] Building jar: /home/runner/work/CoreProtectFree/CoreProtectFree/target/Chronicle-1.2.0.jar
[INFO] 
[INFO] --- shade:3.5.3:shade (default) @ chronicle ---
[INFO] Artifact org.ow2.asm:asm:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm-commons:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm-tree:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots), ow2-snapshot (https://repository.ow2.org/nexus/content/repositories/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm-commons:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm-tree:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots), ow2-snapshot (https://repository.ow2.org/nexus/content/repositories/snapshots, default, snapshots)]
[INFO] Including org.xerial:sqlite-jdbc:jar:3.41.2.2 in the shaded jar.
[INFO] Replacing original artifact with shaded artifact.
[INFO] Replacing /home/runner/work/CoreProtectFree/CoreProtectFree/target/Chronicle-1.2.0.jar with /home/runner/work/CoreProtectFree/CoreProtectFree/target/chronicle-1.2.0-shaded.jar
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  9.751 s
[INFO] Finished at: 2026-12-12T15:58:34Z
[INFO] ------------------------------------------------------------------------
```

## Client chat during the run

```
--- .testbot/bot.out
[bot] CHAT TestBot joined the game
[bot] CHAT TestBotB joined the game
[bot] CHAT [Rcon: Made TestBot a server operator]
[bot] CHAT [Rcon: Made TestBotB a server operator]
[bot] CHAT [Rcon: Marked 16 chunks in minecraft:overworld from [2499, 61] to [2502, 64] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 256 block(s)]
[bot] CHAT Gave 16 [Purpur Block] to TestBot
[bot] CHAT Gave 16 [Apple] to TestBot
[bot] CHAT Teleported TestBot to 40000.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40001.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40002.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40003.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40004.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40005.500000, -59.000000, 1002.500000
[bot] CHAT [Rcon: Changed the block at 40008, -59, 1004]
[bot] CHAT Teleported TestBot to 40008.500000, -59.000000, 1006.500000
[bot] CHAT [Rcon: Found 16 matching item(s) on player TestBot]
[bot] CHAT [Rcon: Found 16 matching item(s) on player TestBot]
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT Gave 4 [Oak Sign] to TestBot
[bot] CHAT Teleported TestBot to 40010.500000, -59.000000, 1006.500000
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT [Rcon: Stopping the server]
[bot] KICKED {"type":"string","value":"Server closed"}
[bot] END socketClosed
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-b.out
[bot] CHAT TestBotB joined the game
[bot] CHAT [Rcon: Made TestBotB a server operator]
[bot] CHAT [Rcon: Marked 16 chunks in minecraft:overworld from [2499, 61] to [2502, 64] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 256 block(s)]
[bot] CHAT [TestBot: Gave 16 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Gave 16 [Apple] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 40000.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40001.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40002.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40003.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40004.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40005.500000, -59.000000, 1002.500000]
[bot] CHAT [Rcon: Changed the block at 40008, -59, 1004]
[bot] CHAT [TestBot: Teleported TestBot to 40008.500000, -59.000000, 1006.500000]
[bot] CHAT [Rcon: Found 16 matching item(s) on player TestBot]
[bot] CHAT [Rcon: Found 16 matching item(s) on player TestBot]
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT [TestBot: Gave 4 [Oak Sign] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 40010.500000, -59.000000, 1006.500000]
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT [Rcon: Stopping the server]
[bot] CHAT TestBot left the game
[bot] KICKED {"type":"string","value":"Server closed"}
[bot] END socketClosed
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
