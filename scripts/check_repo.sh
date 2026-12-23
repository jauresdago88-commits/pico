#!/usr/bin/env bash
set -euo pipefail
git status -s
grep -rnE "(AIza|sk-|ghp_|xoxb-|BEGIN .*PRIVATE KEY)" . --exclude-dir=.git || true
