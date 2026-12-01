# Vendored comparison builds

Third-party builds used only to test Chronicle's CoreProtect migration
importer, its WorldEdit integration, and the comparison benchmark.
They are not part of Chronicle and are not linked into the released jar.

| File | Upstream | Licence |
|------|----------|---------|
| CoreProtect-CE-24.1.jar | CoreProtect Community Edition via Modrinth (official free channel) | Artistic-2.0 |
| worldedit-bukkit-7.3.9.jar | WorldEdit via Modrinth | LGPL-3.0 |

Retrieved: 2026-11-29T23:40:51Z

SHA-256 checksums are recorded alongside each jar.

## FastAsyncWorldEdit (fetched by CI, not vendored)

The FAWE jar is 15 MB and is downloaded inside the FAWE integration workflow rather
than committed here, because the sandbox this project is developed in cannot reach
GitHub's release-asset host. CI can, and it verifies the checksum before use.

| Item | Value |
|------|-------|
| Version | 2.16.3 |
| Asset | `FastAsyncWorldEdit-Paper-2.16.3.jar` |
| Bytes | 15,214,397 |
| SHA-256 | `ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce` |
| Source | `https://github.com/IntellectualSites/FastAsyncWorldEdit/releases/download/2.16.3/FastAsyncWorldEdit-Paper-2.16.3.jar` |
| Licence | GPL-3.0 |

The **Paper** asset is used, not the Bukkit one: FAWE publishes a Paper-specific build
and this project supports Paper only.

The checksum above is the `digest` field GitHub's release API reports for the asset,
not a value computed after download, so a substituted asset fails the check.

`FastAsyncWorldEdit-Core:2.16.3` is additionally a **compile-time only** Maven
dependency (Maven Central, `provided` + `optional`, all transitives excluded). Nothing
from FAWE is shaded into the Chronicle jar; with FAWE absent the integration class is
never loaded.

No Patreon-only, donation-gated or experimental CoreProtect build was
downloaded or inspected. Features advertised only for those builds are
documented from public documentation, not from their code.
