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
experiment reproduction commands are documented in `RQ2/source/README.md`.

## Layout

| Path | Purpose |
|---|---|
| `00_common/` | Environment, hardware, revisions, upstream repositories, and disclosure of known gaps. |
| `RQ1/` | Logits-bias implementation, task specifications, 42 Stage-0 prompts, 480 accepted-run Stage-1 prompts/contexts, serialized architecture checkpoints, initial repositories, and evaluator. |
| `RQ2/` | Fresh-training, rule attack, MBXP, LLM+RAG, detector, and statistics source code. |
| `RQ3/` | Non-intrusive paired WM-OFF timing, standalone final-text extraction, semantic end-to-end timing, raw/token ledgers, training logs, normalization, and Table X reproduction. |
| `results/RQ1/` | Baseline qualification, applicability, and detectability evidence. |
| `results/RQ2/` | Formal RQ2 datasets/splits, checkpoints, logs, raw attacks, predictions, MBXP executions, LLM manifests/responses, statistics, tables, and figures. |
| `paper_reproduction/` | Reviewer entry points and final outputs, partitioned as `tables/{RQ1,RQ2,RQ3}` and `figures/{RQ1,RQ2,RQ3}`. |
| `ARTIFACT_MANIFEST.csv/json` | Machine-readable file-to-RQ/evidence map. |
| `SHA256SUMS.txt` | Integrity digests for the released payload. |

This release contains only the final experiment implementation, authoritative
observations, and current paper outputs. Failed trials that belong to a
paper-defined selection protocol, such as RQ1 baseline qualification, remain
part of the final evidence.

`ARTIFACT_COMPLETENESS.md` indexes the included evidence and reproduction
entry points.

## Scope and important boundaries

- RQ1 contains all 88 formal baseline attempts, 42 accepted repository
  snapshots, 42 verified replays, and 9,777 generated repositories whose source
  snapshots changed under the batch runner's language-specific hash comparison
  and were then Docker-tested. Their 9,777 classifiable Docker logs, generated
  repository snapshots, and point-level applicability rows are released with
  302 strength-0.0 generated repositories in the same evidence directory.
  RQ1 also contains 302 log-derived batch summaries, four
  aggregate detectability logs, a shared 2,000-row AUROC score ledger across
  all 20 project-method groups, 11,869 extracted strength-snapshot files,
  and 100 Snake Game/WLLM score observations. The
  applicability outputs include eight tables and 19 figures: six tables and
  18 figures from Docker-log points, plus two all-attempt tables and one figure
  for Caro/Python. All 9,777 applicability rows have a directly classified
  Docker-log outcome and enter the Docker-log analysis denominator. The separate Caro/Python ledger
  accounts for 3,000 positive-strength attempts (`δ=0.1,…,15.0`): 1,486
  generation-incomplete `BE`, 168 Docker build/configuration `BE`, 834 `TE`,
  329 `Pass`, and 183 unchanged or skipped states without an evaluated outcome. The 1,486
  generation-incomplete states have normalized status evidence in the same
  point directory but no Docker evaluation log or complete repository snapshot.
  The 19 archived score groups remain independently verifiable. The
  Snake Game/WLLM row uses 100 finite detector scores;
  99 sources generated completely and one hit the token limit. RDSC
  high-resolution scores are absent from this archive. The available
  small-project snapshots follow the two-file generation protocol,
  which differs from the manuscript's three-file Java testing interface. The
  Docker execution logs are not detector scores.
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
RQ1 point evaluation logs also use Git LFS; the other 9,769 point logs are
ordinary Git files. Reviewers who only need the reported tables can skip LFS
checkout and use the already released statistics. Checkpoint verification,
detector execution, and complete point-log inspection require the LFS objects.

## Source revisions

The RQ1 source snapshot comes from `CodeWM_ProWES_Logits` commit
`1d4f0cbad7fb76a31684b615dfe4f880ca7ee176`. The RQ2 source comes from the
`RQ2_Final_Codex_Release` bundle dated 2026-09-16. Further provenance is in
`00_common/upstream_commits/METHODS.md`.
