# Artifact completion audit

Status meanings: **present** is released and checksummed; **partial** is useful
but does not fully satisfy the paper claim; **missing** was not found in the
three supplied inputs and was not fabricated.

| Evidence item | Status | Location / action |
|---|---|---|
| Root instructions and evidence map | Present | `README.md`, `ARTIFACT_MANIFEST.*` |
| Exact source revisions | Present | `00_common/upstream_commits/METHODS.md` |
| Software/hardware records | Present | `00_common/environment/`, `00_common/hardware/` |
| Root project license | Missing | Choose an umbrella license before public release; third-party notices are retained. |
| RQ1 14-task specification | Present | `RQ1/01_task_specs/manifest.json` |
| RQ1 formal prompts | Present | `RQ1/02_prompts/` contains 42 exact Stage-0 payloads plus 480 exact accepted-run Stage-1 system/user prompts, contexts, hashes, model/response metadata, and a deterministic builder. |
| RQ1 42 serialized architecture checkpoints | Present | Each unit has `architecture/team/team.json` and provenance evidence. |
| RQ1 current initial repositories | Present | Beside each architecture checkpoint. |
| RQ1 frozen generator/framework/evaluator | Present | `RQ1/source/`, `RQ1/04_docker/` |
| RQ1 baseline attempts, accepted repositories, replay logs | Present | `results/RQ1/05_baseline_qualification/` contains 88 attempts, 42 accepted snapshots, 42 verified replays, worker/evaluator logs, hashes, and reviewer indexes. |
| RQ1 applicability observations | Partial | `results/RQ1/07_strength_sweep/` has 9,513 classified and evaluated point rows, their selected Docker logs and generated repository snapshots in a shared per-point directory, and 302 log-derived batch summaries. The separate Caro/Python ledger accounts for 1,200 positive-strength attempts, including 58 generation-incomplete `BE` states supported by normalized status JSON beside the point folders and a hash manifest. Repository snapshots are supplied for the 9,513 Docker-evaluated points; the remaining non-evaluated states do not have a complete Docker-log-and-snapshot pair in this directory. |
| RQ1 detectability observations | Partial | `results/RQ1/08_detectability/` retains four aggregate logs and their audited values. The recovered original AUROC archive supplies 19 complete project-method groups (1,900 per-sample scores), corresponding detector payloads and repository snapshots; each recovered score agrees with its payload and those 19 group metrics reproduce the existing table. Snake Game/WLLM lacks its original CSV/JSON and 30 points; its remaining 70 payloads do not reproduce the old aggregate log. The archive contains no RDSC high-resolution scores, Docker/mvn validation, or manuscript three-file small-project inputs. |
| RQ1 supplied-result reproduction | Present | `paper_reproduction/reproduce_rq1.sh` verifies the baseline and both final expanded result trees, then regenerates three baseline ledgers, eight applicability tables (six Docker-log, two Caro/Python all-attempt), 19 applicability figures (18 Docker-log, one Caro/Python all-attempt), three aggregate detectability outputs, and the 19-group original-score analysis CSV/JSON. |
| RQ1 complete main-paper table reproduction | Partial | The released results cover the selected medium-project Docker-log outcomes and corresponding generated repository snapshots, Caro/Python all-attempt outcome accounting, and aggregate detectability outputs. The 58 generation-incomplete Caro/Python strengths have no Docker log or complete repository snapshot; the manuscript's complete-trajectory Table V, sensitivity analyses, and cluster confidence intervals still require full strength-state accounting and recomputation. Small-project rows and all paper bootstrap/sensitivity intermediates were not supplied. |
| RQ2 GitHub/MBXP splits and stable LLM cohort | Present | `results/RQ2/01_datasets/`, `results/RQ2/05_llm_rag/cohort/` |
| RQ2 CSN train/validation source files | Missing | Upstream download/preprocessing instructions are in the SrcMarker README; test observations and UIDs are present. |
| RQ2 fresh training configs/history/logs | Present | `results/RQ2/02_training/` |
| RQ2 exact best checkpoints | Present (Git LFS) | Eight `models_best.pt` files plus SHA-256 identities. |
| RQ2 clean per-sample predictions | Present | `results/RQ2/02_training/clean_predictions/` |
| RQ2 32 rule attack/evaluation cells | Present | `results/RQ2/03_rule_attacks/` |
| RQ2 full MBXP validity matrix | Present | `results/RQ2/04_mbxp_validation/` |
| RQ2 LLM cohort, rule base, prompts, calls and responses | Present | `RQ2/source/pipeline/`, `results/RQ2/05_llm_rag/` |
| RQ2 45-program LLM MBXP pilot | Present | `results/RQ2/06_llm_rag_mbxp_pilot/epr/` |
| RQ2 predictions/statistics/bootstrap/table/figures | Present | `results/RQ2/`, `RQ2/source/`, `paper_reproduction/tables/RQ2/`, `paper_reproduction/figures/RQ2/` |
| RQ3 timing implementation hooks | Present | `RQ3/01_timing_harness/` plus synchronized instrumentation under `RQ1/source/` and `RQ2/source/`. |
| RQ3 raw timings/token counts/repetition statistics | Present | `RQ3/02_raw_timings/`, `RQ3/04_token_counts/`, 180 adjacent WM-ON/WM-OFF pairs (30 per logits method), and recomputed 95% bootstrap intervals. |
| RQ3 training cost evidence | Present | Canonical CSN-JavaScript fresh-training logs and parsed durations in `RQ3/03_training_logs/`. |
| RQ3 Table X reproduction | Present | `paper_reproduction/reproduce_rq3.sh` regenerates CSV/JSON/LaTeX from raw records. |

Before public release, run:

```bash
python tools/verify_release_layout.py
python tools/verify_rq1_evidence.py
python tools/verify_rq2_evidence.py
./paper_reproduction/reproduce_all.sh
python tools/check_release_language.py
python tools/artifact_manifest.py --write
python tools/artifact_manifest.py --verify
git lfs ls-files
```

The missing/partial rows above are the remaining evidence-chain gaps. The
artifact intentionally does not infer per-run records from aggregates or
reconstruct absent RQ3 timings from paper point estimates.
