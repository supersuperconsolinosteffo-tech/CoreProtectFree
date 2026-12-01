# Unit test evidence

Run: 46754106937  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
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
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.070 s -- in dev.chronicle.command.TimeParserTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PayloadCodecTest
-------------------------------------------------------------------------------
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.029 s -- in dev.chronicle.model.PayloadCodecTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PayloadFormatCompatTest
-------------------------------------------------------------------------------
Tests run: 19, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.202 s -- in dev.chronicle.model.PayloadFormatCompatTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PersistedIdTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.012 s -- in dev.chronicle.model.PersistedIdTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.recovery.OperationJournalHashTest
-------------------------------------------------------------------------------
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.012 s -- in dev.chronicle.recovery.OperationJournalHashTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.recovery.PlanJournalTest
-------------------------------------------------------------------------------
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.047 s -- in dev.chronicle.recovery.PlanJournalTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.DialectPortabilityTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.007 s -- in dev.chronicle.storage.DialectPortabilityTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.MysqlSessionWaitsTest
-------------------------------------------------------------------------------
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.015 s -- in dev.chronicle.storage.MysqlSessionWaitsTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.PerfWindowTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.060 s -- in dev.chronicle.storage.PerfWindowTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.PipelineIdleTest
-------------------------------------------------------------------------------
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.794 s -- in dev.chronicle.storage.PipelineIdleTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.PipelineSettlementTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 1.058 s <<< FAILURE! -- in dev.chronicle.storage.PipelineSettlementTest
dev.chronicle.storage.PipelineSettlementTest.aFailedReplayIsNeverReportedAsReplayed(Path) -- Time elapsed: 0.370 s <<< FAILURE!
org.opentest4j.AssertionFailedError: the accounting invariant must hold after a failed replay ==> expected: <50> but was: <0>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:166)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:664)
	at dev.chronicle.storage.PipelineSettlementTest.assertReconciles(PipelineSettlementTest.java:58)
	at dev.chronicle.storage.PipelineSettlementTest.aFailedReplayIsNeverReportedAsReplayed(PipelineSettlementTest.java:134)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)

```

## Totals

- Tests run: **70**
- Failures: **1**
- Errors: **0**
- Skipped: **0**
- Result: **FAILED**

## Artifact

```
```
