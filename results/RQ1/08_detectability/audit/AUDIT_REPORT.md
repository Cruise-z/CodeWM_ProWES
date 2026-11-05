# Detectability Data Audit

## Evidence audit

The table contains 20 repository-method groups, four positive strengths
(`0.5, 1.0, 2.0, 3.0`) per group, 20 positive and 20 negative samples at each
strength, and pooled results with 80 positives and 20 negatives. Nineteen
groups have archived detector CSVs and payloads; Snake Game/WLLM has 100
point-level scores and attempt records. The current table's 120 numeric cells
are checked against these inputs. The shared
`derived/per_sample_scores.csv` links all 2,000 scores to their source files
and detector outputs. The supplied ZIP's 11,869 files are extracted under
`auroc/strength_snapshots/` and checked against the ZIP member hashes.

## Derived quantities

- For 19 groups, AUROC at each strength and pooled AUROC are read from the
  aggregate log blocks and checked against their per-sample detector scores;
  FNR5 is `1 - pooled TPR@FPR=5%`.
- For Snake Game/WLLM, the analysis computes AUROC and FNR5
  directly from its 100 detector scores with the specified threshold rule. Its
  pooled AUROC is 0.826875 and FNR5 is 0.425. One scored source hit the output
  token limit, and the excluded-point sensitivity is reported separately.
- Display values: percentages rounded with ROUND_HALF_UP to two decimals.

Because each positive-strength group has Npos=20 and shares the same Nneg=20
baseline, pooled AUROC equals the arithmetic mean of the four per-strength
AUROCs in all 20 current rows. This identity is checked by the reproduction
script.

## Statistical audit notes

1. AUROC and TPR values are all within [0,1].
2. Sample counts are internally consistent: 4 x 20 = 80 pooled positives.
3. No monotonicity is artificially assumed. Several methods exhibit non-monotonic
   strength behavior in some repositories; these values are retained exactly as logged.
4. With only Nneg=20 negatives, empirical FPR resolution is 1/20 = 5 percentage
   points. Therefore FPR=5% corresponds to one false positive and is directly
   interpretable. Targets below 5% are necessarily coarse/discrete; they are not
   used in the requested table.
5. The aggregate text logs alone do not expose detector scores.
   `original_auroc/` supplies per-sample CSVs and detector payloads for 19
   groups. The current 20-group score and metric ledgers are under `derived/`;
   the strength snapshots and 102 saved run records are under `auroc/`.

## Reproduction

From the artifact root:

```bash
export SOURCE_DATE_EPOCH=1789538134
python results/RQ1/08_detectability/scripts/recompute_historical_auroc.py \
  --run-root results/RQ1/08_detectability \
  --out results/RQ1/08_detectability/derived
python results/RQ1/08_detectability/scripts/build_unified_auroc.py
python results/RQ1/08_detectability/scripts/build_detectability_table.py
```

This regenerates:
- `derived/detectability_values.csv`
- `derived/all_metrics_long.csv`
- `derived/audit_summary.json`
- `derived/per_sample_scores.csv`
- `derived/metrics_with_uncertainty.csv`
- `tables/table_per_strength_auroc.tex`

