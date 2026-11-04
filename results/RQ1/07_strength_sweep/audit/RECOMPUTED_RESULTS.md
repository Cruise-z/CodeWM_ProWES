# RQ1 applicability recomputation

The point table contains 9,777 selected execution logs, including 1,331
Docker-tested Caro/Python positive-strength points. Every selected log is
available under
`point_logs_txt/` as `evaluation.txt`, with a SHA-256 entry in
`point_logs_txt/manifest.csv`.

## Docker-log outcome counts

| Cohort | Selected logs | Evaluated | Pass | BE | TE | RE | Excluded | Pass / evaluated |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| Other project/language combinations | 8,446 | 8,373 | 1,521 | 4,800 | 1,896 | 156 | 73 | 18.17% |
| Caro/Python | 1,331 | 1,331 | 329 | 328 | 674 | 0 | 0 | 24.72% |
| **All points** | **9,777** | **9,704** | **1,850** | **5,128** | **2,570** | **156** | **73** | **19.06%** |

The denominator is the 9,704 eligible points with Docker outcomes. The 73
excluded points retain their logs and direct classifications but are outside
the analysis denominator. The percentages describe Docker outcome rates,
not watermark detection or embedding success. A code change alone does not
establish detectable watermark embedding.

Caro/Python has 3,020 strength states: 20 zero-strength baselines and
3,000 positive-strength attempts. Among positive-strength attempts, 1,331
reached Docker evaluation, 1,486 ended before a complete project was
generated, and 183 were unchanged or skipped. The latter 1,669 have no Docker
outcome. Their per-strength records are in `caro_python_strength_states.csv`.

## Caro/Python all-attempt outcome counts

| Positive-strength attempts | Pass | BE: generation incomplete | BE: Docker build/configuration | TE | RE | Unchanged/skipped (`NotEvaluated`) |
| ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| 3,000 | 329 | 1,486 | 328 | 674 | 0 | 183 |

The all-attempt `BE` count is 1,814, comprising 1,486 generation-incomplete
attempts and 328 Docker build/configuration failures. A generation-incomplete
`BE` means generation ended before the required complete project was available
for testing; it does not imply that Docker was invoked or that compilation
failed. The 183 `NotEvaluated` states have no assigned test outcome. Thus the
observed Pass share is 329/3,000 (10.97%) across all positive-strength
attempts, whereas 329/1,331 (24.72%) is conditional on Docker evaluation.
Neither percentage measures watermark detection or embedding success.

`caro_python_attempt_summary.csv` and
`caro_python_strength_band_summary.csv` report these all-attempt totals and
their strength-band breakdown; they label the 183 unchanged or skipped
states `Unchanged`. `caro_python_attempt_outcomes.pdf` plots the same outcome
distribution. The `be_subtype` and
`generation_evidence_json` columns in `caro_python_strength_states.csv` link
generation-incomplete records to normalized status evidence in
`../generation_status_json/`. Its manifest records packaged size and SHA-256
as well as the SHA-256 of the source status file.

## Batch records and derived outputs

The 300 packaged batch JSON files contain `counts` aggregated from eligible
Docker-log points using the paper's outcome definitions. Each records the
master-table SHA-256 digest. The 20 Caro/Python records additionally contain
`attempt_counts` and `be_subtype_counts` from the separate all-attempt ledger.
The selected log,
classifier evidence, and log hash for each Docker point are listed in
`classification_audit.csv`.

`paper_reproduction/tables/RQ1/applicability/` contains six recomputed CSV
tables from Docker-log points and two Caro/Python all-attempt CSV tables;
`paper_reproduction/figures/RQ1/applicability/` contains 18 Docker-log
method-by-language PDF figures and one Caro/Python all-attempt figure. The
Docker-log method-level outcome table is:

| Method | Evaluated | Pass | Point-pooled pass rate |
| --- | ---: | ---: | ---: |
| CodeIP | 401 | 75 | 18.70% |
| EWD | 3,143 | 561 | 17.85% |
| STONE | 2,959 | 611 | 20.65% |
| SWEET | 973 | 204 | 20.97% |
| Waterfall | 914 | 173 | 18.93% |
| WLLM | 1,314 | 226 | 17.20% |

For exact unrounded values and run-balanced results, use
`paper_reproduction/tables/RQ1/applicability/summary_method.csv`.

These figures and tables condition on a selected Docker log. The manuscript's
medium-project Table V, sensitivity tables, and cluster confidence intervals
use complete strength trajectories and different denominators. The 1,486
generation-incomplete Caro/Python attempts have no complete repository
snapshot from which to determine the adjacent-strength change indicator. The
all-attempt `BE` accounting does not establish whether code changed at these
strengths or whether a watermark was embedded. Neither the log-conditional
rates nor the all-attempt rates can be substituted into the manuscript's
complete-trajectory quantities without redefining them or obtaining the
missing trajectory evidence.
