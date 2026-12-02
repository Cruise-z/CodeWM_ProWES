#!/usr/bin/env python3
"""Separate RDSC denominator sensitivity on the released Java score pairs.

The original RDSC denominator is |s0|. Sensitivity rows use
max(a0, q_m(a0)), where a0 is the mean absolute baseline file score for a
batch and q_m is a method-specific baseline quantile. A separate threshold-only
variant uses max(|s0|, q_m(a0)). All variants keep the same scored strengths,
configurations, and 14 project clusters. They are sensitivity analyses, not
replacements for the manuscript's RDSC.
"""

from __future__ import annotations

import argparse
import csv
import math
import random
from collections import defaultdict
from pathlib import Path
from statistics import mean, median

from recompute_rdsc import EPSILON, fmt, write_csv

BOOTSTRAP_SEED = 20261202
BOOTSTRAP_REPS = 10_000
QUANTILES = (0.05, 0.10, 0.25, 0.50)


def linear_quantile(values: list[float], fraction: float) -> float:
    ordered = sorted(values)
    position = (len(ordered) - 1) * fraction
    low, high = math.floor(position), math.ceil(position)
    return ordered[low] * (high - position) + ordered[high] * (position - low) if low != high else ordered[low]


def interval(values: list[float]) -> tuple[float, float]:
    return linear_quantile(values, 0.025), linear_quantile(values, 0.975)


def recompute(package: Path, points_path: Path, output: Path) -> list[dict[str, object]]:
    with (package / "per_strength_evidence/baseline_scores.csv").open(newline="") as stream:
        baseline_rows = list(csv.DictReader(stream))
    by_baseline: dict[tuple[str, str], list[float]] = defaultdict(list)
    for row in baseline_rows:
        key = row["project"], row["config_id"]
        by_baseline[key].append(float(row["oriented_score"]))
    if any(len(values) != 2 for values in by_baseline.values()):
        raise ValueError("Baseline score pairs are incomplete")
    with points_path.open(newline="") as stream:
        points = list(csv.DictReader(stream))
    by_batch: dict[tuple[str, str, str], list[dict[str, str]]] = defaultdict(list)
    for row in points:
        if row["RDSC"]:
            by_batch[row["project"], row["method"], row["config_id"]].append(row)
    projects = sorted({project for project, _, _ in by_batch})
    if len(projects) != 14:
        raise ValueError(f"Expected 14 project clusters, found {len(projects)}")
    methods = sorted({method for _, method, _ in by_batch})
    randomizer = random.Random(BOOTSTRAP_SEED)
    samples = [[randomizer.randrange(len(projects)) for _ in projects]
               for _ in range(BOOTSTRAP_REPS)]
    output_rows = []
    q25_batch_rows: list[dict[str, object]] = []
    q25_project_rows: list[dict[str, object]] = []
    s0_floor_batch_rows: list[dict[str, object]] = []
    s0_floor_project_rows: list[dict[str, object]] = []
    for method in methods:
        method_batches = {key: rows for key, rows in by_batch.items() if key[1] == method}
        batch_inputs: list[tuple[str, str, list[dict[str, str]], float, float, float]] = []
        inputs_by_project: dict[str, list[tuple[str, str, list[dict[str, str]], float, float, float]]] = defaultdict(list)
        for (project, _, cid), rows in method_batches.items():
            pair = by_baseline[project, cid]
            s0 = mean(pair)
            if abs(s0) < EPSILON:
                raise ValueError(f"Baseline below original epsilon: {project}/{cid}")
            a0 = mean(abs(x) for x in pair)
            weights = [float(row["strength"]) for row in rows]
            weighted_shift = sum(weight * (float(row["positive_score"]) - s0)
                                 for weight, row in zip(weights, rows)) / sum(weights)
            item = (project, cid, rows, s0, a0, weighted_shift)
            batch_inputs.append(item)
            inputs_by_project[project].append(item)
        a0_values = [item[4] for item in batch_inputs]
        taus = {q: linear_quantile(a0_values, q) for q in QUANTILES}
        for variant, q in (("original", None),
                           ("a0_floor_q05", 0.05),
                           ("a0_floor_q10", 0.10),
                           ("a0_floor_q25", 0.25),
                           ("a0_floor_q50", 0.50),
                           ("abs_s0_floor_q05", 0.05),
                           ("abs_s0_floor_q10", 0.10),
                           ("abs_s0_floor_q25", 0.25),
                           ("abs_s0_floor_q50", 0.50)):
            tau = taus.get(q, 0.0)
            project_batches: dict[str, list[float]] = defaultdict(list)
            floor_count = changed_count = paired_points = 0
            contribution: list[tuple[str, float]] = []
            for project, cid, rows, s0, a0, weighted_shift in batch_inputs:
                if q is None:
                    denominator = abs(s0)
                elif variant.startswith("abs_s0_floor_"):
                    denominator = max(abs(s0), tau)
                else:
                    denominator = max(a0, tau)
                if q is not None:
                    floor_count += (abs(s0) if variant.startswith("abs_s0_floor_") else a0) < tau
                    changed_count += denominator > abs(s0) + 1e-12
                value = weighted_shift / denominator
                project_batches[project].append(value)
                contribution.append((project, value))
                paired_points += len(rows)
                if variant == "a0_floor_q25":
                    q25_batch_rows.append({
                        "project": project, "method": method, "config_id": cid,
                        "batch": rows[0]["batch"], "paired_points": len(rows),
                        "baseline_score": fmt(s0), "baseline_abs_file_mean": fmt(a0),
                        "method_q25_floor": fmt(tau), "denominator": fmt(denominator),
                        "strength_weighted_score_shift": fmt(weighted_shift),
                        "RDSC_stable_q25": fmt(value),
                    })
                elif variant == "abs_s0_floor_q25":
                    s0_floor_batch_rows.append({
                        "project": project, "method": method, "config_id": cid,
                        "batch": rows[0]["batch"], "paired_points": len(rows),
                        "baseline_score": fmt(s0), "baseline_abs_file_mean": fmt(a0),
                        "method_q25_floor": fmt(tau), "denominator": fmt(denominator),
                        "strength_weighted_score_shift": fmt(weighted_shift),
                        "RDSC_abs_s0_floor_q25": fmt(value),
                    })
            values = [mean(project_batches[project]) for project in projects]
            if variant == "a0_floor_q25":
                for project in projects:
                    q25_project_rows.append({
                        "project": project, "method": method,
                        "paired_batches": len(project_batches[project]),
                        "RDSC_stable_q25_config_mean": fmt(mean(project_batches[project])),
                    })
            elif variant == "abs_s0_floor_q25":
                for project in projects:
                    s0_floor_project_rows.append({
                        "project": project, "method": method,
                        "paired_batches": len(project_batches[project]),
                        "RDSC_abs_s0_floor_q25_config_mean": fmt(mean(project_batches[project])),
                    })
            boot_means = []
            boot_medians = []
            for sample in samples:
                if q is None:
                    sampled_values = [values[i] for i in sample]
                else:
                    sampled_projects = [projects[i] for i in sample]
                    # The floor is sample-estimated. Recompute it inside each
                    # project-cluster bootstrap replicate, retaining duplicate
                    # projects and all of their configurations.
                    sampled_a0 = [item[4] for project in sampled_projects
                                  for item in inputs_by_project[project]]
                    sampled_tau = linear_quantile(sampled_a0, q)
                    baseline_scale = 3 if variant.startswith("abs_s0_floor_") else 4
                    sampled_values = [mean(item[5] / max(abs(item[baseline_scale]), sampled_tau)
                                           for item in inputs_by_project[project])
                                      for project in sampled_projects]
                boot_means.append(mean(sampled_values))
                boot_medians.append(median(sampled_values))
            mean_low, mean_high = interval(boot_means)
            median_low, median_high = interval(boot_medians)
            _, max_batch_value = max(contribution, key=lambda pair: abs(pair[1]))
            max_contribution = max(
                abs(value) / (len(projects) * len(project_batches[project]))
                for project, value in contribution
            )
            output_rows.append({
                "method": method, "variant": variant, "baseline_quantile": fmt(q),
                "denominator_floor": fmt(tau) if q is not None else "",
                "projects": len(projects), "paired_batches": len(method_batches),
                "paired_points": paired_points, "floor_activated_batches": floor_count,
                "denominator_changed_batches": changed_count,
                "RDSC_project_macro": fmt(mean(values)),
                "RDSC_project_macro_CI_low": fmt(mean_low),
                "RDSC_project_macro_CI_high": fmt(mean_high),
                "RDSC_project_median": fmt(median(values)),
                "RDSC_project_median_CI_low": fmt(median_low),
                "RDSC_project_median_CI_high": fmt(median_high),
                "max_abs_batch_RDSC": fmt(max_batch_value),
                "max_abs_batch_additive_contribution_to_macro": fmt(max_contribution),
                "bootstrap_reps": BOOTSTRAP_REPS,
                "bootstrap_seed": BOOTSTRAP_SEED,
            })
    output.mkdir(parents=True, exist_ok=True)
    legacy_sensitivity = [row for row in output_rows if not str(row["variant"]).startswith("abs_s0_floor_")
                          or row["variant"] == "abs_s0_floor_q25"]
    write_csv(output / "rdsc_denominator_sensitivity.csv", legacy_sensitivity,
              tuple(legacy_sensitivity[0]))
    strict_sensitivity = [row for row in output_rows if str(row["variant"]).startswith("abs_s0_floor_")]
    write_csv(output / "rdsc_abs_s0_floor_sensitivity.csv", strict_sensitivity,
              tuple(strict_sensitivity[0]))
    write_csv(output / "rdsc_stable_q25_by_batch.csv", q25_batch_rows,
              tuple(q25_batch_rows[0]))
    write_csv(output / "rdsc_stable_q25_by_project_method.csv", q25_project_rows,
              tuple(q25_project_rows[0]))
    q25_methods = [row for row in output_rows if row["variant"] == "a0_floor_q25"]
    write_csv(output / "rdsc_stable_q25_by_method.csv", q25_methods,
              tuple(q25_methods[0]))
    write_csv(output / "rdsc_abs_s0_floor_q25_by_batch.csv", s0_floor_batch_rows,
              tuple(s0_floor_batch_rows[0]))
    write_csv(output / "rdsc_abs_s0_floor_q25_by_project_method.csv", s0_floor_project_rows,
              tuple(s0_floor_project_rows[0]))
    s0_floor_methods = [row for row in output_rows if row["variant"] == "abs_s0_floor_q25"]
    write_csv(output / "rdsc_abs_s0_floor_q25_by_method.csv", s0_floor_methods,
              tuple(s0_floor_methods[0]))
    return output_rows


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--package", type=Path, default=Path(__file__).resolve().parents[1])
    parser.add_argument("--points", type=Path,
                        help="rdsc_points.csv from recompute_rdsc.py")
    parser.add_argument("--output", type=Path)
    args = parser.parse_args()
    package = args.package.resolve()
    points = args.points.resolve() if args.points else package / "derived/rdsc_points.csv"
    output = args.output.resolve() if args.output else package / "derived"
    rows = recompute(package, points, output)
    print(f"Recomputed {len(rows)} original/stability sensitivity rows")


if __name__ == "__main__":
    main()
