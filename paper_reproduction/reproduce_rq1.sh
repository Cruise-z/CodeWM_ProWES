#!/usr/bin/env bash
set -euo pipefail
ROOT=$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)
BASE="$ROOT/results/RQ1/05_baseline_qualification"
APP="$ROOT/results/RQ1/07_strength_sweep"
DET="$ROOT/results/RQ1/08_detectability"
TABLES="$ROOT/paper_reproduction/tables/RQ1"
FIGURES="$ROOT/paper_reproduction/figures/RQ1"
WORK=$(mktemp -d /tmp/prowes-rq1-reproduction-XXXXXX)

if [[ ! -d "$BASE" || ! -d "$APP" || ! -d "$DET" ]]; then
  echo "RQ1 evidence is missing; expected baseline qualification," \
    "Applicability, and Detectability." >&2
  exit 2
fi

mkdir -p \
  "$TABLES/baseline" \
  "$TABLES/applicability" \
  "$TABLES/detectability" \
  "$FIGURES/applicability"
mkdir -p "$WORK/matplotlib" "$WORK/cache"

python3 "$ROOT/RQ1/02_prompts/build_prompt_bundle.py" >/dev/null
python3 "$ROOT/tools/verify_rq1_evidence.py"
python3 "$ROOT/tools/build_rq1_baseline_ledgers.py" \
  --evidence-root "$BASE" \
  --output "$WORK/baseline"
for ledger in attempt_ledger.csv accepted_ledger.csv replay_ledger.csv; do
  cmp "$WORK/baseline/$ledger" "$BASE/indexes/$ledger"
  cp "$WORK/baseline/$ledger" "$TABLES/baseline/$ledger"
done
python3 "$APP/scripts/compute_statistics.py" \
  --input "$APP/data/watermark_points.csv" \
  --output "$WORK/applicability_tables"

export MPLCONFIGDIR="$WORK/matplotlib"
export XDG_CACHE_HOME="$WORK/cache"
export SOURCE_DATE_EPOCH=1789538134
python3 "$APP/scripts/plot_results.py" \
  --input "$APP/data/watermark_points.csv" \
  --format pdf \
  --output "$WORK/applicability_figures"
python3 "$APP/scripts/compute_attempt_summary.py" \
  --method-output "$WORK/applicability_tables/caro_python_attempt_summary.csv" \
  --band-output "$WORK/applicability_tables/caro_python_strength_band_summary.csv"
python3 "$APP/scripts/plot_attempt_outcomes.py" \
  --input "$WORK/applicability_tables/caro_python_strength_band_summary.csv" \
  --output "$WORK/applicability_figures/caro_python_attempt_outcomes.pdf"
for name in caro_python_attempt_summary.csv caro_python_strength_band_summary.csv; do
  cmp "$WORK/applicability_tables/$name" "$APP/audit/$name"
done
cmp "$WORK/applicability_figures/caro_python_attempt_outcomes.pdf" \
  "$APP/audit/caro_python_attempt_outcomes.pdf"

cp "$WORK/applicability_tables"/*.csv "$TABLES/applicability/"
cp "$WORK/applicability_figures"/*.pdf "$FIGURES/applicability/"

mkdir -p "$WORK/Detectability/scripts" "$WORK/Detectability/raw_logs"
cp "$DET/scripts/build_detectability_table.py" "$WORK/Detectability/scripts/"
cp "$DET/raw_logs/"*.txt "$WORK/Detectability/raw_logs/"
python3 "$WORK/Detectability/scripts/build_detectability_table.py" >/dev/null
cmp "$WORK/Detectability/derived/detectability_values.csv" \
  "$DET/derived/detectability_values.csv"
cmp "$WORK/Detectability/tables/table_per_strength_auroc.tex" \
  "$DET/tables/table_per_strength_auroc.tex"
cp "$WORK/Detectability/derived/all_metrics_long.csv" "$TABLES/detectability/"
cp "$WORK/Detectability/derived/detectability_values.csv" "$TABLES/detectability/"
cp "$WORK/Detectability/tables/table_per_strength_auroc.tex" "$TABLES/detectability/"

python3 "$DET/original_auroc/scripts/analyze_historical_auroc.py" \
  --out "$WORK/original_auroc" >/dev/null
for name in score_distribution.csv metrics_with_uncertainty.csv \
  macro_metrics_with_uncertainty.csv per_file_vs_repository.csv \
  analysis_report.json; do
  cmp "$WORK/original_auroc/$name" "$DET/original_auroc/analysis/$name"
done

printf 'RQ1 reproduction complete: 42 Stage-0 prompts, 480 Stage-1 prompts, 3 baseline ledgers, 8 applicability tables, 19 applicability figures, 3 aggregate detectability outputs, and 19 raw-score AUROC groups.\n'
