# ProWES Artifact

This repository is the reviewer-facing artifact for *Beyond Snippets: A
Project-Structured Empirical Study of Watermarking for LLM-Generated Code*.
It is organized around the paper's research questions and provides the
following evidence chain where the underlying inputs are released:

```text
input/configuration -> intermediate artifact -> raw observation
                    -> statistical script -> paper table/figure
```

## Quick start

```bash
# Check the released RQ1 bundles and the formal RQ2 evidence.
python tools/verify_release_layout.py
python tools/verify_rq1_evidence.py
python results/RQ1/08_detectability/verify_auroc_three_file.py --verify
python results/RQ1/09_small_java_strength_sweep/scripts/recompute.py --verify
python results/RQ1/09_small_java_strength_sweep/final_architectures/verify.py
python tools/verify_rq2_evidence.py

# Regenerate all supported paper outputs, including Table X from raw timings.
./paper_reproduction/reproduce_all.sh

# Confirm reviewer-facing first-party source and documentation are English.
python tools/check_release_language.py

# Or run one RQ independently.
./paper_reproduction/reproduce_rq1.sh
./paper_reproduction/reproduce_rq2.sh
./paper_reproduction/reproduce_rq3.sh

# Verify every released payload against SHA256SUMS.txt.
python tools/artifact_manifest.py --verify
```

The reproduction steps do not call an LLM or retrain a model. They rebuild
paper outputs from released observations and statistical summaries. Full RQ2
experiment reproduction commands are documented in `RQ2/source/README.md`.

## Layout

| Path | Purpose |
|---|---|
| `00_common/` | Environment, hardware, revisions, upstream repositories, and disclosure of known gaps. |
| `RQ1/` | Logits-bias implementation, task specifications, 42 Stage-0 prompts, 480 accepted-run Stage-1 prompts/contexts, serialized architecture checkpoints, initial repositories, and evaluator. |
| `RQ2/` | Fresh-training, rule attack, MBXP, LLM+RAG, detector, and statistics source code. |
| `RQ3/` | Non-intrusive paired WM-OFF timing, standalone final-text extraction, semantic end-to-end timing, raw/token ledgers, training logs, normalization, and Table X reproduction. |
| `results/RQ1/` | Baseline qualification, medium-size applicability, four-project three-file Java AUROC, and the independent 14-project Java strength sweep. |
| `results/RQ2/` | Formal RQ2 datasets/splits, checkpoints, logs, raw attacks, predictions, MBXP executions, LLM manifests/responses, statistics, tables, and figures. |
| `paper_reproduction/` | Reviewer entry points and final outputs, partitioned as `tables/{RQ1,RQ2,RQ3}` and `figures/{RQ1,RQ2,RQ3}`. |
| `ARTIFACT_MANIFEST.csv/json` | Machine-readable file-to-RQ/evidence map. |
| `SHA256SUMS.txt` | Integrity digests for the released payload. |

This release contains the frozen experiment implementation, retained
observations, and released paper outputs. Failed trials that belong to a
paper-defined selection protocol, such as RQ1 baseline qualification, remain
part of the final evidence.

`ARTIFACT_COMPLETENESS.md` indexes the included evidence and reproduction
entry points.

## Scope and important boundaries

- RQ1 contains all 88 formal baseline attempts, 42 accepted repository
  snapshots, 42 verified replays, and 9,777 generated repositories whose source
  snapshots changed under the batch runner's language-specific hash comparison
  and were then Docker-tested. Their 9,777 classifiable Docker logs and generated
  repository snapshots (grouped together in 302 batch ZIP archives), and point-level
  applicability rows are released with 302 strength-0.0 generated repositories
  in the same evidence directory.
  RQ1 also contains 302 batch summaries for the fixed strength grid. The
  applicability outputs include eight tables and 18 figures: six tables and
  18 figures for the 302-configuration strength grid, plus two fixed-grid
  tables for Caro/Python. Each configuration uses 150 positive-strength
  positions. Of the 45,300 positions, 9,777 have a recorded complete, changed
  source response and a Docker-log-supported outcome; 35,523 are the
  complementary positions without a recorded effective response. Only actual
  Docker logs receive `Pass`, `BE`, `TE`, or `RE` labels. For Caro/Python, the
  corresponding counts are 3,000 grid positions, 1,331 effective responses,
  and 1,669 positions without a recorded effective response.
  Completed generations with no effective source change skip Docker testing.
  Incomplete generations and strengths not executed have
  no observed Docker outcome.
  These cases are counted only as positions without a recorded effective
  response, not as observed `Pass`, `BE`, `TE`, or `RE` outcomes.
- The AUROC evidence in `results/RQ1/08_detectability/auroc_three_file.zip`
  covers four Java projects, five watermark methods, 20 paired seeds, and five
  strengths (2,000 planned states). All 400 strength-0 controls and 1,578 of
  1,600 positive-strength states have complete source generation and two
  scored Java files; the other 22 positive states are recorded as incomplete
  and excluded from score-based metrics. EWD strength-0 controls are rescored
  using the same detector intensity as their positive comparison. The archive
  contains per-sample scores, project-and-strength metrics, method summaries,
  uncertainty intervals, and the inputs needed to verify those outputs.
  The appendix-ready score distributions are in
  `paper_reproduction/figures/RQ1/detectability/` as a five-page PDF and five
  method-specific one-page PDFs.
  Docker execution logs are not detector scores.
- The independent `results/RQ1/09_small_java_strength_sweep/` dataset covers
  14 Java projects and 280 method-parameter batches. It contains 280
  strength-0.0 baselines and 9,702 complete, changed-source positive-strength
  repository snapshots, grouped into 280 batch ZIP archives, under the
  three-file Java protocol (`pom.xml`, `Main.java`, and `MainTest.java`). Each
  retained point is indexed by project,
  method parameters, RNG seed, and strength, with per-file detector records,
  Docker stage evidence, and a final stage-based outcome. The 9,702 point
  outcomes are 2,202 Pass, 4,642 BE, 2,854 TE, and 4 RE.
  `final_architectures/` supplies replay inputs for the 14 selected
  architectures, qualified seeds, and their saved Docker-Pass baseline records.
  Batch, point, and architecture indexes support independent hash verification.
  A batch stops after 10 consecutive adjacent strengths that either complete
  without an effective Java source change or fail to complete generation;
  a complete changed generation resets this count. Later planned strengths
  were not run. Only complete changed outputs enter the released
  positive-strength snapshots and reported Docker outcome counts; unchanged
  and incomplete outputs are excluded from those counts.
  The released detector evidence pairs 265 zero-strength continuous-score
  baselines with 9,138 changed-source positive-strength points. One EWD
  baseline and its 32 positive-strength points have no usable detector score;
  they are counted as exclusions in the RDSC calculation. The original RDSC
  and a separately labeled denominator-stability analysis are both available.
- The RQ1 radar figure at `paper_reproduction/figures/RQ1/radar.pdf` combines
  the method-q25 denominator-stability RDSC and applicability values from the
  14-project Java sweep with repository-mean AUROC from the separate
  four-project detection cohort.
  Its raw and normalized plot values are in
  `paper_reproduction/tables/RQ1/radar_data.csv`; the plotting source is
  `paper_reproduction/plot_rq1_radar.py`.
- Medium-size project-cluster 95% intervals for the five game tasks per
  language are in `paper_reproduction/tables/RQ1/applicability/bootstrap_ci.csv`;
  `paper_reproduction/reproduce_rq1_medium_bootstrap.py` recomputes them.
- RQ2 contains the paper's formal fresh-checkpoint, rule-based, MBXP,
  and 1,000-request LLM+RAG analyses. The supplied CSN training corpora were
  not present in the release workspace; stable test observations and cohort
  UIDs are present, while the original CSN train/validation downloads must be
  obtained as documented by SrcMarker.
- API credentials are deliberately excluded. Formal LLM rows retain request
  parameters, per-sample seeds, response identifiers, returned model snapshot,
  token usage, retrieved rules, prompt digest, raw response-derived source,
  and validity status.
- Chinese text is absent from reviewer-facing first-party scripts and
  documentation checked by `tools/check_release_language.py`. Immutable raw
  observations, generated Stage-0 artifacts, and frozen third-party/upstream
  snapshots remain byte-faithful and may contain multilingual text; see
  `00_common/LANGUAGE_AUDIT.md`.

## Large files

Eight `models_best.pt` files are tracked with Git LFS. Together they are about
4.3 GB and are the exact checkpoints used for final RQ2 detection. Medium-size
RQ1 point evaluation logs and repository snapshots are stored together in
302 batch ZIP archives. The global artifact manifest and SHA-256 ledger also use
Git LFS because they index the released package. The three-file AUROC
archive (`results/RQ1/08_detectability/auroc_three_file.zip`) also uses Git
LFS. Reviewers can read the released tables without downloading
these objects. Verifying AUROC from per-sample evidence requires the AUROC
archive; complete integrity verification, checkpoint inspection, and detector
execution require the relevant LFS objects. Complete medium-size point-log
inspection requires the corresponding batch ZIP archives.

## Source revisions

The RQ1 source snapshot comes from `CodeWM_ProWES_Logits` commit
`1d4f0cbad7fb76a31684b615dfe4f880ca7ee176`. The RQ2 source comes from the
`RQ2_Final_Codex_Release` bundle dated 2026-09-16. Further provenance is in
`00_common/upstream_commits/METHODS.md`.
