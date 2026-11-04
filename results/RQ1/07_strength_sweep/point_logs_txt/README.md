# RQ1 point-level evaluation evidence

This folder contains the `evaluation.log` for every point with an execution log listed in `data/watermark_points.csv`, saved byte for byte as `evaluation.txt`. Its directory path identifies the project, language, method configuration, strength, and evaluation run. `manifest.csv` maps every text file to its source log, point labels, byte count, and SHA-256 hash. `log_category` is the direct outcome from the execution log; `category` is the analysis label. Every classified Docker log is included in the aggregates.

The generated repository snapshot for each Docker-evaluated strength is in the
same strength directory, under its project-named subdirectory. For example,
`<project>/<project_language>/results/<configuration>/<strength>/<repository>/`
holds the generated source, build and test files, and original
`*_wm_detRes.txt` payloads. The duplicate `DTResults` copy inside the source
repository was omitted; the selected `DTResults/.../evaluation.txt` beside it
remains the execution-log evidence. `repository_manifest.csv` records the
SHA-256, byte count, and point identity for every retained repository file.
Its source archive member is `project_level/` plus the relative file path.
The import is
restricted to the points in `data/watermark_points.csv`.

The 58 Caro/Python `generation_status.json` files in their respective strength
directories document generation-incomplete attempts. Those attempts have no
complete repository snapshot or Docker evaluation log. Their separate
`generation_status_manifest.csv` lists their evidence hashes.

Verify every repository file and its point mapping from the published artifact:

```bash
python results/RQ1/07_strength_sweep/scripts/import_repository_snapshots.py verify
```

If the original project-level ZIP is available, add `--source-archive PATH`
to also compare every published file with the archive member. The same script's
`import --source-archive PATH` mode recreates the snapshot files and manifest
beside existing point logs.

The Docker outcomes and repository files do not by themselves establish that
a watermark was successfully embedded or detected. Detector scores are
reported separately.
