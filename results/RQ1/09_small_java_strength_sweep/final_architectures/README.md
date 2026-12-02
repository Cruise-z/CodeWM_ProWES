# Small Java architecture replay inputs and baselines

`INDEX.json` maps 14 Java projects to their published architecture replay
input, RNG seed, and saved Docker-Pass baseline. Each `units/<project>/`
directory contains a task prompt, model settings, a serialized three-file
Engineer task plan, and a source-free initial repository. Each
`qualified_baselines/<project>/` directory contains the generated `pom.xml`,
`Main.java`, and `MainTest.java` plus a compact generation and validation
record. `verify.py` checks the indexed SHA-256 values, three-file protocol,
selected seeds, and baseline source hashes. It checks the recorded Pass outcome
but does not execute Docker; the command below reruns validation on the saved
baseline.

From the artifact root, verify the published inputs and outputs:

```bash
python3 results/RQ1/09_small_java_strength_sweep/final_architectures/replay.py --mode check
```

To execute a saved baseline with the released container evaluator, first
build and start the evaluator image as described in
`RQ1/source/reproduct/evaluator/README.md`, then run:

```bash
python3 results/RQ1/09_small_java_strength_sweep/final_architectures/replay.py \
  --mode docker --project p01_snake_game_java --output-dir /tmp/prowes_p01_eval
```

To run code generation from the published architecture input and seed, start a
compatible local code-model service, then run:

```bash
python3 results/RQ1/09_small_java_strength_sweep/final_architectures/replay.py \
  --mode code --project p01_snake_game_java --output-dir /tmp/prowes_p01_code \
  --model-base-url http://127.0.0.1:8000/v1
```

To synthesize a new architecture instance from the selected task and model
settings, configure the GPT-5 service in `~/.metagpt/openai.yaml` and run:

```bash
python3 results/RQ1/09_small_java_strength_sweep/final_architectures/replay.py \
  --mode architecture --project p01_snake_game_java \
  --output-dir /tmp/prowes_p01_architecture
```

These generation commands create fresh outputs in the requested directory.
Model generation may produce another valid instance; the published baseline
and sweep results are checked against their saved source and outcome records.
