#!/usr/bin/env python3
"""Export project-cluster 95% intervals for the medium-size RQ1 evaluation.

Each language is resampled separately. A draw selects five project identities
with replacement, retaining each selected project's complete method-specific
configuration and strength counts. The same draws are used for all methods
within a language. Intervals use 10,000 replicates and Type-7 percentiles.
"""

from __future__ import annotations

import argparse
import csv
import random
from collections import Counter, defaultdict
from dataclasses import dataclass
from decimal import Decimal
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
SUMMARY = ROOT / "paper_reproduction/tables/RQ1/applicability/summary_method_project_language.csv"
POINTS = ROOT / "results/RQ1/07_strength_sweep/data/watermark_points.csv"
TABLE_V = ROOT / "paper_reproduction/tables/RQ1/applicability/table_v.csv"
OUTPUT = ROOT / "paper_reproduction/tables/RQ1/applicability/bootstrap_ci.csv"
LANGUAGES = ("java", "python", "cpp")
METHODS = ("wllm", "ewd", "sweet", "stone", "codeip", "waterfall")
OUTCOMES = ("Pass", "BE", "TE", "RE")
METRICS = ("S_delta", "Pass", "EAR", "Err", "EEI_lower", "EEI_upper")
FIELDS = ("language", "method", "project_clusters", "replicates", "rng_seed",
          *(field for metric in METRICS
            for field in (f"{metric}_point", f"{metric}_ci_lower", f"{metric}_ci_upper")))


@dataclass(frozen=True)
class ProjectRecord:
    grid: int
    effective: int
    passed: int
    errors: int
    eei_lower: float
    eei_upper: float


def read_csv(path: Path) -> list[dict[str, str]]:
    with path.open(newline="", encoding="utf-8-sig") as stream:
        return list(csv.DictReader(stream))


def percentile_type7(values: list[float], probability: float) -> float:
    ordered = sorted(values)
    position = (len(ordered) - 1) * probability
    lower = int(position)
    weight = position - lower
    return ordered[lower] * (1.0 - weight) + ordered[min(lower + 1, len(ordered) - 1)] * weight


def load_records(summary_path: Path, points_path: Path) -> tuple[list[str], dict[tuple[str, str, str], ProjectRecord]]:
    observed: dict[tuple[str, str, str], Counter[str]] = defaultdict(Counter)
    strengths: dict[tuple[str, str, str], list[Decimal]] = defaultdict(list)
    for row in read_csv(points_path):
        key = row["language"], row["watermark_method"], row["project"]
        category = row["category"]
        if category not in OUTCOMES:
            raise ValueError(f"Unclassified medium-size point: {key} at {row['strength']}")
        strength = Decimal(row["strength"])
        if not (Decimal("0.1") <= strength <= Decimal("15.0")) or strength % Decimal("0.1"):
            raise ValueError(f"Strength outside the positive grid: {key} at {strength}")
        observed[key][category] += 1
        strengths[key].append(strength)

    records: dict[tuple[str, str, str], ProjectRecord] = {}
    for row in read_csv(summary_path):
        key = row["language"], row["watermark_method"], row["project"]
        if key in records:
            raise ValueError(f"Duplicate project summary: {key}")
        grid = int(row["planned_strength_points"])
        effective = int(row["effective_response_points"])
        counts = {category: int(row[category]) for category in OUTCOMES}
        if (grid != 150 * int(row["parameter_runs"])
                or effective != sum(counts.values())
                or effective != len(strengths[key])
                or effective == 0
                or int(row["NoEffectiveResponse"]) != grid - effective
                or int(row["docker_tested"]) != effective
                or int(row["Excluded"]) != 0
                or counts != {category: observed[key][category] for category in OUTCOMES}):
            raise ValueError(f"Point and project summary counts differ: {key}")
        records[key] = ProjectRecord(
            grid=grid, effective=effective, passed=counts["Pass"],
            errors=counts["BE"] + counts["TE"] + counts["RE"],
            eei_lower=float(min(strengths[key])),
            eei_upper=float(max(strengths[key])),
        )
    if set(strengths) != set(records) or len(records) != 90:
        raise ValueError("Expected exactly 90 matched project/method/language cells")
    projects = sorted({project for _, _, project in records})
    if len(projects) != 5 or any(
        (language, method, project) not in records
        for language in LANGUAGES for method in METHODS for project in projects
    ):
        raise ValueError("Expected the same five projects for every method and language")
    return projects, records


def metric_values(records: list[ProjectRecord]) -> dict[str, float]:
    grid = sum(record.grid for record in records)
    effective = sum(record.effective for record in records)
    passed = sum(record.passed for record in records)
    errors = sum(record.errors for record in records)
    if grid <= 0 or effective <= 0:
        raise ValueError("Bootstrap sample has no valid grid or effective response")
    return {
        "S_delta": 100.0 * effective / grid,
        "Pass": 100.0 * passed / grid,
        "EAR": 100.0 * passed / effective,
        "Err": 100.0 * errors / grid,
        "EEI_lower": sum(record.eei_lower for record in records) / len(records),
        "EEI_upper": sum(record.eei_upper for record in records) / len(records),
    }


def bootstrap(summary_path: Path, points_path: Path, table_path: Path,
              replicates: int, seed: int) -> list[dict[str, object]]:
    if replicates < 2:
        raise ValueError("Bootstrap requires at least two replicates")
    projects, records = load_records(summary_path, points_path)
    table_rows = read_csv(table_path)
    table_v = {(row["language"], row["method"]): row for row in table_rows}
    if len(table_rows) != len(LANGUAGES) * len(METHODS) or len(table_v) != len(table_rows):
        raise ValueError("Expected 18 medium-size Table V rows")
    rng = random.Random(seed)
    output: list[dict[str, object]] = []
    for language in LANGUAGES:
        samples = [[projects[rng.randrange(len(projects))] for _ in projects]
                   for _ in range(replicates)]
        for method in METHODS:
            project_records = {project: records[(language, method, project)] for project in projects}
            point = metric_values(list(project_records.values()))
            table_row = table_v[(language, method)]
            if (sum(record.grid for record in project_records.values()) != int(table_row["grid_points"])
                    or sum(record.effective for record in project_records.values()) != int(table_row["effective_points"])
                    or abs(point["S_delta"] - (100.0 - float(table_row["WIPR_pct"]))) > 1e-5
                    or abs(point["Pass"] - float(table_row["Pass_pct"])) > 1e-5
                    or abs(point["Err"] - float(table_row["Err_pct"])) > 1e-5):
                raise ValueError(f"Bootstrap point estimate differs from Table V: {language}/{method}")
            distribution = {metric: [] for metric in METRICS}
            for sample in samples:
                values = metric_values([project_records[project] for project in sample])
                for metric in METRICS:
                    distribution[metric].append(values[metric])
            row: dict[str, object] = {
                "language": language, "method": method,
                "project_clusters": len(projects),
                "replicates": replicates, "rng_seed": seed,
            }
            for metric in METRICS:
                row[f"{metric}_point"] = f"{point[metric]:.6f}"
                row[f"{metric}_ci_lower"] = f"{percentile_type7(distribution[metric], 0.025):.6f}"
                row[f"{metric}_ci_upper"] = f"{percentile_type7(distribution[metric], 0.975):.6f}"
            output.append(row)
    return output


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--summary", type=Path, default=SUMMARY)
    parser.add_argument("--points", type=Path, default=POINTS)
    parser.add_argument("--table-v", type=Path, default=TABLE_V)
    parser.add_argument("--output", type=Path, default=OUTPUT)
    parser.add_argument("--bootstrap-reps", type=int, default=10_000)
    parser.add_argument("--bootstrap-seed", type=int, default=20261202)
    args = parser.parse_args()
    rows = bootstrap(args.summary, args.points, args.table_v,
                     args.bootstrap_reps, args.bootstrap_seed)
    args.output.parent.mkdir(parents=True, exist_ok=True)
    with args.output.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=FIELDS, lineterminator="\n")
        writer.writeheader()
        writer.writerows(rows)
    print(f"Wrote {len(rows)} medium-size language/method intervals to {args.output}")


if __name__ == "__main__":
    main()
