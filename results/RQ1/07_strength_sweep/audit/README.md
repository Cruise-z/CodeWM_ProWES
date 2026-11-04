# RQ1 point-level audit

This directory holds the inputs and evidence for the 9,777 selected
positive-strength Docker evaluations and a separate all-attempt Caro/Python
ledger. The Docker-log outcome is determined by the stage reached in each
execution log, following the paper's definitions: `BE` covers build,
configuration, dependency, and pytest collection failure;
`TE` requires an executed test to fail or time out; `RE` follows successful
tests but failed startup; and `Pass` requires completed tests and successful
packaging/startup. The classifier uses terminal-stage evidence in the log,
including the evaluator's documented timeout-success policy.

| File | Purpose |
| --- | --- |
| `direct_log_points.csv` | 9,777 point keys and outcomes read from the selected logs. |
| `classification_audit.csv` | Per-log category, classifier evidence, size, and SHA-256. |
| `excluded_point_keys.csv` | The 73 selected logs outside the formal analysis denominator, with reason codes. |
| `caro_python_strength_states.csv` | All 3,020 Caro/Python strength states, including generation-incomplete attempts without a Docker log; `be_subtype` distinguishes the two `BE` stages. |
| `caro_python_attempt_summary.csv` | Outcome and `BE` subtype totals across the 3,000 positive-strength Caro/Python attempts. |
| `caro_python_strength_band_summary.csv` | All-attempt outcome and subtype totals by strength band. |
| `caro_python_attempt_outcomes.pdf` | All-attempt outcome distribution with the two `BE` subtypes shown separately. |
| `RECOMPUTED_RESULTS.md` | Current outcome counts and locations of derived tables and figures. |

The standalone `.txt` logs and their path/hash manifest are under
`../point_logs_txt/`. The analysis table is `../data/watermark_points.csv`.
The 1,486 normalized generation status JSON files and their packaged/raw-source
hash manifest are under `../generation_status_json/`. Environment-specific
absolute source paths are omitted from the packaged JSON; these files are
normalized status evidence, not byte-identical raw logs.
For its 9,704 eligible rows, `category` equals the directly classified
`log_category`; the other 73 rows have `category=Excluded` while retaining
their log classification for inspection.

From `results/RQ1/07_strength_sweep/`, reproduce the point table and batch
summaries with:

```bash
python3 scripts/build_log_based_master.py --output /tmp/watermark_points.csv
cmp /tmp/watermark_points.csv data/watermark_points.csv
python3 scripts/rebuild_batch_summaries.py
python3 scripts/validate_dataset.py
```

The 300 packaged batch JSON files derive their `counts` from the eligible
rows of the Docker-log point table. Each records the master-table digest.
The 20 Caro/Python batch JSON files also include `attempt_counts` and
`be_subtype_counts` from the separate positive-strength state ledger. There,
1,486 generation-incomplete attempts are the `generation_incomplete` subtype
of end-to-end `BE`, 328 Docker build/configuration outcomes are the
`docker_build_or_configuration` subtype, and 183 unchanged or skipped
attempts remain `NotEvaluated`. The generation-incomplete and `NotEvaluated`
groups have no Docker outcome. The summary CSVs call the 183 unchanged or
skipped states `Unchanged`; their state-ledger category is `NotEvaluated`.
