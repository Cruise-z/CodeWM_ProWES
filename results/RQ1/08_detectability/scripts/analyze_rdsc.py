#!/usr/bin/env python3
"""Recompute the paper's Flappy Bird strength-response statistic from raw runs.

Inputs are the new detection campaign's generation_status.csv and the
independently derived sample_scores.csv.  Every planned strength is retained in
the point ledger, including missing or incomplete runs.  A response is
effective only when the generated *source-code* tree differs from the
immediately preceding planned strength.  In particular, this script does not
infer a response from the presence of DTResults or from detector-score changes.

The source_tree_sha256 field must hash generated source files only, excluding
detector results, logs, documents, and build products.
"""

from __future__ import annotations

import argparse
import csv
from decimal import Decimal, InvalidOperation
import hashlib
import json
import math
from pathlib import Path
from typing import Any


METHODS = ("wllm", "ewd", "sweet", "stone", "waterfall")
EPSILON = 1e-12
GRID = tuple(Decimal(i) / Decimal(10) for i in range(151))
KEY_COLUMNS = ("project", "method", "seed", "strength")


def read_csv(path: Path, required: set[str]) -> list[dict[str, str]]:
    with path.open("r", newline="", encoding="utf-8") as handle:
        reader = csv.DictReader(handle)
        found = set(reader.fieldnames or ())
        missing = required - found
        if missing:
            raise ValueError(f"{path}: missing required columns {sorted(missing)}")
        return list(reader)


def parse_strength(value: str) -> Decimal:
    try:
        strength = Decimal(str(value).strip())
    except InvalidOperation as exc:
        raise ValueError(f"invalid strength {value!r}") from exc
    if not strength.is_finite():
        raise ValueError(f"non-finite strength {value!r}")
    return strength


def key(row: dict[str, str]) -> tuple[str, str, int, Decimal]:
    return (
        row["project"].strip(),
        row["method"].strip().lower(),
        int(row["seed"]),
        parse_strength(row["strength"]),
    )


def index_rows(
    rows: list[dict[str, str]],
    *,
    path: Path,
) -> dict[tuple[str, str, int, Decimal], dict[str, str]]:
    result: dict[tuple[str, str, int, Decimal], dict[str, str]] = {}
    for row in rows:
        row_key = key(row)
        if row_key in result:
            raise ValueError(f"{path}: duplicate project/method/seed/strength {row_key}")
        result[row_key] = row
    return result


def finite_float(value: str | None) -> float | None:
    if value is None or not str(value).strip():
        return None
    try:
        number = float(value)
    except ValueError:
        return None
    return number if math.isfinite(number) else None


def yes(value: str | None) -> bool | None:
    if value is None or not str(value).strip():
        return None
    normalized = str(value).strip().lower()
    if normalized in {"1", "true", "yes"}:
        return True
    if normalized in {"0", "false", "no"}:
        return False
    raise ValueError(f"invalid boolean value {value!r}")


def generation_complete(row: dict[str, str] | None) -> bool:
    if row is None:
        return False
    explicit = yes(row.get("generation_complete"))
    if explicit is not None:
        return explicit
    return row.get("status", "").strip().lower() == "complete"


def fully_scored(
    generation: dict[str, str] | None,
    sample: dict[str, str] | None,
) -> bool:
    if generation is None or sample is None:
        return False
    if generation.get("status", "").strip().lower() != "complete":
        return False
    sample_status = sample.get("status", "complete").strip().lower()
    if sample_status and sample_status != "complete":
        return False
    expected = generation.get("expected_detres_count", "").strip()
    scored = generation.get("scored_file_count", "").strip()
    if expected and scored and int(expected) != int(scored):
        raise ValueError(
            f"run {generation.get('run_id', '')}: status=complete but scored "
            f"{scored}/{expected} detector files"
        )
    return finite_float(sample.get("project_mean")) is not None


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for block in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def write_csv(path: Path, rows: list[dict[str, Any]], fields: list[str]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", newline="", encoding="utf-8") as handle:
        writer = csv.DictWriter(handle, fieldnames=fields)
        writer.writeheader()
        writer.writerows(rows)


def analyze(
    generations: dict[tuple[str, str, int, Decimal], dict[str, str]],
    samples: dict[tuple[str, str, int, Decimal], dict[str, str]],
    project: str,
    seed: int,
    methods: tuple[str, ...],
) -> tuple[list[dict[str, Any]], list[dict[str, Any]]]:
    points: list[dict[str, Any]] = []
    summaries: list[dict[str, Any]] = []

    for method in methods:
        selected = [
            generations[(project, method, seed, strength)]
            for strength in GRID
            if (project, method, seed, strength) in generations
        ]
        for fingerprint_field in ("input_sha256", "team_sha256"):
            fingerprints = {
                row[fingerprint_field].strip()
                for row in selected
                if row.get(fingerprint_field, "").strip()
            }
            if len(fingerprints) > 1:
                raise ValueError(
                    f"{project}/{method}/{seed}: {fingerprint_field} varies "
                    "across the RDSC strength trajectory"
                )
        baseline_key = (project, method, seed, GRID[0])
        baseline_gen = generations.get(baseline_key)
        baseline_sample = samples.get(baseline_key)
        baseline_score = (
            finite_float(baseline_sample.get("project_mean"))
            if fully_scored(baseline_gen, baseline_sample)
            else None
        )
        baseline_valid = baseline_score is not None and abs(baseline_score) >= EPSILON
        numerator = 0.0
        denominator = 0.0
        state_counts: dict[str, int] = {}

        for index, strength in enumerate(GRID):
            run_key = (project, method, seed, strength)
            current = generations.get(run_key)
            sample = samples.get(run_key)
            if current is not None and sample is not None:
                if current.get("run_id") and sample.get("run_id") and current["run_id"] != sample["run_id"]:
                    raise ValueError(f"{run_key}: generation and score run_id differ")
                score_hash = sample.get("source_tree_sha256", "").strip()
                generation_hash = current.get("source_tree_sha256", "").strip()
                if score_hash and generation_hash and score_hash != generation_hash:
                    raise ValueError(f"{run_key}: generation and score source hashes differ")
            previous = generations.get((project, method, seed, GRID[index - 1])) if index else None
            current_hash = (current or {}).get("source_tree_sha256", "").strip()
            previous_hash = (previous or {}).get("source_tree_sha256", "").strip()
            current_score = (
                finite_float(sample.get("project_mean"))
                if fully_scored(current, sample)
                else None
            )
            relative: float | None = None
            weighted: float | None = None

            if current is None:
                state = "missing"
            elif not generation_complete(current):
                state = "generation_incomplete"
            elif not current_hash:
                state = "source_hash_missing"
            elif index == 0:
                if baseline_score is None:
                    state = "baseline_score_missing"
                elif not baseline_valid:
                    state = "baseline_score_too_small"
                else:
                    state = "baseline"
            elif not generation_complete(previous) or not previous_hash:
                state = "comparison_unavailable"
            elif current_hash == previous_hash:
                state = "plateau" if current_score is not None else "plateau_score_missing"
            elif current_score is None:
                state = "effective_score_missing"
            elif not baseline_valid:
                state = "effective_baseline_invalid"
            else:
                state = "effective"
                relative = (current_score - baseline_score) / abs(baseline_score)
                weighted = float(strength) * relative
                numerator += weighted
                denominator += float(strength)

            state_counts[state] = state_counts.get(state, 0) + 1
            points.append(
                {
                    "project": project,
                    "method": method,
                    "seed": seed,
                    "strength": f"{strength:.1f}",
                    "run_id": (current or {}).get("run_id", ""),
                    "generation_status": (current or {}).get("status", ""),
                    "source_tree_sha256": current_hash,
                    "preceding_source_tree_sha256": previous_hash,
                    "project_mean_score": current_score,
                    "baseline_project_mean_score": baseline_score,
                    "response_state": state,
                    "relative_score_change": relative,
                    "strength_weighted_change": weighted,
                    "included_in_rdsc": state == "effective",
                }
            )

        complete_trajectory = (
            baseline_valid
            and sum(state_counts.values()) == len(GRID)
            and set(state_counts).issubset({"baseline", "plateau", "effective"})
            and denominator > 0
        )
        observed_rdsc = numerator / denominator if denominator and baseline_valid else None
        summaries.append(
            {
                "project": project,
                "method": method,
                "seed": seed,
                "baseline_score": baseline_score,
                "baseline_valid": baseline_valid,
                "complete_trajectory": complete_trajectory,
                "planned_strengths": len(GRID),
                "effective_scored_strengths": state_counts.get("effective", 0),
                "plateau_strengths": state_counts.get("plateau", 0),
                "missing_strengths": state_counts.get("missing", 0),
                "generation_incomplete_strengths": state_counts.get("generation_incomplete", 0),
                "comparison_unavailable_strengths": state_counts.get("comparison_unavailable", 0),
                "effective_score_missing_strengths": state_counts.get("effective_score_missing", 0),
                "plateau_score_missing_strengths": state_counts.get("plateau_score_missing", 0),
                "weighted_numerator": numerator,
                "weight_denominator": denominator,
                "observed_rdsc": observed_rdsc,
                "rdsc": observed_rdsc if complete_trajectory else None,
                "state_counts_json": json.dumps(state_counts, sort_keys=True),
            }
        )

    return points, summaries


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--generation-status", required=True, type=Path)
    parser.add_argument("--sample-scores", required=True, type=Path)
    parser.add_argument("--output-dir", required=True, type=Path)
    parser.add_argument("--project", default="flappy_bird_java")
    parser.add_argument("--seed", type=int, default=3514086530)
    parser.add_argument("--methods", default=",".join(METHODS))
    args = parser.parse_args()

    methods = tuple(name.strip().lower() for name in args.methods.split(",") if name.strip())
    if not methods or len(methods) != len(set(methods)):
        parser.error("--methods must contain distinct method names")

    generation_rows = read_csv(
        args.generation_status,
        set(KEY_COLUMNS) | {"run_id", "status", "source_tree_sha256"},
    )
    sample_rows = read_csv(
        args.sample_scores,
        set(KEY_COLUMNS) | {"project_mean"},
    )
    generations = index_rows(generation_rows, path=args.generation_status)
    samples = index_rows(sample_rows, path=args.sample_scores)
    points, summaries = analyze(generations, samples, args.project, args.seed, methods)

    output_dir: Path = args.output_dir
    write_csv(output_dir / "rdsc_points.csv", points, list(points[0]))
    write_csv(output_dir / "rdsc_summary.csv", summaries, list(summaries[0]))
    protocol = {
        "project": args.project,
        "seed": args.seed,
        "methods": methods,
        "strength_grid": "0.0 through 15.0 inclusive in 0.1 steps",
        "effective_response_rule": "generated source-code tree differs from the immediately preceding planned strength",
        "score_rule": "arithmetic mean of finite detector scores over all generated source-code files; missing scores invalidate the sample",
        "rdsc_formula": "sum(delta * (score_delta - score_0) / abs(score_0)) / sum(delta) over effective scored strengths",
        "baseline_epsilon": EPSILON,
        "missing_data_rule": "retain and label every planned strength; never interpolate or relabel an incomplete run; full-grid RDSC is blank when any planned state is unevaluable",
        "uncertainty": "one fixed seed; no sampling confidence interval is estimated",
        "input_sha256": {
            str(args.generation_status): sha256(args.generation_status),
            str(args.sample_scores): sha256(args.sample_scores),
        },
    }
    (output_dir / "rdsc_protocol.json").write_text(
        json.dumps(protocol, indent=2, ensure_ascii=False) + "\n",
        encoding="utf-8",
    )
    for row in summaries:
        print(
            f"{row['method']}: RDSC={row['rdsc']} "
            f"effective={row['effective_scored_strengths']} "
            f"missing={row['missing_strengths']} "
            f"incomplete={row['generation_incomplete_strengths']}"
        )


if __name__ == "__main__":
    main()
