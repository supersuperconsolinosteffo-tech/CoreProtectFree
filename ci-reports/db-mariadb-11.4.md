# Storage compatibility: MariaDB 11.4

Run: 48976128999  Commit: 7485c80df00d9fd990e0c1c69f5b1038a5560f3c
Container image: `mariadb:11.4`

```
=== Chronicle storage compatibility verification ===
engine=mysql host=127.0.0.1:3306 db=chronicle workdir=/tmp/chronicle-compat
server ready after 1 attempt(s)
Dec 12, 2026 12:49:26 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:26 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
      engine reports: MySQL 11.4.14-MariaDB-ubu2404
PASS D01 engine identity and driver (306 ms)
      11 tables, 9 event indexes present
PASS D02 fresh schema: tables, indexes, version (8 ms)
Dec 12, 2026 12:49:26 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:26 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D03 initialize is idempotent (server restart) (51 ms)
PASS D04 batch write: 500 rows, distinct monotonic seq (118 ms)
PASS D05 payload fidelity: block data and tile bytes round-trip (9 ms)
PASS D06 queries: actor, box, time window, ordering, paging (19 ms)
      submitted=5000 written=5000 persisted=5000
PASS D07 pipeline: 5000 events, accounting invariant (341 ms)
      4000 events, 9501 distinct seq
PASS D08 concurrency: 8 writers + 4 readers, no loss or duplication (1265 ms)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D09 restart persistence: close, reopen, rows and version intact (20 ms)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 1 -> 5
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrateTo2
INFO: Added operation.outcome_hash and hash_version (schema v2); pre-existing operations remain verifiable under the v1 hash formula
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrateTo3
INFO: Added coordinate-leading and covering (x, time) event indexes (schema v3)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrateTo5
INFO: Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
      200 rows identical, legacy hash_version=1 preserved
PASS D10 v1 -> v4 upgrade preserves every row byte-for-byte (298 ms)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 3 -> 5
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database migrateTo5
INFO: Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:28 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D11 interrupted v3 -> v4 migration is repaired and idempotent (286 ms)
      purged 501, kept 9000
PASS D12 retention purge removes only rows older than the cutoff (123 ms)
PASS D13 transaction atomicity: a failed write leaves nothing behind (15 ms)
      ceiling 3 enforced, 30 borrow/release cycles clean, close is final
PASS D14 pool ceiling honoured and connections returned (367 ms)
      killed 1 server connections, write recovered
PASS D15 connection loss: server-killed connections are recovered (27 ms)
      rejected with: write failed: Access denied for user 'root'@'172.18.0.1' (using password: YES)
PASS D16 authentication failure is reported, not silently ignored (2 ms)
      5 operations verified; tamper detected: operation 3 hash mismatch (record was modified)
PASS D17 operation hash chain verifies, and detects tampering (38 ms)
PASS D18 interrupted operations are detected once and preserve history (12 ms)
PASS D19 corrupted payload is surfaced, not silently dropped (4 ms)
      submitted=3000 written=3000 spilled=0 dropped=0
PASS D20 shutdown mid-flight keeps the accounting invariant (84 ms)
Dec 12, 2026 12:49:29 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:29 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
Dec 12, 2026 12:49:30 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 22 records to disk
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

Dec 12, 2026 12:49:30 PM dev.chronicle.storage.LoggingPipeline flushBatch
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

Dec 12, 2026 12:49:30 PM dev.chronicle.storage.LoggingPipeline flushBatch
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

Dec 12, 2026 12:49:30 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 178 records to disk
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

Dec 12, 2026 12:49:31 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:31 PM dev.chronicle.storage.LoggingPipeline replaySpill
INFO: [Chronicle] replayed 1200 spilled records; archive kept at loss-spill.log.replayed-1797079771074
      spilled=1200 replayed=1200 rows=1200 distinct=1200
PASS D21 database loss spills, and replay restores without duplicates (1413 ms)
      120 planned, 61 applied, 59 pending; order and images verified
PASS D23 write-ahead plan journal yields a durable remainder (24 ms)
PASS D24 an apply-only journal has no remainder (negative control) (4 ms)
      54 slots, 15850 payload bytes verified
PASS D22 large inventory payload round-trips exactly (5 ms)
Dec 12, 2026 12:49:31 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 12, 2026 12:49:31 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
PASS D25 two operations cannot both own the same records (22 ms)
PASS D26 partial overlap protects shared records without blocking the rest (82 ms)
PASS D27 independent selections never interfere (11 ms)
PASS D28 eight concurrent workers own each record exactly once (49 ms)
PASS D29 a failed operation releases its claims for the waiter (195 ms)
PASS D30 completion releases claims and a repeat can claim again (9 ms)
PASS D31 abandoned claims are purged, live ones are kept (189 ms)
Dec 12, 2026 12:49:31 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D32 no permanent lock survives a reopen (88 ms)
PASS D33 an empty selection claims nothing (133 ms)

=== summary: 33 passed, 0 failed, 0 not run ===
NOTE: world-state application and rollback are not covered here; they require a live Paper server and are verified by the integration suite.
```

Exit code: 0
