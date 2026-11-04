# Detectability

Reproducibility artifact for the per-strength watermark detectability table.
The newly recovered original AUROC evidence is under
[`original_auroc/`](original_auroc/README.md). It contains 19 complete
project-method score groups with original per-sample CSVs, source ZIP snapshots,
and a portable file-score ledger. Snake Game/WLLM remains partial and cannot
be reconstructed from its saved raw points; see that directory's coverage
report. The high-resolution RDSC raw sweep is not in this archive.

## Structure

```text
08_detectability/
├── raw_logs/                 # Original supplied execution logs (unchanged)
├── original_auroc/           # Recovered original AUROC source and score evidence
├── scripts/
│   ├── build_detectability_table.py
│   └── import_original_auroc.py
├── derived/
│   ├── all_metrics_long.csv
│   ├── detectability_values.csv
│   └── audit_summary.json
├── tables/
│   └── table_per_strength_auroc.tex
├── audit/
│   ├── AUDIT_REPORT.md
│   ├── reference_table_values.csv
│   ├── table_verification.json
│   ├── reproduction_stdout.txt
│   └── reproduction_stderr.txt
├── MANIFEST.json
└── SHA256SUMS.txt
```

## Reproduce

The historical aggregate table builder requires Python 3 only. The original
score-distribution and bootstrap analysis additionally requires NumPy and
Matplotlib.

```bash
cd results/RQ1/08_detectability
python scripts/build_detectability_table.py
```

The script parses the original logs, validates repository/method coverage and
sample counts, checks pooled/per-strength AUROC consistency, computes FNR5, and
regenerates the CSV and LaTeX table.

To independently revalidate the recovered score files and raw detector
payloads against the preserved ZIP, run from the artifact root:

```bash
python3 results/RQ1/08_detectability/scripts/import_original_auroc.py \
  --source results/RQ1/08_detectability/original_auroc/source/AUROC.zip --verify
```

The original archive's 19 complete groups reproduce the existing table. The
Snake Game/WLLM table row is still supported only by the earlier aggregate
log; its remaining raw snapshots do not match that row. Do not treat the
archive as evidence of the manuscript's three-file Java testing interface.

The [original-score analysis](original_auroc/analysis/README.md) supplies
per-sample score distributions, paired-seed uncertainty intervals, and exact
historical FNR5 threshold values. It also provides an explicit per-file versus
repository-mean/max table: each complete historical sample has one scored Java
file, so those three aggregations coincide on this input. `paper_reproduction/reproduce_rq1.sh`
regenerates and checks its CSV and JSON outputs against the released files.

## Integrity

Run:

```bash
sha256sum -c SHA256SUMS.txt
```

The root `SHA256SUMS.txt` and `ARTIFACT_MANIFEST.*` cover this final expanded
result tree.
