# RQ1 final results

This directory exposes one final result tree for each released RQ1 stage:

```text
results/RQ1/
├── 05_baseline_qualification/
├── 07_strength_sweep/
└── 08_detectability/
```

## Baseline qualification

`05_baseline_qualification/` closes the released baseline path:

```text
42 architecture checkpoints
  -> 88 formal generation attempts and evaluator logs
  -> 42 accepted seeds and repository snapshots
  -> 42 same-seed replays
  -> canonical repository hashes and final campaign audit
```

The failed attempts among the 88 rows are retained because baseline
qualification is part of the experimental protocol.

## Strength sweep

`07_strength_sweep/` contains 9,513 point rows, 302 log-derived batch summaries, and
9,513 selected per-point Docker execution logs as `evaluation.txt`, each
beside its generated repository snapshot, with separate log and repository
file/hash manifests. All rows have a direct-log outcome (1,848
`Pass`, 4,980 `BE`, 2,526 `TE`, and 159 `RE`). The logs include 1,067 Caro/Python points. The package includes
classification auditing, validation, statistics, and plotting scripts. Batch
outcome counts derive from all classifiable point logs under the paper's stage rules.

A separate Caro/Python ledger records all 1,200 positive-strength attempts
at `δ=0.1,0.2,…,6.0`. Its end-to-end `BE` category includes 58
generation-incomplete states without a Docker evaluation and 155 Docker
build/configuration failures. Another 599 states are `TE`, 313 are `Pass`,
and 75 are unchanged or skipped.
The attempt-level summaries are in `07_strength_sweep/audit/`; normalized
status JSON and a hash manifest are in `07_strength_sweep/point_logs_txt/`.
These counts have a different denominator from the Docker-log tables and
figures.

## Detectability

`08_detectability/` contains four aggregate logs and the final
per-strength AUROC, pooled AUROC, and FNR@5% FPR derivation. Its shared
`derived/per_sample_scores.csv` contains 2,000 finite scores across all 20
project-method groups, with source and detector hashes. The supplied ZIP's
11,869 files are extracted under `auroc/strength_snapshots/`; the 100
Snake Game/WLLM score records are under `auroc/runs/`.
For Snake Game/WLLM,
99 sources generated fully, while one scored source reached the token limit.
Its pooled AUROC is 0.826875 and FNR5 is 0.425. The four-project WLLM
macro AUROC is 0.761875. The archive does not contain RDSC
per-strength scores or three-file Java protocol tests.

## Reproduce and verify

From the repository root:

```bash
python3 tools/verify_rq1_evidence.py
./paper_reproduction/reproduce_rq1.sh
```

The result trees contain the released evidence and calculations.

## Scope boundary

The baseline qualification chain is complete. The strength-sweep evidence
contains generated repository snapshots for all 9,513 Docker-evaluated
positive-strength points. It does not supply a complete repository-and-Docker
pair for every other strength state. Detectability has a unified 2,000-row
score ledger and matching source evidence, including the extracted strength
snapshots and 100 Snake Game/WLLM point records. RDSC raw trajectories remain absent.
The Docker logs cannot be used as detector scores. These boundaries are not
filled with inferred data.
