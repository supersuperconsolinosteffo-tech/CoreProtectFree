# Storage compatibility: SQLite

Run: 50177889542  Commit: c4bf37a6dcc8223e0f70a5304dfc920aefa91473

```
openjdk version "21.0.13.1" 2026-11-17 LTS
OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS, mixed mode, sharing)
```

```
=== Chronicle storage compatibility verification ===
engine=sqlite host=127.0.0.1:3306 db=chronicle workdir=/tmp/chronicle-compat
Dec 17, 2026 11:03:26 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:26 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (SQLITE)
      engine reports: SQLite 3.41.2
PASS D01 engine identity and driver (288 ms)
      11 tables, 9 event indexes present
PASS D02 fresh schema: tables, indexes, version (11 ms)
Dec 17, 2026 11:03:26 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:26 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
PASS D03 initialize is idempotent (server restart) (9 ms)
PASS D04 batch write: 500 rows, distinct monotonic seq (42 ms)
PASS D05 payload fidelity: block data and tile bytes round-trip (5 ms)
PASS D06 queries: actor, box, time window, ordering, paging (15 ms)
      submitted=5000 written=5000 persisted=5000
PASS D07 pipeline: 5000 events, accounting invariant (152 ms)
      4000 events, 9501 distinct seq
PASS D08 concurrency: 8 writers + 4 readers, no loss or duplication (134 ms)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
PASS D09 restart persistence: close, reopen, rows and version intact (10 ms)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 1 -> 5
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrateTo2
INFO: Added operation.outcome_hash and hash_version (schema v2); pre-existing operations remain verifiable under the v1 hash formula
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrateTo3
INFO: Added coordinate-leading and covering (x, time) event indexes (schema v3)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_op is now partial (op >= 0) and ix_event_actor_seq was added; no rows or columns were changed
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrateTo5
INFO: Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
      200 rows identical, legacy hash_version=1 preserved
PASS D10 v1 -> v4 upgrade preserves every row byte-for-byte (47 ms)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (SQLITE)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 3 -> 5
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_op is now partial (op >= 0) and ix_event_actor_seq was added; no rows or columns were changed
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrateTo5
INFO: Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
PASS D11 interrupted v3 -> v4 migration is repaired and idempotent (24 ms)
      purged 501, kept 9000
PASS D12 retention purge removes only rows older than the cutoff (109 ms)
PASS D13 transaction atomicity: a failed write leaves nothing behind (3 ms)
      ceiling 3 enforced, 30 borrow/release cycles clean, close is final
PASS D14 pool ceiling honoured and connections returned (306 ms)
NOTRUN D15 connection loss: server-killed connections are recovered: server-side connection kill applies to MySQL/MariaDB only
NOTRUN D16 authentication failure is reported, not silently ignored: server authentication applies to MySQL/MariaDB only
      5 operations verified; tamper detected: operation 3 hash mismatch (record was modified)
PASS D17 operation hash chain verifies, and detects tampering (21 ms)
PASS D18 interrupted operations are detected once and preserve history (5 ms)
PASS D19 corrupted payload is surfaced, not silently dropped (2 ms)
      submitted=3000 written=3000 spilled=0 dropped=0
PASS D20 shutdown mid-flight keeps the accounting invariant (35 ms)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:27 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (SQLITE)
Dec 17, 2026 11:03:28 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 34 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 17, 2026 11:03:28 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 17, 2026 11:03:28 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 17, 2026 11:03:28 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 166 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 17, 2026 11:03:29 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:29 PM dev.chronicle.storage.LoggingPipeline replaySpill
INFO: [Chronicle] replayed 1200 spilled records; archive kept at loss-spill.log.replayed-1797548609071
      spilled=1200 replayed=1200 rows=1200 distinct=1200
PASS D21 database loss spills, and replay restores without duplicates (1305 ms)
      120 planned, 61 applied, 59 pending; order and images verified
PASS D23 write-ahead plan journal yields a durable remainder (10 ms)
PASS D24 an apply-only journal has no remainder (negative control) (1 ms)
      54 slots, 15850 payload bytes verified
PASS D22 large inventory payload round-trips exactly (2 ms)
Dec 17, 2026 11:03:29 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
Dec 17, 2026 11:03:29 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (SQLITE)
PASS D25 two operations cannot both own the same records (12 ms)
PASS D26 partial overlap protects shared records without blocking the rest (5 ms)
PASS D27 independent selections never interfere (3 ms)
PASS D28 eight concurrent workers own each record exactly once (14 ms)
PASS D29 a failed operation releases its claims for the waiter (3 ms)
PASS D30 completion releases claims and a repeat can claim again (3 ms)
PASS D31 abandoned claims are purged, live ones are kept (6 ms)
Dec 17, 2026 11:03:29 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: SQLite 3.41.2 (dialect SQLITE)
PASS D32 no permanent lock survives a reopen (3 ms)
PASS D33 an empty selection claims nothing (0 ms)

=== summary: 31 passed, 0 failed, 2 not run ===
NOTE: world-state application and rollback are not covered here; they require a live Paper server and are verified by the integration suite.
```

Exit code: 0
