# Chronicle 1.3.0 — starting baseline

This file records what existed **before** any 1.3.0 work, so that every later claim can be
compared against a fixed point rather than against a moving branch. It is written from the
repository and from committed CI evidence, not from recollection.

## 1. The starting point

| | |
|---|---|
| Released version | **1.2.0** |
| Release commit | `14efde8f98dc02d4e2b74e435532aaaa4d4cc7ce` (tag `v1.2.0`) |
| Cycle-4 baseline commit | `a0152ed0a8be8a920122ad131d99bb078421efe2` (local tag `checkpoint-cycle4-baseline`) |
| Released artifact | `Chronicle-1.2.0.jar` |
| Artifact size | **13,237,711 bytes** |
| Artifact sha256 | `57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399` |

The baseline commit differs from the release commit **only in committed evidence and
documentation**. The code is identical:

```
$ git diff v1.2.0 checkpoint-cycle4-baseline -- src/ pom.xml tools/
(no output)
```

That empty diff is the reason the 1.2.0 results below are a valid baseline for 1.3.0: they
were produced by the same source, not by an earlier approximation of it.

The release digest is also the digest recorded in `ci-reports/integration.md` for the run
that passed final verification, so the released binary is the tested binary. Earlier
releases and their tags (`v1.0.0`, `v1.0.1`, `v1.1.0`, `v1.1.1`, `v1.2.0`) are left untouched.

## 2. Test platforms, pinned

| Component | Version actually exercised | Provenance |
|---|---|---|
| Paper | **1.21 build 130** | `paper-1.21-130.jar`, 49,049,109 bytes, sha256 `ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5` |
| WorldEdit | **7.3.9** (`7.3.9+6959-7adf70b`) | vendored |
| FastAsyncWorldEdit | **2.16.3** (runtime `2.16.3+44adc13`) | Paper asset, 15,214,397 bytes, sha256 `ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce` |
| SQLite | 3.41.2 | bundled driver |
| MySQL | **8.0.46**, **8.4.13** | service containers |
| MariaDB | **11.4.14** | service container |
| JDK (build/test) | Temurin 21.0.13.1+2 | CI |

The workflows request Paper build 99 first and fall back to the latest stable build. Build 99
was unavailable, so **build 130 is the only build with runtime evidence**. No claim is made
for any other Paper build.

## 3. Baseline results, as recorded

Status vocabulary used throughout this cycle:

- **Passed** — executed, result verified.
- **Failed** — executed, assertion did not hold.
- **Skipped / Not run** — deliberately not executed on that platform, with a reason.
- **Blocked** — could not execute because of infrastructure.
- **Not implemented** — no code exists.
- **Not tested** — code exists, no execution evidence.

### Unit tests — Passed

`ci-reports/unit-tests.md`, run 46697814417: **61 tests, 0 failures, 0 errors, 0 skipped.**

| Class | Tests |
|---|---|
| `TimeParserTest` | 9 |
| `PayloadCodecTest` | 9 |
| `PayloadFormatCompatTest` | 19 |
| `PersistedIdTest` | 4 |
| `OperationJournalHashTest` | 8 |
| `PlanJournalTest` | 2 |
| `DialectPortabilityTest` | 4 |
| `PerfWindowTest` | 4 |
| `PipelineIdleTest` | 2 |

### Storage contract on real engines — Passed

`ci-reports/db-*.md`, run 46697814478. These insert, select, migrate and inject faults
against a live engine; they do **not** apply changes to a world.

| Engine | Passed | Failed | Not run |
|---|---|---|---|
| SQLite 3.41.2 | 22 | 0 | 2 |
| MySQL 8.0.46 | 24 | 0 | 0 |
| MySQL 8.4.13 | 24 | 0 | 0 |
| MariaDB 11.4.14 | 24 | 0 | 0 |

The two SQLite "not run" checks are engine-specific assertions with no SQLite equivalent on
a server engine; they are reported separately, never counted as passed.

### World lifecycle on a real Paper server — Passed, with disclosed retries

`ci-reports/integration.md`, run 46703186639: **45 tests, 42 passed on the first attempt.**
The three failures were retried and passed: T30 (door dig), T33 (non-default blockstate
dig), T41. All three are client-side dig fixtures, not storage or recovery defects. The
first-attempt failures are recorded here rather than hidden behind the retry result.

### FAWE integration — Passed

`ci-reports/fawe-integration.md`, run 46697814421: **7/7 passed in 166.8 s**, on FAWE 2.16.3
and Paper 1.21 build 130 only.

### Crash resume (`kill -9`) — Passed

`ci-reports/resume-integration.md`, run 46697814423: **5/5 passed in 186.0 s.** Verified with
a whole-region server-side comparison over 27,648 blocks, not a sample:

- T49: `op=1 plan=27648 applied=768 pending=26880` → `resume applied=27648 of plan=27648`.
- T50: a second resume is refused — `Only an INTERRUPTED operation can be resumed.`
- T51: one position overwritten by a third party → `27647 pending, 0 already applied,
  1 conflicts`, naming the block the world actually holds, and refusing the whole operation.

### Compatibility, build, quality gates — Passed

Compatibility (1.21, 1.21.4, 1.21.8 API targets), Build, Quality (formatting, static
analysis, dependency analysis, verifiers) all recorded success at the baseline.

## 4. Performance baseline (measured, medians of three)

From `benchmarks/cycle2/window-corrected.json`. These are the numbers 1.3.0 must not regress;
they are measurements, not targets.

| Metric | Before cycle 2 | At 1.2.0 | Change |
|---|---|---|---|
| Allocation per event | 5,015.15 B | 3,542.46 B | −29.4 % |
| Producer time per event | 1.811 µs | 0.494 µs | −72.7 % |
| Disk per row | 354.17 B | 254.64 B | −28.1 % |
| `actor_no_time` query | 612.082 ms | 0.486 ms | — |
| Box query | 16.166 ms | 9.222 ms | — |
| Radius query | 10.994 ms | 9.548 ms | — |
| WorldEdit payload | 131 B → 53 B | 32 B | — |

## 5. Limitations carried into 1.3.0

These were true at the baseline and are the reason this cycle exists.

1. **World application was tested only on SQLite.** MySQL and MariaDB had storage-contract
   evidence, but no run that placed a block, rolled it back and restored it on a real server
   using those engines. This is the largest gap.
2. **FAWE block-entity contents were not restorable.** A FAWE edit that touches a chest,
   furnace or sign is captured as a block change and flagged `tileBeforeUnknown` /
   `tileAfterUnknown`; recovery refuses that block as a conflict rather than writing an
   empty container. Safe, but a real functional restriction.
3. **Resume verified blocks only.** Non-block records carry no images and are reported as
   unsupported, never silently skipped.
4. **No automatic resume.** Startup warns; nothing is replayed without an administrator.
5. **No disk-full, power-loss or world-unload test** beyond the `/dev/full` spill case.
6. **No multi-hour soak.**
7. **FAWE verified at exactly one version pair** (2.16.3 / Paper 1.21-130).
8. **Purpur untested.** Folia, Spigot, Bukkit and MultiPaper are unsupported.
9. **A MySQL JDBC driver had to be supplied by the server**; the failure message when it was
   missing asserted that Paper ships one, which was never verified.

## 6. Scope of cycle 4

Paper remains the primary and only required platform. **Minecraft multi-version support is
explicitly out of scope** and belongs to a separate later project. No unrelated features and
no broad refactoring.

In priority order:

1. Real MySQL/MariaDB end-to-end world lifecycle on all three required engines, including
   fault injection and a precise definition of pipeline idleness.
2. FAWE block-entity content restoration **only where it is provably safe**; otherwise keep
   the refusal and improve diagnostics and documentation.
3. Inventory and entity recovery only where original state, identity and later mutation can
   be established; never infer missing contents.
4. A fault-injection regression suite that asserts real world and database state.
5. Upgrade regression from a real populated 1.2.0 database on all three engines.

Plus: performance and thread-safety regression against section 4, layered
unit/integration/crash tests, reproducible CI, and a release artifact whose sha256 is
byte-identical to the artifact that passed final verification.

## 7. What this document does not claim

Nothing here says 1.3.0 works. It says what 1.2.0 proved, on which exact platforms, and what
was still unproven when 1.3.0 began. Results for 1.3.0 are recorded separately, per engine,
with first attempts and retries disclosed.
