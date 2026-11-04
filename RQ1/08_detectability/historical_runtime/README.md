# Frozen detector runtime for the small-project score campaign

`modelDeployer/` is a copy of the 71 Git-tracked files under
`CodeWM_ProWES_Logits/DT/codeGen/modelDeploy/modelDeployer/` at commit
`1d4f0cbad7fb76a31684b615dfe4f880ca7ee176`. Its source tree SHA-256 is
`abc455f47085550f4e81e5415d28913628fbce56b013903197e54a7d022053f4`.
The sibling `CodeWM_ProWES_Logits/reproduct/model_runtime/modelDeployer/` has
the same source files. [SOURCE_PROVENANCE.json](SOURCE_PROVENANCE.json) records
the original and copied hash of every file. The sole source edit in this copy
is `runtime.py`: `CODEWM_MODEL_ID` can select the manuscript's Qwen2.5 model.
The watermark processors, detector scoring code, generation code, and server
endpoints are copied without edits. Cache files and other untracked files are
excluded.

The published aggregate logs date from January 2026; the available sibling
Git history starts in August 2026. This snapshot therefore establishes which
available implementation the new campaign uses, but does not independently
prove the exact server revision used for the earlier aggregate runs.

Start one server per GPU from the artifact root. The launcher requires an
explicit model path and otherwise uses the source runtime's sampling defaults:

```bash
CODEWM_MODEL_ID=/home/zhaorz/.cache/modelscope/hub/models/Qwen/Qwen2___5-Coder-32B-Instruct \
CUDA_VISIBLE_DEVICES=2 CODEWM_MODEL_PORT=8001 \
RQ1/08_detectability/historical_runtime/run_model_server.sh
```

The server reports the loaded model path at `/v1/models`. The sample runner
checks that path and the model's `config.json` hash before accepting a run.
