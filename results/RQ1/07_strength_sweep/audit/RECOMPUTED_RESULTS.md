# RQ1 applicability recomputation

The analysis contains 9,777 Docker execution logs. Each log is a
`<strength>/DTResults/.../evaluation.txt` member of its configuration ZIP, with
a SHA-256 entry in `per_strength_evidence/manifest.csv`.
The 302 batch ZIPs under `per_strength_evidence/snapshot_archives/` contain those
logs, the 9,777 generated repository snapshots, and 302 strength-0.0 baselines;
`per_strength_evidence/repository_manifest.csv` records 171,036 retained positive-strength repository
files with SHA-256 hashes and byte counts, while
`per_strength_evidence/snapshot_archive_index.csv` identifies each ZIP. All 1,331 Docker-tested Caro/Python
source snapshots match the source hashes in `caro_python_strength_states.csv`.

## Docker-log outcome counts

| Cohort | Docker logs | Pass | BE | TE | RE | Pass / Docker logs |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| Other project/language combinations | 8,446 | 1,535 | 4,825 | 1,927 | 159 | 18.17% |
| Caro/Python | 1,331 | 329 | 168 | 834 | 0 | 24.72% |
| **All points** | **9,777** | **1,864** | **4,993** | **2,761** | **159** | **19.07%** |

The denominator is all 9,777 classified Docker logs. These percentages
describe Docker outcomes, not watermark detection or embedding success. A code
change alone does not establish detectable watermark embedding.

## Fixed-grid response counts

The full protocol grid has 302 configurations × 150 positive strengths,
or 45,300 positions. The 9,777 Docker-tested complete, changed repositories
are recorded effective source responses; 35,523 positions have no recorded
effective response under this calculation.

| Scope | Grid positions | Recorded effective responses | No recorded effective response |
| --- | ---: | ---: | ---: |
| All 302 configurations | 45,300 | 9,777 | 35,523 |
| Caro/Python (20 configurations) | 3,000 | 1,331 | 1,669 |

## Caro/Python breakdown

The 20 Caro/Python configurations are summarized against a planned grid of
150 positive strengths within
`δ=0.1,…,15.0`, yielding 3,000 fixed-grid positions. There are 1,331
effective source responses (complete generation and changed source hash), all
with a Docker result. The complement is 1,669 positions without an effective
response. This count follows the same fixed-grid complement rule.

| Grid positions | Effective responses | Pass | BE | TE | RE | No recorded effective response |
| ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| 3,000 | 1,331 | 329 | 168 | 834 | 0 | 1,669 |

The effective-response share is 1,331/3,000 (44.37%); the complement is
1,669/3,000 (55.63%). The Pass share is 329/3,000 (10.97%) per grid position
or 329/1,331 (24.72%) among Docker-tested responses. These rates do not
measure watermark detection or embedding success.

`caro_python_attempt_summary.csv` and
`caro_python_strength_band_summary.csv` report these totals by method and
strength band.

## Batch records and derived outputs

The 302 packaged batch JSON files contain `counts` aggregated from all
classified Docker-log points using the paper's outcome definitions. They also
contain `strength_grid_size=150` and `strength_grid_counts`, with the residual
recorded as `[NoEffectiveResponse]`. Each records the master-table SHA-256
digest. The 20 Caro/Python records additionally contain `be_subtype_counts`;
their `strength_grid_counts` cover 150 positive-strength positions. The selected log, classifier evidence,
and hash for each Docker point are listed in `classification_audit.csv`.

`paper_reproduction/tables/RQ1/applicability/` contains six CSV tables for
all 302 configurations and two Caro/Python fixed-grid CSV tables.
`paper_reproduction/figures/RQ1/applicability/` contains 18 method-by-language
PDF figures.

The following counts are conditional on recorded Docker evaluations only.

| Method | Docker logs | Pass | Pass / Docker logs |
| --- | ---: | ---: | ---: |
| CodeIP | 401 | 75 | 18.70% |
| EWD | 3,149 | 561 | 17.82% |
| STONE | 2,992 | 612 | 20.45% |
| SWEET | 984 | 204 | 20.73% |
| Waterfall | 915 | 173 | 18.91% |
| WLLM | 1,336 | 239 | 17.89% |

The fixed-grid method summaries are in
`paper_reproduction/tables/RQ1/applicability/summary_method.csv`.
