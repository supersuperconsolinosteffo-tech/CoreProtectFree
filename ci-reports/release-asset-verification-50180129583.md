# Published Chronicle 1.3.0 asset verification

- Result: **PASS** — dedicated GitHub Actions verification run completed successfully.
- Workflow run: [50180129583](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/50180129583)
- Job: `Download and inspect the existing v1.3.0 JAR` — success.
- Preserved machine-readable and human-readable inspection artifact: `chronicle-v1.3.0-asset-verification-50180129583`, Actions artifact ID **17174077816** (expires 2027-03-17).
- Download source: release asset ID **898267277**, `Chronicle-1.3.0.jar`, downloaded by `gh release download v1.3.0 --repo supersuperconsolinosteffo-tech/CoreProtectFree --pattern Chronicle-1.3.0.jar` on the GitHub-hosted runner. Canonical URL: https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/releases/download/v1.3.0/Chronicle-1.3.0.jar
- Actual downloaded byte count: **13,247,502**, exactly matching the expected size.
- SHA-256 calculated from downloaded bytes: **`4bd932a165d7fc453fc509f57f16f26e0e46362012cdd2ef45e77fb083ecae28`**, exact match.
- GitHub release metadata for asset ID 898267277 also identified the same filename, size and digest; this metadata was cross-checked but did not substitute for hashing the downloaded bytes.

## Archive and embedded configuration checks

The verifier opened and CRC-tested the downloaded JAR; found no duplicate archive entries; and checked that the embedded `plugin.yml` byte-matches the resource at the release commit. Embedded values verified: plugin name `Chronicle`, version `1.3.0`, main class `dev.chronicle.ChroniclePlugin`, API version `1.21`, `folia-supported: false`, and optional soft dependencies `WorldEdit` and `FastAsyncWorldEdit`; no hard dependencies were declared. The main class exists in the archive.

Required Chronicle runtime classes and the shaded SQLite JDBC class were present. The top-level `dev/chronicle` class set matched Java source files at the release commit, with no orphan inner classes. No duplicate classes, test classes, provided Paper/WorldEdit/FAWE API classes, source files, credential-like files, or other flagged development-only paths were found. The JAR has one valid `META-INF/MANIFEST.MF` with `Manifest-Version: 1.0`; optional implementation title/version values, if present, were checked for Chronicle/1.3.0 consistency.

## Release lineage

- `v1.3.0` resolves to **`c4bf37a6dcc8223e0f70a5304dfc920aefa91473`**.
- Validated baseline **`c030e18ce3cde75c948ace80557412cf947c9400`** is an ancestor of the release commit.
- `v1.2.0` remains **`14efde8f98dc02d4e2b74e435532aaaa4d4cc7ce`**.
- The workflow only downloaded and inspected the already-published asset; it did not build, upload, replace, or republish it. Only this dedicated verifier ran for the report-path trigger; no integration or database test suite was triggered.
