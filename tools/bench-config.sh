#!/usr/bin/env bash
# Swap the test server's plugin set for a benchmark configuration.
# Usage: tools/bench-config.sh baseline|coreprotect|chronicle
set -euo pipefail
cd "$(dirname "$0")/.."
CFG="${1:?usage: bench-config.sh baseline|coreprotect|chronicle}"
P=.testserver/plugins
STORE=.testserver/plugin-store
mkdir -p "$STORE"

# Park both logging plugins, then install only the one this run needs.
for j in Chronicle-1.0.1.jar CoreProtect-CE-24.1.jar; do
  [ -f "$P/$j" ] && mv -f "$P/$j" "$STORE/$j"
done
rm -rf "$P/Chronicle" "$P/CoreProtect"

case "$CFG" in
  baseline)   : ;;
  coreprotect) cp "$STORE/CoreProtect-CE-24.1.jar" "$P/" ;;
  chronicle)   cp build/Chronicle-1.0.1.jar "$P/"
               cp "$STORE/Chronicle-1.0.1.jar" "$STORE/Chronicle-1.0.1.jar.bak" 2>/dev/null || true
               cp build/Chronicle-1.0.1.jar "$STORE/Chronicle-1.0.1.jar" ;;
  *) echo "unknown config: $CFG" >&2; exit 2 ;;
esac

echo "plugins for $CFG:"
ls -1 "$P"/*.jar | sed 's/^/  /'
