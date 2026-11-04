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

`07_strength_sweep/` contains 9,777 point rows, 300 log-derived batch summaries, and
9,777 selected per-point Docker execution logs as `evaluation.txt`, with a
path/hash manifest. Of the rows, 9,704 have a direct-log outcome (1,850
`Pass`, 5,128 `BE`, 2,570 `TE`, and 156 `RE`); 73 remain explicitly
`Excluded`. The logs include 1,331 Caro/Python points. The package includes
classification auditing, validation, statistics, and plotting scripts. Batch
outcome counts derive from the
paper-classified eligible point logs.

A separate Caro/Python ledger records all 3,000 positive-strength attempts.
Its end-to-end `BE` category includes 1,486 generation-incomplete states
without a Docker evaluation and 328 Docker build/configuration failures.
Another 674 states are `TE`, 329 are `Pass`, and 183 are unchanged or skipped.
The attempt-level summaries are in `07_strength_sweep/audit/`; normalized
status JSON and a hash manifest are in `07_strength_sweep/generation_status_json/`.
These counts have a different denominator from the Docker-log tables and
figures.

## Detectability

`08_detectability/` contains the four released execution logs and the final
per-strength AUROC, pooled AUROC, and FNR@5% FPR derivation. Its verification
checks 120 numeric table cells with zero mismatches.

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
contains selected per-point Docker logs but not the generated repository
snapshots at each strength. The detectability evidence contains aggregate logs
rather than per-sample detector-score CSVs. The Docker logs cannot be used as
detector scores. These boundaries are not filled with inferred data.
