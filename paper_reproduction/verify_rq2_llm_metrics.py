#!/usr/bin/env python3
"""Recalculate all Table IX LLM+RAG metric cells from released sample records."""

from __future__ import annotations

import hashlib
import json
import subprocess
import sys
import tempfile
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
RESULTS = ROOT / "results/RQ2/05_llm_rag"
ANALYSIS = ROOT / "RQ2/source/project/srcMarker/SrcMarker/3_analysis.py"


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(4 * 1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def main() -> None:
    manifest = json.loads((RESULTS / "detection_manifest.json").read_text(encoding="utf-8"))
    protocol = manifest["protocol"]
    rows = manifest["results"]
    if len(rows) != 8 or len({(row["method"], row["dataset"]) for row in rows}) != 8:
        raise ValueError("Expected eight unique LLM+RAG detector cells")
    with tempfile.TemporaryDirectory(prefix="prowes-rq2-llm-metrics-") as temporary:
        for row in rows:
            stem = f"{row['method']}_{row['dataset']}_llm_all"
            evaluated = RESULTS / "main_eval" / f"{stem}_eval.jsonl"
            published = RESULTS / "metrics" / f"{stem}.json"
            regenerated = Path(temporary) / f"{stem}.json"
            if sha256(evaluated) != row["evaluated_sha256"]:
                raise ValueError(f"Evaluated sample checksum mismatch: {stem}")
            if sha256(published) != row["metrics_sha256"]:
                raise ValueError(f"Published metric checksum mismatch: {stem}")
            subprocess.run(
                [sys.executable, str(ANALYSIS), "--input", str(evaluated),
                 "--bootstrap", str(protocol["bootstrap_repetitions"]),
                 "--seed", str(protocol["bootstrap_seed"]),
                 "--json-output", str(regenerated)],
                cwd=ROOT, stdout=subprocess.DEVNULL, check=True,
            )
            if regenerated.read_bytes() != published.read_bytes():
                raise ValueError(f"Per-sample metric recomputation mismatch: {stem}")
    print("PASS: eight LLM+RAG metric cells recomputed from per-sample records")


if __name__ == "__main__":
    main()
