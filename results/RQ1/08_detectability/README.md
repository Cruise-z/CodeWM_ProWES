# RQ1 detectability evidence

This directory holds the four-project, five-method AUROC evidence in one result
tree. The current score ledger is [`derived/per_sample_scores.csv`](derived/per_sample_scores.csv):
20 project-method groups, 20 seeds, five strengths, and 2,000 finite scores.
[`derived/metrics_with_uncertainty.csv`](derived/metrics_with_uncertainty.csv)
contains the 100 project-method-scope metric rows. The table and plots are
computed from these source records. High-resolution RDSC scores from this older
four-project campaign are unavailable. The independent 14-project Java dataset
under `../09_small_java_strength_sweep/` provides paired baseline and
positive-strength detector scores for its own RDSC calculation.

## Layout

| Path | Content |
| --- | --- |
| [`auroc/strength_snapshots/`](auroc/strength_snapshots/) | The 11,869 extracted files in the supplied AUROC ZIP, preserving each archive member path. These include generated Java source, Maven files, and detector sidecars. |
| [`auroc/strength_snapshots_manifest.csv`](auroc/strength_snapshots_manifest.csv) | ZIP member, extracted path, byte count, and SHA-256 for every extracted file. |
| [`auroc/runs/`](auroc/runs/) | 102 saved run records with generated source, detector sidecars, and logs for the 100 scored Snake Game/WLLM states. |
| [`auroc/`](auroc/) | The frozen plan, design, collected score/status CSVs, and model-service records for those runs. |
| [`original_auroc/`](original_auroc/README.md) | Byte-faithful `AUROC.zip`, its 19 complete score CSV/JSON pairs, and archive coverage ledger. The ZIP is retained alongside its extracted files. |
| [`raw_logs/`](raw_logs/) | Four aggregate execution logs. The current table uses their values for the 19 groups with complete archived score CSVs. |
| [`derived/`](derived/) | The unified score and metric ledgers, 20-row table values, per-sample analysis, score distributions, uncertainty intervals, and sensitivity calculation. |
| [`scripts/`](scripts/) | Import, source verification, score analysis, unified-ledger generation, and table generation scripts. |
| [`tables/table_per_strength_auroc.tex`](tables/table_per_strength_auroc.tex) | Released per-strength AUROC and FNR₅ table. |

The ZIP contains complete per-sample CSVs for 19 groups, or 1,900 scored
samples. Its Snake Game/WLLM portion has 70 strength snapshots and no complete
score CSV. The 100 Snake Game/WLLM scores used by the current table have their
own run records under `auroc/runs/`. The unified score ledger identifies each
row's source and points to its source file, detector result, and SHA-256.

For the 100 Snake Game/WLLM states, 99 source generations completed. At
`seed=115, strength=3`, the Java output reached the 4,096-token limit but has
a finite detector score. The detector's score-only rule includes it in the
main AUROC/FNR₅ calculation; `derived/exclude_truncated_sensitivity.csv`
reports the estimate without that score. The available small-project detector
inputs have one scored Java file per sample. They do not establish compliance
with the manuscript's three-file Java testing protocol or functional Pass.

## Recompute and verify

From this directory, with Python, NumPy, and Matplotlib available:

```bash
export SOURCE_DATE_EPOCH=1789538134
python3 scripts/import_original_auroc.py --source original_auroc/source/AUROC.zip --verify
python3 scripts/recompute_historical_auroc.py --run-root . --artifact-root ../../.. --out derived
python3 scripts/build_unified_auroc.py
python3 scripts/build_detectability_table.py
sha256sum -c SHA256SUMS.txt
```

The fixed epoch makes the regenerated PDF bytes deterministic. The unified
builder verifies all extracted snapshot hashes against the ZIP and checks
source and detector hashes for the 100 run-record scores. The table builder
uses the 19 archived groups and the Snake Game/WLLM per-sample scores. The
top-level `paper_reproduction/reproduce_rq1.sh` also regenerates the analysis
and compares all released values and figures.
