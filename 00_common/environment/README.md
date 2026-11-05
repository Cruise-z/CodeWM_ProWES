# Environment records

- `preflight.json`: RQ1 host, hardware, Python packages, model runtime,
  tokenizer/weights, container inspection, and executable version probes.
- `model_weights.json` and `model_replicas.json`: RQ1 model identity and replica
  consistency.
- `rq2_environment.json`: RQ2 seed, payload size, parser identity, input and
  checkpoint hashes, and bootstrap protocol.
- `requirements_rq2.txt`: minimum packages for the RQ2 attack layer.

RQ1 has no standalone lockfile. The preflight package inventory records the
versions in the executed environment.
