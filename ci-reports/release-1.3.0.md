# Chronicle 1.3.0 release evidence

- Tag: `v1.3.0`
- Release commit: `c4bf37a6dcc8223e0f70a5304dfc920aefa91473`
- Validated source commit: `c030e18ce3cde75c948ace80557412cf947c9400`
- Release URL: https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/releases/tag/v1.3.0
- Release workflow run: `50177909251` — success.
- Release build step: clean Maven `verify` — success; unit tests passed.
- JAR: `Chronicle-1.3.0.jar`, 13,247,502 bytes.
- SHA-256: `4bd932a165d7fc453fc509f57f16f26e0e46362012cdd2ef45e77fb083ecae28`.
- The release workflow generated and checked the `.sha256` file with `sha256sum -c` before upload. GitHub's asset metadata reports the same SHA-256 and byte size.
- The clean Maven build log is preserved as Actions artifact `chronicle-release-build-log-50177909251` (4,351 bytes, 90-day retention).
- The prior validation evidence is tied to `c030e18` and is not represented as tests of the release commit. The release build separately verifies the release commit `c4bf37a`.

## Packaging inspection boundary

The release runner built from a clean checkout (`mvn clean verify`), copied the versioned JAR,
computed its checksum, and published it. The release commit's `pom.xml` and Paper
`plugin.yml` both specify 1.3.0; the Maven shade configuration includes SQLite only and
marks Paper, WorldEdit, FAWE and MySQL Connector/J as provided or test-scope dependencies.
The clean step prevents stale `target/` classes from carrying forward.

The JAR itself could not be downloaded into this sandbox for direct ZIP/JAR inspection:
GitHub redirects the public asset to `release-assets.githubusercontent.com`, and the
sandbox's outbound host allowlist does not permit that host (the download returned EOF).
Therefore this report does **not** claim independent inspection of the JAR's embedded
`plugin.yml`, manifest, or class entries. The release is published, but this environment
cannot close that final independent-inspection check.
