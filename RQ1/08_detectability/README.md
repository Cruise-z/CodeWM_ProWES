# Detectability

Detector implementations are under
`../source/DT/codeGen/modelDeploy/modelDeployer/libWM/`. Aggregate source
logs and AUROC/FNR data are under
[`../../results/RQ1/08_detectability/`](../../results/RQ1/08_detectability/README.md).
The shared [`derived/per_sample_scores.csv`](../../results/RQ1/08_detectability/derived/per_sample_scores.csv)
contains 2,000 scored states across all 20 project-method groups. Extracted
strength snapshots are under
[`auroc/strength_snapshots/`](../../results/RQ1/08_detectability/auroc/strength_snapshots/),
and the saved point runs are under
[`auroc/runs/`](../../results/RQ1/08_detectability/auroc/runs/). High-resolution
RDSC scores are unavailable. The evidence runner and analysis scripts are
`../../tools/run_rq1_detection_evidence.py` and
`../../tools/analyze_rq1_detection.py`.

## Input and model identity

The four original small-project inputs and team snapshots are in `inputs/`.
Their hashes are in `inputs/INPUT_MANIFEST.csv`. The manuscript's small-project
detection experiment uses **Qwen2.5-Coder-32B-Instruct**. The Qwen3 model used
for the medium-project campaign would produce a different experiment. The
runner checks `/v1/models` before generation and rejects a model mismatch.
The score campaign uses the [frozen available detector runtime](historical_runtime/README.md),
including its generation-coupled SWEET detector, rather than the medium-project
runtime's later standalone SWEET detector. The available source snapshot does
not by itself establish the exact January 2026 server revision.

The local Qwen2.5 checkpoint for this environment is
`/home/zhaorz/.cache/modelscope/hub/models/Qwen/Qwen2___5-Coder-32B-Instruct`.
Metadata fingerprints, which do not hash all 62 GB of weight shards, are:

| File | SHA-256 |
| --- | --- |
| `config.json` | `9fb1473a47db69c00c02f365c7b9e9d84fd2163c687c63b5a31167ebb2b189a6` |
| `model.safetensors.index.json` | `e6548816f7ae8cd9fc353a20737f640ad32db6eff13a8c097246084c3207300f` |
| `tokenizer_config.json` | `959e7f1d9a1b7641a6d6ce05ca97b75c7894fcb66cbe5a040406458fb1128ee4` |

To launch the small-project model on an available GPU, from the artifact root:

```bash
CODEWM_MODEL_ID=/home/zhaorz/.cache/modelscope/hub/models/Qwen/Qwen2___5-Coder-32B-Instruct \
CUDA_VISIBLE_DEVICES=2 CODEWM_MODEL_PORT=8001 \
RQ1/08_detectability/historical_runtime/run_model_server.sh
```

The Qwen2.5 launch above explicitly selects the small-project model.

## One-sample verification

Use the `myMetagpt` campaign environment to generate each sample. A single
negative-control pilot is:

```bash
/home/zhaorz/software/anaconda3/envs/myMetagpt/bin/python \
  tools/run_rq1_detection_evidence.py run \
  --project tiny_snake_game --language java \
  --input-zip RQ1/08_detectability/inputs/tiny_snake_game/tiny_snake_game.zip \
  --team-file RQ1/08_detectability/inputs/tiny_snake_game/team.json \
  --method wllm --method-args-json '{"gamma":0.5,"z_threshold":4.0}' \
  --seed 100 --strength 0 --temperature 0.7 --max-tokens 4096 \
  --expected-model-id Qwen2.5-Coder-32B-Instruct \
  --expected-model-config-sha256 9fb1473a47db69c00c02f365c7b9e9d84fd2163c687c63b5a31167ebb2b189a6 \
  --model-base-url http://127.0.0.1:8001/v1 \
  --output-root ../rq1_detection_campaign_20261104/preflight_historical_runtime/pilot
```

Add `--dry-run` to validate input, method parameters, team actions, and the
planned run ID without contacting the server or generating code. The runner
creates a unique per-sample directory and never clears a shared workspace.
If an attempt fails, use `--attempt 2`; the first attempt remains available.
`collect` chooses the highest numbered complete attempt for each planned state,
or the newest failed attempt if none completed. `attempt_history.csv` retains
every attempt and its selection status.

Each run stores its configuration, model contract, generation report, source
files, detector payloads, score field and direction, individual file scores,
hashes, and errors. A sample is `complete` only if all planned coding actions
finish and every eligible non-`pom.xml` file has one finite detector score.
After generation, the runner applies the historical leading `##`-line cleanup
only inside the generated inner project directory, before source hashing and
score collection. `run_record.json` keeps source hashes before and after this
step and lists changed files. Detector result payload files are left byte-for-
byte intact; their before/after hashes are checked.
After scoring, the runner removes only the staged repository's `.git` metadata
inside that sample's working directory. The original input ZIP, generated
source, detector payloads, and recorded content hashes remain available; the
cleanup is recorded in `run_record.json`.
The exact expected eligible count and a source-code-only tree hash are saved
for reanalysis. Rebuild CSV tables from the immutable per-run JSON records:

```bash
python tools/run_rq1_detection_evidence.py collect \
  --output-root ../rq1_detection_campaign_20261104/preflight_historical_runtime/pilot
```

The original demonstration script `DT/eval/detection_eval.py` is not used by
this runner because its generation dependency writes to a hard-coded shared
MetaGPT workspace. This runner uses the artifact's configurable generation
entry point with a dedicated project path and architecture snapshot.

The optional full-grid AUROC/RDSC procedure is documented in
[CAMPAIGN.md](CAMPAIGN.md). The Snake/WLLM data contain 100 finite detector
scores; 99 source generations completed and the `seed=115, strength=3` source
hit the token limit and is flagged incomplete. The detector-score rule
includes its finite score in the table. The other 19 groups use the archived
AUROC evidence above.
