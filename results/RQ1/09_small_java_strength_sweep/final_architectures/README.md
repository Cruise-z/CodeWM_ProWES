# Selected small Java architectures and qualified baselines

`INDEX.json` maps each of the 14 projects to its frozen architecture, qualified RNG seed, and strength-0 Docker Pass evidence. Each `units/<project>/` directory contains the architecture prompt, serialized team checkpoint, model configuration, model task, source-free initial repository, and hashed model responses. Its original Git metadata is stored under `_git_metadata/` so every file can be tracked in this artifact; the verifier maps that directory back to `.git/` when checking the original tree hash. Each `qualified_baselines/<project>/` directory contains the successful generation record/log, Docker record/evaluator log, and exact evaluated three-file Java repository. The original records are preserved byte for byte; `INDEX.json` provides relative paths and SHA-256 values.

Verify from the artifact root:

```bash
python3 results/RQ1/09_small_java_strength_sweep/final_architectures/verify.py
```
