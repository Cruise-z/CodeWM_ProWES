#!/usr/bin/env python3
"""Summarize Caro/Python responses on the fixed 150-point strength grid."""

from __future__ import annotations

import argparse
from collections import Counter, defaultdict
import csv
from decimal import Decimal
import json
from pathlib import Path


PACKAGE = Path(__file__).resolve().parents[1]
METHODS = ("codeip", "ewd", "stone", "sweet", "waterfall", "wllm")
BANDS = tuple((start, start + 29) for start in range(1, 151, 30))
COUNT_COLUMNS = (
    "planned_strength_points", "effective_response_points", "NoEffectiveResponse",
    "docker_tested", "Pass", "BE", "BE_docker_build_or_configuration", "TE", "RE",
)
RATE_COLUMNS = (
    "effective_response_rate", "no_effective_response_rate",
    "pass_per_planned_strength", "BE_per_planned_strength",
    "TE_per_planned_strength", "RE_per_planned_strength",
    "pass_given_docker_tested",
    "BE_given_docker_tested", "TE_given_docker_tested",
    "RE_given_docker_tested",
)


def load_csv(path: Path) -> list[dict[str, str]]:
    with path.open(newline="", encoding="utf-8") as handle:
        return list(csv.DictReader(handle))


def write_csv(path: Path, fields: tuple[str, ...], rows: list[dict[str, object]]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", newline="", encoding="utf-8") as handle:
        writer = csv.DictWriter(handle, fieldnames=fields)
        writer.writeheader()
        writer.writerows(rows)


def tenth(value: str) -> int:
    scaled = Decimal(value) * 10
    if scaled != scaled.to_integral_value():
        raise ValueError(f"Strength is not on the 0.1 grid: {value}")
    index = int(scaled)
    if not 1 <= index <= 150:
        raise ValueError(f"Not a positive study strength: {value}")
    return index


def band_index(index: int) -> int:
    return (index - 1) // 30


def rate(numerator: int, denominator: int) -> str:
    return f"{numerator / denominator:.6f}" if denominator else ""


def summarize(counts: Counter[str], **keys: str) -> dict[str, object]:
    planned = counts["planned_strength_points"]
    tested = counts["docker_tested"]
    if tested != sum(counts[key] for key in ("BE", "Pass", "TE", "RE")):
        raise ValueError(f"Docker outcomes do not partition tested responses: {keys}")
    if counts["BE"] != counts["BE_docker_build_or_configuration"]:
        raise ValueError(f"Docker BE subtype does not sum to BE: {keys}")
    if not 0 <= tested <= planned:
        raise ValueError(f"Docker responses exceed the planned strength grid: {keys}")
    counts["effective_response_points"] = tested
    counts["NoEffectiveResponse"] = planned - tested
    result: dict[str, object] = dict(keys)
    result.update({column: counts[column] for column in COUNT_COLUMNS})
    result.update({
        "effective_response_rate": rate(tested, planned),
        "no_effective_response_rate": rate(counts["NoEffectiveResponse"], planned),
        "pass_per_planned_strength": rate(counts["Pass"], planned),
        "BE_per_planned_strength": rate(counts["BE"], planned),
        "TE_per_planned_strength": rate(counts["TE"], planned),
        "RE_per_planned_strength": rate(counts["RE"], planned),
        "pass_given_docker_tested": rate(counts["Pass"], tested),
        "BE_given_docker_tested": rate(counts["BE"], tested),
        "TE_given_docker_tested": rate(counts["TE"], tested),
        "RE_given_docker_tested": rate(counts["RE"], tested),
    })
    return result


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--states", type=Path, default=PACKAGE / "audit/caro_python_strength_states.csv")
    parser.add_argument("--master", type=Path, default=PACKAGE / "data/watermark_points.csv")
    parser.add_argument("--metadata", type=Path, default=PACKAGE / "metadata.json")
    parser.add_argument("--method-output", type=Path, default=PACKAGE / "audit/caro_python_attempt_summary.csv")
    parser.add_argument("--band-output", type=Path, default=PACKAGE / "audit/caro_python_strength_band_summary.csv")
    args = parser.parse_args()

    metadata = json.loads(args.metadata.read_text(encoding="utf-8"))
    expected = metadata["caro_python_strength_states"]
    states = load_csv(args.states)
    if len(states) != expected["all_strength_states"]:
        raise ValueError("Strength-state count differs from metadata")
    master = {
        row["evaluation_log"]: row for row in load_csv(args.master)
        if row["project"] == "caro" and row["language"] == "python"
    }
    if len(master) != expected["docker_tested_positive_points"]:
        raise ValueError("Current point table does not contain expected tested Caro/Python points")

    by_method: dict[str, Counter[str]] = defaultdict(Counter)
    by_band: dict[tuple[str, int], Counter[str]] = defaultdict(Counter)
    baseline_configs: dict[str, str] = {}
    for state in states:
        if state["positive"] != "False":
            continue
        if Decimal(state["strength"]) != 0 or state["generation_complete"] != "True":
            raise ValueError("Invalid strength-zero baseline")
        method = state["method"]
        config = state["method_config"]
        if method not in METHODS or config in baseline_configs:
            raise ValueError(f"Unknown method or duplicate baseline: {config}")
        baseline_configs[config] = method
        by_method[method]["planned_strength_points"] += 150
        by_method["All"]["planned_strength_points"] += 150
        for band in range(len(BANDS)):
            by_band[method, band]["planned_strength_points"] += 30
            by_band["All", band]["planned_strength_points"] += 30
    if len(baseline_configs) != 20:
        raise ValueError(f"Expected 20 Caro/Python baselines, found {len(baseline_configs)}")
    seen_strengths: set[tuple[str, int]] = set()
    seen_tested: set[str] = set()
    observed_unchanged = 0
    for state in states:
        if state["positive"] != "True":
            continue
        method = state["method"]
        if baseline_configs.get(state["method_config"]) != method:
            raise ValueError(f"Unknown or mismatched method configuration: {state['method_config']}")
        index = tenth(state["strength"])
        key = (state["method_config"], index)
        if key in seen_strengths:
            raise ValueError(f"Duplicate configuration/strength: {key}")
        seen_strengths.add(key)
        counters = (by_method[method], by_method["All"], by_band[method, band_index(index)], by_band["All", band_index(index)])
        if state["generation_complete"] != "True":
            raise ValueError(f"Non-complete state in retained ledger: {key}")
        if state["tested"] == "True" and state["skipped"] == "False":
            evaluation_log = state["evaluation_log"]
            if not evaluation_log or evaluation_log in seen_tested or evaluation_log not in master:
                raise ValueError(f"Missing, duplicate, or unselected Docker log: {key}")
            seen_tested.add(evaluation_log)
            outcome = master[evaluation_log]["category"]
            if outcome not in {"Pass", "BE", "TE", "RE"} or state["category"] != outcome:
                raise ValueError(f"Tested state disagrees with point table: {key}")
            for counts in counters:
                counts["docker_tested"] += 1
                counts[outcome] += 1
                if outcome == "BE":
                    counts["BE_docker_build_or_configuration"] += 1
        elif state["tested"] == "False" and state["skipped"] == "True":
            if state["category"] != "NotEvaluated" or state["evaluation_log"]:
                raise ValueError(f"Invalid unchanged state: {key}")
            observed_unchanged += 1
        else:
            raise ValueError(f"Unaccounted completed state: {key}")

    if seen_tested != set(master):
        raise ValueError("Not every selected Caro/Python Docker point has an attempt state")
    overall = by_method["All"]
    expected_counts = {"docker_tested": expected["docker_tested_positive_points"]}
    for name, value in expected_counts.items():
        if overall[name] != value:
            raise ValueError(f"Overall {name}={overall[name]}, expected {value}")
    if (len(seen_strengths) != expected["positive_strength_states"]
            or observed_unchanged != expected["positive_skipped_or_unchanged_points"]
            or len(seen_strengths) != overall["docker_tested"] + observed_unchanged
            or len(by_method) != len(METHODS) + 1):
        raise ValueError("Retained complete-state coverage does not reconcile")

    method_rows = [summarize(by_method[method], method=method) for method in (*METHODS, "All")]
    band_rows: list[dict[str, object]] = []
    for band, (start, end) in enumerate(BANDS):
        label = f"{start / 10:.1f}-{end / 10:.1f}"
        for method in (*METHODS, "All"):
            counts = by_band[method, band]
            band_rows.append(summarize(counts, strength_band=label, method=method))

    write_csv(args.method_output, ("method", *COUNT_COLUMNS, *RATE_COLUMNS), method_rows)
    write_csv(args.band_output, ("strength_band", "method", *COUNT_COLUMNS, *RATE_COLUMNS), band_rows)
    print(f"Wrote {len(method_rows)} method rows and {len(band_rows)} band rows on {overall['planned_strength_points']} planned strength points")
    print(f"All: Docker BE={overall['BE_docker_build_or_configuration']}, "
          f"TE={overall['TE']}, Pass={overall['Pass']}, RE={overall['RE']}, "
          f"NoEffectiveResponse={overall['planned_strength_points'] - overall['docker_tested']}")


if __name__ == "__main__":
    main()
