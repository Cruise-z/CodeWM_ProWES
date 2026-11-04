# ProWES Artifact

This repository is the reviewer-facing artifact for *Beyond Snippets: A
Project-Structured Empirical Study of Watermarking for LLM-Generated Code*.
It is organized around the paper's research questions and preserves the
evidence chain

```text
input/configuration -> intermediate artifact -> raw observation
                    -> statistical script -> paper table/figure
```

## Quick start

```bash
# Check the released RQ1 bundles and the formal RQ2 evidence.
python tools/verify_release_layout.py
python tools/verify_rq1_evidence.py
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
experiment-rerun commands are documented in `RQ2/source/README.md`.

## Layout

| Path | Purpose |
|---|---|
| `00_common/` | Environment, hardware, revisions, upstream repositories, and disclosure of known gaps. |
| `RQ1/` | Latest logits-bias implementation, task specifications, 42 Stage-0 prompts, 480 accepted-run Stage-1 prompts/contexts, serialized architecture checkpoints, initial repositories, and evaluator. |
| `RQ2/` | Fresh-training, rule attack, MBXP, LLM+RAG, detector, and statistics source code. |
| `RQ3/` | Non-intrusive paired WM-OFF timing, standalone final-text extraction, semantic end-to-end timing, raw/token ledgers, training logs, normalization, and Table X reproduction. |
| `results/RQ1/` | Complete baseline qualification evidence plus expanded applicability and detectability evidence. |
| `results/RQ2/` | Formal RQ2 datasets/splits, checkpoints, logs, raw attacks, predictions, MBXP executions, LLM manifests/responses, statistics, tables, and figures. |
| `paper_reproduction/` | Reviewer entry points and final outputs, partitioned as `tables/{RQ1,RQ2,RQ3}` and `figures/{RQ1,RQ2,RQ3}`. |
| `ARTIFACT_MANIFEST.csv/json` | Machine-readable file-to-RQ/evidence map. |
| `SHA256SUMS.txt` | Integrity digests for the released payload. |

This release contains only the final experiment implementation, authoritative
observations, and current paper outputs. Failed trials that belong to a
paper-defined selection protocol, such as RQ1 baseline qualification, remain
part of the final evidence.

See `ARTIFACT_COMPLETENESS.md` before release. It distinguishes present
evidence from material that was not found in the supplied workspaces. No
missing observation was synthesized.

## Scope and important boundaries

- RQ1 contains all 88 formal baseline attempts, 42 accepted repository
  snapshots, 42 verified replays, 9,513 point-level applicability rows, 9,513
  selected per-point Docker evaluation logs and their generated repository
  snapshots in a shared per-point directory, 302 log-derived batch summaries, four
  aggregate detectability logs, and 19 recovered complete AUROC score groups
  with their original detector payloads and repository snapshots. The
  applicability outputs include eight tables and 19 figures: six tables and
  18 figures from Docker-log points, plus two all-attempt tables and one figure
  for Caro/Python. All 9,513 applicability rows have a directly classified
  Docker-log outcome and enter the Docker-log analysis denominator. The separate Caro/Python ledger
  accounts for 1,200 positive-strength attempts: 58
  generation-incomplete `BE`, 155 Docker build/configuration `BE`, 599 `TE`,
  313 `Pass`, and 75 unchanged or skipped states without an evaluated outcome. The 58
  generation-incomplete states have normalized status evidence in the same
  point directory but no Docker evaluation log or complete repository snapshot.
  The historical detectability table is independently verifiable from recovered
  per-sample scores for 19 of its 20 project-method groups. The original
  Snake Game/WLLM score CSV and 30 point snapshots are missing, and its
  remaining 70 detector payloads disagree with the historical aggregate log;
  RDSC high-resolution scores are also absent from this archive. The recovered
  small-project snapshots follow the historical two-file generation protocol,
  which differs from the manuscript's three-file Java testing interface. The
  Docker execution logs are not detector scores. The manuscript's complete-trajectory Table V still requires
  full strength-state accounting beyond the Docker-evaluated snapshot set.
- RQ2 is complete for the paper's formal fresh-checkpoint, rule-based, MBXP,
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
4.3 GB and are the exact checkpoints used for final RQ2 detection. Eight large
RQ1 point evaluation logs also use Git LFS; the other 9,505 point logs are
ordinary Git files. Reviewers who only need the reported tables can skip LFS
checkout and use the already released statistics. Checkpoint verification,
detector reruns, and complete point-log inspection require the LFS objects.

## Facts checked by the verifiers

RQ1:

- 42 exact Stage-0 architecture payloads (14 per language) and 480 exact
  accepted-run Stage-1 file-generation prompts with checkpoint/source hashes.
- 88 baseline generation attempts: 42 accepted and 46 failed attempts.
- 42 accepted canonical repositories and 42 successful same-seed/hash replays.
- 9,513 selected applicability logs: all evaluated (1,848 `Pass`, 4,980
  `BE`, 2,526 `TE`, 159 `RE`), across 302
  parameter runs, including 1,067 Caro/Python logs.
- 302 batch summaries derived from all classifiable point logs;
  each records the master-table digest used to calculate its Docker outcome
  counts. The 20 Caro/Python batch records also provide separate all-attempt
  `attempt_counts` and `be_subtype_counts`.
- The Caro/Python state ledger covers 20 baselines and 1,200 positive-strength
  attempts; normalized status JSON and a hash manifest support the 58
  generation-incomplete records.
- Four detectability repositories, five methods, 20 positive/20 negative
  samples at each of four strengths, and 120 audited numeric table cells with
  zero mismatches against the historical aggregate logs. Separately, 1,900
  original per-sample scores and detector payloads verify 95 AUROC cells and
  19 pooled FNR5 cells across 19 complete groups; Snake Game/WLLM remains
  aggregate-only.

RQ2:

- 8 fresh random-initialization models, seed 42, 25 epochs, 4-bit payload.
- 32 method/dataset/channel rule-robustness cells.
- 9,444 post-transformation passes among 9,572 changed and syntax-valid MBXP
  programs (weighted EPR 98.66%).
- 1,000 LLM+RAG requests: 972 valid attacks, 23 no-ops, 5 syntax-invalid
  outputs, and no provider errors; returned snapshot `gpt-5-2025-08-07`.
- 45/45 post-pass programs in the independent LLM+RAG MBXP pilot.
- 10,000 sample-level paired bootstrap replicates per reported robustness cell.

## Source revisions

The final RQ1 source snapshot was taken from `CodeWM_ProWES_Logits` commit
`1d4f0cbad7fb76a31684b615dfe4f880ca7ee176`. RQ2 was taken from the supplied
`RQ2_Final_Codex_Release` bundle dated 2026-09-16 and reduced to its final
implementation and formal outputs. Further provenance is in
`00_common/upstream_commits/METHODS.md`.
