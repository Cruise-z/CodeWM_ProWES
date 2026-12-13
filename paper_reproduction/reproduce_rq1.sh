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
  "$TABLES/dataset" \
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
python3 "$ROOT/paper_reproduction/reproduce_rq1_dataset_table_ii.py" \
  --output-dir "$WORK/dataset_table"
for name in table_ii.csv table_ii.tex table_ii_source_inventory.csv; do
  cmp "$WORK/dataset_table/$name" "$TABLES/dataset/$name"
  cp "$WORK/dataset_table/$name" "$TABLES/dataset/$name"
done
python3 "$APP/scripts/compute_statistics.py" \
  --input "$APP/data/watermark_points.csv" \
  --output "$WORK/applicability_tables"
python3 "$ROOT/paper_reproduction/reproduce_rq1_medium_table_v.py" \
  --source "$WORK/applicability_tables/summary_method_project_language.csv" \
  --output-dir "$WORK/medium_table_v"
for name in table_v.csv table_v.tex; do
  cmp "$WORK/medium_table_v/$name" "$TABLES/applicability/$name"
  cp "$WORK/medium_table_v/$name" "$TABLES/applicability/$name"
done
python3 "$ROOT/paper_reproduction/reproduce_rq1_medium_bootstrap.py" \
  --summary "$WORK/applicability_tables/summary_method_project_language.csv" \
  --points "$APP/data/watermark_points.csv" \
  --table-v "$WORK/medium_table_v/table_v.csv" \
  --output "$WORK/medium_bootstrap_ci.csv"
cmp "$WORK/medium_bootstrap_ci.csv" "$TABLES/applicability/bootstrap_ci.csv"
cp "$WORK/medium_bootstrap_ci.csv" "$TABLES/applicability/bootstrap_ci.csv"

export MPLCONFIGDIR="$WORK/matplotlib"
export XDG_CACHE_HOME="$WORK/cache"
export SOURCE_DATE_EPOCH=1789538134
python3 "$APP/scripts/plot_results.py" \
  --input "$APP/data/watermark_points.csv" \
  --format pdf \
  --font-family Tinos \
  --output "$WORK/applicability_figures"
python3 "$APP/scripts/compute_attempt_summary.py" \
  --method-output "$WORK/applicability_tables/caro_python_attempt_summary.csv" \
  --band-output "$WORK/applicability_tables/caro_python_strength_band_summary.csv"
for name in caro_python_attempt_summary.csv caro_python_strength_band_summary.csv; do
  cmp "$WORK/applicability_tables/$name" "$APP/audit/$name"
done

cp "$WORK/applicability_tables"/*.csv "$TABLES/applicability/"
cp "$WORK/applicability_figures"/*.pdf "$FIGURES/applicability/"

# The evidence verifier above checks every archive member and recalculates the
# AUROC tables from the released per-sample score records without a model service.
python3 - "$DET/auroc_three_file.zip" "$TABLES/detectability" <<'PY'
from pathlib import Path
import sys
from zipfile import ZipFile

archive = Path(sys.argv[1])
output = Path(sys.argv[2])
output.mkdir(parents=True, exist_ok=True)
tables = (
    "method_summary.csv",
    "project_intensity_metrics.csv",
    "score_distributions.csv",
    "paired_auc_differences.csv",
    "auc_rank_probabilities.csv",
)
with ZipFile(archive) as source:
    for name in tables:
        payload = source.read(f"auroc_three_file/derived_matched_intensity/{name}")
        target = output / name
        if target.exists() and target.read_bytes() != payload:
            raise SystemExit(f"Released detectability table differs from archive: {target}")
        target.write_bytes(payload)
PY
AUROC_FONT=${TNR_BOLD_FONT:-"$HOME/.local/share/fonts/CodeWM/Timesbd.TTF"}
if [[ -f "$AUROC_FONT" ]]; then
  python3 "$ROOT/paper_reproduction/plot_rq1_auroc_distributions.py" \
    --archive "$DET/auroc_three_file.zip" \
    --font-file "$AUROC_FONT" \
    --output "$WORK/auroc_score_distributions.pdf" \
    --single-page-dir "$WORK"
  for name in auroc_score_distributions.pdf \
    auroc_score_distributions_wllm.pdf \
    auroc_score_distributions_sweet.pdf \
    auroc_score_distributions_ewd.pdf \
    auroc_score_distributions_stone.pdf \
    auroc_score_distributions_waterfall.pdf; do
    cmp "$WORK/$name" "$FIGURES/detectability/$name"
    cp "$WORK/$name" "$FIGURES/detectability/"
  done
else
  printf 'Skipping AUROC PDF redraw: Times New Roman Bold font missing; set TNR_BOLD_FONT. Numerical AUROC evidence was verified.\n' >&2
fi

python3 "$SMALL/final_architectures/verify.py"
python3 "$SMALL/scripts/recompute.py" --verify --output "$WORK/small_java"
for name in point_outcomes.csv summary_by_batch.csv summary_by_method.csv; do
  cmp "$WORK/small_java/$name" "$SMALL/derived/$name"
done
for name in summary_by_batch.csv summary_by_method.csv; do
  cp "$WORK/small_java/$name" "$TABLES/small_java/$name"
done
python3 "$ROOT/paper_reproduction/reproduce_rq1_small_java.py" \
  --source "$WORK/small_java" --output "$WORK/small_java_tables"
for name in table_iv.csv table_iv.tex table_vi_non_detection.csv \
  radar_non_detection_data.csv bootstrap_ci.csv; do
  cmp "$WORK/small_java_tables/$name" "$TABLES/small_java/$name"
  cp "$WORK/small_java_tables/$name" "$TABLES/small_java/$name"
done
python3 "$SMALL/scripts/recompute_rdsc.py" --output "$WORK/small_java_rdsc"
for name in rdsc_points.csv rdsc_by_batch.csv rdsc_by_project_method.csv \
  rdsc_by_method.csv rdsc_coverage.json; do
  cmp "$WORK/small_java_rdsc/$name" "$SMALL/derived/$name"
  cp "$WORK/small_java_rdsc/$name" "$TABLES/small_java/$name"
done
python3 "$SMALL/scripts/recompute_rdsc_stability.py" \
  --points "$WORK/small_java_rdsc/rdsc_points.csv" \
  --output "$WORK/small_java_rdsc_stability"
for name in rdsc_denominator_sensitivity.csv rdsc_abs_s0_floor_sensitivity.csv \
  rdsc_stable_q25_by_batch.csv \
  rdsc_stable_q25_by_project_method.csv rdsc_stable_q25_by_method.csv \
  rdsc_abs_s0_floor_q25_by_batch.csv \
  rdsc_abs_s0_floor_q25_by_project_method.csv \
  rdsc_abs_s0_floor_q25_by_method.csv; do
  cmp "$WORK/small_java_rdsc_stability/$name" "$SMALL/derived/$name"
  cp "$WORK/small_java_rdsc_stability/$name" "$TABLES/small_java/$name"
done
python3 "$ROOT/paper_reproduction/reproduce_rq1_small_table_vi.py" \
  --non-detection "$WORK/small_java_tables/table_vi_non_detection.csv" \
  --original "$WORK/small_java_rdsc/rdsc_by_method.csv" \
  --stable "$WORK/small_java_rdsc_stability/rdsc_stable_q25_by_method.csv" \
  --strict "$WORK/small_java_rdsc_stability/rdsc_abs_s0_floor_q25_by_method.csv" \
  --output "$WORK/table_vi_with_rdsc.csv"
cmp "$WORK/table_vi_with_rdsc.csv" "$TABLES/small_java/table_vi_with_rdsc.csv"
cp "$WORK/table_vi_with_rdsc.csv" "$TABLES/small_java/table_vi_with_rdsc.csv"

# Check every radar axis from the regenerated tables without requiring a
# locally installed Times New Roman font to verify the numerical figure data.
python3 "$ROOT/paper_reproduction/plot_rq1_radar.py" \
  --data-only --data-output "$WORK/radar_data.csv" >/dev/null
cmp "$WORK/radar_data.csv" "$TABLES/radar_data.csv"
cp "$WORK/radar_data.csv" "$TABLES/radar_data.csv"

printf 'RQ1 reproduction complete: Table II/V, medium-size project-cluster bootstrap, baseline and three-file AUROC outputs; 14 small Java baselines, 280 strength batches, Table IV/VI applicability, paired original/stable small Java RDSC scores, and radar plot values.\n'
