# RQ1 per-strength evidence

This folder contains 302 ZIP archives, one per method configuration. Each ZIP
holds the retained generated repositories and the original Docker execution
logs for that configuration. The selected `evaluation.log` for every point in
`../data/watermark_points.csv` is stored byte for byte as a ZIP member named
`<strength>/DTResults/<run>/evaluation.txt`. The same ZIP contains the
`<strength>/<repository>/...` source snapshot and the `0.0` baseline. No
duplicate loose point directories are required.

`manifest.csv` maps every selected log to its logical path, labels, byte count,
and SHA-256 hash. `log_category` is the outcome supported by the Docker log;
`category` is the analysis label. The manifest path remains relative to this
folder, while the log bytes reside in the corresponding batch ZIP. Every
classified Docker log is included in the aggregates.

For example,
`snapshot_archives/<project>/<project_language>/results/<configuration>.zip`
contains `<strength>/<repository>/...` members with the source, build and test
files and original `*_wm_detRes.txt` payloads, alongside
`<strength>/DTResults/.../evaluation.txt` members. Some Python configurations
have an additional seed-group directory before the configuration. The duplicate
`DTResults` copy inside each source repository was omitted; the selected log
member is the execution-log evidence. `snapshot_archive_index.csv` maps all 302
batch ZIPs to their hashes and combined member counts. `repository_manifest.csv`
records the SHA-256, byte count, and point identity for every retained repository file.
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
`import --source-archive PATH` mode stages snapshot files and their manifest
for repacking alongside the archived logs.
For the `0.0` repositories, use
`import_baseline_snapshots.py import --archive PATH`; its `verify --archive PATH`
mode additionally compares the packaged files with the source ZIP.
`snapshot_archives.py pack` builds the 302 batch ZIPs from verified repository
files and selected logs; `snapshot_archives.py prune` removes only verified loose
copies if any were staged during reconstruction. To inspect one batch, extract
its ZIP into a separate directory; both repositories and logs start with the
strength folder.

The Docker outcomes and repository files do not by themselves establish that
a watermark was successfully embedded or detected. Detector scores are
reported separately.
