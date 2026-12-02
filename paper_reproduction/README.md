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

- `reproduce_rq1.sh` verifies the 88/42/42 baseline ledger, regenerates the
  medium-size applicability and archived detectability outputs, and checks the
  independent three-file small Java sweep against its per-point source and
  Docker evidence. Its small Java batch and method summaries are placed under
  `tables/RQ1/small_java/`.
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

The RQ1 applicability analyses use the fixed positive-strength grid:
302 configurations × 150 positions. A recorded effective response requires a
complete, changed source snapshot and a classified Docker log; 9,777 positions
meet that rule. The complement contains 35,523 positions without a recorded
effective response. The Docker outcomes are classified from the 9,777 logs.
The RQ1 applicability output has eight tables and 18 figures: six tables and
18 figures across all configurations, plus two fixed-grid tables for the
20 Caro/Python configurations. Each output states its denominator.
The 18 method-by-language scatter figures show every recorded Docker outcome
through the group's highest effective strength. Their vertical spacing is
based on the observed count in each one-unit strength interval; the full-grid
counts remain in the tables.

The independent small Java sweep has 14 qualified baselines, 280 batches, and
9,702 complete positive-strength repository snapshots whose Java source
changed in the batch sequence. From the repository root, its point outcomes
and summaries can also be rebuilt directly with
`python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute.py --verify`.
