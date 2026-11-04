# Recovered original AUROC evidence

This directory preserves the user-supplied `AUROC.zip` byte-for-byte at
`source/AUROC.zip` (SHA-256
`fb5f82e54805af74333941d861bf685fa558b2ec18498959c9b19562a4b935f0`).
The ZIP passes its CRC check. `raw_metrics/` exposes the 19 original
`det_eval_*.csv` files and their 19 summary JSON files; `raw_logs/` exposes
the ten aggregate logs. The original 1,970 point-level repositories and
detector payloads remain inside the preserved ZIP. Historical absolute paths
in the CSVs are retained verbatim.

`derived/per_sample_file_scores.csv` gives portable member paths and SHA-256
hashes for each scored source file and detector payload. All 1,900 rows from
the 19 complete project-method groups match the raw detector score exactly.
Their pooled and per-strength AUROC values recompute to the original summary
JSON values. Run the importer/auditor again from the artifact root with:

```bash
python3 results/RQ1/08_detectability/scripts/import_original_auroc.py \
  --source results/RQ1/08_detectability/original_auroc/source/AUROC.zip --verify
```

`--verify` is read-only and checks the staged raw and normalized files against
the original ZIP. Omitting it regenerates these files from the source archive.

The per-sample CSV rows are grouped by project, method, seed `100..119`, and
strength `0, 0.5, 1, 2, 3`. Each score is for one generated Java source file;
the `pom.xml` detector payload is excluded from the project score. The archive
also stores the corresponding watermarked source as `*_wm.java`.

## Evidence limits

- The expected Snake Game/WLLM group has no original score CSV or summary JSON.
  Only 70 of its 100 point snapshots are present: strength `2` is missing
  seeds `110..119`, and strength `3` is wholly missing. The nested
  `tiny_snake_game_wllm.zip` repeats the same 70 snapshots. These 70 raw
  detector scores are listed separately in `derived/partial_snake_wllm.csv`
  and are **excluded** from the complete-group metrics. They also disagree
  with the historical Snake/WLLM aggregate log: the available sidecars give
  AUROC `0.5275` at `0.5` and `0.5475` at `1.0`, whereas that log reports
  `0.5475` and `0.6475`. They cannot verify or fill the published group.
- The high-resolution RDSC sweep is absent from this archive.
- These are historical two-file detection inputs and outputs. The snapshots
  lack `src/main/java/Main.java`, `src/test/java/MainTest.java`, Docker/
  `mvn test` logs, and run-level model identity records. They support the
  original detector-score experiment, but do not establish compliance with
  the manuscript's three-file Java testing interface or functional Pass.

See `derived/coverage.json` for the complete state ledger and missing-state
list. The import preserves raw metrics and logs without changing existing
historical result tables.
