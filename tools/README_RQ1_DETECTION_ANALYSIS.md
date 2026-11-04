# RQ1 detector score analysis

`analyze_rq1_detection.py` reconstructs the detectability statistics from
individual detector results. It does not parse the older aggregate logs.

## Inputs

The runner supplies two CSV files. `generation_status.csv` has one row per
planned repository/method/seed/strength state, including failures. The required
columns are `run_id,project,method,seed,strength,status`; completed rows also
have `expected_detres_count`, `scored_file_count`, and the source tree hash.
`file_scores.csv` has one row per expected detector-eligible file, including
failed or missing detections. Its required columns are
`run_id,relative_path,raw_score,score_direction`. Completed file rows also
have source and detector result SHA-256 hashes, and `status=scored`.

An explicit `design.json` lists `projects`, `methods`, `seeds`, and `strengths`
(including zero). It is needed for a final coverage claim. Without it, the
script can analyze a pilot but cannot know whether an entire project or method
is absent from the CSV files. The expected AUROC grid has four repositories,
five methods, 20 paired seeds, and strengths `0, 0.5, 1, 2, 3`.

```bash
python tools/analyze_rq1_detection.py \
  --status PATH/generation_status.csv \
  --files PATH/file_scores.csv \
  --design PATH/design.json \
  --out PATH/analysis
```

The default is 10,000 paired seed-block bootstrap replicates with fixed seed
20261104. `--bootstrap 0` skips confidence intervals during a smoke test.
`--no-figures` avoids the optional Matplotlib plot step. NumPy and Matplotlib
are required for the complete analysis.

## Score and metric definitions

For each file, a higher raw detector score stays unchanged; a lower-is-more-
watermarked raw score is multiplied by -1. Repository mean and maximum are
computed **after** this orientation. A sample is eligible only when every
expected detector-eligible file has exactly one finite score, its source and
detector result hashes are present, and the runner recorded `status=complete`.
All other planned samples remain in `sample_scores.csv` with a reason and blank
aggregate scores. The input `pom.xml` exclusion follows the original detector
evaluation rule; the runner records both all expected actions and the
detector-eligible count.

Each per-strength AUROC compares 20 positive scores at that strength with 20
zero-strength negatives from the same repository, method, and seeds. The pooled
AUROC compares the 80 positive scores across four strengths with the same 20
negatives. Equal positive and negative scores contribute 0.5 to AUROC.

For FNR at a target empirical FPR of 5%, only the 20 zero-strength negative
scores choose the threshold. With decision rule `score >= threshold`, the
threshold is the smallest representable number above the second-largest
negative score. It permits at most one false positive among 20 negatives;
ties may reduce the empirical FPR below 5%. The same threshold is used at all
four positive strengths and for their pooled FNR. The 20 negatives give FPR
resolution of five percentage points. This is within-sample calibration, not
an independently validated operating threshold.

Uncertainty intervals use the percentile range of 10,000 paired bootstrap
replicates. Each replicate resamples seed blocks within a repository, preserving
the zero-strength and all positive-strength outputs for a seed. The threshold
is recalibrated from the resampled negatives. The macro result is an equal
average across the four fixed repositories; it does not resample repositories
and does not support population-level claims about other projects. Missing
scores or states cause the affected metric to be withheld and enumerated in
`skipped_metrics.csv`; they are never treated as detector failures.

## Outputs

The script produces the following reviewable files under `--out`:

| File | Purpose |
|---|---|
| `sample_scores.csv` | Every planned sample, eligibility reason, and independently recomputed mean and maximum. |
| `audited_file_scores.csv` | Every raw file score, its orientation, hashes, and validation result. |
| `design_audit.csv`, `file_coverage_summary.csv` | Planned/completed counts and number of scored files per repository and method. |
| `thresholds.csv` | Negative-only threshold and realized false-positive count. |
| `metrics_long.csv`, `macro_metrics.csv` | Per-repository and fixed-four-repository AUROC/FNR results. |
| `bootstrap_intervals.csv` | 95% percentile intervals for AUROC and FNR. |
| `score_distribution_summary.csv`, `figures/*.svg` | Quantiles and individual-score distribution plots by repository and method. |
| `skipped_metrics.csv` | Exact cells withheld because the seed/strength grid is incomplete. |
| `analysis_manifest.json` | Input/script SHA-256 hashes, parameters, and analysis counts. |

If every complete sample in a project has just one detector-eligible file,
mean and maximum are identical by construction. The coverage table makes this
visible. Such a project cannot measure dilution of a watermark across multiple
files; a separate multi-file experiment is required for that question.
