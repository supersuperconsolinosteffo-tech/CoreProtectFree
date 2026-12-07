# CI concurrency verification

A marker commit used to verify that a later push does not cancel an already-running
validation for a different commit.

The long-running validation workflows use

    chronicle-validation-${{ github.workflow }}-${{ github.sha }}
    cancel-in-progress: false

so this push must start its own runs while leaving the runs for `e98d1b1` running.

No production code changed.
