# Unit test evidence

Run: 46471972644  Commit: 3c566ad2c3204fb06548d357301ce9986cd119ef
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
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.093 s -- in dev.chronicle.command.TimeParserTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PayloadCodecTest
-------------------------------------------------------------------------------
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.059 s -- in dev.chronicle.model.PayloadCodecTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PayloadFormatCompatTest
-------------------------------------------------------------------------------
Tests run: 19, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 0.256 s <<< FAILURE! -- in dev.chronicle.model.PayloadFormatCompatTest
dev.chronicle.model.PayloadFormatCompatTest.uuidLookalikesAreNotCompacted -- Time elapsed: 0.019 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <36> but was: <38>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:150)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:145)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:531)
	at dev.chronicle.model.PayloadFormatCompatTest.uuidLookalikesAreNotCompacted(PayloadFormatCompatTest.java:162)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)

-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PersistedIdTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.011 s -- in dev.chronicle.model.PersistedIdTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.recovery.OperationJournalHashTest
-------------------------------------------------------------------------------
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.017 s -- in dev.chronicle.recovery.OperationJournalHashTest
```

## Totals

- Tests run: **49**
- Failures: **1**
- Errors: **0**
- Skipped: **0**
- Result: **FAILED**

## Artifact

```
```
