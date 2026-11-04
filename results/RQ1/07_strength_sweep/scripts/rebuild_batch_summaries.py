#!/usr/bin/env python3
"""Rebuild Docker outcomes and available full-attempt batch summaries."""

from __future__ import annotations

import argparse
from collections import Counter, defaultdict
import csv
import hashlib
import json
from pathlib import Path
import re


ROOT = Path(__file__).resolve().parents[1]
LABELS = {
    "BE": "[Build Error]",
    "TE": "[Test Error]",
    "RE": "[Runtime Error]",
    "Pass": "[Pass]",
}
SEED = re.compile(r"(?:^|_)rngS=(\d+)")


def sha256(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(4 * 1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--master", type=Path, default=ROOT / "data/watermark_points.csv")
    parser.add_argument("--data", type=Path, default=ROOT / "data")
    parser.add_argument("--states", type=Path, default=ROOT / "audit/caro_python_strength_states.csv")
    args = parser.parse_args()

    with args.master.open(newline="", encoding="utf-8") as stream:
        rows = list(csv.DictReader(stream))
    grouped: dict[tuple[str, str, str], Counter[str]] = defaultdict(Counter)
    for row in rows:
        if row["category"] == "Excluded":
            continue
        if row["category"] not in LABELS:
            raise ValueError(f"Unexpected point outcome: {row['category']}")
        grouped[row["project"], row["language"], row["method_config"]][row["category"]] += 1

    with args.states.open(newline="", encoding="utf-8") as stream:
        states = list(csv.DictReader(stream))
    attempts: dict[str, Counter[str]] = defaultdict(Counter)
    tested_attempts: dict[str, Counter[str]] = defaultdict(Counter)
    for state in states:
        if state["positive"] != "True":
            continue
        config = state["method_config"]
        category = state["category"]
        if state["runner_status"] == "generation_truncated":
            if category != "BE" or state["be_subtype"] != "generation_incomplete" or state["tested"] != "False":
                raise ValueError(f"Invalid generation-stage BE: {config} {state['strength']}")
            attempts[config]["generation_incomplete"] += 1
        elif state["tested"] == "True":
            if category not in LABELS:
                raise ValueError(f"Invalid tested outcome: {config} {state['strength']}")
            tested_attempts[config][category] += 1
            if category == "BE":
                if state["be_subtype"] != "docker_build_or_configuration":
                    raise ValueError(f"Invalid Docker-stage BE: {config} {state['strength']}")
                attempts[config]["docker_build_or_configuration"] += 1
        elif state["skipped"] == "True" and category == "NotEvaluated":
            attempts[config]["unchanged"] += 1
        else:
            raise ValueError(f"Unhandled attempt state: {config} {state['strength']}")
        attempts[config][category] += 1
    if len(attempts) != 20 or any(sum(counts[category] for category in (*LABELS, "NotEvaluated")) != 60 for counts in attempts.values()):
        raise ValueError("Expected 20 Caro/Python configurations with 60 positive strengths each")

    batch_paths = sorted(args.data.rglob("*batch_summary_rngS=*.json"))
    if len(batch_paths) != 300 or len(grouped) != 300:
        raise ValueError(f"Expected 300 batch records and groups; found {len(batch_paths)}, {len(grouped)}")
    seen = set()
    master_hash = sha256(args.master)
    states_hash = sha256(args.states)
    for path in batch_paths:
        relative = path.relative_to(args.data)
        if len(relative.parts) != 4:
            raise ValueError(f"Unexpected batch path: {relative}")
        project, language, config = relative.parts[:3]
        key = (project, language, config)
        if key not in grouped or key in seen:
            raise ValueError(f"Missing or duplicated point group for {relative}")
        seen.add(key)
        current = json.loads(path.read_text(encoding="utf-8"))
        seed = SEED.search(config)
        if seed is None or int(seed.group(1)) != current["rng_seed"] or language != current["language"]:
            raise ValueError(f"Batch metadata does not match path: {relative}")
        counts = grouped[key]
        payload = {
            "project_name": current["project_name"],
            "rng_seed": current["rng_seed"],
            "language": language,
            "counts": {
                "[Build Error]": counts["BE"],
                "[Test Error]": counts["TE"],
                "[Runtime Error]": counts["RE"],
                "[Pass]": counts["Pass"],
            },
            "source": "selected_execution_logs_classified_by_paper_outcome_rules",
            "master_table_sha256": master_hash,
        }
        if project == "caro" and language == "python":
            attempt = attempts[config]
            if tested_attempts[config] != counts:
                raise ValueError(f"Tested attempt outcomes differ from point logs: {config}")
            if attempt["BE"] != attempt["generation_incomplete"] + attempt["docker_build_or_configuration"]:
                raise ValueError(f"BE subtypes do not sum: {config}")
            if attempt["NotEvaluated"] != attempt["unchanged"]:
                raise ValueError(f"Unchanged count differs: {config}")
            payload["attempt_counts"] = {
                "[Build Error]": attempt["BE"],
                "[Test Error]": attempt["TE"],
                "[Runtime Error]": attempt["RE"],
                "[Pass]": attempt["Pass"],
                "[Unchanged]": attempt["unchanged"],
            }
            payload["be_subtype_counts"] = {
                "generation_incomplete": attempt["generation_incomplete"],
                "docker_build_or_configuration": attempt["docker_build_or_configuration"],
            }
            payload["attempt_source"] = "positive_strength_state_ledger"
            payload["attempt_ledger_sha256"] = states_hash
        path.write_text(json.dumps(payload, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    if seen != set(grouped):
        raise ValueError("Some final point groups have no batch record")
    if {key[2] for key in seen if key[:2] == ("caro", "python")} != set(attempts):
        raise ValueError("Caro/Python attempt states do not match packaged batches")
    print(f"Rebuilt {len(seen)} log-derived batch summaries from {len(rows)} selected points")


if __name__ == "__main__":
    main()
