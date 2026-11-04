#!/usr/bin/env python3
"""Summarize all Caro/Python positive-strength attempts by pipeline outcome.

Generation-incomplete attempts are a documented BE subtype. They have no
Docker result and are kept distinct from BE observed after Docker validation.
Unchanged complete outputs are accounted for separately from both outcomes.
"""

from __future__ import annotations

import argparse
from collections import Counter, defaultdict
import csv
from decimal import Decimal
import json
from pathlib import Path


PACKAGE = Path(__file__).resolve().parents[1]
METHODS = ("codeip", "ewd", "stone", "sweet", "waterfall", "wllm")
BANDS = tuple((start, start + 29) for start in (1, 31, 61, 91, 121))
COUNT_COLUMNS = (
    "total_attempts", "generation_complete", "docker_tested", "Pass", "BE",
    "BE_generation_incomplete", "BE_docker_build_or_configuration", "TE",
    "RE", "Unchanged",
)
RATE_COLUMNS = (
    "generation_completion_rate", "docker_test_rate", "pass_per_attempt",
    "BE_per_attempt", "BE_generation_incomplete_per_attempt",
    "BE_docker_build_or_configuration_per_attempt", "TE_per_attempt",
    "RE_per_attempt", "unchanged_per_attempt", "pass_given_docker_tested",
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
    total = counts["total_attempts"]
    tested = counts["docker_tested"]
    if total != counts["BE"] + counts["Pass"] + counts["TE"] + counts["RE"] + counts["Unchanged"]:
        raise ValueError(f"Attempt states do not partition total: {keys}")
    if counts["BE"] != counts["BE_generation_incomplete"] + counts["BE_docker_build_or_configuration"]:
        raise ValueError(f"BE subtypes do not sum to BE: {keys}")
    if total != counts["generation_complete"] + counts["BE_generation_incomplete"]:
        raise ValueError(f"Generation completion does not partition total: {keys}")
    if counts["generation_complete"] != tested + counts["Unchanged"]:
        raise ValueError(f"Complete states do not partition into tested/skipped: {keys}")
    result: dict[str, object] = dict(keys)
    result.update({column: counts[column] for column in COUNT_COLUMNS})
    result.update({
        "generation_completion_rate": rate(counts["generation_complete"], total),
        "docker_test_rate": rate(tested, total),
        "pass_per_attempt": rate(counts["Pass"], total),
        "BE_per_attempt": rate(counts["BE"], total),
        "BE_generation_incomplete_per_attempt": rate(counts["BE_generation_incomplete"], total),
        "BE_docker_build_or_configuration_per_attempt": rate(counts["BE_docker_build_or_configuration"], total),
        "TE_per_attempt": rate(counts["TE"], total),
        "RE_per_attempt": rate(counts["RE"], total),
        "unchanged_per_attempt": rate(counts["Unchanged"], total),
        "pass_given_docker_tested": rate(counts["Pass"], tested),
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
    seen_strengths: set[tuple[str, int]] = set()
    seen_tested: set[str] = set()
    for state in states:
        if state["positive"] != "True":
            continue
        method = state["method"]
        if method not in METHODS:
            raise ValueError(f"Unknown method: {method}")
        index = tenth(state["strength"])
        key = (state["method_config"], index)
        if key in seen_strengths:
            raise ValueError(f"Duplicate configuration/strength: {key}")
        seen_strengths.add(key)
        counters = (by_method[method], by_method["All"], by_band[method, band_index(index)], by_band["All", band_index(index)])
        for counts in counters:
            counts["total_attempts"] += 1

        if state["generation_complete"] == "False":
            if state["tested"] != "False" or state["skipped"] != "False" or state["evaluation_log"]:
                raise ValueError(f"Incomplete generation has a Docker outcome: {key}")
            for counts in counters:
                counts["BE"] += 1
                counts["BE_generation_incomplete"] += 1
        elif state["generation_complete"] == "True":
            for counts in counters:
                counts["generation_complete"] += 1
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
                for counts in counters:
                    counts["Unchanged"] += 1
            else:
                raise ValueError(f"Unaccounted completed state: {key}")
        else:
            raise ValueError(f"Unknown generation completion state: {key}")

    if seen_tested != set(master):
        raise ValueError("Not every selected Caro/Python Docker point has an attempt state")
    overall = by_method["All"]
    expected_counts = {
        "total_attempts": expected["positive_strength_states"],
        "BE_generation_incomplete": expected["generation_truncated_positive_points"],
        "Unchanged": expected["positive_skipped_or_unchanged_points"],
        "docker_tested": expected["docker_tested_positive_points"],
    }
    for name, value in expected_counts.items():
        if overall[name] != value:
            raise ValueError(f"Overall {name}={overall[name]}, expected {value}")
    if len(seen_strengths) != overall["total_attempts"] or len(by_method) != len(METHODS) + 1:
        raise ValueError("Configuration-strength coverage is incomplete")

    method_rows = [summarize(by_method[method], method=method) for method in (*METHODS, "All")]
    band_rows: list[dict[str, object]] = []
    for band, (start, end) in enumerate(BANDS):
        label = f"{start / 10:.1f}-{end / 10:.1f}"
        for method in (*METHODS, "All"):
            counts = by_band[method, band]
            band_rows.append(summarize(counts, strength_band=label, method=method))

    write_csv(args.method_output, ("method", *COUNT_COLUMNS, *RATE_COLUMNS), method_rows)
    write_csv(args.band_output, ("strength_band", "method", *COUNT_COLUMNS, *RATE_COLUMNS), band_rows)
    print(f"Wrote {len(method_rows)} method rows and {len(band_rows)} band rows from {overall['total_attempts']} attempts")
    print(f"All: generation BE={overall['BE_generation_incomplete']}, Docker BE={overall['BE_docker_build_or_configuration']}, "
          f"TE={overall['TE']}, Pass={overall['Pass']}, RE={overall['RE']}, Unchanged={overall['Unchanged']}")


if __name__ == "__main__":
    main()
