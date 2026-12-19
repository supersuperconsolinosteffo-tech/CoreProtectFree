# Paper API compatibility: 26.2.build.135-stable

Run: 50499045826  Commit: 5a0b49d652dc23806bad39662b935b2e0d83c291

- Compiles: **FAILED**

```
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:compile (default-compile) on project chronicle: Execution default-compile of goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:compile failed: Plugin org.apache.maven.plugins:maven-compiler-plugin:3.13.0 or one of its dependencies could not be resolved:
[ERROR] 	Failed to read artifact descriptor for org.ow2.asm:asm:jar:9.6
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/PluginResolutionException
```

> Compiling against an API is a necessary but not sufficient condition
> for runtime support. Only Paper 1.21-99 has been exercised on a real
> server by the integration suite. See docs/COMPATIBILITY.md.
