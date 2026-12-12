# Paper reproduction

This directory contains entry points for the released paper outputs. Each output type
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
  medium-size applicability outputs, and checks the
  independent three-file small Java sweep against its per-point source,
  Docker evidence, and paired detector scores. It also rebuilds the
  source-derived Java dataset statistics (Table II), current small Java
  outcomes (Table IV), current medium-size outcomes (Table V), and original
  and separately labeled stabilized RDSC analyses for Table VI. The small
  Java tables are under `tables/RQ1/small_java/`. The four-project Java AUROC
  result and its per-sample evidence are packaged separately in
  `../results/RQ1/08_detectability/auroc_three_file.zip`.
- `reproduce_rq2.sh` verifies the formal per-sample evidence and regenerates
  the final robustness tables and figures under `tables/RQ2/` and
  `figures/RQ2/`. It independently recalculates the eight Table IX LLM+RAG
  metric cells from the released per-sample records and recomputes the main-text weighted channel table
  (`rq2_table_viii.csv` and `.tex`) directly from the rule-attack and MBXP
  per-sample records.
- `reproduce_rq3.sh` verifies the released timing records and regenerates
  Table X under `tables/RQ3/`. RQ3 has no paper figure, which is recorded in
  `figures/RQ3/README.md`.
- `reproduce_all.sh` runs all three final reproduction stages.

The RQ1 radar plot is `figures/RQ1/radar.pdf`. Its source is
`plot_rq1_radar.py`, and its plotted raw and normalized values are in
`tables/RQ1/radar_data.csv`. The first four axes use the 14-project small Java
Table VI (`S_delta_pct`, `EEI_upper - EEI_lower`, `EAR_pct`, and
`RDSC_stable_q25_pct`). The RDSC axis uses the method-q25 denominator-stability
estimate and the `[0,1500]%` plotting range. The AUROC axis uses the separate
four-project `repository_mean` rows of
`tables/RQ1/detectability/method_summary.csv`.
CodeIP has no continuous RDSC or AUROC value. Each available value is mapped
linearly to `[0,1]` using the bounds in `plot_rq1_radar.py`; the plotted CSV
is regenerated and compared by `reproduce_rq1.sh` without a font dependency.
To redraw the PDF, install Matplotlib, NumPy, and fontTools, then provide a
complete Times New Roman Bold font file:

```bash
SOURCE_DATE_EPOCH=1789538134 python3 paper_reproduction/plot_rq1_radar.py \
  --font-file /path/to/Timesbd.TTF \
  --output paper_reproduction/figures/RQ1/radar.pdf
```

The distributed PDF embeds its Times New Roman Bold glyphs. The font file is
not part of the artifact. The Bold font used for this PDF has SHA-256
`4357b63cef20c01661a53c5dae70ffd20cb4765503aaed6d38b17a57c5a90bff`.

The committed numerical tables and figures in these output directories are
generated from released observations and summary inputs.

Table II file and line counts come from the selected Java repositories; Java
method counts use Universal Ctags JSON output. The recorded evaluation
environment includes Universal Ctags 5.9.0 under
`00_common/environment/preflight.json`.

The AUROC package covers 20 project-method groups (four Java projects and
five methods), 20 paired seeds, and generation strengths 0, 0.5, 1, 2, and 3.
Of 2,000 planned states, 1,978 have complete generation and detector scores;
the other 22 positive-strength states are recorded as incomplete. The main
AUROC averages four strength-specific comparisons within each project and
then averages the four projects equally. For EWD, each strength-0 control is
rescored with the detector intensity used for its positive comparison.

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
changed in the batch sequence. The snapshots and point evidence are grouped
into 280 parameter-named ZIP archives; the reproduction script verifies and
extracts them in temporary storage. From the repository root, its point outcomes
and summaries can also be rebuilt directly with
`python3 results/RQ1/09_small_java_strength_sweep/scripts/recompute.py --verify`.
The paired continuous detector scores are independently verified by
`scripts/recompute_rdsc.py`. `scripts/recompute_rdsc_stability.py` reports the
original RDSC beside a separately named denominator-stability analysis,
including method-specific baseline-only thresholds, score coverage, and
project-cluster intervals. It also reports a threshold-only sensitivity with
denominator `max(|s0|, τ)`, distinct from the file-scale normalization
`max(a0, τ)`; `rdsc_abs_s0_floor_sensitivity.csv` reports the strict variant
for baseline-only `τ` at the 5th, 10th, 25th, and 50th percentiles of `a0`.
The Table VI RDSC input comes from the independent 14-project Java sweep.
The AUROC package uses a separate four-project generation cohort; its values
should be identified as such when reported alongside that table.
