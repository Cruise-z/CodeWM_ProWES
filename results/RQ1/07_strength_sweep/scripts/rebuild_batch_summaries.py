#!/usr/bin/env python3
"""Rebuild one log-derived batch summary for every classified parameter run."""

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
PROJECT_NAME = re.compile(r"^(?P<name>.+)_(?:codeip|ewd|stone|sweet|waterfall|wllm)_T=")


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
        if row["category"] not in LABELS:
            raise ValueError(f"Unexpected point outcome: {row['category']}")
        grouped[row["project"], row["language"], row["method_config"]][row["category"]] += 1

    with args.states.open(newline="", encoding="utf-8") as stream:
        states = list(csv.DictReader(stream))
    complete_states: dict[str, Counter[str]] = defaultdict(Counter)
    tested_attempts: dict[str, Counter[str]] = defaultdict(Counter)
    baseline_configs: set[str] = set()
    for state in states:
        if state["positive"] != "True":
            if state["strength"] != "0.0" or state["generation_complete"] != "True":
                raise ValueError(f"Invalid strength-zero baseline: {state['method_config']}")
            baseline_configs.add(state["method_config"])
            continue
        config = state["method_config"]
        category = state["category"]
        if state["generation_complete"] != "True":
            raise ValueError(f"Non-complete state in retained ledger: {config} {state['strength']}")
        if state["tested"] == "True":
            if category not in LABELS:
                raise ValueError(f"Invalid tested outcome: {config} {state['strength']}")
            tested_attempts[config][category] += 1
            if category == "BE":
                if state["be_subtype"] != "docker_build_or_configuration":
                    raise ValueError(f"Invalid Docker-stage BE: {config} {state['strength']}")
                complete_states[config]["docker_build_or_configuration"] += 1
        elif state["skipped"] == "True" and category == "NotEvaluated":
            complete_states[config]["observed_unchanged"] += 1
        else:
            raise ValueError(f"Unhandled attempt state: {config} {state['strength']}")
        complete_states[config][category] += 1
    if (len(baseline_configs) != 20 or set(complete_states) != baseline_configs
            or sum(sum(counts[category] for category in (*LABELS, "NotEvaluated")) for counts in complete_states.values()) != sum(state["positive"] == "True" for state in states)):
        raise ValueError("Retained complete Caro/Python strength coverage differs from ledger")

    batch_paths = sorted(args.data.rglob("*batch_summary_rngS=*.json"))
    if len(grouped) != 302:
        raise ValueError(f"Expected 302 classified parameter runs; found {len(grouped)}")
    existing: set[tuple[str, str, str]] = set()
    for path in batch_paths:
        relative = path.relative_to(args.data)
        if len(relative.parts) != 4:
            raise ValueError(f"Unexpected batch path: {relative}")
        project, language, config = relative.parts[:3]
        key = (project, language, config)
        if key not in grouped or key in existing:
            raise ValueError(f"Missing or duplicated point group for {relative}")
        existing.add(key)
        seed = SEED.search(config)
        name = PROJECT_NAME.match(config)
        if seed is None or name is None or relative.name != f"{name.group('name')}_batch_summary_rngS={seed.group(1)}.json":
            raise ValueError(f"Batch path does not match the point configuration: {relative}")

    master_hash = sha256(args.master)
    states_hash = sha256(args.states)
    for key in sorted(grouped):
        project, language, config = key
        seed = SEED.search(config)
        if seed is None:
            raise ValueError(f"Batch configuration has no rngS seed: {config}")
        name = PROJECT_NAME.match(config)
        if name is None:
            raise ValueError(f"Batch configuration has no project name: {config}")
        project_name = name.group("name")
        path = args.data / project / language / config / f"{project_name}_batch_summary_rngS={seed.group(1)}.json"
        counts = grouped[key]
        observed_response = sum(counts.values())
        if not 0 <= observed_response <= 150:
            raise ValueError(f"Docker responses exceed the 150-point grid: {config}")
        payload = {
            "project_name": project_name,
            "rng_seed": int(seed.group(1)),
            "language": language,
            "counts": {
                "[Build Error]": counts["BE"],
                "[Test Error]": counts["TE"],
                "[Runtime Error]": counts["RE"],
                "[Pass]": counts["Pass"],
            },
            "source": "all_classifiable_docker_logs_paper_outcome_rules",
            "master_table_sha256": master_hash,
            "strength_grid_size": 150,
            "strength_grid_counts": {
                "[Build Error]": counts["BE"],
                "[Test Error]": counts["TE"],
                "[Runtime Error]": counts["RE"],
                "[Pass]": counts["Pass"],
                "[NoEffectiveResponse]": 150 - observed_response,
            },
            "strength_grid_source": "fixed_0p1_to_15p0_protocol_and_docker_point_table",
        }
        if project == "caro" and language == "python":
            attempt = complete_states[config]
            if tested_attempts[config] != counts:
                raise ValueError(f"Tested attempt outcomes differ from point logs: {config}")
            if attempt["BE"] != attempt["docker_build_or_configuration"]:
                raise ValueError(f"Docker BE subtype does not sum: {config}")
            if attempt["NotEvaluated"] != attempt["observed_unchanged"]:
                raise ValueError(f"Unchanged count differs: {config}")
            payload["be_subtype_counts"] = {
                "docker_build_or_configuration": attempt["docker_build_or_configuration"],
            }
            payload["strength_grid_ledger_sha256"] = states_hash
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(json.dumps(payload, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    if {key[2] for key in grouped if key[:2] == ("caro", "python")} != set(complete_states):
        raise ValueError("Caro/Python attempt states do not match packaged batches")
    print(f"Rebuilt {len(grouped)} log-derived batch summaries from {len(rows)} classified Docker logs")


if __name__ == "__main__":
    main()
