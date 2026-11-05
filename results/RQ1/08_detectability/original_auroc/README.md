# Archived AUROC evidence

This directory preserves the user-supplied `AUROC.zip` byte-for-byte at
`source/AUROC.zip` (SHA-256
`fb5f82e54805af74333941d861bf685fa558b2ec18498959c9b19562a4b935f0`).
The ZIP passes its CRC check. `raw_metrics/` exposes the 19 original
`det_eval_*.csv` files and their 19 summary JSON files; `raw_logs/` exposes
the ten aggregate logs. The ZIP's 11,869 files are also extracted at
[`../auroc/strength_snapshots/AUROC/`](../auroc/strength_snapshots/AUROC/).
[`../auroc/strength_snapshots_manifest.csv`](../auroc/strength_snapshots_manifest.csv)
links every extracted file to its ZIP member and SHA-256. The 1,970 saved
point-level repository snapshots and detector payloads are available through
that directory. Historical absolute paths in the CSVs are retained verbatim.

`derived/per_sample_file_scores.csv` gives portable member paths and SHA-256
hashes for each scored source file and detector payload. All 1,900 rows from
the 19 complete project-method groups match the detector score exactly.
Their pooled and per-strength AUROC values recompute to the saved summary
JSON values. The common [`../derived/per_sample_scores.csv`](../derived/per_sample_scores.csv)
includes the other scored group and points to the extracted snapshots for
these archived rows. Run the importer/auditor again from the artifact root with:

```bash
python3 results/RQ1/08_detectability/scripts/import_original_auroc.py \
  --source results/RQ1/08_detectability/original_auroc/source/AUROC.zip --verify
```

`--verify` is read-only and checks extracted files against
the source ZIP. Omitting it regenerates the derived files from the archive.

The per-sample CSV rows are grouped by project, method, seed `100..119`, and
strength `0, 0.5, 1, 2, 3`. Each score is for one generated Java source file;
the `pom.xml` detector payload is excluded from the project score. The archive
also stores the corresponding watermarked source as `*_wm.java`.

## Evidence limits

- Snake Game/WLLM has no score CSV or summary JSON in this archive.
  Only 70 of its 100 point snapshots are present: strength `2` is missing
  seeds `110..119`, and strength `3` is wholly missing. The nested
  `tiny_snake_game_wllm.zip` contains the same 70 snapshots. Their raw
  detector scores are listed in `derived/partial_snake_wllm.csv` and are
  **excluded** from the complete-group metrics.
- The high-resolution RDSC sweep is absent from this archive.
- These are historical two-file detection inputs and outputs. The snapshots
  lack `src/main/java/Main.java`, `src/test/java/MainTest.java`, Docker/
  `mvn test` logs, and run-level model identity records. They support the
  original detector-score experiment, but do not establish compliance with
  the manuscript's three-file Java testing interface or functional Pass.

See `derived/coverage.json` for the archive's state ledger and missing-state
list. The import preserves its raw metrics and logs.
