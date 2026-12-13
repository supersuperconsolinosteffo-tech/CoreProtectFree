## Provenance

```
commit=125fb33e3439890597690b0b06ec7d298f219391
run_id=49095579864
workflow=Upgrade regression
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-13T10:02:47Z
```
# Upgrade regression evidence (1.2.0 -> current)

Run: 49095579864  Commit: 125fb33e3439890597690b0b06ec7d298f219391
Paper: 1.21 build 
Engine: SQLite (bundled driver)

```
suite produced no output
```

## Build provenance

```
```

## Plugin startup, both builds

```
```



## Build of the current jar

```
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------------< dev.chronicle:chronicle >-----------------------
[INFO] Building Chronicle 1.2.0
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  30.522 s
[INFO] Finished at: 2026-12-13T10:02:47Z
[INFO] ------------------------------------------------------------------------
[ERROR] Plugin org.apache.maven.plugins:maven-surefire-plugin:3.2.5 or one of its dependencies could not be resolved:
[ERROR] 	The following artifacts could not be resolved: org.apache.maven.plugins:maven-surefire-plugin:pom:3.2.5 (absent): Could not transfer artifact org.apache.maven.plugins:maven-surefire-plugin:pom:3.2.5 from/to central (https://repo.maven.apache.org/maven2): status code: 429, reason phrase: Too Many Requests (429)
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/PluginResolutionException
```

## Client chat during the run

```
```

## Errors and warnings

```
```
