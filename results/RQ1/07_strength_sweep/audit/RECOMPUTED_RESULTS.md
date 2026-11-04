# RQ1 applicability recomputation

The analysis contains 9,513 selected Docker execution logs. Each selected log is available under
`point_logs_txt/` as `evaluation.txt`, with a SHA-256 entry in its manifest.

## Docker-log outcome counts

| Cohort | Selected logs | Evaluated | Pass | BE | TE | RE | Excluded | Pass / evaluated |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| Other project/language combinations | 8,446 | 8,373 | 1,521 | 4,800 | 1,896 | 156 | 73 | 18.17% |
| Caro/Python | 1,067 | 1,067 | 313 | 155 | 599 | 0 | 0 | 29.33% |
| **All points** | **9,513** | **9,440** | **1,834** | **4,955** | **2,495** | **156** | **73** | **19.43%** |

The denominator is the 9,440 eligible points with Docker outcomes. The 73
excluded points retain their logs and direct classifications but are outside
the analysis denominator. These percentages describe Docker outcomes, not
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
normalized status evidence under `../generation_status_json/`.

## Batch records and derived outputs

The 300 packaged batch JSON files contain `counts` aggregated from eligible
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
| EWD | 3,109 | 559 | 17.98% |
| STONE | 2,797 | 599 | 21.42% |
| SWEET | 916 | 202 | 22.05% |
| Waterfall | 913 | 173 | 18.95% |
| WLLM | 1,309 | 226 | 17.27% |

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
