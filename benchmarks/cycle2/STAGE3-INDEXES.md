# Cycle 2, stage 3: schema v4 index changes

Every candidate was measured on a **copy** of a real 462,974-row database with
`tools/index_study.py`, against a **VACUUM-only control** so that reclaiming free pages
is not misattributed to an index change. Full data: `index-study.json`.

## The honest headline

**v4 is not primarily a disk optimisation. It is a read-path optimisation that is
roughly disk-neutral.**

| Comparison | File bytes | Change |
|---|---|---|
| Live database as written (fragmented) | 112,259,072 | — |
| VACUUM only (control) | 104,878,080 | −6.6% |
| **v4 (partial op + actor/seq)** | **106,246,144** | **+1.30% vs control**, −5.36% vs as-written |

The −5.36% figure is mostly reclaimed fragmentation, not index savings. Against the
control the change **costs** 1,368,064 bytes:

| Index | Before | After | Delta |
|---|---|---|---|
| `ix_event_op` | 4,624,384 | 4,096 | **−4,620,288** |
| `ix_event_actor_seq` (new) | — | 5,988,352 | **+5,988,352** |
| Net | | | **+1,368,064** |

That trade is made deliberately: 1.3% more disk buys a **1,259× faster** actor lookup.

## What was accepted

### 1. `ix_event_op` becomes a partial index (`WHERE op >= 0`)

Every event never touched by a recovery operation carries `op = -1`. The full index
stored 462,974 entries to answer a query that matched **zero** of them: 4,624,384 bytes
for no usable entry. The partial index is 4,096 bytes.

**This required a query change.** SQLite cannot prove that a bound parameter satisfies a
partial index's predicate, so `WHERE op = ?` alone cannot use it:

| Query | Full index | Partial index |
|---|---|---|
| `WHERE op = ?` | 0.006 ms | **134 ms — full scan** |
| `WHERE op >= 0 AND op = ?` | 0.006 ms | **0.006 ms** |

`EventStore.buildWhere` now emits `AND e.op >= 0 AND e.op = ?`. This is redundant for
correctness — the surrounding Java guard is already `if (q.operationId >= 0)` — and
exists purely so the planner can prove implication. Without it the "optimisation" would
have been a 22,000× regression.

### 2. `ix_event_actor_seq (actor, seq)` is **added**, not substituted

`WHERE actor = ? ORDER BY seq DESC LIMIT 200` could not be served by `(actor, time)`, so
SQLite sorted every matching row:

| Shape | v3 | v4 | Change |
|---|---|---|---|
| `actor_no_time` (newest 200 for an actor) | 612.082 ms | **0.486 ms** | **1,259× faster** |
| `actor_old_window` (narrow old time window) | 0.010 ms | 0.010 ms | unchanged |
| `actor_count_window` | 0.004 ms | 0.004 ms | unchanged |
| `actor_time` (recent window + order) | 410.194 ms | 417.827 ms | unchanged (noise) |
| `world_old_window` | 50.362 ms | 43.957 ms | improved |
| `box` | 16.166 ms | 9.222 ms | improved |
| `radius` | 10.994 ms | 9.548 ms | improved |
| `x_range` | 29.384 ms | 28.293 ms | unchanged |
| `time_filtered_x` | 27.719 ms | 27.253 ms | unchanged |
| `category_time` | 11.819 ms | 11.975 ms | unchanged |
| `time_only` | 0.501 ms | 0.509 ms | unchanged |
| `seq_order` | 0.532 ms | 0.508 ms | unchanged |
| `point_newest` | 0.005 ms | 0.004 ms | unchanged |

All shapes return real rows (200-row pages, or 308,508 / 462,974 for the counts), so no
timing here is vacuous.

## What was rejected, and the measurement that rejected it

| Candidate | Why rejected |
|---|---|
| **Replace `(actor,time)` with `(actor,seq)`** | Narrow **old** time window went **0.010 → 129.451 ms (12,945× worse)**; actor count in an old window **0.004 → 56.179 ms (14,045× worse)**. A seq-trailing index must walk past every newer row instead of seeking the time range. This is the single most important negative result of the cycle. |
| **Drop `ix_event_loc`** (12.45 MB, the largest index) | Time-filtered x-range **27.7 → 52.5 ms (1.9× worse)** in the first run; actor+time also regressed. The index is not dead weight. |
| **Narrow `ix_event_loc` to `(world,time)`** | `world_only` **231 → 663 ms (2.9× worse)**, `world_xrange` **36 → 163 ms (4.5× worse)**. |
| **Add `(world,seq)`** | `world_old_window` **50 → 130 ms (2.6× worse)** — the planner picks the ordered index for an old window and scans. |
| **Drop `ix_event_seq`** | `ORDER BY seq DESC LIMIT 200` **0.5 → 610 ms (1,220× worse)**; `time_only` **0.5 → 403 ms**. |
| **Add both `(world,seq)` and `(actor,seq)`** | Inherits the world-window regression above, and leaves `actor_time` at 425 ms anyway. |
| **Compress every payload** | Not attempted. The v2 encoding already removes the redundancy that compression would target (repeated keys, namespaces, UUID text); a general-purpose compressor would add CPU per event to squeeze bytes that are no longer there. The measured 131 → 32 B came from encoding, not compression. |

A recurring lesson: SQLite's cost model chose the *wrong* index in several variants.
"Add an index and let the planner decide" was not safe here — every variant had to be
measured against old-window and count shapes, not just the newest-first page.

## Migration safety

`SCHEMA_VERSION` 3 → 4. **No table, column or row is altered** — only indexes. Payloads
are untouched, so v1 and v2 rows coexist and old records stay queryable and reversible.

`tools/verify/MigrationVerify.java` ran against a copy of
`.dbarchive/cycle2/chronicle-1.0.1-real.db` (27,914,240 bytes, 95,278 rows, schema v3):
**4,864 checks, 0 failures.**

| Scenario | Result |
|---|---|
| Normal migration | version → 4; **every event row byte-identical** (SHA-256 over all 20 columns of all 95,278 rows); all 8 other tables byte-identical; `integrity_check` ok |
| Historical payloads | 5,000 real v1 payloads decoded after migration, 4,832 session UUIDs intact |
| Crash after step 1, before step 2 | version still 3, old full index intact → reopen completes the swap, no rows changed |
| Crash after the swap, before the version write | reopen advances the version, exactly one op index, no duplication |
| Re-running `initialize()` twice on a migrated DB | idempotent, still byte-identical |
| Fresh database | created directly at v4 with both index changes |
| **Source database** | **still at v3, fingerprint unchanged — never written** |

The partial index is detected from its stored DDL (`sqlite_master.sql` contains `WHERE`),
not from the version marker, so a database interrupted mid-swap is repaired even though
its marker never advanced. Step 1 is additive and idempotent; step 2 runs in a single
transaction, so the drop-and-create pair cannot be observed half-applied.

### Downgrade

Because no row or column changes, a 1.0.1 build opening a v4 database reads every record
normally. It sees an extra index it does not know about and a partial `ix_event_op`; its
unguarded `WHERE op = ?` query would not use the partial index and would scan, which is a
performance difference on a rare query, not a correctness or data problem. The schema
marker is not downgraded, so re-upgrading is a no-op.

## Size note for smaller databases

On the 95,278-row production copy the migration grew the file 27,914,240 → 29,106,176
bytes (+4.3%): at that row count the old op index was only ~1 MB, so the new actor/seq
index costs more than the partial index saves. The disk benefit of the partial index
grows with row count while the actor/seq cost grows too; the read-path benefit applies at
any size. This is stated rather than hidden behind the larger database's numbers.
