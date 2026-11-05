# Project-Level Watermark Applicability Evidence

This package contains point-level applicability observations, their Docker
evaluation logs, generated repository snapshots, batch summaries, and scripts
for validation and analysis.
The five evaluated tasks are all games: `brick_breaker`, `caro`,
`flappy_bird`, `snake`, and `tank_battle`. Results across C++, Java, and Python
should be interpreted within this exploratory, game-domain sample.

## Package contents

```text
data/watermark_points.csv          Point table used for analysis
data/<project>/<language>/         Log-derived per-configuration batch summaries
per_strength_evidence/                    Point-level Docker logs, generated repository
                                   snapshots, and normalized status evidence
per_strength_evidence/manifest.csv        Point-to-log paths, provenance, sizes, hashes
per_strength_evidence/repository_manifest.csv
                                   Point-to-repository-file paths and hashes
per_strength_evidence/baseline_strength_index.csv
                                   One strength-0.0 repository per configuration
per_strength_evidence/baseline_repository_manifest.csv
                                   Source members and hashes for baseline files
per_strength_evidence/generation_status_manifest.csv
                                   Hashes for 1,486 generation-incomplete Caro/Python states
audit/                             Direct-log input, classifier evidence,
                                   Caro strength states and all-attempt summaries
scripts/build_log_based_master.py  Rebuild the master from all log labels
scripts/rebuild_batch_summaries.py Rebuild 302 summaries from the master
scripts/audit_paper_outcomes.py    Inspect paper-defined terminal-stage evidence
scripts/validate_dataset.py        Table integrity and schema checks
scripts/compute_statistics.py      Derived applicability tables
scripts/plot_results.py            Eighteen Docker-log method-by-language figures
scripts/extract_docker_logs.py  Rebuild or verify the Docker-log inventory
scripts/import_repository_snapshots.py
                                   Import or verify paired repository snapshots
scripts/import_baseline_snapshots.py
                                   Import or verify strength-0.0 snapshots
metadata.json                      Counts, schema, and provenance
SHA256SUMS                         File-integrity checksums
```

## Dataset scope and denominator

The table has 9,777 positive-strength Docker evaluations from 302 parameter
runs. All 9,777 enter the Docker-log outcome denominator and figures:
1,864 `Pass`, 4,993 `BE`, 2,761 `TE`, and 159 `RE`. Each classified Docker
log contributes one row.

Each of the 302 parameter runs also has a generated repository snapshot at
`δ=0.0`. These snapshots are indexed separately and do not enter the
positive-strength Docker-log denominator. For completed generated outputs, the
batch runner compares its language-specific source snapshot with the previous
completed one; equal snapshots skip the Docker test and have no Docker outcome
to count. The Docker-log master therefore includes the available classifiable
Docker evaluations, while the baseline snapshots provide the comparison input
for the first positive-strength transition.

For 20 Caro/Python batch configurations, the table contains 1,331 Docker-evaluated
positive-strength points. Its other positive-strength states comprise 1,486
generation-incomplete and 183 unchanged or skipped points; they have no Docker
evaluation log. The 1,486 generation-incomplete states
are classified as the `generation_incomplete` subtype of end-to-end `BE` in
the separate all-attempt ledger; they are not Docker build failures. The 183
unchanged or skipped states remain `NotEvaluated`. Twenty baseline states are
separate from the positive-strength denominator.

Across all 3,000 Caro/Python positive-strength attempts (`δ=0.1,…,15.0`),
the ledger records 1,486 generation-incomplete `BE`, 168 Docker
build/configuration `BE`, 834
`TE`, 329 `Pass`, and 183 `NotEvaluated`. Its denominator and outcome scope
differ from those of the Docker-log master, six tables, and 18 figures. Two
additional all-attempt tables and one figure display the separate ledger.

Use `category` for reported statistics and figures. It equals the outcome
classified from the Docker log, retained in `log_category`, for every point.
A changed generated response does not by itself establish successful or
detectable watermark embedding.

## Outcome definitions

- `Pass`: the project follows the interface protocol, completes the required
  build and tests, and starts normally in the short post-build check. The
  evaluator's documented timeout-success policy is honored when its final
  success evidence is present.
- `BE` (pre-test failure): in the Docker-log master, compilation,
  configuration, dependency resolution, packaging, or artifact construction
  fails before required tests execute; this includes pytest collection errors
  and absence of runnable required tests. In the separate all-attempt ledger,
  generation that ends before a complete project is available is also `BE`,
  with subtype `generation_incomplete` and `tested=False`. Docker-stage `BE`
  has subtype `docker_build_or_configuration`. These subtypes keep the
  observed failure stage explicit.
- `TE` (Test Error): the project starts the required test step but one or more
  required tests fail, or the test process ends without successful completion
  because of timeout or process termination.
- `RE` (Runtime Error): the project passes build and tests but fails during the
  short post-build execution check.
The outcome order in tables and plots is `Pass`, `BE`, `TE`, `RE`.

## Master-table columns

| Column | Meaning |
| --- | --- |
| `watermark_method` | Watermark method identifier. |
| `project` | Project repository identifier. |
| `language` | `cpp`, `java`, or `python`. |
| `seed_group` | Optional numeric grouping directory below `results`; blank when absent. |
| `method_config` | Parameter-run directory name, including `rngS`. |
| `strength` | Watermark strength for this point. |
| `log_category` | Outcome classified directly from the selected `evaluation.log`. |
| `category` | Outcome used in analysis; equals `log_category`. |
| `classification_source` | `direct_log` for every point. |
| `embedded` | Table marker for a point with `DTResults`; not detector evidence. |
| `evaluation_log` | Original path to the selected Docker log, relative to `project_level`. |

`per_strength_evidence/` mirrors each selected log's directory hierarchy, changing
only `evaluation.log` to `evaluation.txt`. Its manifest records the selected
log path, byte count, and SHA-256 for all 9,777 files. These are **Docker execution
logs**, not per-sample watermark detector scores. The same strength directory
contains its generated repository snapshot; `repository_manifest.csv` maps
all 171,036 retained repository files to the 9,777 Docker-evaluated points.
The 302 `δ=0.0` repositories contain 5,240 files, listed in
`baseline_repository_manifest.csv`; `baseline_strength_index.csv` gives each
configuration's baseline directory and repository digest. The baseline file
manifest also records each source ZIP member and file hash.
The 1,486 generation-incomplete Caro/Python states have normalized status evidence
but no complete repository snapshot or Docker log.
Eight large `evaluation.txt` files use Git LFS; a complete log checkout requires
their LFS objects.

## Batch summaries

The 302 packaged batch JSON files aggregate all classified point outcomes under
the paper's stage-based classification rules. Each JSON records its source and
the SHA-256 digest of the master table used to rebuild it. Run
`scripts/rebuild_batch_summaries.py` to reproduce their counts from the master.
For the 20 Caro/Python batches, `counts` retains this Docker-log scope and
`attempt_counts` separately aggregates all 150 positive-strength attempts per
batch. `be_subtype_counts` divides all-attempt `BE` into
`generation_incomplete` and `docker_build_or_configuration`; the 183
unchanged or skipped states appear as `[Unchanged]` in `attempt_counts`.

## Validate and regenerate outputs

Python 3.10 or later is required for validation and statistics. Plotting also
requires the packages in `requirements.txt`.

```bash
python3 scripts/validate_dataset.py
sha256sum -c SHA256SUMS
python3 scripts/compute_statistics.py --output /tmp/rq1-applicability-tables
python3 scripts/plot_results.py --format pdf --output /tmp/rq1-applicability-figures
```

From the artifact root, `./paper_reproduction/reproduce_rq1.sh` writes the six
Docker-log applicability tables and 18 Docker-log figures, plus two
all-attempt tables and one all-attempt figure, into the
`paper_reproduction/` tree.

The `audit/direct_log_points.csv` input is included in this package, so the
master table can be reconstructed locally:

```bash
python3 scripts/build_log_based_master.py --output /tmp/watermark_points.csv
cmp /tmp/watermark_points.csv data/watermark_points.csv
```

`audit/classification_audit.csv` records the per-log classifier evidence and
log hashes. `audit/caro_python_strength_states.csv` records all 3,020
Caro/Python states, including states without Docker logs. Its `be_subtype`
and `generation_evidence_json` fields identify the failure stage and the
supporting normalized status record. The 1,486 normalized JSON files and
`per_strength_evidence/generation_status_manifest.csv` provide packaged and raw-source hashes;
environment-specific absolute source paths are omitted from the packaged
JSON. `audit/caro_python_attempt_summary.csv` and
`audit/caro_python_strength_band_summary.csv` aggregate the all-attempt
ledger; `audit/caro_python_attempt_outcomes.pdf` visualizes its outcome
distribution. The summary CSVs use `Unchanged` for the 183 state-ledger rows
whose category is `NotEvaluated` because they were unchanged or skipped.
`scripts/extract_docker_logs.py --refresh-manifest` checks
already extracted logs against the packaged classification audit.
`scripts/import_repository_snapshots.py verify` checks the repository files,
their hashes, and point coverage. The Caro/Python source hashes for all 1,331
Docker-evaluated strengths are also checked against the state ledger by
`scripts/validate_dataset.py`.
`scripts/import_baseline_snapshots.py verify` checks all 302 baseline
repositories and their 5,240 files using only the artifact. With the source
ZIP available, add `--archive PATH` to compare each file to the source member.
`scripts/audit_paper_outcomes.py --help` describes the read-only log audit.
