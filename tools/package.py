#!/usr/bin/env python3
"""Package compiled classes + resources into the Chronicle plugin jar.

Shades the SQLite JDBC driver (and optionally the MySQL driver) so the plugin works
without runtime downloads. A jar is just a zip with a manifest, so no JDK jar tool is
required.
"""
import os
import sys
import zipfile
import hashlib

def main():
    classes, out, root = sys.argv[1], sys.argv[2], sys.argv[3]
    libs = os.environ.get("CHRONICLE_LIBS", os.path.join(root, "libs"))
    version = read_version(root)
    target = os.path.join(out, f"Chronicle-{version}.jar")

    shade_prefixes = ("org/sqlite/",)
    shade_files = set()
    for name in sorted(os.listdir(libs)) if os.path.isdir(libs) else []:
        if name.startswith("sqlite-jdbc") and name.endswith(".jar"):
            shade_files.add(os.path.join(libs, name))

    # Fixed entry timestamps and a deterministic walk order make the jar
    # byte-reproducible: the same sources always produce the same SHA-256, so the
    # published checksum actually means something.
    EPOCH = (1980, 1, 1, 0, 0, 0)

    def add(z, name, data):
        info = zipfile.ZipInfo(name, date_time=EPOCH)
        info.compress_type = zipfile.ZIP_DEFLATED
        info.external_attr = 0o644 << 16
        z.writestr(info, data)

    written = set()
    with zipfile.ZipFile(target, "w", zipfile.ZIP_DEFLATED, compresslevel=6) as z:
        # Plugin classes and resources first so they win over any shaded duplicate.
        entries = []
        for base, dirs, files in os.walk(classes):
            dirs.sort()
            for f in sorted(files):
                full = os.path.join(base, f)
                rel = os.path.relpath(full, classes).replace(os.sep, "/")
                entries.append((rel, full))
        for rel, full in sorted(entries):
            with open(full, "rb") as fh:
                add(z, rel, fh.read())
            written.add(rel)
        for jar in sorted(shade_files):
            with zipfile.ZipFile(jar) as src:
                for info in src.infolist():
                    n = info.filename
                    if info.is_dir() or n in written:
                        continue
                    if n.startswith("META-INF/") and not n.startswith("META-INF/services/"):
                        continue
                    if n.endswith("module-info.class"):
                        continue
                    if not n.startswith(shade_prefixes) and not n.startswith("META-INF/services/"):
                        continue
                    add(z, n, src.read(n))
                    written.add(n)
        if "META-INF/MANIFEST.MF" not in written:
            add(z, "META-INF/MANIFEST.MF",
                b"Manifest-Version: 1.0\r\nCreated-By: Chronicle build\r\n\r\n")

    digest = hashlib.sha256(open(target, "rb").read()).hexdigest()
    with open(target + ".sha256", "w") as fh:
        fh.write(f"{digest}  {os.path.basename(target)}\n")
    size = os.path.getsize(target)
    print(f"[chronicle] {target} ({size:,} bytes)")
    print(f"[chronicle] sha256 {digest}")


def read_version(root):
    pom = os.path.join(root, "pom.xml")
    if os.path.exists(pom):
        import re
        text = open(pom, encoding="utf-8").read()
        m = re.search(r"<artifactId>chronicle</artifactId>\s*<version>([^<]+)</version>", text)
        if m:
            return m.group(1)
    return "1.1.0"


if __name__ == "__main__":
    main()
