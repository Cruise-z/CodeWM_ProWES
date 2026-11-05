# Detector runtime for small-project score generation

`modelDeployer/` contains the detector server and watermark implementations
used by the packaged score-generation runner. [SOURCE_PROVENANCE.json](SOURCE_PROVENANCE.json)
records the source commit and file hashes. The packaged `runtime.py` accepts
`CODEWM_MODEL_ID` to select the Qwen2.5 checkpoint. The exact server revision
that produced the archived aggregate logs is not independently established by
this source snapshot.

Start a server from the artifact root, selecting the model-server Python
environment and checkpoint explicitly:

```bash
CODEWM_MODEL_PYTHON=/path/to/model-server-python \
CODEWM_MODEL_ID=/path/to/Qwen2.5-Coder-32B-Instruct \
CUDA_VISIBLE_DEVICES=0 CODEWM_MODEL_PORT=8001 \
RQ1/08_detectability/historical_runtime/run_model_server.sh
```

The server reports the loaded model path at `/v1/models`. The sample runner
checks that path and the model's `config.json` hash before accepting a run.
