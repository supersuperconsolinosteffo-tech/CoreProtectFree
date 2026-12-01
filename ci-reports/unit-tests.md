# Unit test evidence

Run: 46661845394  Commit: a2fd062c863df03a2e54ba5c43ccb5471fa99eef
JDK: 21 (Temurin)

```
openjdk version "21.0.13.1" 2026-11-17 LTS
OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS, mixed mode, sharing)
Apache Maven 3.9.15 (98b2cdbfdb5f1ac8781f537ea9acccaed7922349)
```

## Surefire results

```
-------------------------------------------------------------------------------
Test set: dev.chronicle.command.TimeParserTest
-------------------------------------------------------------------------------
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.095 s -- in dev.chronicle.command.TimeParserTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PayloadCodecTest
-------------------------------------------------------------------------------
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.033 s -- in dev.chronicle.model.PayloadCodecTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PayloadFormatCompatTest
-------------------------------------------------------------------------------
Tests run: 19, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.218 s -- in dev.chronicle.model.PayloadFormatCompatTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PersistedIdTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.012 s -- in dev.chronicle.model.PersistedIdTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.recovery.OperationJournalHashTest
-------------------------------------------------------------------------------
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.023 s -- in dev.chronicle.recovery.OperationJournalHashTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.DialectPortabilityTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.015 s -- in dev.chronicle.storage.DialectPortabilityTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.PerfWindowTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.077 s -- in dev.chronicle.storage.PerfWindowTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.PipelineIdleTest
-------------------------------------------------------------------------------
Tests run: 2, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 15.39 s <<< FAILURE! -- in dev.chronicle.storage.PipelineIdleTest
dev.chronicle.storage.PipelineIdleTest.awaitIdleDoesNotReportIdleWhileABatchIsCommitting(Path) -- Time elapsed: 15.37 s <<< FAILURE!
org.opentest4j.AssertionFailedError: queue should have been drained ==> expected: <0> but was: <352>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:150)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:563)
	at dev.chronicle.storage.PipelineIdleTest.awaitIdleDoesNotReportIdleWhileABatchIsCommitting(PipelineIdleTest.java:96)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)

```

## Totals

- Tests run: **59**
- Failures: **1**
- Errors: **0**
- Skipped: **0**
- Result: **FAILED**

## Artifact

```
```
