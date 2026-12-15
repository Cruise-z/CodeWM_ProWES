# RQ1 point-level audit

This directory holds inputs and evidence for 9,777 retained positive-strength
Docker evaluations on the 302-configuration, 150-strength protocol grid and a
separate fixed-grid Caro/Python breakdown.
The Docker-log outcome is determined by the stage
reached in each execution log, following the paper's definitions: `BE` covers
build, configuration, dependency, and pytest collection failure; `TE` requires
an executed test to fail or time out; `RE` follows successful tests but failed
startup; and `Pass` requires completed tests and successful packaging/startup.
The classifier uses terminal-stage evidence in the log, including the
evaluator's documented timeout-success policy.

| File | Purpose |
| --- | --- |
| `direct_log_points.csv` | 9,777 released point keys and Docker-log-supported outcomes. |
| `classification_audit.csv` | Per-log category, classifier evidence, size, and SHA-256. |
| `caro_python_strength_states.csv` | Retained complete generated outputs and hashes for Caro/Python, including 20 strength-0.0 baselines. |
| `caro_python_attempt_summary.csv` | Fixed-grid effective-response counts and Docker outcomes by watermark method. |
| `caro_python_strength_band_summary.csv` | The same counts and outcomes by strength band. |
| `RECOMPUTED_RESULTS.md` | Outcome counts and locations of derived tables and figures. |

The Docker `evaluation.txt` logs and generated repositories are packaged together
in per-configuration ZIPs under
`../per_strength_evidence/snapshot_archives/`, indexed by
`../per_strength_evidence/snapshot_archive_index.csv`. The separate log path/hash
manifest is `../per_strength_evidence/manifest.csv`; the analysis table is
`../data/watermark_points.csv`.
For all 9,777 rows, the analysis `category` equals the Docker-log-supported
`log_category`. Every classifiable Docker log enters the outcome denominator.
`scripts/build_log_based_master.py` validates and copies the released
`direct_log_points.csv`; it does not automatically assign all labels anew from
raw log text. `classification_audit.csv` and the retained logs allow point-level
inspection of the evidence behind those labels.

From `results/RQ1/07_strength_sweep/`, reproduce the point table and batch
summaries with:

```bash
python3 scripts/build_log_based_master.py --output /tmp/watermark_points.csv
cmp /tmp/watermark_points.csv data/watermark_points.csv
python3 scripts/rebuild_batch_summaries.py
python3 scripts/validate_dataset.py
```

The 302 packaged batch JSON files derive their `counts` from all classified
rows of the Docker-log point table. Their `strength_grid_counts` use 150
positive-strength positions each, assigning the remaining positions to
`[NoEffectiveResponse]`. Each records the master-table digest.
The 20 Caro/Python batch JSON files also include `be_subtype_counts`. Each
configuration has 150 positive-strength positions in `strength_grid_counts`.
Across the 3,000 positions, 1,331 have complete, changed source responses and
Docker tests (329 `Pass`, 168 `BE`, and 834 `TE`); 1,669 are the complement
without a recorded effective source response. Docker categories are assigned
only to the 1,331 actual evaluations.
