# Paper reproduction

This directory contains the final paper-output entry points. Each output type
is partitioned by research question:

```text
paper_reproduction/
├── figures/
│   ├── RQ1/
│   ├── RQ2/
│   └── RQ3/
└── tables/
    ├── RQ1/
    ├── RQ2/
    └── RQ3/
```

- `reproduce_rq1.sh` verifies the 88/42/42 baseline ledger and regenerates the
  final applicability and detectability outputs under `tables/RQ1/` and
  `figures/RQ1/`.
- `reproduce_rq2.sh` verifies the formal per-sample evidence and regenerates
  the final robustness tables and figures under `tables/RQ2/` and
  `figures/RQ2/`.
- `reproduce_rq3.sh` verifies the released timing records and regenerates
  Table X under `tables/RQ3/`. RQ3 has no paper figure, which is recorded in
  `figures/RQ3/README.md`.
- `reproduce_all.sh` runs all three final reproduction stages.

All committed files in these output directories are generated from the final
released observations.

The RQ1 detectability table covers 20 project-method groups. The shared
`../results/RQ1/08_detectability/derived/per_sample_scores.csv` contains all
2,000 scored states, with links to extracted strength snapshots or point-run
source and detector files. For Snake Game/WLLM, 99 source generations
completed and one scored source reached the output token limit. The score-only
rule includes that score in the table; the sensitivity analysis reports the
estimate after excluding it.

The RQ1 applicability tables and figures use all 9,777 points with
selected Docker execution logs, classified by the paper's outcome rules.
Caro/Python all-attempt summaries use a separate denominator of 3,000
positive-strength attempts. The RQ1 applicability output therefore has eight
tables and 19 figures in total: six tables and 18 figures for Docker-log
points, and two tables and one figure for Caro/Python all-attempt outcomes.
The all-attempt results classify 1,486 generation-incomplete attempts as an
end-to-end pre-test `BE` subtype without assigning a Docker outcome; see
`../results/RQ1/07_strength_sweep/README.md` for the denominator and outcome
definitions.
The Docker-log and all-attempt outputs use the denominators specified in their
tables.
