# Small-project detector-score generation

The released AUROC and FNR values are calculated from the score records under
`../../results/RQ1/08_detectability/`. This procedure generates a separate
set of observations from the packaged inputs and detector code. High-resolution
RDSC observations are not included in the released results.

`campaign_design.json` specifies the four Java inputs, five detector methods,
model identity, seeds, and strengths. The AUROC grid has 2,000 states
(4 projects × 5 methods × 20 seeds × 5 strengths). The Flappy Bird RDSC grid
has 755 states (5 methods × 151 strengths). The scheduler and sample runner
are `../../tools/run_rq1_detection_campaign.py` and
`../../tools/run_rq1_detection_evidence.py`.

Use a writable output directory outside the artifact. The scheduler requires
one local model server for each worker, with
**Qwen2.5-Coder-32B-Instruct** loaded. Set the Python paths to environments
containing the model server, generation, and analysis dependencies:

```bash
RQ1_CAMPAIGN_OUTPUT=/writable/path/rq1-detection-campaign
python3 tools/run_rq1_detection_campaign.py \
  --output-root "$RQ1_CAMPAIGN_OUTPUT" plan

CODEWM_MODEL_PYTHON=/path/to/model-server-python \
CODEWM_MODEL_ID=/path/to/Qwen2.5-Coder-32B-Instruct \
CUDA_VISIBLE_DEVICES=0 CODEWM_MODEL_PORT=8001 \
RQ1/08_detectability/historical_runtime/run_model_server.sh
```

In another terminal, run the AUROC worker, followed by the RDSC worker. Each
worker records its samples in the same output directory. Use additional
workers and model servers for parallel execution; `worker --help` lists the
shard and retry options.

```bash
RQ1_CAMPAIGN_OUTPUT=/writable/path/rq1-detection-campaign
python3 tools/run_rq1_detection_campaign.py \
  --output-root "$RQ1_CAMPAIGN_OUTPUT" worker \
  --protocol auroc --worker-index 0 --worker-count 1 \
  --server-url http://127.0.0.1:8001/v1 \
  --sample-python /path/to/generation-python

python3 tools/run_rq1_detection_campaign.py \
  --output-root "$RQ1_CAMPAIGN_OUTPUT" worker \
  --protocol rdsc --worker-index 0 --worker-count 1 \
  --server-url http://127.0.0.1:8001/v1 \
  --sample-python /path/to/generation-python

python3 tools/run_rq1_detection_campaign.py \
  --output-root "$RQ1_CAMPAIGN_OUTPUT" status --require-complete
python3 tools/run_rq1_detection_campaign.py \
  --output-root "$RQ1_CAMPAIGN_OUTPUT" verify-payloads
python3 tools/run_rq1_detection_campaign.py \
  --output-root "$RQ1_CAMPAIGN_OUTPUT" finalize \
  --analysis-python /path/to/analysis-python
```

Each run record stores the model identity, generated sources, detector
payloads, scores, and hashes. `finalize` collects complete runs and computes
AUROC, FNR at 5% empirical FPR, uncertainty intervals, and RDSC. It requires
all planned states to be complete. The analysis scripts leave metrics blank
when required observations are missing or invalid.
