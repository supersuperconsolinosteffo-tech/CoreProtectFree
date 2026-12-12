#!/usr/bin/env bash
# Run Maven, retrying only when dependency resolution fails for a transient reason.
#
# Why this exists: Maven Central rate-limits downloaders. A push to this repository starts
# ten workflows at once, and the ones with matrices start several jobs each -- around twenty
# cold builds reaching Central in the same few seconds. Central answered one of them with
# "status code: 429, reason phrase: Too Many Requests", the build stopped on a plugin POM it
# could not download, and two MySQL upgrade jobs failed before running a single test.
#
# That failure was recorded by GitHub as a red job, which is indistinguishable from a real
# regression until someone reads the build tail. It was briefly read here as a MySQL 8.0
# migration defect. A retry is the correct handling for this class of error: the download is
# idempotent, and RFC 6585 defines 429 as a request to slow down and try again. This is not a
# sleep added to make a nondeterministic assertion pass -- it only ever repeats a *download*,
# and a build that genuinely does not compile exits on its first attempt with its own code.
#
# Anything not listed as transient is passed straight through, so a real compilation error
# still fails immediately and still fails the job.
#
# Usage: tools/mvn.sh -B -ntp -DskipTests package
#        MVN_LOG=ci-reports/build.txt tools/mvn.sh ...   (keeps the whole log here)
#        MVN_ATTEMPTS=1 tools/mvn.sh ...                 (disable retrying)

set -o pipefail

attempts="${MVN_ATTEMPTS:-4}"
log="${MVN_LOG:-/tmp/mvn-attempt.log}"
mkdir -p "$(dirname "$log")"

# Transient means "the artifact host had a problem", never "Maven said BUILD FAILURE".
transient_re='status code: (429|500|502|503|504)|Too Many Requests|Connection (reset|refused)|Connect to [^ ]+ failed|Read timed out|Could not transfer artifact.*(timed out|reset)'

attempt=1
while : ; do
  mvn "$@" >"$log" 2>&1
  rc=$?

  # The log is the evidence: print it every attempt, pass or fail, so a failed job still
  # records why it failed. Previously the only copy lived in the job log, which is not part
  # of the committed evidence and, in one run, could not be downloaded at all afterwards.
  cat "$log"

  [ "$rc" -eq 0 ] && exit 0

  if [ "$attempt" -ge "$attempts" ] || ! grep -qE "$transient_re" "$log"; then
    exit "$rc"
  fi

  # Back off before retrying: hammering a rate-limited host immediately is what produced
  # the 429 in the first place.
  wait_s=$(( attempt * 20 ))
  echo "mvn: transient repository failure (attempt $attempt/$attempts); retrying in ${wait_s}s" >&2
  sleep "$wait_s"
  attempt=$(( attempt + 1 ))
done
