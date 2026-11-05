# RQ1 applicability recomputation

The analysis contains 9,777 Docker execution logs. Each log is available under
`per_strength_evidence/` as `evaluation.txt`, with a SHA-256 entry in its manifest.
The same strength directories contain 9,777 generated repository snapshots;
`per_strength_evidence/repository_manifest.csv` records 171,036 retained repository
files with SHA-256 hashes and byte counts. All 1,331 Docker-tested Caro/Python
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

Caro/Python has 3,020 strength states: 20 zero-strength baselines and 3,000
positive-strength attempts (`δ=0.1,…,15.0`). Among the positive strengths,
1,331 reached Docker evaluation, 1,486 ended before a complete project was
generated, and 183 were unchanged or skipped. The latter 1,669 states have no
Docker outcome. Their per-strength records are in
`caro_python_strength_states.csv`.

## Caro/Python all-attempt outcome counts

| Positive-strength attempts | Pass | BE: generation incomplete | BE: Docker build/configuration | TE | RE | Unchanged/skipped (`NotEvaluated`) |
| ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| 3,000 | 329 | 1,486 | 168 | 834 | 0 | 183 |

The all-attempt `BE` count is 1,654, comprising 1,486 generation-incomplete
attempts and 168 Docker build/configuration failures. A generation-incomplete
`BE` means generation ended before a complete project was available for
testing; it does not imply that Docker was invoked or that compilation failed.
The 183 `NotEvaluated` states have no test outcome. The observed Pass share is
329/3,000 (10.97%) across all positive-strength attempts, whereas 329/1,331
(24.72%) is conditional on Docker evaluation. Neither percentage measures
watermark detection or embedding success.

`caro_python_attempt_summary.csv` and
`caro_python_strength_band_summary.csv` report these totals by method and
strength band. The latter labels the 183 unchanged or skipped states
`Unchanged`. `caro_python_attempt_outcomes.pdf` plots the same outcome
distribution. `be_subtype` and `generation_evidence_json` in
`caro_python_strength_states.csv` link generation-incomplete records to the
normalized status evidence under `../per_strength_evidence/caro/caro_python/`.

## Batch records and derived outputs

The 302 packaged batch JSON files contain `counts` aggregated from all
classified Docker-log points using the paper's outcome definitions. Each
records the master-table SHA-256 digest. The 20 Caro/Python records
additionally contain `attempt_counts` and `be_subtype_counts` from the 150
positive-strength states per configuration. The selected log, classifier
evidence, and hash for each Docker point are listed in
`classification_audit.csv`.

`paper_reproduction/tables/RQ1/applicability/` contains six CSV tables from
Docker-log points and two Caro/Python all-attempt CSV tables.
`paper_reproduction/figures/RQ1/applicability/` contains 18 Docker-log
method-by-language PDF figures and one Caro/Python all-attempt figure.

| Method | Evaluated | Pass | Point-pooled pass rate |
| --- | ---: | ---: | ---: |
| CodeIP | 401 | 75 | 18.70% |
| EWD | 3,149 | 561 | 17.82% |
| STONE | 2,992 | 612 | 20.45% |
| SWEET | 984 | 204 | 20.73% |
| Waterfall | 915 | 173 | 18.91% |
| WLLM | 1,336 | 239 | 17.89% |

Exact unrounded values and run-balanced summaries are in
`paper_reproduction/tables/RQ1/applicability/summary_method.csv`.
