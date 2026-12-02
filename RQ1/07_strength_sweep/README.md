# Strength sweep

The batch and method implementation is under `../source/DT/codeGen/`; see
`batch_runner.py`, `batch_run_config.py`, `batch_zero_strength.py`, and
`method_specs.py`.

The released evidence and analysis are under
[`../../results/RQ1/07_strength_sweep/`](../../results/RQ1/07_strength_sweep/README.md):

| Start here | Contents |
| --- | --- |
| `data/watermark_points.csv` | Index of 9,777 Docker-evaluated strength points. |
| `per_strength_evidence/` | 9,777 directly readable Docker `evaluation.txt` logs, four point/baseline indexes, and repository snapshots grouped into 302 batch ZIP archives under `snapshot_archives/`. Each archive contains the `δ=0.0` repository and retained positive-strength repositories for one parameter configuration. |
| `per_strength_evidence/snapshot_archive_index.csv` | Batch path, archive path, member count, byte count, and SHA-256 for each repository archive. |
| `per_strength_evidence/manifest.csv` and `repository_manifest.csv` | Paths, point associations, byte counts, and hashes for Docker logs and their repository files. |
| `per_strength_evidence/baseline_strength_index.csv` and `baseline_repository_manifest.csv` | Paths and hashes for all 302 strength-0.0 repositories and their 5,240 files. |
| `audit/` and `data/<project>/<language>/` | Classification evidence and 302 per-configuration summaries. |
| `scripts/` | Validation, aggregation, and figure generation. |

Run `python3 tools/verify_rq1_evidence.py` from the artifact root to verify the
packaged RQ1 evidence. The derived applicability tables and figures are under
`paper_reproduction/`. The linked result README defines the fixed strength-grid
denominator for effective responses and the separate denominator for Docker
outcomes.
