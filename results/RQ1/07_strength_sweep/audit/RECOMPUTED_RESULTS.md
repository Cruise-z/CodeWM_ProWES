# RQ1 applicability recomputation

The analysis contains 9,513 selected Docker execution logs. Each selected log is available under
`point_logs_txt/` as `evaluation.txt`, with a SHA-256 entry in its manifest.
The same strength directories contain 9,513 generated repository snapshots;
`point_logs_txt/repository_manifest.csv` records 165,756 retained repository
files with SHA-256 hashes and byte counts. All 1,067 Docker-tested Caro/Python source
snapshots match the source hashes in `caro_python_strength_states.csv`.

## Docker-log outcome counts

| Cohort | Docker logs | Pass | BE | TE | RE | Pass / Docker logs |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| Other project/language combinations | 8,446 | 1,535 | 4,825 | 1,927 | 159 | 18.17% |
| Caro/Python | 1,067 | 313 | 155 | 599 | 0 | 29.33% |
| **All points** | **9,513** | **1,848** | **4,980** | **2,526** | **159** | **19.43%** |

The denominator is all 9,513 classified Docker logs. These percentages describe Docker outcomes, not
watermark detection or embedding success. A code change alone does not
establish detectable watermark embedding.

Caro/Python has 1,220 strength states: 20 zero-strength baselines and 1,200
positive-strength attempts. Among the positive strengths, 1,067 reached Docker
evaluation, 58 ended before a complete project was generated, and 75 were
unchanged or skipped. The latter 133 states have no Docker outcome. Their
per-strength records are in `caro_python_strength_states.csv`.

## Caro/Python all-attempt outcome counts

| Positive-strength attempts | Pass | BE: generation incomplete | BE: Docker build/configuration | TE | RE | Unchanged/skipped (`NotEvaluated`) |
| ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| 1,200 | 313 | 58 | 155 | 599 | 0 | 75 |

The all-attempt `BE` count is 213, comprising 58 generation-incomplete
attempts and 155 Docker build/configuration failures. A generation-incomplete
`BE` means generation ended before a complete project was available for
testing; it does not imply that Docker was invoked or that compilation failed.
The 75 `NotEvaluated` states have no test outcome. The observed Pass share is
313/1,200 (26.08%) across all positive-strength attempts, whereas 313/1,067
(29.33%) is conditional on Docker evaluation. Neither percentage measures
watermark detection or embedding success.

`caro_python_attempt_summary.csv` and
`caro_python_strength_band_summary.csv` report these totals by method and
strength band. The latter labels the 75 unchanged or skipped states
`Unchanged`. `caro_python_attempt_outcomes.pdf` plots the same
outcome distribution. `be_subtype` and `generation_evidence_json` in
`caro_python_strength_states.csv` link generation-incomplete records to the
normalized status evidence under `../point_logs_txt/caro/caro_python/`.

## Batch records and derived outputs

The 302 packaged batch JSON files contain `counts` aggregated from all classified
Docker-log points using the paper's outcome definitions. Each records the
master-table SHA-256 digest. The 20 Caro/Python records additionally contain
`attempt_counts` and `be_subtype_counts` from the 60 positive-strength states
per configuration. The selected log, classifier evidence, and hash for each
Docker point are listed in `classification_audit.csv`.

`paper_reproduction/tables/RQ1/applicability/` contains six recomputed CSV
tables from Docker-log points and two Caro/Python all-attempt CSV tables.
`paper_reproduction/figures/RQ1/applicability/` contains 18 Docker-log
method-by-language PDF figures and one Caro/Python all-attempt figure.

| Method | Evaluated | Pass | Point-pooled pass rate |
| --- | ---: | ---: | ---: |
| CodeIP | 396 | 75 | 18.94% |
| EWD | 3,115 | 559 | 17.95% |
| STONE | 2,830 | 600 | 21.20% |
| SWEET | 927 | 202 | 21.79% |
| Waterfall | 914 | 173 | 18.93% |
| WLLM | 1,331 | 239 | 17.96% |

Exact unrounded values and run-balanced summaries are in
`paper_reproduction/tables/RQ1/applicability/summary_method.csv`.

These figures and tables condition on a selected Docker log. The manuscript's
medium-project Table V, sensitivity tables, and cluster confidence intervals
use complete strength trajectories and different denominators. The 58
generation-incomplete Caro/Python states have no complete repository snapshot
from which to determine the adjacent-strength change indicator. The
all-attempt `BE` accounting does not establish whether code changed or whether
a watermark was embedded. Neither the log-conditional nor all-attempt rates
can be substituted into complete-trajectory quantities without redefining
them or obtaining the necessary trajectory evidence.
