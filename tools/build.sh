#!/usr/bin/env bash
# Offline build for Chronicle.
#
# The canonical build is Maven (`mvn -B package`), used by CI. This script exists so the
# project can also be compiled in restricted environments where Maven Central is not
# reachable: it drives the vendored Eclipse batch compiler (tools/ecj.jar) against jars
# placed in libs/, and packages the plugin with Python's zipfile.
#
# Environment:
#   JAVA_HOME   JDK 21+ (must contain bin/java). Required.
#   CHRONICLE_LIBS  directory of compile-time jars (default: ./libs)
#   CHRONICLE_OUT   output directory (default: ./build)
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"

JAVA_BIN="${JAVA_HOME:+$JAVA_HOME/bin/java}"
JAVA_BIN="${JAVA_BIN:-java}"
if ! command -v "$JAVA_BIN" >/dev/null 2>&1; then
  echo "error: no java runtime found; set JAVA_HOME" >&2
  exit 1
fi

LIBS="${CHRONICLE_LIBS:-$ROOT/libs}"
OUT="${CHRONICLE_OUT:-$ROOT/build}"
CLASSES="$OUT/classes"
ECJ="$ROOT/tools/ecj.jar"

if [ ! -f "$ECJ" ]; then
  echo "error: $ECJ missing (CI bootstraps it; see .github/workflows/bootstrap-toolchain.yml)" >&2
  exit 1
fi

mkdir -p "$CLASSES"
CP="$(find "$LIBS" -name '*.jar' 2>/dev/null | tr '\n' ':')"
if [ -z "$CP" ]; then
  echo "error: no compile jars found in $LIBS" >&2
  exit 1
fi

echo "[chronicle] compiling main sources"
find src/main/java -name '*.java' > "$OUT/sources.txt"
"$JAVA_BIN" -Xmx1g -cp "$ECJ" org.eclipse.jdt.internal.compiler.batch.Main \
  -source 21 -target 21 -encoding UTF-8 -proc:none -nowarn \
  -cp "$CP" -d "$CLASSES" @"$OUT/sources.txt"

echo "[chronicle] copying resources"
if [ -d src/main/resources ]; then
  cp -r src/main/resources/. "$CLASSES/"
fi

# JUnit is not vendored in the offline sandbox; CI runs the unit suite through
# Maven. Skip test compilation here rather than failing the plugin build.
if [ -d src/test/java ] && echo "$CP" | grep -q 'junit'; then
  echo "[chronicle] compiling test sources"
  mkdir -p "$OUT/test-classes"
  find src/test/java -name '*.java' > "$OUT/test-sources.txt"
  "$JAVA_BIN" -Xmx1g -cp "$ECJ" org.eclipse.jdt.internal.compiler.batch.Main \
    -source 21 -target 21 -encoding UTF-8 -proc:none -nowarn \
    -cp "$CP:$CLASSES" -d "$OUT/test-classes" @"$OUT/test-sources.txt"
  if [ -d src/test/resources ]; then
    cp -r src/test/resources/. "$OUT/test-classes/" 2>/dev/null || true
  fi
fi

echo "[chronicle] packaging"
python3 "$ROOT/tools/package.py" "$CLASSES" "$OUT" "$ROOT"
echo "[chronicle] done"
