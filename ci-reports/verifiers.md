# Offline verifier evidence

Run: 46684059342  Commit: 21f1cdd2a5ab49152605700c763d415559a98b50  JDK: 21

```
real 1.0.1 payloads: decoded correctly
v1 -> v2 re-encode: lossless
namespace elision + uuid compaction: lossless
varlong across full 64-bit range: lossless
unknown keys + unicode: lossless
large payloads + 40000 concurrent encodes: correct
corruption, truncation and bad types: rejected loudly

WorldEdit payload (all four entries): v1=131 B  v2=53 B
Same edit, default states omitted:    v2=32 B  (24.4% of v1)
Same edit, non-default door state:    v2=90 B (state kept)

checks=22136 failures=0
ALL PAYLOAD CODEC CHECKS PASSED

checks=210233 failures=0
ALL HISTOGRAM CHECKS PASSED

exit codes: CodecVerify=0 HistogramVerify=0
```
