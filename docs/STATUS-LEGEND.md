# Status legend

Every feature table in these docs uses exactly one of these labels. They are claims
about evidence, not about intent.

| Label | Meaning |
|---|---|
| **Implemented + tested** | Works, and an automated assertion proves it. The test id (`Txx` = real Paper server, `U:` = CI unit test) is given. |
| **Implemented, untested** | The code runs in a real server, but no automated assertion covers this specific behaviour. It may still be wrong. |
| **Partial** | Works within the stated limits. The limits are listed next to the label. |
| **Unsupported** | Deliberately not implemented in this version. Not a bug; a scope decision. |
| **Planned** | Not implemented. Listed only where it explains a gap. |

Two rules these docs follow:

1. A class, command, config key or API method existing is **not** evidence that the
   feature works. Only a passing assertion earns "tested".
2. Where a feature was verified by hand but not automated, it is labelled
   "Implemented, untested" and the manual observation is described.
