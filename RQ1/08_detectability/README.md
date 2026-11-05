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

The four small-project inputs and team snapshots are in `inputs/`; their hashes
are in `inputs/INPUT_MANIFEST.csv`. Score generation requires
**Qwen2.5-Coder-32B-Instruct** and the
[packaged detector runtime](historical_runtime/README.md), including its
generation-coupled SWEET detector. The runner checks `/v1/models` and rejects
a model mismatch. The available source snapshot does not independently
establish the exact server revision used for the archived aggregate logs.

The checkpoint metadata fingerprints below identify the model used for the
saved point runs; they do not hash the complete model weights:

| File | SHA-256 |
| --- | --- |
| `config.json` | `9fb1473a47db69c00c02f365c7b9e9d84fd2163c687c63b5a31167ebb2b189a6` |
| `model.safetensors.index.json` | `e6548816f7ae8cd9fc353a20737f640ad32db6eff13a8c097246084c3207300f` |
| `tokenizer_config.json` | `959e7f1d9a1b7641a6d6ce05ca97b75c7894fcb66cbe5a040406458fb1128ee4` |

To launch the small-project model on an available GPU, from the artifact root:

```bash
CODEWM_MODEL_PYTHON=/path/to/model-server-python \
CODEWM_MODEL_ID=/path/to/Qwen2.5-Coder-32B-Instruct \
CUDA_VISIBLE_DEVICES=0 CODEWM_MODEL_PORT=8001 \
RQ1/08_detectability/historical_runtime/run_model_server.sh
```

## Generate one sample

Use a Python environment with the generation dependencies. For example, this
command generates one negative-control sample outside the artifact:

```bash
/path/to/generation-python \
  tools/run_rq1_detection_evidence.py run \
  --project tiny_snake_game --language java \
  --input-zip RQ1/08_detectability/inputs/tiny_snake_game/tiny_snake_game.zip \
  --team-file RQ1/08_detectability/inputs/tiny_snake_game/team.json \
  --method wllm --method-args-json '{"gamma":0.5,"z_threshold":4.0}' \
  --seed 100 --strength 0 --temperature 0.7 --max-tokens 4096 \
  --expected-model-id Qwen2.5-Coder-32B-Instruct \
  --expected-model-config-sha256 9fb1473a47db69c00c02f365c7b9e9d84fd2163c687c63b5a31167ebb2b189a6 \
  --model-base-url http://127.0.0.1:8001/v1 \
  --output-root /tmp/rq1-detection-pilot
```

Add `--dry-run` to validate input, method parameters, team actions, and the
planned run ID without generating code. The runner records each attempt
separately. `collect` selects the highest numbered complete attempt for each
planned state, or the newest failed attempt if none completed, and records the
selection in `attempt_history.csv`.

Each run stores its configuration, model contract, generation report, source
files, detector payloads, score field and direction, individual file scores,
hashes, and errors. A sample is `complete` only if all planned coding actions
finish and every eligible non-`pom.xml` file has one finite detector score.
After generation, the runner removes a leading `##` line, when present, from
source files inside the generated project before hashing and score collection.
`run_record.json` records
source hashes before and after cleanup. Detector result payloads are retained
byte for byte and checked by hash.
The exact expected eligible count and a source-code-only tree hash are saved
for reanalysis. Rebuild CSV tables from the immutable per-run JSON records:

```bash
python tools/run_rq1_detection_evidence.py collect \
  --output-root /tmp/rq1-detection-pilot
```

The optional full-grid AUROC/RDSC procedure is documented in
[CAMPAIGN.md](CAMPAIGN.md). The Snake/WLLM data contain 100 finite detector
scores; 99 source generations completed and the `seed=115, strength=3` source
hit the token limit and is flagged incomplete. The detector-score rule
includes its finite score in the table. The other 19 groups use the archived
AUROC evidence above.
