# Strength sweep

The batch and method implementation is under `../source/DT/codeGen/`; see
`batch_runner.py`, `batch_run_config.py`, `batch_zero_strength.py`, and
`method_specs.py`.

The released evidence and analysis are under
[`../../results/RQ1/07_strength_sweep/`](../../results/RQ1/07_strength_sweep/README.md):

| Start here | Contents |
| --- | --- |
| `data/watermark_points.csv` | Index of 9,777 Docker-evaluated strength points. |
| `per_strength_evidence/` | Point-level evidence: 9,777 Docker `evaluation.txt` logs **and their generated repository snapshots**, organized by project, language, method configuration, and strength. |
| `per_strength_evidence/manifest.csv` and `repository_manifest.csv` | Paths, point associations, byte counts, and hashes for logs and repository files. |
| `audit/` and `data/<project>/<language>/` | Classification evidence and 302 per-configuration summaries. |
| `scripts/` | Validation, aggregation, and figure generation. |

Run `python3 tools/verify_rq1_evidence.py` from the artifact root to verify the
packaged RQ1 evidence. The derived Docker-log tables and figures are under
`paper_reproduction/`. The linked result README defines the denominators
used for the Docker-log and Caro/Python all-attempt summaries.
