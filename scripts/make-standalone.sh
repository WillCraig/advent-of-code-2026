#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."

if [[ $# -lt 1 || $# -gt 2 ]]; then
  echo "usage: ./scripts/make-standalone.sh N [OUTPUT_DIR]" >&2
  exit 1
fi

if ! [[ "$1" =~ ^[0-9]+$ ]]; then
  echo "usage: ./scripts/make-standalone.sh N [OUTPUT_DIR]" >&2
  exit 1
fi

day=$((10#$1))
if (( day < 1 || day > 99 )); then
  echo "Day must be a number from 1 to 99." >&2
  exit 1
fi
if (( day > 12 )); then
  echo "Note: Advent of Code 2026 has 12 days; ${day} is outside that range." >&2
fi

padded=$(printf '%02d' "$day")
outdir="${2:-standalone}"
out="${outdir}/Day${padded}Standalone.java"

if [[ -e "$out" ]]; then
  echo "Day ${day} standalone already exists: ${out}" >&2
  exit 1
fi

mkdir -p "$outdir"
sed -e "s/DayNN/Day${padded}/g" -e "s/dayNN/day${padded}/g" \
  templates/DayNNStandalone.java > "$out"

echo "Created ${out}"
