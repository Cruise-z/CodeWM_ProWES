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
qualification is part of the final experimental protocol. Pre-final campaign
epochs, interrupted migrations, and recovery utilities are not included.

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

`08_detectability/` contains the four released aggregate logs and the final
per-strength AUROC, pooled AUROC, and FNR@5% FPR derivation. The recovered
original AUROC archive adds 1,900 per-sample scores across 19 complete
project-method groups, their original detector payloads and repository
snapshots, score-distribution plots, and paired-seed uncertainty intervals.
All 1,900 recovered scores agree with the corresponding payloads. Snake
Game/WLLM lacks its original score CSV and 30 snapshots; its remaining 70
payloads disagree with the old aggregate log, so its historical metrics and
the four-project WLLM macro-average cannot be fully verified from raw scores.
The archive does not contain RDSC per-strength scores or three-file Java
protocol tests.

## Reproduce and verify

From the repository root:

```bash
python3 tools/verify_rq1_evidence.py
./paper_reproduction/reproduce_rq1.sh
```

The expanded result trees are authoritative. Redundant source archives and
superseded calculation packages are intentionally omitted.

## Scope boundary

The baseline qualification chain is complete. The strength-sweep evidence
contains generated repository snapshots for all 9,513 Docker-evaluated
positive-strength points. It does not supply a complete repository-and-Docker
pair for every other strength state. Nineteen of 20 historical detectability
groups now have original per-sample scores and matching detector payloads; the
Snake Game/WLLM group and RDSC raw trajectories remain incomplete. The Docker logs
cannot be used as detector scores. These boundaries are not filled with
inferred data.
