# Chronicle 1.4.0 Minecraft compatibility matrix

> **Status: matrix discovered; all expanded combinations remain unverified and unsupported for release claims.** The current 1.3.0 baseline is Paper 1.21 only. Do not advertise any row below as supported until its real-server Paper, WorldEdit, FAWE, and regression evidence is green.

Inventory cutoff: `2026-11-29T23:59:59+00:00`. Latest stable in the official Mojang version manifest at that cutoff: **26.3**. Exact release IDs and Java major versions were read from the official manifest; Paper build IDs from Paper's stable build APIs; editor candidates from their Modrinth project version metadata.

WorldEdit and FAWE are **separate installations**. Test WorldEdit alone. FAWE provides the WorldEdit fork and must be installed **instead of** standalone WorldEdit, not alongside it. The editor versions below are publisher-listed candidates, not proof Chronicle runs correctly with them.

| Minecraft | Paper stable build ID | Java major | WorldEdit publisher-listed candidate | FAWE publisher-listed candidate (instead of WE) | Status / known limitation |
|---|---:|---:|---|---|---|
| 1.20.4 | `499` (stable build resolved) | 17 | 7.3.10-beta-01 | 2.15.1 | **Pending real-server tests** |
| 1.20.5 | **Unresolved** (v3=ValueError: v3 returned no stable builds; v2=HTTPError: HTTP Error 410: Gone) | 21 | 7.3.10-beta-01 | 2.13.1 | **Pending; Paper build resolution required** |
| 1.20.6 | `151` (stable build resolved) | 21 | 7.3.10-beta-01 | 2.15.1 | **Pending real-server tests** |
| 1.21 | `130` (stable build resolved) | 21 | 7.3.10-beta-01 | 2.13.1 | **Pending real-server tests** |
| 1.21.1 | `133` (stable build resolved) | 21 | 7.3.10-beta-01 | 2.16.3 | **Pending real-server tests** |
| 1.21.2 | **Unresolved** (v3=HTTPError: HTTP Error 404: Not Found; v2=HTTPError: HTTP Error 410: Gone) | 21 | 7.3.10-beta-01 | 2.12.2 | **Pending; Paper build resolution required** |
| 1.21.3 | `83` (stable build resolved) | 21 | 7.4.0-beta-03.1 | 2.12.3 | **Pending real-server tests** |
| 1.21.4 | `232` (stable build resolved) | 21 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |
| 1.21.5 | **Unresolved** (v3=ValueError: v3 returned no stable builds; v2=HTTPError: HTTP Error 410: Gone) | 21 | 7.4.7-beta-01 | 2.16.3 | **Pending; Paper build resolution required** |
| 1.21.6 | `48` (stable build resolved) | 21 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |
| 1.21.7 | `32` (stable build resolved) | 21 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |
| 1.21.8 | `60` (stable build resolved) | 21 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |
| 1.21.9 | **Unresolved** (v3=ValueError: v3 returned no stable builds; v2=HTTPError: HTTP Error 410: Gone) | 21 | 7.4.7-beta-01 | 2.16.3 | **Pending; Paper build resolution required** |
| 1.21.10 | `130` (stable build resolved) | 21 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |
| 1.21.11 | `133` (stable build resolved) | 21 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |
| 26.1 | **Unresolved** (v3=HTTPError: HTTP Error 404: Not Found; v2=HTTPError: HTTP Error 410: Gone) | 25 | 7.4.7-beta-01 | 2.16.3 | **Pending; Paper build resolution required** |
| 26.1.1 | **Unresolved** (v3=ValueError: v3 returned no stable builds; v2=HTTPError: HTTP Error 410: Gone) | 25 | 7.4.7-beta-01 | 2.16.3 | **Pending; Paper build resolution required** |
| 26.1.2 | `74` (stable build resolved) | 25 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |
| 26.2 | `135` (stable build resolved) | 25 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |
| 26.3 | `277` (stable build resolved) | 25 | 7.4.7-beta-01 | 2.16.3 | **Pending real-server tests** |

## Interpretation and gaps

- All 20 stable Minecraft releases from 1.20.4 through 26.3 (inclusive at the task-start cutoff) are listed. 26.3 was the latest stable entry dated on or before 2026-11-29 in the upstream release manifest.
- The Paper API inventory resolved exact stable build IDs for versions where its v3 endpoint returned stable builds. For **1.20.5, 1.21.2, 1.21.5, 1.21.9, 26.1, and 26.1.1**, v3 did not return a stable build and the legacy v2 endpoint returned HTTP 410 or 404. These rows are blocked on identifying an official downloadable Paper build; no neighboring build is substituted.
- Java majors: 17 for 1.20.4; 21 for 1.20.5–1.21.11; 25 for 26.x, as reported by Mojang version metadata. Paper-specific support still requires execution with that runtime.
- WorldEdit/FAWE candidate versions come from publisher-declared game-version metadata. Some listed WorldEdit candidates are prereleases (the version string includes `beta`); those must be intentionally accepted and independently validated before use.
- A compile-only API result is not a runtime test. Full compatibility requires lifecycle, event capture, real editor operations, rollback/restore, database/restart/recovery and performance checks. Until then every expanded row is pending.

## Evidence and source

- Machine-readable discovery: [`ci-reports/compatibility-inventory.json`](../ci-reports/compatibility-inventory.json) (inventory code source commit `7a6a0a5b70718db9bef357de393dd033d5fb508e`).
- Human-readable publisher metadata table: [`ci-reports/compatibility-inventory.md`](../ci-reports/compatibility-inventory.md).
- The inventory reports Maven/Paper build metadata and plugin release candidates only; it is not test evidence.
