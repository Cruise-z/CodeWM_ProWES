#!/usr/bin/env bash
set -euo pipefail
ROOT=$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)
BASE="$ROOT/results/RQ1/05_baseline_qualification"
APP="$ROOT/results/RQ1/07_strength_sweep"
DET="$ROOT/results/RQ1/08_detectability"
SMALL="$ROOT/results/RQ1/09_small_java_strength_sweep"
TABLES="$ROOT/paper_reproduction/tables/RQ1"
FIGURES="$ROOT/paper_reproduction/figures/RQ1"
WORK=$(mktemp -d /tmp/prowes-rq1-reproduction-XXXXXX)

if [[ ! -d "$BASE" || ! -d "$APP" || ! -d "$DET" || ! -d "$SMALL" ]]; then
  echo "RQ1 evidence is missing; expected baseline qualification," \
    "Applicability, and Detectability." >&2
  exit 2
fi

mkdir -p \
  "$TABLES/baseline" \
  "$TABLES/applicability" \
  "$TABLES/detectability" \
  "$TABLES/small_java" \
  "$FIGURES/applicability" \
  "$FIGURES/detectability"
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
for name in caro_python_attempt_summary.csv caro_python_strength_band_summary.csv; do
  cmp "$WORK/applicability_tables/$name" "$APP/audit/$name"
done

cp "$WORK/applicability_tables"/*.csv "$TABLES/applicability/"
cp "$WORK/applicability_figures"/*.pdf "$FIGURES/applicability/"

mkdir -p "$WORK/Detectability/scripts" "$WORK/Detectability/raw_logs" \
  "$WORK/Detectability/auroc" \
  "$WORK/Detectability/original_auroc/source" \
  "$WORK/Detectability/original_auroc/derived" \
  "$WORK/Detectability/original_auroc/analysis"
cp "$DET/scripts/build_detectability_table.py" "$WORK/Detectability/scripts/"
cp "$DET/scripts/recompute_historical_auroc.py" "$WORK/Detectability/scripts/"
cp "$DET/scripts/build_unified_auroc.py" "$WORK/Detectability/scripts/"
cp "$DET/raw_logs/"*.txt "$WORK/Detectability/raw_logs/"
cp "$DET/auroc/campaign_plan.json" "$WORK/Detectability/auroc/"
cp -a "$DET/auroc/runs" "$WORK/Detectability/auroc/"
cp -a "$DET/auroc/strength_snapshots" "$WORK/Detectability/auroc/"
cp "$DET/original_auroc/source/AUROC.zip" "$WORK/Detectability/original_auroc/source/"
cp "$DET/original_auroc/derived/per_sample_file_scores.csv" \
  "$WORK/Detectability/original_auroc/derived/"
cp "$DET/original_auroc/analysis/metrics_with_uncertainty.csv" \
  "$WORK/Detectability/original_auroc/analysis/"
python3 "$WORK/Detectability/scripts/recompute_historical_auroc.py" \
  --run-root "$WORK/Detectability" \
  --artifact-root "$ROOT" \
  --out "$WORK/Detectability/derived" >/dev/null
for name in snake_wllm_scores.csv attempt_history.csv snake_wllm_metrics.csv \
  exclude_truncated_sensitivity.csv wllm_four_project_macro.csv \
  wllm_score_ecdf.pdf wllm_score_ecdf.png \
  snake_wllm_score_boxplot.pdf snake_wllm_score_boxplot.png \
  snake_wllm_analysis.md; do
  cmp "$WORK/Detectability/derived/$name" "$DET/derived/$name"
done
python3 - "$WORK/Detectability/derived/analysis_manifest.json" \
  "$DET/derived/analysis_manifest.json" <<'PY'
import json
import sys

regenerated = json.load(open(sys.argv[1], encoding="utf-8"))
released = json.load(open(sys.argv[2], encoding="utf-8"))
# Compare evidence and output identities independently of launcher identity.
for manifest in (regenerated, released):
    manifest["source_code_sha256"].pop("this_script")
if regenerated != released:
    raise SystemExit("Detectability analysis manifest contents differ")
PY
python3 "$WORK/Detectability/scripts/build_unified_auroc.py" >/dev/null
for name in per_sample_scores.csv metrics_with_uncertainty.csv; do
  cmp "$WORK/Detectability/derived/$name" "$DET/derived/$name"
done
cmp "$WORK/Detectability/auroc/strength_snapshots_manifest.csv" \
  "$DET/auroc/strength_snapshots_manifest.csv"
python3 "$WORK/Detectability/scripts/build_detectability_table.py" \
  --snake-metrics "$WORK/Detectability/derived/snake_wllm_metrics.csv" >/dev/null
for name in all_metrics_long.csv audit_summary.json; do
  cmp "$WORK/Detectability/derived/$name" "$DET/derived/$name"
done
cmp "$WORK/Detectability/derived/detectability_values.csv" \
  "$DET/derived/detectability_values.csv"
cmp "$WORK/Detectability/tables/table_per_strength_auroc.tex" \
  "$DET/tables/table_per_strength_auroc.tex"
cp "$WORK/Detectability/derived/all_metrics_long.csv" "$TABLES/detectability/"
cp "$WORK/Detectability/derived/detectability_values.csv" "$TABLES/detectability/"
cp "$WORK/Detectability/tables/table_per_strength_auroc.tex" "$TABLES/detectability/"
for name in wllm_score_ecdf.pdf snake_wllm_score_boxplot.pdf; do
  cmp "$WORK/Detectability/derived/$name" "$FIGURES/detectability/$name"
  cp "$WORK/Detectability/derived/$name" "$FIGURES/detectability/"
done

python3 "$DET/original_auroc/scripts/analyze_historical_auroc.py" \
  --out "$WORK/original_auroc" >/dev/null
for name in score_distribution.csv metrics_with_uncertainty.csv \
  macro_metrics_with_uncertainty.csv per_file_vs_repository.csv \
  analysis_report.json; do
  cmp "$WORK/original_auroc/$name" "$DET/original_auroc/analysis/$name"
done

python3 "$SMALL/final_architectures/verify.py"
python3 "$SMALL/scripts/recompute.py" --verify --output "$WORK/small_java"
for name in point_outcomes.csv summary_by_batch.csv summary_by_method.csv; do
  cmp "$WORK/small_java/$name" "$SMALL/derived/$name"
done
for name in summary_by_batch.csv summary_by_method.csv; do
  cp "$WORK/small_java/$name" "$TABLES/small_java/$name"
done

printf 'RQ1 reproduction complete: medium-size baseline, applicability and detectability outputs; 14 small Java baselines, 280 strength batches, and two small Java summary tables.\n'
