# Small-project detector-score campaign

This is an optional rerun procedure; its execution is currently paused. The
recovered original AUROC archive under
`../../results/RQ1/08_detectability/original_auroc/` supplies per-sample
scores for 19 of 20 project-method groups. Its original CSVs confirm seeds
`100..119` for those 19 groups; Snake Game/WLLM remains unverified.

`campaign_design.json` fixes the four original Java inputs, five continuous
detector methods, their parameters and score fields, the seeds, both strength
grids, and the Qwen2.5 model identity. A full new AUROC grid would have 2,000
states (4 projects × 5 methods × 20 seeds × 5 strengths). The Flappy Bird
RDSC grid would have 755 states (5 methods × 151 strengths).

The scheduler lives at `../../tools/run_rq1_detection_campaign.py`. By
default it stages full campaign outputs in
`../rq1_detection_campaign_20261104`, **outside this artifact repository**.
This keeps the artifact checksum ledgers stable while a multi-day experiment
is in progress. Pass `--output-root PATH` consistently to use another staging
directory. Generated evidence enters the artifact only after completion and
verification.

## Plan and run

From the artifact root, write the immutable plan and both analysis designs:

```bash
python3 tools/run_rq1_detection_campaign.py plan
python3 tools/run_rq1_detection_campaign.py status
```

For unattended execution, use the detached supervisor. It starts both
Qwen2.5 services on GPUs 2 and 3 if the ports are free, launches two AUROC
workers, then two RDSC workers, and runs the final payload audit and statistics
only when all 2,755 states are complete:

```bash
/home/zhaorz/software/anaconda3/envs/myMetagpt/bin/python \
  tools/supervise_rq1_detection_campaign.py start
/home/zhaorz/software/anaconda3/envs/myMetagpt/bin/python \
  tools/supervise_rq1_detection_campaign.py inspect
```

The supervisor PID and log are in
`../rq1_detection_campaign_20261104/supervisor/`. The managed model-server
PIDs and logs are in its `services/` folder. The supervisor keeps per-worker
PID/log records, checks the server model and health, and restarts workers for
retryable states up to two attempts by default. A disk floor, irrecoverable
failure, or unresolved state produces `supervisor/last_failure.json` and leaves
the campaign explicitly incomplete. Restarting `start` resumes saved states.
The supervisor accepts an already running service only when its recorded PID,
runtime hash, GPU, model path, and working directory prove it owns that
historical detector instance.
During an active sample, the historical server may not answer `/healthz` until
generation finishes; the supervisor checks its owned PID and bound port instead.
Each sample has a 3,600-second timeout by default. A timeout is logged in the
worker event stream, its interrupted run record is retained, and the supervisor
restarts that GPU's owned server before retrying the state. The timeout can be
adjusted with `--sample-timeout-seconds` on the supervisor or manual worker.
Generation uses the `myMetagpt` Python environment; final plots and bootstrap
analysis use the base Python environment, which has NumPy and Matplotlib.
`inspect` and the scheduler's `status` command report progress without
counting a missing or partial result as complete. The default finalization
rechecks the saved source and detector files against their SHA-256 hashes and
per-file scores, then produces AUROC/FNR tables, 10,000-replicate intervals,
score distributions, and RDSC outside the artifact.

The manual commands below are available when a model service or worker needs
to be run separately.

Start two local Qwen2.5 services, one on each available GPU. Run each command
in its own terminal or supervised service; wait for both `/healthz` endpoints:

```bash
CODEWM_MODEL_ID=/home/zhaorz/.cache/modelscope/hub/models/Qwen/Qwen2___5-Coder-32B-Instruct \
CUDA_VISIBLE_DEVICES=2 CODEWM_MODEL_PORT=8001 \
RQ1/08_detectability/historical_runtime/run_model_server.sh
```

```bash
CODEWM_MODEL_ID=/home/zhaorz/.cache/modelscope/hub/models/Qwen/Qwen2___5-Coder-32B-Instruct \
CUDA_VISIBLE_DEVICES=3 CODEWM_MODEL_PORT=8002 \
RQ1/08_detectability/historical_runtime/run_model_server.sh
```

Run the AUROC shards in two further terminals. Each worker sends one sample at
a time to its own server; neither worker touches a shared MetaGPT workspace:

```bash
/home/zhaorz/software/anaconda3/envs/myMetagpt/bin/python \
  tools/run_rq1_detection_campaign.py worker --protocol auroc \
  --worker-index 0 --worker-count 2 \
  --server-url http://127.0.0.1:8001/v1
```

```bash
/home/zhaorz/software/anaconda3/envs/myMetagpt/bin/python \
  tools/run_rq1_detection_campaign.py worker --protocol auroc \
  --worker-index 1 --worker-count 2 \
  --server-url http://127.0.0.1:8002/v1
```

After both AUROC workers finish, run the same two worker commands with
`--protocol rdsc`. Do not run AUROC and RDSC workers simultaneously against
the same server. A worker can be restarted: completed states are skipped and
failed states remain visible. The default is one attempt per state; to retry
failed or incomplete states, rerun the corresponding shard with
`--max-attempts 2`. Every attempt is retained. A `running` record whose
recorded PID and process start time prove that its runner has exited is shown
as `interrupted` and can be retried. An unidentifiable `running` record stays
pending for manual inspection.

`--max-new N` limits one invocation to N new attempts for a controlled start.
The worker stops before a new sample if available disk space is below 5 GiB
(change with `--min-free-gib`). A worker returns success only when every state
in its shard has a validated complete record. The global `status` command
reports the two protocols separately and `--require-complete` fails until all
2,755 states are complete.

The plan, input, runner, and isolated detector-server code hashes are checked
when either worker starts. The small-project campaign uses the available frozen
DT detector implementation in `historical_runtime/`, including its
generation-cached SWEET entropy. The aggregate logs alone cannot prove that
this was the exact January 2026 server revision. The medium-project runtime is
a separate version.
Changing the design or sample runner during the campaign therefore requires
a new plan and explicit versioning; mixed code versions are not silently
combined. Each worker writes append-only events and per-attempt output under
its protocol's `worker_logs/`; the sample runner writes the authoritative
`runs/*/run_record.json` plus generated source and detector files.

## Reconstruct scores and inspect completion

After a protocol completes, collect its selected attempts:

```bash
python3 tools/run_rq1_detection_campaign.py status --require-complete
python3 tools/run_rq1_detection_campaign.py verify-payloads
python3 tools/run_rq1_detection_evidence.py collect \
  --output-root ../rq1_detection_campaign_20261104/auroc
python3 tools/run_rq1_detection_evidence.py collect \
  --output-root ../rq1_detection_campaign_20261104/rdsc
```

The collector preserves all attempts in `attempt_history.csv` and supplies
`generation_status.csv`, `file_scores.csv`, and `sample_scores.csv`. Recompute
AUROC, FNR at 5% empirical FPR, paired bootstrap intervals, per-file versus
repository scores, and score distributions from the released per-file records:

```bash
python3 tools/analyze_rq1_detection.py \
  --status ../rq1_detection_campaign_20261104/auroc/generation_status.csv \
  --files ../rq1_detection_campaign_20261104/auroc/file_scores.csv \
  --design ../rq1_detection_campaign_20261104/auroc/design.json \
  --out ../rq1_detection_campaign_20261104/auroc/analysis
python3 results/RQ1/08_detectability/scripts/analyze_rdsc.py \
  --generation-status ../rq1_detection_campaign_20261104/rdsc/generation_status.csv \
  --sample-scores ../rq1_detection_campaign_20261104/rdsc/sample_scores.csv \
  --output-dir ../rq1_detection_campaign_20261104/rdsc/analysis
```

The analysis scripts leave metrics blank when planned states are missing or
invalid. Only after status, per-file coverage, and model identity checks pass
should the campaign data be copied to `results/RQ1/08_detectability/`. Re-run
`collect` at that destination to refresh paths, then regenerate the artifact
checksum and manifest ledgers.
