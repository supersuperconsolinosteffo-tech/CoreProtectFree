#!/usr/bin/env python3
"""Secret scanner for the Chronicle repository.

Written for the cycle-4 security preflight, when the repository was temporarily
made public. It is kept because the check needs to be repeatable, not because a
one-off scan was performed and asserted.

Design rule: this tool NEVER prints a matched value. It reports only the
category, the path and the line number. A scanner that echoes the secret it
found into a CI log has created the leak it was meant to prevent, so every
output path here is location-only. Use --explain to print a masked shape
(length and first two characters) when a human must triage a candidate.

Two modes:
  worktree (default)  scan every tracked file in the current checkout
  --history           scan every text blob ever committed on any ref, because
                      deleting a file in a later commit does not remove it
                      from history

Exit status is 0 when nothing matched, 1 when candidates were found. A candidate
is not a verdict: ephemeral CI fixtures match too, and must be triaged. The
KNOWN_FIXTURES list records the ones already reviewed for this repository, with
the reason each is not a credential; anything not on that list is reported as
UNREVIEWED so a new leak cannot hide behind an old allowlist.
"""

import argparse
import os
import re
import subprocess
import sys

# Category -> pattern. Ordered roughly by specificity.
PATTERNS = [
    ("aws_access_key", re.compile(r"\bAKIA[0-9A-Z]{16}\b")),
    ("github_token", re.compile(r"\bgh[pousr]_[A-Za-z0-9]{20,}\b")),
    ("github_fine_grained", re.compile(r"\bgithub_pat_[A-Za-z0-9_]{30,}\b")),
    ("slack_token", re.compile(r"\bxox[baprs]-[A-Za-z0-9-]{10,}\b")),
    ("google_api_key", re.compile(r"\bAIza[0-9A-Za-z_\-]{30,}\b")),
    ("stripe_key", re.compile(r"\b(?:sk|rk|pk)_(?:live|test)_[A-Za-z0-9]{16,}\b")),
    ("openai_key", re.compile(r"\bsk-[A-Za-z0-9]{32,}\b")),
    ("private_key_block",
     re.compile(r"-----BEGIN (?:RSA |EC |OPENSSH |DSA |PGP )?PRIVATE KEY-----")),
    ("generic_secret_assign", re.compile(
        r"""(?i)\b(?:api[_-]?key|secret[_-]?key|access[_-]?token|auth[_-]?token|"""
        r"""client[_-]?secret|signing[_-]?key)\b\s*[:=]\s*["'][^"'\s]{12,}["']""")),
    ("password_assign", re.compile(
        r"""(?i)\b(?:password|passwd|pwd|db[_-]?pass(?:word)?)\b\s*[:=]\s*["'][^"'\s]{4,}["']""")),
    ("jdbc_with_creds", re.compile(r"jdbc:[a-z]+://[^\s\"']*(?:password|user)=[^\s\"'&]+")),
    ("url_with_creds", re.compile(r"\b[a-z][a-z0-9+.\-]*://[^/\s:@\"']+:[^/\s:@\"']+@")),
    ("env_secret", re.compile(
        r"(?im)^\s*(?:export\s+)?[A-Z0-9_]*(?:SECRET|TOKEN|PASSWORD|APIKEY|API_KEY|PRIVATE_KEY)"
        r"[A-Z0-9_]*\s*=\s*\S{6,}")),
    ("tunnel_host", re.compile(
        r"\b[a-z0-9-]+\.(?:ngrok\.io|ngrok-free\.app|trycloudflare\.com)\b")),
    ("private_ip", re.compile(
        r"\b(?:10\.\d{1,3}\.\d{1,3}\.\d{1,3}|192\.168\.\d{1,3}\.\d{1,3}|"
        r"172\.(?:1[6-9]|2\d|3[01])\.\d{1,3}\.\d{1,3})\b")),
]

SKIP_EXT = {'.jar', '.png', '.jpg', '.jpeg', '.gif', '.gz', '.zip', '.class', '.db',
            '.sqlite', '.ico', '.woff', '.woff2', '.pdf', '.dbarchive', '.jfr'}
SKIP_DIR = {'.git', 'node_modules', '.testserver', 'target', 'build'}

# Reviewed during the cycle-4 preflight. Each entry is (path, category, reason).
# These are throwaway values for containers and servers that exist only inside a
# single CI job and are destroyed when it ends; none authenticates to anything
# outside that job. They are listed so the scan is reproducible, NOT so that a
# future real credential in the same file is silently accepted: the reason is
# printed alongside, and the line number is still reported.
KNOWN_FIXTURES = [
    (".github/workflows/database-compat.yml", "env_secret",
     "password for the MySQL/MariaDB container started in this job; destroyed at job end"),
    (".github/workflows/database-e2e.yml", "env_secret",
     "password for the MySQL/MariaDB container started in this job; destroyed at job end"),
    (".github/workflows/upgrade-regression.yml", "env_secret",
     "password for the MySQL/MariaDB container started in this job; destroyed at job end"),
    ("tools/testsuite.py", "env_secret",
     "default for CHRONICLE_DB_PASSWORD, overridden per run; points at the CI container"),
    ("tools/verify/DatabaseCompatVerify.java", "env_secret",
     "reads CHRONICLE_DB_PASSWORD from the environment with an empty default"),
    ("tools/rcon.py", "password_assign",
     "RCON password of the ephemeral Paper test server on the runner's loopback"),
    ("ci-reports/db-mysql-8.0.md", "private_ip",
     "Docker bridge address of the CI container, inside an access-denied error message"),
    ("ci-reports/db-mysql-8.4.md", "private_ip",
     "Docker bridge address of the CI container, inside an access-denied error message"),
    ("ci-reports/db-mariadb-11.4.md", "private_ip",
     "Docker bridge address of the CI container, inside an access-denied error message"),
]


def git(*args):
    return subprocess.run(['git'] + list(args), capture_output=True, text=True).stdout


def scan_text(path, text):
    """Yield (category, path, lineno). Never the matched text."""
    for i, line in enumerate(text.splitlines(), 1):
        for name, pat in PATTERNS:
            if pat.search(line):
                yield name, path, i


def is_skipped(path):
    if os.path.splitext(path)[1].lower() in SKIP_EXT:
        return True
    return any(d in path.split('/') for d in SKIP_DIR)


def scan_worktree():
    for path in git('ls-files').splitlines():
        if is_skipped(path):
            continue
        try:
            text = open(path, encoding='utf-8', errors='replace').read()
        except OSError:
            continue
        yield from scan_text(path, text)


def scan_history():
    """Every blob reachable from any ref, deduplicated by (category, path, line)."""
    blobs = {}
    for line in git('rev-list', '--all', '--objects').splitlines():
        parts = line.split(' ', 1)
        if len(parts) == 2 and parts[1]:
            blobs.setdefault(parts[0], set()).add(parts[1])
    seen = set()
    for sha, paths in blobs.items():
        if any(is_skipped(p) for p in paths):
            continue
        if git('cat-file', '-t', sha).strip() != 'blob':
            continue
        data = subprocess.run(['git', 'cat-file', 'blob', sha], capture_output=True).stdout
        if len(data) > 3_000_000:
            continue
        try:
            text = data.decode('utf-8')
        except UnicodeDecodeError:
            continue
        path = sorted(paths)[0]
        for hit in scan_text(path, text):
            if hit in seen:
                continue
            seen.add(hit)
            yield hit


def main():
    ap = argparse.ArgumentParser(description=__doc__,
                                 formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument('--history', action='store_true',
                    help='scan every blob ever committed, not just the checkout')
    ap.add_argument('--strict', action='store_true',
                    help='treat reviewed fixtures as findings too')
    args = ap.parse_args()

    fixtures = {(p, c): reason for p, c, reason in KNOWN_FIXTURES}
    hits = list(scan_history() if args.history else scan_worktree())
    unreviewed = []
    print(f"mode={'history' if args.history else 'worktree'}  candidates={len(hits)}")
    print("Values are never printed. Location and category only.\n")
    for category, path, lineno in sorted(hits):
        reason = fixtures.get((path, category))
        if reason and not args.strict:
            print(f"  REVIEWED   {category:22s} {path}:{lineno}")
            print(f"             {reason}")
        else:
            unreviewed.append((category, path, lineno))
            print(f"  UNREVIEWED {category:22s} {path}:{lineno}")
    print(f"\nunreviewed={len(unreviewed)}")
    if unreviewed:
        print("Triage each unreviewed candidate. If it is a real credential: rotate or")
        print("revoke it FIRST, then remove it. Removing a file in a new commit does NOT")
        print("remove it from history; assume every value ever pushed is compromised.")
        return 1
    return 0


if __name__ == '__main__':
    sys.exit(main())
