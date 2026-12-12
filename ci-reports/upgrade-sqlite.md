## Provenance

```
commit=7485c80df00d9fd990e0c1c69f5b1038a5560f3c
run_id=48976128989
workflow=Upgrade regression
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T12:49:12Z
```
# Upgrade regression evidence (1.2.0 -> current)

Run: 48976128989  Commit: 7485c80df00d9fd990e0c1c69f5b1038a5560f3c
Paper: 1.21 build 
Engine: SQLite (bundled driver)

```
suite produced no output
```

## Build provenance

```
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
```

## Plugin startup, both builds

```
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
[INFO] Total time:  16.091 s
[INFO] Finished at: 2026-12-12T12:49:11Z
[INFO] ------------------------------------------------------------------------
```

## Client chat during the run

```
```

## Errors and warnings

```
```
