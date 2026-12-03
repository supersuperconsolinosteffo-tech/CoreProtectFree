# Storage compatibility: MariaDB 11.4

Run: 46999513177  Commit: d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f
Container image: `mariadb:11.4`

```
=== Chronicle storage compatibility verification ===
engine=mysql host=127.0.0.1:3306 db=chronicle workdir=/tmp/chronicle-compat
server ready after 1 attempt(s)
Dec 03, 2026 12:00:39 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:39 AM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
      engine reports: MySQL 11.4.14-MariaDB-ubu2404
PASS D01 engine identity and driver (226 ms)
      11 tables, 9 event indexes present
PASS D02 fresh schema: tables, indexes, version (13 ms)
Dec 03, 2026 12:00:39 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:39 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D03 initialize is idempotent (server restart) (43 ms)
PASS D04 batch write: 500 rows, distinct monotonic seq (100 ms)
PASS D05 payload fidelity: block data and tile bytes round-trip (13 ms)
PASS D06 queries: actor, box, time window, ordering, paging (31 ms)
      submitted=5000 written=5000 persisted=5000
PASS D07 pipeline: 5000 events, accounting invariant (306 ms)
      4000 events, 9501 distinct seq
PASS D08 concurrency: 8 writers + 4 readers, no loss or duplication (1706 ms)
Dec 03, 2026 12:00:41 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D09 restart persistence: close, reopen, rows and version intact (26 ms)
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 1 -> 5
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrateTo2
INFO: Added operation.outcome_hash and hash_version (schema v2); pre-existing operations remain verifiable under the v1 hash formula
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrateTo3
INFO: Added coordinate-leading and covering (x, time) event indexes (schema v3)
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrateTo5
INFO: Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
      200 rows identical, legacy hash_version=1 preserved
PASS D10 v1 -> v4 upgrade preserves every row byte-for-byte (200 ms)
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 3 -> 5
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database migrateTo5
INFO: Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:42 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D11 interrupted v3 -> v4 migration is repaired and idempotent (187 ms)
      purged 501, kept 9000
PASS D12 retention purge removes only rows older than the cutoff (135 ms)
PASS D13 transaction atomicity: a failed write leaves nothing behind (19 ms)
      ceiling 3 enforced, 30 borrow/release cycles clean, close is final
PASS D14 pool ceiling honoured and connections returned (401 ms)
      killed 1 server connections, write recovered
PASS D15 connection loss: server-killed connections are recovered (37 ms)
      rejected with: write failed: Access denied for user 'root'@'172.18.0.1' (using password: YES)
PASS D16 authentication failure is reported, not silently ignored (4 ms)
      5 operations verified; tamper detected: operation 3 hash mismatch (record was modified)
PASS D17 operation hash chain verifies, and detects tampering (55 ms)
PASS D18 interrupted operations are detected once and preserve history (14 ms)
PASS D19 corrupted payload is surfaced, not silently dropped (5 ms)
      submitted=3000 written=3000 spilled=0 dropped=0
PASS D20 shutdown mid-flight keeps the accounting invariant (108 ms)
Dec 03, 2026 12:00:43 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:43 AM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
Dec 03, 2026 12:00:43 AM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 20 records to disk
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

Dec 03, 2026 12:00:43 AM dev.chronicle.storage.LoggingPipeline flushBatch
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

Dec 03, 2026 12:00:44 AM dev.chronicle.storage.LoggingPipeline flushBatch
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

Dec 03, 2026 12:00:44 AM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 180 records to disk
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

Dec 03, 2026 12:00:44 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:44 AM dev.chronicle.storage.LoggingPipeline replaySpill
INFO: [Chronicle] replayed 1200 spilled records; archive kept at loss-spill.log.replayed-1796256044457
      spilled=1200 replayed=1200 rows=1200 distinct=1200
PASS D21 database loss spills, and replay restores without duplicates (1448 ms)
      120 planned, 61 applied, 59 pending; order and images verified
PASS D23 write-ahead plan journal yields a durable remainder (39 ms)
PASS D24 an apply-only journal has no remainder (negative control) (7 ms)
      54 slots, 15850 payload bytes verified
PASS D22 large inventory payload round-trips exactly (6 ms)
Dec 03, 2026 12:00:44 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 03, 2026 12:00:44 AM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
PASS D25 two operations cannot both own the same records (42 ms)
PASS D26 partial overlap protects shared records without blocking the rest (24 ms)
PASS D27 independent selections never interfere (19 ms)
PASS D28 eight concurrent workers own each record exactly once (70 ms)
PASS D29 a failed operation releases its claims for the waiter (16 ms)
PASS D30 completion releases claims and a repeat can claim again (15 ms)
PASS D31 abandoned claims are purged, live ones are kept (71 ms)
Dec 03, 2026 12:00:44 AM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D32 no permanent lock survives a reopen (35 ms)
PASS D33 an empty selection claims nothing (2 ms)

=== summary: 33 passed, 0 failed, 0 not run ===
NOTE: world-state application and rollback are not covered here; they require a live Paper server and are verified by the integration suite.
```

Exit code: 0
