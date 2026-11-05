# Archived AUROC score analysis

Run from the artifact root:

```bash
python3 results/RQ1/08_detectability/original_auroc/scripts/analyze_historical_auroc.py
```

The script reads `source/AUROC.zip` and checks all 19 complete
project-method CSVs against their saved summary JSONs. It also checks 95 AUROC
cells and 19 pooled FNR5 cells against the rounded artifact table.
The full 20-seed by five-strength grid is required for a group to enter the
analysis. Snake Game/WLLM has no per-sample CSV in this archive and is left blank.
The shared [`../../derived/metrics_with_uncertainty.csv`](../../derived/metrics_with_uncertainty.csv)
contains all 20 project-method groups, including the 100 scored Snake Game/WLLM
states. The shared score ledger is
[`../../derived/per_sample_scores.csv`](../../derived/per_sample_scores.csv).

Files in this directory:

- `score_distribution.csv`: 1,900 individual scores with original project,
  method, seed, strength, label, CSV member, and recorded result path.
- `metrics_with_uncertainty.csv`: project-method AUROC, historical FNR5,
  historical threshold, an alternative threshold calibrated only on negative
  samples, and 95% paired-seed bootstrap intervals. `pooled` combines the
  four positive strengths against the 20 baseline negatives.
- `per_file_vs_repository.csv`: explicit per-file, repository-mean, and
  repository-max AUROC/FNR5 results. Each of the 1,900 complete samples has
  exactly one scored Java source file in the original archive, so all three
  aggregations coincide. This does not test signal dilution in multi-file code.
- `macro_metrics_with_uncertainty.csv`: four-project equal-weight macro
  results for methods with all four score groups in this archive. WLLM is blank
  because its Snake score CSV is absent from this archive.
- `figures/score_ecdf_*.pdf` and `.png`: per-method score distributions by
  project and strength. The WLLM/Snake panel has no archive score CSV.
- `analysis_report.json`: input hash, coverage, threshold rules, and bootstrap
  settings.

The **historical** FNR5 threshold follows `detection_eval.py`: candidate
thresholds come from all positive and negative scores, and the script chooses
the threshold with maximal empirical TPR subject to FPR at most 5% (ties keep
the first qualifying threshold). The **alternative** threshold is the next
representable float above the second-highest of 20 negative scores. It uses
only the negative controls and has empirical FPR at most 5%. Their FNR5 values
are equal in all 95 currently auditable scopes, but their numeric thresholds
differ. The bootstrap intervals for FNR5 use the alternative rule and resample
the same seed positions jointly across the baseline and four strengths.
Different projects are resampled independently before calculating a macro
average. These intervals describe seed variation within the four fixed
projects; they do not establish generalization to other repositories.

These records come from the historical **two-file** detection inputs. They do
not demonstrate compliance with the manuscript's three-file Java interface,
`mvn test` success, or RDSC score availability.
