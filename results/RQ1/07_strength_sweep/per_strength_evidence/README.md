# RQ1 per-strength evidence

This folder contains the `evaluation.log` for every point with an execution log listed in `../data/watermark_points.csv`, saved byte for byte as `evaluation.txt`. Its directory path identifies the project, language, method configuration, strength, and evaluation run. `manifest.csv` maps every text file to its source log, point labels, byte count, and SHA-256 hash. `log_category` is the direct outcome from the execution log; `category` is the analysis label. Every classified Docker log is included in the aggregates.

Generated repository snapshots are packed into one ZIP per method configuration.
For example,
`snapshot_archives/<project>/<project_language>/results/<configuration>.zip`
contains `<strength>/<repository>/...` members with the source, build and test
files, and original `*_wm_detRes.txt` payloads. Some Python configurations have
an additional seed-group directory before the configuration. The duplicate
`DTResults` copy inside each source repository was omitted; the selected
`<project>/<project_language>/results/<configuration>/<strength>/DTResults/.../evaluation.txt`
remains the execution-log evidence. `snapshot_archive_index.csv` maps all 302
batch ZIPs to their hashes and member counts. `repository_manifest.csv` records
the SHA-256, byte count, and point identity for every retained repository file.
Its source archive member is `project_level/` plus the relative file path.
The import is
restricted to the points in `../data/watermark_points.csv`.

Each batch ZIP also contains one generated `0.0` repository.
`baseline_strength_index.csv` identifies the
configuration, repository directory, and repository digest;
`baseline_repository_manifest.csv` lists all 5,240 baseline files with their
original ZIP members, byte counts, and SHA-256 hashes. These baseline
repositories are separate from the Docker-evaluated positive-strength master.
When the batch runner finds that a completed source snapshot equals the
previous completed one, it skips Docker; such a point has no Docker outcome
and is not counted in the Docker-log table.

From the artifact root, verify every repository file and its point mapping:

```bash
python results/RQ1/07_strength_sweep/scripts/import_repository_snapshots.py verify
python results/RQ1/07_strength_sweep/scripts/import_baseline_snapshots.py verify
python results/RQ1/07_strength_sweep/scripts/snapshot_archives.py verify --require-pruned
```

If the original project-level ZIP is available, add `--source-archive PATH`
to also compare every published file with the archive member. The same script's
`import --source-archive PATH` mode recreates the snapshot files and manifest
beside existing point logs.
For the `0.0` repositories, use
`import_baseline_snapshots.py import --archive PATH`; its `verify --archive PATH`
mode additionally compares the packaged files with the source ZIP.
After importing loose files from that ZIP, `snapshot_archives.py pack` builds
the 302 batch ZIPs, and `snapshot_archives.py prune` removes the already
verified loose copies. To inspect a batch, extract its ZIP into a separate
directory; the resulting paths start with the strength folder.

The Docker outcomes and repository files do not by themselves establish that
a watermark was successfully embedded or detected. Detector scores are
reported separately.
