# Snake Game/WLLM detector-score analysis

`snake_wllm_scores.csv` links 100 finite scores to saved run records, Java sources, detector sidecars, and SHA-256 hashes. `attempt_history.csv` records 102 attempts. For each planned state, the highest attempt with a finite score is selected. Generation completion is reported separately: 99 selected states completed, and the Java source for seed 115 at strength 3 reached the 4096-token limit. Its finite score is included under the detector's score-only rule; `exclude_truncated_sensitivity.csv` reports estimates with that score omitted.

`snake_wllm_metrics.csv` reports AUROC and FNR at 5% FPR. Threshold candidates come from all observed positive and negative scores; the lowest qualifying threshold is retained when TPR ties. The 10,000 paired-seed bootstrap intervals resample seed positions across the five strengths. `wllm_four_project_macro.csv` combines this repository with the three other archived WLLM score groups. The inputs have one scored Java file per sample, so per-file, repository-mean, and repository-max scores coincide.

Recompute with `SOURCE_DATE_EPOCH=1789538134 python scripts/recompute_historical_auroc.py --run-root RUN_ROOT --artifact-root ARTIFACT_ROOT --out OUTPUT_DIR`.
