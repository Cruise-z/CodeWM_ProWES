# Caro/Python generation status evidence

This directory contains one normalized status JSON file for each of the 1,486
positive-strength Caro/Python attempts that ended before a complete project
was available for Docker evaluation. The matching rows in
`../audit/caro_python_strength_states.csv` have `category=BE`,
`be_subtype=generation_incomplete`, and `tested=False`; their
`generation_evidence_json` field points to the status file.

Each JSON records the project, processor, strength, RNG seed, and a
`generation_report`. The report includes completion and truncation flags,
expected/completed/saved file counts, and per-file finish reason, truncation
flag, token usage, and content hashes. These fields support the classification
of generation ending before Docker evaluation. They do not establish an
adjacent-strength code change or successful watermark embedding.

The packaged JSON omits environment-specific absolute source paths. It is
normalized evidence, not a byte-identical copy of the source status file.
`manifest.csv` lists the source-file SHA-256 (`raw_source_sha256`) and the
packaged file's SHA-256 (`sha256`) and size (`bytes`). The source hash
identifies the underlying status record; the packaged hash verifies the file
released here.

These status records are not Docker execution logs, complete generated
repository snapshots, or detector scores. Their `BE` label is the end-to-end
pre-test classification in the all-attempt ledger and does not assert a
Docker build failure.
