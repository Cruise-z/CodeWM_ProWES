# Evidence inventory

**Present** evidence is included in the artifact; **partial** evidence has the
specified limits; **missing** inputs are required for a fuller reproduction.

| Evidence item | Status | Location / action |
|---|---|---|
| Released source snapshots and available upstream revisions | Present | `RQ1/source/`, `RQ2/source/`, and `00_common/upstream_commits/METHODS.md` document the frozen implementations and upstream revisions where recorded. |
| Software/hardware records | Present | `00_common/environment/`, `00_common/hardware/` |
| RQ1 14-task specification | Present | `RQ1/01_task_specs/manifest.json` |
| RQ1 formal prompts | Present | `RQ1/02_prompts/` contains 42 exact Stage-0 payloads plus 480 exact accepted-run Stage-1 system/user prompts, contexts, hashes, model/response metadata, and a deterministic builder. |
| RQ1 42 serialized architecture checkpoints | Present | Each unit has `architecture/team/team.json` and provenance evidence. |
| RQ1 initial repositories | Present | Beside each architecture checkpoint. |
| RQ1 frozen generator/framework/evaluator | Present | `RQ1/source/`, `RQ1/04_docker/` |
| RQ1 baseline attempts, accepted repositories, replay logs | Present | `results/RQ1/05_baseline_qualification/` contains 88 attempts, 42 accepted snapshots, 42 verified replays, worker/evaluator logs, hashes, and indexes. |
| RQ1 applicability observations | Present | `results/RQ1/07_strength_sweep/` contains 302 strength-0.0 generated repositories (5,240 files), 9,777 classified Docker-log points and paired generated repository snapshots, 302 fixed-grid batch summaries for 150 positive strengths each, and Caro/Python breakdowns for 20 configurations. Docker logs and repository snapshots are grouped together in 302 batch ZIP archives; separate point and file-hash manifests remain directly accessible. |
| RQ1 AUROC observations | Present with 22 score exclusions | `results/RQ1/08_detectability/auroc_three_file.zip` contains the four-project, five-method, three-file Java score experiment: 2,000 planned states, 1,978 complete scored states, and 22 incomplete positive-strength generations. It includes per-file and per-sample scores, matched-intensity EWD control scores, score distributions, per-project and per-strength metrics, method summaries, uncertainty intervals, and source/trace evidence. AUROC does not require Docker Pass; the 14-project Java sweep supplies separate Docker and RDSC evidence. |
| RQ1 small Java strength sweep | Present with score exclusions | `results/RQ1/09_small_java_strength_sweep/` contains 14 three-file Java projects, 280 method-parameter batches, 280 strength-0.0 repositories, and 9,702 complete, changed-source positive-strength snapshots in 280 batch ZIP archives. `final_architectures/` provides the 14 selected architecture inputs, qualified seeds, generated three-file baselines, and Docker-Pass evidence. Batch and point manifests link source snapshots, per-file detector records, Docker stage evidence, and stage-based classifications (2,202 Pass, 4,642 BE, 2,854 TE, 4 RE). The RDSC chain pairs 265 of 266 continuous-score baselines with 9,138 of 9,170 effective positive-strength points; one EWD baseline and its 32 positive-strength scores are unavailable and explicitly excluded. Original RDSC and a separately labeled denominator-stability analysis are recalculated from raw per-file scores. |
| RQ1 output reproduction | Present for released observations | `paper_reproduction/reproduce_rq1.sh` verifies baseline qualification, medium-size applicability and project-cluster intervals, the 14-project Java strength sweep, and the radar figure's plotted values. The AUROC archive contains its scoring and analysis evidence. Released calculations include source-derived dataset statistics (Table II), small Java outcomes (Table IV), medium-size outcomes (Table V), medium-size 95% intervals (`paper_reproduction/tables/RQ1/applicability/bootstrap_ci.csv`), small Java sensitivity/applicability and paired-score RDSC data (Table VI), the four-project AUROC result and appendix score-distribution PDFs under `paper_reproduction/figures/RQ1/detectability/`, and `paper_reproduction/figures/RQ1/radar.pdf` with its source script and plot-value CSV. |
| RQ2 GitHub/MBXP splits and stable LLM cohort | Present | `results/RQ2/01_datasets/`, `results/RQ2/05_llm_rag/cohort/` |
| RQ2 CSN train/validation/test source splits | Missing | Upstream download/preprocessing instructions are in the SrcMarker README; clean test observations and UIDs are present, but the canonical CSN source JSONL files are not packaged. |
| RQ2 fresh training configs/history/logs | Present | `results/RQ2/02_training/` |
| RQ2 best checkpoints | Present (Git LFS) | Eight `models_best.pt` files plus SHA-256 identities. |
| RQ2 clean per-sample predictions | Present | `results/RQ2/02_training/clean_predictions/` |
| RQ2 32 rule attack/evaluation cells | Present | `results/RQ2/03_rule_attacks/` |
| RQ2 full MBXP validity matrix | Present | `results/RQ2/04_mbxp_validation/` |
| RQ2 LLM cohort, rule base, prompts, calls and responses | Present | `RQ2/source/pipeline/`, `results/RQ2/05_llm_rag/`; `paper_reproduction/verify_rq2_llm_metrics.py` recalculates eight Table IX detector cells from the released per-sample evaluation records. |
| RQ2 45-program LLM MBXP pilot | Present | `results/RQ2/06_llm_rag_mbxp_pilot/epr/` |
| RQ2 predictions/statistics/bootstrap/table/figures | Present | `results/RQ2/`, `RQ2/source/`, `paper_reproduction/tables/RQ2/`, `paper_reproduction/figures/RQ2/` |
| RQ2 main-text Table VII behavior-level p-values | Missing | Per-sample behavior-level validation and targeted-attack detection records for CoProtector and CodeMark are absent; the displayed p-values cannot be independently recalculated from the released RQ2 data. |
| RQ2 main-text Table VIII weighted channel results | Present | `paper_reproduction/reproduce_rq2_table_viii.py` recomputes the weighted table directly from released rule-attack and MBXP per-sample records. |
| RQ3 timing implementation hooks | Present | `RQ3/01_timing_harness/` plus synchronized instrumentation under `RQ1/source/` and `RQ2/source/`. |
| RQ3 semantic timing source inputs | Missing | The canonical CSN-JavaScript test split and three transformation-metadata files are not packaged; their hashes are retained in the raw timing records. |
| RQ3 raw timings/token counts/repetition statistics | Present | `RQ3/02_raw_timings/`, `RQ3/04_token_counts/`, 180 adjacent WM-ON/WM-OFF pairs (30 per logits method), and recomputed 95% bootstrap intervals. |
| RQ3 training cost evidence | Present | Canonical CSN-JavaScript fresh-training logs and parsed durations in `RQ3/03_training_logs/`. |
| RQ3 Table X reproduction | Present | `paper_reproduction/reproduce_rq3.sh` regenerates CSV/JSON/LaTeX from raw records. |

## RQ1 fixed-grid coverage

The applicability archives retain complete generations whose source changed
effectively and whose Docker outcome enters the reported point counts. In the
medium-size runner, a complete generation with the same source snapshot as the
previous completed generation skips Docker. In the small-Java analysis, only
complete changed-source generations enter the released point archives and
Docker outcome counts. Generations that do not finish the required repository,
including some reaching the configured
4,096-token per-file output limit, have no evaluable Docker outcome. Their
partial repositories are omitted because they would substantially increase
archive size without supplying a complete protocol input.

The small-Java batch stops after 10 consecutive adjacent strengths that are
either complete but unchanged or generation-incomplete; a complete changed
generation resets the count. Later planned strengths are unexecuted. Fixed-grid
complements therefore count positions without a retained effective response;
they do not provide a separately observed reason for every omitted position.
