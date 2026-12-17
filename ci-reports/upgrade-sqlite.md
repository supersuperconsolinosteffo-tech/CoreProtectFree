## Provenance

```
commit=c4729fcee0f3c21487f80b050d2864af4c11c7fa
run_id=50182115270
workflow=Upgrade regression
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-17T23:29:00Z
```
# Upgrade regression evidence (1.2.0 -> current)

Run: 50182115270  Commit: c4729fcee0f3c21487f80b050d2864af4c11c7fa
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [seed] apples: server=16 client=16
       [upgrade] seeded 245 rows, schema=4, checksum=ef646a7c6407bb64
[PASS] U01-upgrade-seed-populated-history (153004ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> d502bea7051028be over the same database (plugin reports 1.3.0)
[PASS] U10-upgrade-swap-to-new-build (37346ms)
       [upgrade] 245 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (33ms)
       [upgrade] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 6 to apply', '[Chronicle]   block: 6', '[Chronicle] Operation 1 started (6 changes queued).', '[Chronicle] Operation 1 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 1']
       [upgrade] rollback op=1 state=COMPLETED applied=6 skipped=0
       [upgrade] restore replies: ['[Chronicle] Planning restore...', '[Chronicle] Plan: restore: 6 to apply', '[Chronicle]   block: 6', '[Chronicle] Operation 2 started (6 changes queued).', '[Chronicle] Operation 2 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 2']
       [upgrade] restore op=2 state=COMPLETED applied=6 skipped=0
[PASS] U03-upgrade-rollback-and-restore-old-records (22644ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33027ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 246.1s (engine=sqlite)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
d502bea7051028bee4e35fc2c58073aa4465468000a757cd75d346d4efc024dc  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247482 Dec 17 23:27 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec 17 23:23 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[23:24:15] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[23:24:22] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[23:24:22] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[23:24:22] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[23:24:22] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[23:24:22] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 311ms (backend=sqlite, server-id=server-1, locale=en_US)
[23:27:27] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[23:27:27] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[23:27:46] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[23:27:52] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.3.0
[23:27:52] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[23:27:52] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[23:27:52] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[23:27:52] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[23:27:52] [Server thread/INFO]: [Chronicle] Chronicle 1.3.0 enabled in 285ms (backend=sqlite, server-id=server-1, locale=en_US)
[23:28:27] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.3.0
[23:28:27] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[23:28:44] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[23:28:48] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.3.0
[23:28:48] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[23:28:48] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[23:28:48] [Server thread/INFO]: [Chronicle] Chronicle 1.3.0 enabled in 327ms (backend=sqlite, server-id=server-1, locale=en_US)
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
[INFO] Compiling 13 source files with javac [debug release 17] to target/test-classes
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
[INFO] Building jar: /home/runner/work/CoreProtectFree/CoreProtectFree/target/Chronicle-1.3.0.jar
[INFO] 
[INFO] --- shade:3.5.3:shade (default) @ chronicle ---
[INFO] Artifact org.ow2.asm:asm:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm-commons:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm-tree:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm-commons:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Artifact org.ow2.asm:asm-tree:jar:9.7 is present in the local repository, but cached from a remote repository ID that is unavailable in current build context, verifying that is downloadable from [central (https://repo.maven.apache.org/maven2, default, releases), apache.snapshots (https://repository.apache.org/snapshots, default, snapshots)]
[INFO] Including org.xerial:sqlite-jdbc:jar:3.41.2.2 in the shaded jar.
[INFO] Replacing original artifact with shaded artifact.
[INFO] Replacing /home/runner/work/CoreProtectFree/CoreProtectFree/target/Chronicle-1.3.0.jar with /home/runner/work/CoreProtectFree/CoreProtectFree/target/chronicle-1.3.0-shaded.jar
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  11.809 s
[INFO] Finished at: 2026-12-17T23:23:45Z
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
[bot] CHAT Gave 4 [Oak Sign] to TestBot
[bot] CHAT Teleported TestBot to 40010.500000, -59.000000, 1006.500000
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
[bot] CHAT [TestBot: Gave 4 [Oak Sign] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 40010.500000, -59.000000, 1006.500000]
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
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
