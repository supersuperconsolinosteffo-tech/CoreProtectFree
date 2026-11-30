# Static analysis triage

SpotBugs 4.8.6.4, `effort=Max`, `threshold=Low`, run in CI against the compiled classes.
Raw evidence: [`ci-reports/static-analysis.md`](../ci-reports/static-analysis.md).

**283 findings** on the current build, down from **285** before the lock fix. They are
triaged below rather than suppressed or ignored. A low threshold deliberately reports
style and defensive-copy advice alongside real risks; the point of this page is to
separate them honestly.

## Breakdown

| Category | Count |
|---|---|
| BAD_PRACTICE | 117 |
| MALICIOUS_CODE | 70 |
| STYLE | 59 |
| SECURITY | 52 |
| PERFORMANCE | 9 |
| MT_CORRECTNESS | **0** (was 4) |

## Fixed

### `UL_UNRELEASED_LOCK_EXCEPTION_PATH` (2) — fixed

`Database.write` and `Database.writeAutoCommit` acquired the global write lock and
released it in a `finally` block **after** connection cleanup. If `rollback()`,
`setAutoCommit()` or `pool.release()` ever threw, the unlock would be skipped and
**every subsequent write would deadlock silently** — logging would stop with no error.

The unlock now lives in its own outer `finally`, outside all cleanup, and each cleanup
step catches `RuntimeException` as well as `SQLException`. This is the most serious
finding in the report and it was a real risk, not a style complaint.

**Verified fixed by re-running the analyser:** the latest CI run reports **283**
findings, `UL_UNRELEASED_LOCK_EXCEPTION_PATH` no longer appears at all, and the
`MT_CORRECTNESS` category is now empty. The fix is confirmed by the tool, not just
by inspection.

## Accepted, with rationale

### `SQL_PREPARED_STATEMENT_GENERATED_FROM_NONCONSTANT_STRING` (31) and `SQL_NONCONSTANT_STRING_PASSED_TO_EXECUTE` (18)

These fire because table names are built as `table("event")` from the configurable
`database.table-prefix`. SpotBugs cannot prove the string is not attacker-controlled.

**Why this is safe:** the prefix comes from `config.yml`, is validated at load, and is
documented as changeable only before first start. It is never derived from a command
argument, a player name or any network input. **All values are bound parameters.** There
is no string-concatenated user data anywhere in the SQL layer.

Suppressing these wholesale would be wrong; they are left visible so a future change
that *does* introduce user-controlled identifiers shows up as a new finding.

### `PA_PUBLIC_PRIMITIVE_ATTRIBUTE` (96) and `PA_PUBLIC_MUTABLE_OBJECT_ATTRIBUTE` (16)

`LogEvent` and `QuerySpec` expose public mutable fields by design: they are internal
builder records populated field-by-field on the hot capture path, and `QuerySpec` is a
filter object assembled by the parser and the API.

Making them immutable-with-builders would add an allocation per captured event on the
hottest path in the plugin. The trade-off is deliberate. These types are **not** part of
the stable public API surface — `EventRow` is the read-only view returned to consumers.

### `EI_EXPOSE_REP2` (45) and `EI_EXPOSE_REP` (22)

Defensive-copy advice, overwhelmingly about Bukkit objects (`World`, `Block`,
`Inventory`, `Player`) and `byte[]` payloads.

Bukkit objects are live handles owned by the server; copying them is neither possible
nor meaningful. Payload byte arrays are produced by the codec and consumed immediately
by the writer; copying every blob would add measurable garbage on the capture path.

### `PZLA_PREFER_ZERO_LENGTH_ARRAYS` (7)

The codec returns `null` for an empty payload deliberately: `null` is stored as SQL NULL
and costs nothing, whereas an empty array would store a zero-length blob per event.
`PayloadCodec.decode(null)` returns an empty map, and this is covered by unit tests.

### `REC_CATCH_EXCEPTION` (2)

Broad catches at integration boundaries. `WorldEditSelection` catches `Throwable` on
purpose: a missing or incompatible WorldEdit must degrade to "no selection", never
propagate a linkage error into a command.

## Reviewed, not yet changed

These are recorded as open rather than dismissed:

| Finding | Count | Assessment |
|---|---|---|
| `NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE` | 14 | Mostly Bukkit getters SpotBugs cannot prove non-null (`getWorld()`, `getPlayer()`). A null-player guard was already added in `locationOf` after a real failure. The remaining paths deserve individual review; none has produced a observed failure. |
| `URF_UNREAD_PUBLIC_OR_PROTECTED_FIELD` / `URF_UNREAD_FIELD` | 18 | Field populated for future use or for payload completeness. Worth pruning, no correctness impact. |
| `RCN_REDUNDANT_NULLCHECK_OF_NONNULL_VALUE` | 7 | Defensive checks the analyser considers unreachable. Harmless. |
| `UC_USELESS_CONDITION`, `UC_USELESS_OBJECT`, `DB_DUPLICATE_BRANCHES`, `DLS_DEAD_LOCAL_STORE` | 4 | Likely genuine dead code. Cosmetic, queued for cleanup. |
| `RV_RETURN_VALUE_IGNORED_*` | 2 | Ignored return values (e.g. `File.mkdirs`). Should be checked; low impact. |

## What this page does not claim

A clean SpotBugs run is not proof of correctness, and 285 findings is not proof of
brokenness. The behavioural evidence is the [test suite](TESTING.md): 30 unit tests and
32 real-server tests, including a hard-crash recovery test. Static analysis found one
serious latent deadlock risk that no test had exposed; that is exactly what it is for.
