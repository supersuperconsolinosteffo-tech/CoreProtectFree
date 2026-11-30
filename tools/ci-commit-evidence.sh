#!/usr/bin/env bash
# Commit CI evidence files to the current branch, tolerating concurrent pushes.
#
# Several workflows write evidence to the same branch at the same time. The previous
# inline loops had three failure modes:
#   1. `git pull --rebase` ran BEFORE the evidence was committed, so it refused to
#      run at all ("cannot pull with rebase: you have unstaged changes").
#   2. Once a rebase hit a conflict on an evidence file it was left half-applied, and
#      every subsequent retry failed with "there is already a rebase-merge directory".
#   3. A shallow checkout had no common ancestor to rebase onto.
#
# This script commits FIRST (clean tree), then rebases with `-X theirs` so our fresh
# evidence always wins over the stale copy on the remote, aborts any failed rebase
# before retrying, and never leaves the repository mid-rebase.
#
# Usage: tools/ci-commit-evidence.sh <branch> <message> <file> [file...]
set -uo pipefail

BRANCH="${1:?branch required}"; shift
MESSAGE="${1:?message required}"; shift
FILES=("$@")
[ ${#FILES[@]} -gt 0 ] || { echo "no evidence files given"; exit 0; }

git config user.name  "chronicle-ci"
git config user.email "actions@github.com"

# A shallow clone cannot rebase onto a moved remote tip.
if [ "$(git rev-parse --is-shallow-repository)" = "true" ]; then
  git fetch --unshallow origin "$BRANCH" 2>/dev/null \
    || git fetch --depth=2147483647 origin "$BRANCH" 2>/dev/null || true
fi

# Stage only files that exist; a missing optional log must not abort the step.
STAGED=0
for f in "${FILES[@]}"; do
  if [ -f "$f" ]; then
    git add -- "$f" && STAGED=1
  else
    echo "note: $f absent, skipping"
  fi
done
[ "$STAGED" = "1" ] || { echo "no evidence files present"; exit 0; }

if git diff --cached --quiet; then
  echo "evidence unchanged; nothing to commit"
  exit 0
fi

git commit -q -m "$MESSAGE" || { echo "commit failed"; git status --short; exit 1; }
LOCAL=$(git rev-parse HEAD)

for attempt in 1 2 3 4 5 6 7 8; do
  if git push origin "HEAD:$BRANCH" 2>&1; then
    echo "evidence pushed on attempt $attempt"
    exit 0
  fi
  echo "push attempt $attempt rejected; syncing with origin/$BRANCH"
  git rebase --abort 2>/dev/null || true
  git fetch origin "$BRANCH" || { sleep 5; continue; }
  # -X theirs: during a rebase "theirs" is the commit being replayed, i.e. our
  # freshly generated evidence. It must win over whatever is on the remote.
  if git rebase -X theirs "origin/$BRANCH"; then
    sleep 3
  else
    echo "rebase failed; resetting to our evidence commit and retrying"
    git rebase --abort 2>/dev/null || true
    git reset --hard "$LOCAL"
    sleep 5
  fi
done

echo "WARNING: could not push evidence after 8 attempts; leaving it as a local commit"
git log --oneline -1
exit 0
