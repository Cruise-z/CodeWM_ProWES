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
9,777 selected per-point Docker execution logs as `evaluation.txt`, packed with
their corresponding generated repositories into 302 parameter-named ZIP
archives with separate log and repository file/hash manifests. It also contains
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

The archived positive-strength snapshots are limited to complete generations
with an effective source change. A completed generation whose source hashes
match the previous completed output is not Docker-tested. Incomplete
generations have no Docker outcome. Where a batch stops
before the full grid, later strengths are unexecuted. The fixed-grid
complement combines these positions without assigning them a Docker outcome;
the archive does not contain a separate state record for every omitted position.

For Caro/Python, 20 configurations each have a fixed grid of 150 positive
strengths at `δ=0.1,0.2,…,15.0`. The 1,331 complete, changed responses
received Docker tests (329 `Pass`, 168 `BE`, 834 `TE`); 1,669 positions are
the complement without a recorded effective response under the grid calculation.
The fixed-grid summaries are in `07_strength_sweep/audit/`. Docker outcomes
remain conditional on the 1,331 actual tests.

## Detectability

`08_detectability/auroc_three_file.zip` contains the four-project,
five-method Java AUROC experiment. Each generation follows the three-file
protocol (`pom.xml`, `Main.java`, `MainTest.java`); detector scores cover the
two Java source files. The grid has 20 seeds per project and method and
strengths 0, 0.5, 1, 2, and 3: 2,000 planned states, of which 1,978 have
complete source generation and finite scores. The other 22 positive-strength
states are excluded from score-based metrics and retained in the coverage
record. The archive includes source and detector evidence, per-sample scores,
score distributions, per-strength and method-level statistics, and uncertainty
intervals. EWD negative controls use the same detector intensity as their
positive comparison. The independent `09_small_java_strength_sweep/` dataset
provides Docker outcomes and paired RDSC scores for 14 projects.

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

For this sweep, Docker-test eligibility in the reported evaluation requires
a complete generation with an effective Java source change. Completed
generations without such a change are treated as skipped points and do not
enter the point archives or Docker outcome counts.
Generations that did not finish the required three files likewise have no
Docker outcome. Strengths beyond an
adaptive batch stop were not generated. The stop rule counts 10 consecutive
adjacent strengths that either complete without an effective Java source
change or do not complete generation; a complete changed generation resets
the count. The 150-position denominator per batch includes all planned
positions, while the point archives substantiate only the retained complete,
changed, evaluated positions.

## Reproduce and verify

From the repository root:

```bash
python3 tools/verify_rq1_evidence.py
python3 results/RQ1/08_detectability/verify_auroc_three_file.py --verify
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
The `08_detectability/auroc_three_file.zip` archive has 400 scored
strength-0 controls, 1,578 scored positive-strength states, and 22 documented
incomplete positive-strength states. Its method-level AUROC averages four
strengths within each project and then averages the four projects equally.
The 14-project `09_small_java_strength_sweep/` tree contains its own three-file
Java inputs and paired detector scores for RDSC in 280 batch ZIP archives.
These are distinct samples and analysis cohorts.
