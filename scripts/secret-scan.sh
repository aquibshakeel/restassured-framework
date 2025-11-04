#!/bin/sh
echo "Running CI secret scan..."
PATTERNS="password|api[_-]?key|secret|DB_PASSWORD|DB_USERNAME|AWS_ACCESS_KEY_ID|AWS_SECRET_ACCESS_KEY|BEGIN PRIVATE KEY"
if git grep -nE "$PATTERNS" -- ':!target' || true; then
  echo "Secrets detected in repo. Failing."
  exit 1
else
  echo "No secrets found."
fi
