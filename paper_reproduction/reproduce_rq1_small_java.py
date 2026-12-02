#!/usr/bin/env python3
"""Build paper-ready small-Java RQ1 metrics from the released batch ledger."""

from __future__ import annotations

import argparse
import csv
import random
from collections import defaultdict
from dataclasses import dataclass
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "results/RQ1/09_small_java_strength_sweep/derived"
OUTPUT = ROOT / "paper_reproduction/tables/RQ1/small_java"
METHODS = ("wllm", "ewd", "sweet", "stone", "codeip", "waterfall")
METHOD_NAMES = {name: name.upper() for name in METHODS}
METHOD_NAMES.update({"codeip": "CodeIP", "waterfall": "Waterfall"})
BOOTSTRAP_METRICS = ("S_delta", "Pass", "EAR", "Err", "EEI_lower", "EEI_upper")
RADAR_BOUNDS = {"S_delta": (5.0, 25.0), "EEI_span": (2.5, 11.5),
                "EAR": (45.0, 70.0)}


@dataclass(frozen=True)
class ProjectMetric:
    grid: int
    effective: int
    passed: int
    errors: int
    eei_lower: float | None
    eei_upper: float | None


def read_csv(path: Path) -> list[dict[str, str]]:
    with path.open(newline="", encoding="utf-8") as stream:
        return list(csv.DictReader(stream))


def write_csv(path: Path, fields: list[str], rows: list[dict[str, object]]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=fields, lineterminator="\n")
        writer.writeheader()
        writer.writerows(rows)


def percent(count: int, denominator: int) -> float:
    return 100.0 * count / denominator if denominator else float("nan")


def project_metrics(batch_rows: list[dict[str, str]]) -> tuple[list[str], dict[str, dict[str, ProjectMetric]]]:
    grouped: dict[tuple[str, str], list[dict[str, str]]] = defaultdict(list)
    for row in batch_rows:
        grouped[(row["project"], row["method"])].append(row)
    projects = sorted({project for project, _ in grouped})
    if len(projects) != 14 or len(grouped) != 14 * len(METHODS):
        raise ValueError("expected 14 projects and all six watermark methods")
    result: dict[str, dict[str, ProjectMetric]] = defaultdict(dict)
    for (project, method), rows in grouped.items():
        lower = [float(row["EEI_lower"]) for row in rows if row["EEI_lower"]]
        upper = [float(row["EEI_upper"]) for row in rows if row["EEI_upper"]]
        result[method][project] = ProjectMetric(
            grid=sum(int(row["grid_points"]) for row in rows),
            effective=sum(int(row["effective_points"]) for row in rows),
            passed=sum(int(row["Pass"]) for row in rows),
            errors=sum(sum(int(row[label]) for label in ("BE", "TE", "RE")) for row in rows),
            eei_lower=min(lower) if lower else None,
            eei_upper=max(upper) if upper else None,
        )
    for method in METHODS:
        if set(result[method]) != set(projects):
            raise ValueError(f"missing project in {method} batch ledger")
    return projects, result


def metric_values(metrics: list[ProjectMetric]) -> dict[str, float]:
    grid = sum(item.grid for item in metrics)
    effective = sum(item.effective for item in metrics)
    lower = [item.eei_lower for item in metrics if item.eei_lower is not None]
    upper = [item.eei_upper for item in metrics if item.eei_upper is not None]
    return {
        "S_delta": percent(effective, grid),
        "Pass": percent(sum(item.passed for item in metrics), grid),
        "EAR": percent(sum(item.passed for item in metrics), effective),
        "Err": percent(sum(item.errors for item in metrics), grid),
        "EEI_lower": sum(lower) / len(lower) if lower else float("nan"),
        "EEI_upper": sum(upper) / len(upper) if upper else float("nan"),
    }


def percentile_type7(values: list[float], probability: float) -> float:
    ordered = sorted(values)
    index = (len(ordered) - 1) * probability
    left = int(index)
    weight = index - left
    return ordered[left] * (1.0 - weight) + ordered[min(left + 1, len(ordered) - 1)] * weight


def bootstrap(projects: list[str], by_method: dict[str, dict[str, ProjectMetric]],
              replicates: int, seed: int) -> list[dict[str, object]]:
    if replicates < 2:
        raise ValueError("bootstrap requires at least two replicates")
    rng = random.Random(seed)
    samples = [[projects[rng.randrange(len(projects))] for _ in projects]
               for _ in range(replicates)]
    rows = []
    for method in METHODS:
        observed = metric_values([by_method[method][project] for project in projects])
        distribution: dict[str, list[float]] = {metric: [] for metric in BOOTSTRAP_METRICS}
        for sample in samples:
            values = metric_values([by_method[method][project] for project in sample])
            for metric in BOOTSTRAP_METRICS:
                distribution[metric].append(values[metric])
        row: dict[str, object] = {"method": method, "project_clusters": len(projects),
                                  "replicates": replicates, "rng_seed": seed}
        for metric in BOOTSTRAP_METRICS:
            row[f"{metric}_point"] = f"{observed[metric]:.6f}"
            row[f"{metric}_ci_lower"] = f"{percentile_type7(distribution[metric], 0.025):.6f}"
            row[f"{metric}_ci_upper"] = f"{percentile_type7(distribution[metric], 0.975):.6f}"
        rows.append(row)
    return rows


def table_iv_tex(rows: list[dict[str, object]]) -> str:
    lines = [
        r"\begin{table*}[!htbp]",
        r"\centering",
        r"\caption{Strength-Response and Protocol-Validation Outcomes on Small-Size MetaProjectDEV.}",
        r"\label{tab:runtime-result}",
        r"\begin{tabular}{lrrrrrr}",
        r"\toprule",
        r"Method & WIPR & Pass & BE & TE & RE & Err (BE+TE+RE) \\",
        r"\midrule",
    ]
    for row in rows:
        name = METHOD_NAMES[str(row["method"])]
        values = [f"{float(row[field]):.2f}\\%" for field in
                  ("WIPR_pct", "Pass_pct", "BE_pct", "TE_pct", "RE_pct", "Err_pct")]
        lines.append(name + " & " + " & ".join(values) + r" \\")
        if row["method"] == "ewd":
            lines.append(r"\midrule")
    lines.extend([r"\bottomrule", r"\end{tabular}", r"\end{table*}"])
    return "\n".join(lines) + "\n"


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--source", type=Path, default=SOURCE)
    parser.add_argument("--output", type=Path, default=OUTPUT)
    parser.add_argument("--bootstrap-reps", type=int, default=10_000)
    parser.add_argument("--bootstrap-seed", type=int, default=20261202)
    args = parser.parse_args()
    summary = {row["method"]: row for row in read_csv(args.source / "summary_by_method.csv")}
    batch_rows = read_csv(args.source / "summary_by_batch.csv")
    if set(summary) != set(METHODS) or len(batch_rows) != 280:
        raise ValueError("expected six method summaries and 280 batch summaries")
    projects, by_method = project_metrics(batch_rows)
    table_iv: list[dict[str, object]] = []
    table_vi: list[dict[str, object]] = []
    radar: list[dict[str, object]] = []
    for method in METHODS:
        row = summary[method]
        metrics = [by_method[method][project] for project in projects]
        expected = metric_values(metrics)
        for key, field, factor in (("S_delta", "S_delta", 100), ("Pass", "pPass", 100),
                                   ("EAR", "EAR", 100), ("Err", "pErr", 100),
                                   ("EEI_lower", "EEI_lower", 1),
                                   ("EEI_upper", "EEI_upper", 1)):
            if abs(expected[key] - float(row[field]) * factor) > 0.00001:
                raise ValueError(f"batch and method summary differ: {method}/{field}")
        grid = int(row["grid_points"])
        if grid != sum(item.grid for item in metrics):
            raise ValueError(f"grid count differs: {method}")
        table_iv.append({
            "method": method, "batches": int(row["batches"]), "grid_points": grid,
            "WIPR_pct": f"{percent(grid - int(row['effective_points']), grid):.6f}",
            "Pass_pct": f"{percent(int(row['Pass']), grid):.6f}",
            "BE_pct": f"{percent(int(row['BE']), grid):.6f}",
            "TE_pct": f"{percent(int(row['TE']), grid):.6f}",
            "RE_pct": f"{percent(int(row['RE']), grid):.6f}",
            "Err_pct": f"{percent(sum(int(row[label]) for label in ('BE', 'TE', 'RE')), grid):.6f}",
            "unclassified_count": int(row["unclassified"]),
        })
        table_vi.append({
            "method": method, "batches": int(row["batches"]), "grid_points": grid,
            "S_delta_pct": f"{expected['S_delta']:.6f}",
            "WIPR_pct": f"{100.0 - expected['S_delta']:.6f}",
            "EEI_lower": f"{expected['EEI_lower']:.6f}",
            "EEI_upper": f"{expected['EEI_upper']:.6f}",
            "EAR_pct": f"{expected['EAR']:.6f}",
        })
        span = expected["EEI_upper"] - expected["EEI_lower"]
        axes = {"S_delta": expected["S_delta"], "EEI_span": span,
                "EAR": expected["EAR"]}
        radar.append({"method": method, "S_delta_pct": f"{axes['S_delta']:.6f}",
                      "EEI_span": f"{span:.6f}", "EAR_pct": f"{axes['EAR']:.6f}",
                      **{f"{axis}_normalized": f"{max(0.0, min(1.0, (value - RADAR_BOUNDS[axis][0]) / (RADAR_BOUNDS[axis][1] - RADAR_BOUNDS[axis][0]))):.6f}"
                         for axis, value in axes.items()}})
    args.output.mkdir(parents=True, exist_ok=True)
    write_csv(args.output / "table_iv.csv", list(table_iv[0]), table_iv)
    (args.output / "table_iv.tex").write_text(table_iv_tex(table_iv), encoding="utf-8")
    write_csv(args.output / "table_vi_non_detection.csv", list(table_vi[0]), table_vi)
    write_csv(args.output / "radar_non_detection_data.csv", list(radar[0]), radar)
    confidence = bootstrap(projects, by_method, args.bootstrap_reps, args.bootstrap_seed)
    write_csv(args.output / "bootstrap_ci.csv", list(confidence[0]), confidence)
    print(f"Small Java Table IV, Table VI non-detection metrics, radar inputs, and "
          f"{args.bootstrap_reps:,} project-cluster bootstrap replicates written to {args.output}")


if __name__ == "__main__":
    main()
