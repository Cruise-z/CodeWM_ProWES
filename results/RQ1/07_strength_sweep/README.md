# Project-Level Watermark Applicability Evidence

This package contains point-level applicability observations, their Docker
evaluation logs, batch summaries, and scripts for validation and analysis.
The five evaluated tasks are all games: `brick_breaker`, `caro`,
`flappy_bird`, `snake`, and `tank_battle`. Results across C++, Java, and Python
should be interpreted within this exploratory, game-domain sample.

## Package contents

```text
data/watermark_points.csv          Point table used for analysis
data/<project>/<language>/         Log-derived per-configuration batch summaries
point_logs_txt/                    9,777 selected Docker evaluation logs as .txt
point_logs_txt/manifest.csv        Point-to-log paths, provenance, sizes, hashes
generation_status_json/           Normalized status evidence for 1,486
                                   generation-incomplete Caro/Python attempts
audit/                             Direct-log input, classifier evidence,
                                   exclusion keys, Caro strength states,
                                   and all-attempt summaries
scripts/build_log_based_master.py  Rebuild the master from log labels and exclusions
scripts/rebuild_batch_summaries.py Rebuild 300 summaries from the master
scripts/audit_paper_outcomes.py    Inspect paper-defined terminal-stage evidence
scripts/validate_dataset.py        Table integrity and schema checks
scripts/compute_statistics.py      Derived applicability tables
scripts/plot_results.py            Eighteen Docker-log method-by-language figures
scripts/extract_point_logs_txt.py  Rebuild or verify the standalone log folder
metadata.json                      Counts, schema, and provenance
SHA256SUMS                         File-integrity checksums
```

## Dataset scope and denominator

The table has 9,777 selected positive-strength points from 302 parameter runs.
Of these, 9,704 have an analysis outcome: 1,850 `Pass`, 5,128 `BE`, 2,570
`TE`, and 156 `RE`. The other 73 rows are retained as `Excluded` and are absent
from outcome denominators and figures. Their point keys and exclusion reason
codes are in `audit/excluded_point_keys.csv`.

The table contains 1,331 Docker-evaluated Caro/Python positive-strength
points across 20 batch configurations. Its other positive-strength states
comprise 1,486 truncated generations and 183 unchanged or skipped points;
they have no Docker evaluation log. The 1,486 generation-incomplete states
are classified as the `generation_incomplete` subtype of end-to-end `BE` in
the separate all-attempt ledger; they are not Docker build failures. The 183
unchanged or skipped states remain `NotEvaluated`. Twenty baseline states are
separate from the positive-strength denominator.

Across all 3,000 Caro/Python positive-strength attempts, the ledger records
1,486 generation-incomplete `BE`, 328 Docker build/configuration `BE`, 674
`TE`, 329 `Pass`, and 183 `NotEvaluated`. Its denominator and outcome scope
differ from those of the Docker-log master, six tables, and 18 figures. Two
additional all-attempt tables and one figure display the separate ledger.

Use `category` for reported statistics and figures. For evaluated points it
equals the outcome classified from the selected Docker log, retained in
`log_category`. `Excluded` is an accounting status; its `log_category` still
records what the selected log says. A changed generated response does not by
itself establish successful or detectable watermark embedding.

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
- `Excluded`: a selected log omitted from the formal analysis cohort according
  to `audit/excluded_point_keys.csv`. It is not an experimental outcome.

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
| `category` | Outcome used in analysis, or `Excluded`. |
| `classification_source` | `direct_log`, `excluded_by_batch_summary`, or `no_batch_summary`. |
| `embedded` | Table marker for a point with `DTResults`; not detector evidence. |
| `evaluation_log` | Original path to the selected Docker log, relative to `project_level`. |

`point_logs_txt/` mirrors each selected log's directory hierarchy, changing
only `evaluation.log` to `evaluation.txt`. Its manifest records the selected
log path, byte count, and SHA-256 for all 9,777 files. These are **Docker execution
logs**, not per-sample watermark detector scores. The package does not include
the generated repository snapshot for each strength point.
Eight large `evaluation.txt` files use Git LFS; a complete log checkout requires
their LFS objects.

## Batch summaries

The 300 packaged batch JSON files aggregate the eligible point outcomes under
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

The `audit/direct_log_points.csv` and `audit/excluded_point_keys.csv` inputs
are included in this package, so the master table can be reconstructed locally:

```bash
python3 scripts/build_log_based_master.py --output /tmp/watermark_points.csv
cmp /tmp/watermark_points.csv data/watermark_points.csv
```

`audit/classification_audit.csv` records the per-log classifier evidence and
log hashes. `audit/caro_python_strength_states.csv` records all 3,020
Caro/Python states, including states without Docker logs. Its `be_subtype`
and `generation_evidence_json` fields identify the failure stage and the
supporting normalized status record. The 1,486 normalized JSON files and
`generation_status_json/manifest.csv` provide packaged and raw-source hashes;
environment-specific absolute source paths are omitted from the packaged
JSON. `audit/caro_python_attempt_summary.csv` and
`audit/caro_python_strength_band_summary.csv` aggregate the all-attempt
ledger; `audit/caro_python_attempt_outcomes.pdf` visualizes its outcome
distribution. The summary CSVs use `Unchanged` for the 183 state-ledger rows
whose category is `NotEvaluated` because they were unchanged or skipped.
`scripts/extract_point_logs_txt.py --refresh-manifest` checks
already extracted logs against the packaged classification audit.
`scripts/audit_paper_outcomes.py --help` describes the read-only log audit.
