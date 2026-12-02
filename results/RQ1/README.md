# RQ1 final results

This directory exposes the released RQ1 result trees:

```text
results/RQ1/
├── 05_baseline_qualification/
├── 07_strength_sweep/
├── 08_detectability/
└── 09_small_java_strength_sweep/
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

`07_strength_sweep/` contains 9,777 point rows, 302 batch summaries, and
9,777 selected per-point Docker execution logs as `evaluation.txt`, with the
corresponding generated repositories grouped into 302 parameter-named ZIP
archives and separate log and repository file/hash manifests. It also contains
one `δ=0.0` generated repository per
configuration: 302 repositories and 5,240 files with their own index and
file-hash manifest. The batch runner skips Docker when a completed generated
source snapshot matches the previous completed snapshot. The fixed 150-point
positive-strength grid across 302 configurations contains 45,300 positions:
9,777 have a recorded complete, changed source response and Docker outcome;
35,523 have no recorded effective response. All point rows have a direct-log outcome (1,864
`Pass`, 4,993 `BE`, 2,761 `TE`, and 159 `RE`). The logs include 1,331 Caro/Python points. The package includes
classification auditing, validation, statistics, and plotting scripts. Docker
outcome counts derive from classifiable point logs under the paper's stage rules.

For Caro/Python, 20 configurations each have a fixed grid of 150 positive
strengths at `δ=0.1,0.2,…,15.0`. The 1,331 complete, changed responses
received Docker tests (329 `Pass`, 168 `BE`, 834 `TE`); 1,669 positions are
the complement without a recorded effective response under the grid calculation.
The fixed-grid summaries are in `07_strength_sweep/audit/`. Docker outcomes
remain conditional on the 1,331 actual tests.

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
macro AUROC is 0.761875. This older archive does not contain RDSC
per-strength scores or three-file Java protocol tests. The independent
`09_small_java_strength_sweep/` dataset has its own paired detector scores
and three-file Java evidence.

## Small Java strength sweep

`09_small_java_strength_sweep/` is an independent three-file Java dataset for
14 projects and 280 method-parameter batches. It contains one qualified
strength-0.0 baseline per batch and 9,702 complete positive-strength
repositories whose Java source changed from the preceding complete generation
in the same batch. Each batch is a parameter-named ZIP archive; its members
retain the project, method parameters, RNG seed, and strength paths. Batch and point manifests index source hashes,
per-file detector records, Docker stage evidence, and the final stage-based
classification. Outcomes that cannot be established from the available stage
evidence remain `unclassified`. Its `final_architectures/` directory contains
the 14 selected architecture inputs and the corresponding qualified
Docker-Pass baselines with an independently verifiable seed index. Paired
per-file strength-0.0 scores and original detector sidecars, together with the
positive-strength score records in the batch ZIPs, allow RDSC to be recomputed
for this independent Java dataset. Coverage and exclusions are recorded in
`derived/rdsc_coverage.json`.

## Reproduce and verify

From the repository root:

```bash
python3 tools/verify_rq1_evidence.py
python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute.py --verify
python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute_rdsc.py
python3 results/RQ1/09_small_java_strength_sweep/final_architectures/verify.py
./paper_reproduction/reproduce_rq1.sh
```

The result trees contain the released evidence and calculations.

## Scope boundary

The baseline qualification chain is complete. The strength-sweep evidence
contains generated repository snapshots in 302 batch ZIP archives for all
9,777 Docker-evaluated positive-strength points and all 302 strength-0.0
configurations. The
Caro/Python fixed-grid summaries count 1,331 effective responses over 3,000
positive-strength positions.
The `08_detectability/` archive has a unified 2,000-row score ledger and
matching source evidence, including the extracted strength snapshots and 100
Snake Game/WLLM point records. RDSC raw trajectories remain absent from that
older archive. The Docker logs cannot be used as detector scores. The
independent `09_small_java_strength_sweep/` tree contains three-file Java
inputs and detector scores for its own RDSC in 280 batch ZIP archives.
