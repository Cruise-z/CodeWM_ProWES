#!/usr/bin/env python3
"""Recalculate RQ1 detectability from individual detector observations.

The input files are the append-only output of the isolated RQ1 detection
runner. This program never reads the old aggregate-only detection logs.

Example:
    python tools/analyze_rq1_detection.py \
      --status results/RQ1/08_detectability/reexperiment/generation_status.csv \
      --files results/RQ1/08_detectability/reexperiment/file_scores.csv \
      --design results/RQ1/08_detectability/reexperiment/design.json \
      --out results/RQ1/08_detectability/reexperiment/analysis
"""

from __future__ import annotations

import argparse
import csv
import hashlib
import itertools
import json
import math
import os
import re
import shutil
import sys
import tempfile
from collections import defaultdict
from pathlib import Path
from typing import Any

import numpy as np


SAMPLE_COLUMNS = [
    "run_id", "project", "language", "method", "seed", "strength", "label",
    "status", "eligibility_reason", "expected_detres_count", "n_scored",
    "project_mean", "project_max", "source_tree_sha256", "project_tree_hash",
    "run_dir",
]
METRIC_COLUMNS = [
    "project", "method", "aggregator", "strength", "n_seeds", "n_negative",
    "n_positive", "auroc", "fnr5", "threshold_oriented", "fp_count",
    "empirical_fpr", "analysis_status",
]
INTERVAL_COLUMNS = [
    "scope", "project", "method", "aggregator", "strength", "metric",
    "estimate", "ci_lower", "ci_upper", "confidence", "replicates",
    "resampling_unit", "project_count", "analysis_status",
]
COMPLETE_FILE_STATUSES = {"complete", "scored", "ok", "success"}


def strength_key(value: Any) -> str:
    number = float(value)
    if not math.isfinite(number) or number < 0:
        raise ValueError(f"invalid strength: {value!r}")
    return f"{number:g}"


def read_csv(path: Path, required: set[str]) -> list[dict[str, str]]:
    with path.open("r", newline="", encoding="utf-8-sig") as handle:
        reader = csv.DictReader(handle)
        missing = required.difference(reader.fieldnames or ())
        if missing:
            raise ValueError(f"{path}: missing columns {sorted(missing)}")
        return [dict(row) for row in reader]


def write_csv(path: Path, columns: list[str], rows: list[dict[str, Any]]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", newline="", encoding="utf-8") as handle:
        writer = csv.DictWriter(handle, fieldnames=columns, extrasaction="ignore")
        writer.writeheader()
        for row in rows:
            writer.writerow({column: row.get(column, "") for column in columns})


def digest(path: Path) -> str:
    hasher = hashlib.sha256()
    with path.open("rb") as handle:
        for block in iter(lambda: handle.read(1024 * 1024), b""):
            hasher.update(block)
    return hasher.hexdigest()


def parse_design(path: Path | None, status_rows: list[dict[str, str]]) -> dict[str, Any]:
    if path is not None:
        design = json.loads(path.read_text(encoding="utf-8"))
        for field in ("projects", "methods", "seeds", "strengths"):
            if field not in design or not isinstance(design[field], list) or not design[field]:
                raise ValueError(f"{path}: design must provide nonempty {field} list")
        design["projects"] = [str(x) for x in design["projects"]]
        design["methods"] = [str(x) for x in design["methods"]]
        design["seeds"] = [str(int(x)) for x in design["seeds"]]
        design["strengths"] = [strength_key(x) for x in design["strengths"]]
        if "0" not in design["strengths"] or len(set(design["strengths"])) != len(design["strengths"]):
            raise ValueError("design strengths require one baseline 0 and no duplicates")
        for field in ("projects", "methods", "seeds"):
            if len(set(design[field])) != len(design[field]):
                raise ValueError(f"duplicate {field} in design")
        design["source"] = "explicit"
        return design
    # Inferred design is useful for a pilot, but does not prove that all
    # originally planned repositories/methods were represented in the input.
    return {
        "projects": sorted({r["project"] for r in status_rows}),
        "methods": sorted({r["method"] for r in status_rows}),
        "seeds": sorted({str(int(r["seed"])) for r in status_rows}, key=int),
        "strengths": sorted({strength_key(r["strength"]) for r in status_rows}, key=float),
        "source": "inferred_from_status_only",
    }


def planned_key(row: dict[str, str]) -> tuple[str, str, str, str]:
    return (row["project"], row["method"], str(int(row["seed"])), strength_key(row["strength"]))


def aggregate_samples(
    status_rows: list[dict[str, str]], file_rows: list[dict[str, str]],
    design: dict[str, Any],
) -> tuple[list[dict[str, Any]], list[dict[str, Any]], list[dict[str, Any]]]:
    status_by_run: dict[str, dict[str, str]] = {}
    status_by_key: dict[tuple[str, str, str, str], dict[str, str]] = {}
    for row in status_rows:
        run_id = row["run_id"].strip()
        if not run_id:
            raise ValueError("generation_status.csv contains empty run_id")
        key = planned_key(row)
        if run_id in status_by_run or key in status_by_key:
            raise ValueError(f"duplicate run_id or project/method/seed/strength: {run_id}, {key}")
        status_by_run[run_id] = row
        status_by_key[key] = row

    file_by_run: dict[str, list[dict[str, str]]] = defaultdict(list)
    for row in file_rows:
        file_by_run[row["run_id"]].append(row)
    orphans = sorted(set(file_by_run) - set(status_by_run))
    if orphans:
        raise ValueError(f"file_scores.csv contains orphan run IDs: {orphans[:10]}")

    planned = set(itertools.product(
        design["projects"], design["methods"], design["seeds"], design["strengths"]
    ))
    actual = set(status_by_key)
    missing = planned - actual
    unexpected = actual - planned
    output: list[dict[str, Any]] = []
    audited_files: list[dict[str, Any]] = []
    all_keys = sorted(planned | actual, key=lambda x: (x[0], x[1], int(x[2]), float(x[3])))
    for key in all_keys:
        project, method, seed, strength = key
        row = status_by_key.get(key)
        if row is None:
            output.append({
                "run_id": "", "project": project, "language": "", "method": method,
                "seed": seed, "strength": strength, "label": int(strength != "0"),
                "status": "missing_status", "eligibility_reason": "planned_run_absent",
                "expected_detres_count": "", "n_scored": 0,
            })
            continue
        item = {k: row.get(k, "") for k in SAMPLE_COLUMNS}
        item.update({"project": project, "method": method, "seed": seed, "strength": strength})
        item["label"] = int(strength != "0")
        item["project_mean"] = ""
        item["project_max"] = ""
        item["n_scored"] = 0
        reasons = []
        if key in unexpected:
            reasons.append("outside_explicit_design")
        if row.get("label", "").strip() not in (str(item["label"]), ""):
            reasons.append("label_strength_disagreement")
        if row.get("status", "").strip().lower() != "complete":
            reasons.append(f"runner_status_{row.get('status', 'empty') or 'empty'}")
        if not row.get("source_tree_sha256", "").strip():
            reasons.append("missing_source_tree_hash")

        expected_text = row.get("expected_detres_count", row.get("expected_files", ""))
        try:
            expected = int(expected_text)
            if expected <= 0:
                reasons.append("nonpositive_expected_detres_count")
        except (TypeError, ValueError):
            expected = -1
            reasons.append("invalid_expected_detres_count")
        item["expected_detres_count"] = expected_text

        run_files = file_by_run.get(row["run_id"], [])
        paths: set[str] = set()
        oriented: list[float] = []
        for frow in run_files:
            freason = ""
            relpath = frow.get("relative_path", "").strip()
            if not relpath or relpath in paths:
                freason = "empty_or_duplicate_relative_path"
            paths.add(relpath)
            if frow.get("status", "").strip().lower() not in COMPLETE_FILE_STATUSES:
                freason = freason or "file_status_not_complete"
            if not frow.get("source_sha256", "").strip() or not frow.get("detres_sha256", "").strip():
                freason = freason or "missing_source_or_detector_hash"
            try:
                raw = float(frow["raw_score"])
                if not math.isfinite(raw):
                    raise ValueError("nonfinite")
            except (KeyError, TypeError, ValueError):
                raw = math.nan
                freason = freason or "invalid_raw_score"
            direction = frow.get("score_direction", "").strip().lower()
            if direction not in ("higher", "lower"):
                freason = freason or "invalid_score_direction"
            value = raw if direction == "higher" else -raw
            if frow.get("oriented_score", "").strip():
                try:
                    supplied = float(frow["oriented_score"])
                    if not math.isclose(supplied, value, rel_tol=1e-10, abs_tol=1e-10):
                        freason = freason or "oriented_score_disagreement"
                except ValueError:
                    freason = freason or "invalid_oriented_score"
            for metadata in ("project", "method", "seed", "strength", "label"):
                fvalue = frow.get(metadata, "").strip()
                if not fvalue:
                    continue
                expected_meta = str(item[metadata])
                if metadata == "strength":
                    fvalue = strength_key(fvalue)
                if fvalue != expected_meta:
                    freason = freason or f"{metadata}_disagreement"
            audited_files.append({
                "run_id": row["run_id"], "project": project, "method": method,
                "seed": seed, "strength": strength, "label": item["label"],
                "relative_path": relpath, "source_sha256": frow.get("source_sha256", ""),
                "detres_sha256": frow.get("detres_sha256", ""),
                "raw_score": frow.get("raw_score", ""), "score_direction": direction,
                "oriented_score": value if math.isfinite(value) else "",
                "file_status": frow.get("status", ""), "audit_error": freason,
            })
            if freason:
                reasons.append(f"file_{freason}")
            else:
                oriented.append(value)

        item["n_scored"] = len(oriented)
        if expected >= 0 and len(run_files) != expected:
            reasons.append(f"file_row_count_{len(run_files)}_expected_{expected}")
        if expected >= 0 and len(oriented) != expected:
            reasons.append(f"valid_score_count_{len(oriented)}_expected_{expected}")
        runner_scored = row.get("scored_file_count", "").strip()
        if runner_scored:
            try:
                if int(runner_scored) != len(oriented):
                    reasons.append("runner_scored_count_disagreement")
            except ValueError:
                reasons.append("invalid_runner_scored_count")
        item["eligibility_reason"] = ";".join(sorted(set(reasons)))
        if reasons:
            item["status"] = "ineligible"
        else:
            item["status"] = "complete"
            item["project_mean"] = float(np.mean(oriented))
            item["project_max"] = max(oriented)
        output.append(item)
    design_audit = [
        {"check": "planned_runs", "value": len(planned)},
        {"check": "status_rows", "value": len(status_rows)},
        {"check": "missing_status", "value": len(missing)},
        {"check": "unexpected_status", "value": len(unexpected)},
        {"check": "complete_scored_runs", "value": sum(r["status"] == "complete" for r in output)},
        {"check": "ineligible_or_missing_runs", "value": sum(r["status"] != "complete" for r in output)},
        {"check": "design_source", "value": design["source"]},
    ]
    return output, audited_files, design_audit


def auroc(negative: np.ndarray, positive: np.ndarray) -> float:
    comparison = positive[:, None] - negative[None, :]
    return float((np.count_nonzero(comparison > 0) +
                  0.5 * np.count_nonzero(comparison == 0)) / comparison.size)


def calibrated_threshold(negative: np.ndarray, fpr: float) -> tuple[float, int, float]:
    """Choose the most permissive >= threshold using negatives only.

    At n=20 and target FPR=0.05, a threshold just above the second-largest
    negative permits at most one false positive. Ties may yield zero.
    """
    n = len(negative)
    allowed = min(n, math.floor(fpr * n + 1e-12))
    if allowed == n:
        threshold = -math.inf
    else:
        descending = np.sort(negative)[::-1]
        threshold = float(np.nextafter(descending[allowed], math.inf))
    fp = int(np.count_nonzero(negative >= threshold))
    if fp > allowed:
        raise AssertionError("negative-only threshold exceeded FPR target")
    return threshold, fp, fp / n


def bootstrap_metrics(
    negatives: np.ndarray, positives_by_seed: np.ndarray,
    replicates: int, rng: np.random.Generator, fpr: float,
) -> tuple[np.ndarray, np.ndarray]:
    """Resample seed blocks, preserving baseline/positive dependence."""
    n = negatives.size
    draws = rng.integers(0, n, size=(replicates, n))
    resampled_negative = negatives[draws]
    resampled_positive = positives_by_seed[draws].reshape(replicates, -1)
    comparisons = resampled_positive[:, :, None] - resampled_negative[:, None, :]
    auc = (np.count_nonzero(comparisons > 0, axis=(1, 2)) +
           0.5 * np.count_nonzero(comparisons == 0, axis=(1, 2))) / (
               resampled_positive.shape[1] * n)
    allowed = min(n, math.floor(fpr * n + 1e-12))
    if allowed == n:
        thresholds = np.full(replicates, -np.inf)
    else:
        descending = np.sort(resampled_negative, axis=1)[:, ::-1]
        thresholds = np.nextafter(descending[:, allowed], np.inf)
    fnr = np.mean(resampled_positive < thresholds[:, None], axis=1)
    return auc, fnr


def interval_record(
    scope: str, project: str, method: str, aggregator: str, strength: str,
    metric: str, estimate: float, values: np.ndarray, replicates: int,
    project_count: int = 1, analysis_status: str = "complete_design",
) -> dict[str, Any]:
    low, high = np.percentile(values, (2.5, 97.5))
    return {
        "scope": scope, "project": project, "method": method,
        "aggregator": aggregator, "strength": strength, "metric": metric,
        "estimate": estimate, "ci_lower": float(low), "ci_upper": float(high),
        "confidence": 0.95, "replicates": replicates,
        "resampling_unit": "paired_seed_block_within_project",
        "project_count": project_count, "analysis_status": analysis_status,
    }


def calculate_metrics(
    samples: list[dict[str, Any]], design: dict[str, Any],
    replicates: int, bootstrap_seed: int, fpr: float,
) -> tuple[list[dict[str, Any]], list[dict[str, Any]], list[dict[str, Any]], list[dict[str, Any]], list[dict[str, Any]]]:
    by_key = {
        (r["project"], r["method"], r["seed"], r["strength"]): r
        for r in samples if r["status"] == "complete"
    }
    positive_strengths = [x for x in design["strengths"] if x != "0"]
    seeds = design["seeds"]
    metrics: list[dict[str, Any]] = []
    thresholds: list[dict[str, Any]] = []
    intervals: list[dict[str, Any]] = []
    skipped: list[dict[str, Any]] = []
    bootstrap_store: dict[tuple[str, str, str, str, str], np.ndarray] = {}
    rng = np.random.default_rng(bootstrap_seed)
    analysis_status = "complete_design" if design["source"] == "explicit" else "inferred_grid"
    for project, method, agg in itertools.product(
        design["projects"], design["methods"], ("project_mean", "project_max")
    ):
        baseline_rows = [by_key.get((project, method, seed, "0")) for seed in seeds]
        if any(row is None for row in baseline_rows):
            for strength in [*positive_strengths, "pooled"]:
                skipped.append({"project": project, "method": method, "aggregator": agg,
                                "strength": strength, "reason": "missing_or_ineligible_baseline"})
            continue
        baseline = np.array([float(row[agg]) for row in baseline_rows], dtype=float)
        threshold, fp, empirical_fpr = calibrated_threshold(baseline, fpr)
        thresholds.append({
            "project": project, "method": method, "aggregator": agg,
            "n_negative": len(baseline), "target_fpr": fpr,
            "max_allowed_fp": math.floor(fpr * len(baseline) + 1e-12),
            "threshold_oriented": threshold, "decision_rule": "score >= threshold",
            "fp_count": fp, "empirical_fpr": empirical_fpr,
            "calibration_data": "same_project_method_delta0_negatives_only",
        })
        complete_pos: dict[str, np.ndarray] = {}
        for strength in positive_strengths:
            rows = [by_key.get((project, method, seed, strength)) for seed in seeds]
            if any(row is None for row in rows):
                skipped.append({"project": project, "method": method, "aggregator": agg,
                                "strength": strength, "reason": "missing_or_ineligible_positive"})
                continue
            complete_pos[strength] = np.array([float(row[agg]) for row in rows], dtype=float)
        if len(complete_pos) == len(positive_strengths):
            positive_groups = [(strength, complete_pos[strength][:, None]) for strength in positive_strengths]
            positive_groups.append(("pooled", np.column_stack(
                [complete_pos[strength] for strength in positive_strengths])))
        else:
            positive_groups = [(strength, values[:, None]) for strength, values in complete_pos.items()]
            skipped.append({"project": project, "method": method, "aggregator": agg,
                            "strength": "pooled", "reason": "incomplete_positive_strength_set"})
        for strength, positive_matrix in positive_groups:
            positives = positive_matrix.reshape(-1)
            auc_value = auroc(baseline, positives)
            fnr_value = float(np.mean(positives < threshold))
            metrics.append({
                "project": project, "method": method, "aggregator": agg,
                "strength": strength, "n_seeds": len(seeds),
                "n_negative": len(baseline), "n_positive": len(positives),
                "auroc": auc_value, "fnr5": fnr_value,
                "threshold_oriented": threshold, "fp_count": fp,
                "empirical_fpr": empirical_fpr, "analysis_status": analysis_status,
            })
            if replicates:
                boot_auc, boot_fnr = bootstrap_metrics(
                    baseline, positive_matrix, replicates, rng, fpr)
                for metric_name, estimate, values in (
                    ("auroc", auc_value, boot_auc), ("fnr5", fnr_value, boot_fnr)
                ):
                    intervals.append(interval_record(
                        "repository", project, method, agg, strength,
                        metric_name, estimate, values, replicates,
                        analysis_status=analysis_status))
                    bootstrap_store[(project, method, agg, strength, metric_name)] = values

    macro: list[dict[str, Any]] = []
    metric_by_cell = {(r["project"], r["method"], r["aggregator"], r["strength"]): r
                      for r in metrics}
    for method, agg, strength in itertools.product(
        design["methods"], ("project_mean", "project_max"),
        [*positive_strengths, "pooled"]
    ):
        rows = [metric_by_cell.get((project, method, agg, strength))
                for project in design["projects"]]
        if any(row is None for row in rows):
            skipped.append({"project": "macro", "method": method, "aggregator": agg,
                            "strength": strength, "reason": "missing_repository_metric"})
            continue
        auc_values = [float(row["auroc"]) for row in rows]
        fnr_values = [float(row["fnr5"]) for row in rows]
        macro_row = {
            "project": "macro_fixed_repositories", "method": method,
            "aggregator": agg, "strength": strength,
            "n_projects": len(rows), "auroc": float(np.mean(auc_values)),
            "auroc_project_min": min(auc_values), "auroc_project_max": max(auc_values),
            "fnr5": float(np.mean(fnr_values)), "fnr5_project_min": min(fnr_values),
            "fnr5_project_max": max(fnr_values), "analysis_status": analysis_status,
        }
        macro.append(macro_row)
        if replicates:
            for metric_name in ("auroc", "fnr5"):
                arrays = [bootstrap_store[(project, method, agg, strength, metric_name)]
                          for project in design["projects"]]
                # Replicate i contains an independent seed-block draw for each
                # fixed repository. No repository resampling is performed.
                macro_boot = np.mean(np.vstack(arrays), axis=0)
                intervals.append(interval_record(
                    "macro_fixed_repositories", "macro_fixed_repositories",
                    method, agg, strength, metric_name, macro_row[metric_name],
                    macro_boot, replicates, len(rows), analysis_status))
    return metrics, macro, thresholds, intervals, skipped


def distribution_rows(samples: list[dict[str, Any]]) -> list[dict[str, Any]]:
    groups: dict[tuple[str, str, str, str], list[float]] = defaultdict(list)
    for row in samples:
        if row["status"] != "complete":
            continue
        for agg in ("project_mean", "project_max"):
            groups[(row["project"], row["method"], agg, row["strength"])].append(float(row[agg]))
    output = []
    for (project, method, agg, strength), values in sorted(groups.items()):
        array = np.asarray(values, dtype=float)
        output.append({
            "project": project, "method": method, "aggregator": agg,
            "strength": strength, "n": len(array), "minimum": float(array.min()),
            "q25": float(np.percentile(array, 25)), "median": float(np.median(array)),
            "q75": float(np.percentile(array, 75)), "maximum": float(array.max()),
            "mean": float(array.mean()), "std_sample": float(array.std(ddof=1)) if len(array)>1 else "",
        })
    return output


def coverage_rows(samples: list[dict[str, Any]]) -> list[dict[str, Any]]:
    groups: dict[tuple[str, str], list[dict[str, Any]]] = defaultdict(list)
    for row in samples:
        groups[(row["project"], row["method"])].append(row)
    output = []
    for (project, method), rows in sorted(groups.items()):
        complete = [r for r in rows if r["status"] == "complete"]
        counts = [int(r["expected_detres_count"]) for r in complete]
        differences = [abs(float(r["project_mean"]) - float(r["project_max"]))
                       for r in complete]
        output.append({
            "project": project, "method": method,
            "n_planned": len(rows), "n_complete": len(complete),
            "n_ineligible_or_missing": len(rows)-len(complete),
            "min_detector_files": min(counts) if counts else "",
            "max_detector_files": max(counts) if counts else "",
            "all_complete_samples_single_file": bool(counts) and all(n == 1 for n in counts),
            "max_abs_mean_minus_max": max(differences) if differences else "",
            "multi_file_dilution_identifiable": any(n > 1 for n in counts),
        })
    return output


def make_distribution_figures(samples: list[dict[str, Any]], out: Path) -> list[dict[str, str]]:
    cache_dir = Path(tempfile.mkdtemp(prefix="rq1_detection_plot_cache_"))
    os.environ["MPLCONFIGDIR"] = str(cache_dir / "matplotlib")
    os.environ["XDG_CACHE_HOME"] = str(cache_dir / "xdg")
    Path(os.environ["MPLCONFIGDIR"]).mkdir(parents=True, exist_ok=True)
    Path(os.environ["XDG_CACHE_HOME"]).mkdir(parents=True, exist_ok=True)
    import matplotlib
    matplotlib.use("Agg")
    import matplotlib.pyplot as plt

    out.mkdir(parents=True, exist_ok=True)
    projects_methods = sorted({(r["project"], r["method"]) for r in samples
                               if r["status"] == "complete"})
    index = []
    for project, method in projects_methods:
        rows = [r for r in samples if r["status"] == "complete" and
                r["project"] == project and r["method"] == method]
        strengths = sorted({r["strength"] for r in rows}, key=float)
        if not strengths:
            continue
        fig, axes = plt.subplots(1, 2, figsize=(11.8, 4.3), layout="constrained")
        for ax, agg, heading in zip(
            axes, ("project_mean", "project_max"), ("Repository mean", "Maximum file")
        ):
            data = [[float(r[agg]) for r in rows if r["strength"] == strength]
                    for strength in strengths]
            positions = np.arange(1, len(strengths) + 1)
            ax.boxplot(data, positions=positions, widths=0.55,
                       medianprops={"color": "#b12d35", "linewidth": 1.7},
                       flierprops={"marker": ""})
            for i, values in enumerate(data, 1):
                # Fixed, deterministic offset avoids hiding tied scores.
                offsets = np.linspace(-0.19, 0.19, len(values)) if len(values)>1 else [0]
                ax.scatter(np.asarray(offsets)+i, values, s=9, alpha=0.6,
                           color="#315d86", linewidths=0)
            ax.set_xticks(positions, [f"{s}\n(n={len(v)})" for s, v in zip(strengths, data)])
            ax.set_xlabel("Watermark strength δ")
            ax.set_ylabel("Oriented detector score (higher = watermarked)")
            ax.set_title(heading)
            ax.grid(axis="y", alpha=0.2)
        fig.suptitle(f"{project} · {method}")
        safe = re.sub(r"[^A-Za-z0-9_.-]+", "_", f"{project}__{method}")
        path = out / f"score_distribution_{safe}.svg"
        fig.savefig(path, format="svg")
        plt.close(fig)
        index.append({"project": project, "method": method, "figure": path.name})
    shutil.rmtree(cache_dir)
    return index


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--status", type=Path, required=True)
    parser.add_argument("--files", type=Path, required=True)
    parser.add_argument("--design", type=Path, help="Explicit planned project/method/seed/strength grid")
    parser.add_argument("--out", type=Path, required=True)
    parser.add_argument("--bootstrap", type=int, default=10000)
    parser.add_argument("--bootstrap-seed", type=int, default=20261104)
    parser.add_argument("--fpr", type=float, default=0.05)
    parser.add_argument("--no-figures", action="store_true")
    args = parser.parse_args()
    if args.bootstrap < 0 or args.fpr != 0.05:
        parser.error("--bootstrap must be nonnegative; this FNR5 analysis uses --fpr 0.05")
    status = read_csv(args.status, {"run_id", "project", "method", "seed", "strength", "status"})
    files = read_csv(args.files, {"run_id", "relative_path", "raw_score", "score_direction"})
    design = parse_design(args.design, status)
    samples, audited_files, design_audit = aggregate_samples(status, files, design)
    metrics, macro, thresholds, intervals, skipped = calculate_metrics(
        samples, design, args.bootstrap, args.bootstrap_seed, args.fpr)
    out = args.out
    out.mkdir(parents=True, exist_ok=True)
    write_csv(out / "sample_scores.csv", SAMPLE_COLUMNS, samples)
    write_csv(out / "audited_file_scores.csv", [
        "run_id", "project", "method", "seed", "strength", "label",
        "relative_path", "source_sha256", "detres_sha256", "raw_score",
        "score_direction", "oriented_score", "file_status", "audit_error",
    ], audited_files)
    write_csv(out / "design_audit.csv", ["check", "value"], design_audit)
    write_csv(out / "metrics_long.csv", METRIC_COLUMNS, metrics)
    write_csv(out / "macro_metrics.csv", [
        "project", "method", "aggregator", "strength", "n_projects",
        "auroc", "auroc_project_min", "auroc_project_max", "fnr5",
        "fnr5_project_min", "fnr5_project_max", "analysis_status",
    ], macro)
    write_csv(out / "thresholds.csv", [
        "project", "method", "aggregator", "n_negative", "target_fpr",
        "max_allowed_fp", "threshold_oriented", "decision_rule", "fp_count",
        "empirical_fpr", "calibration_data",
    ], thresholds)
    write_csv(out / "bootstrap_intervals.csv", INTERVAL_COLUMNS, intervals)
    write_csv(out / "skipped_metrics.csv", [
        "project", "method", "aggregator", "strength", "reason",
    ], skipped)
    write_csv(out / "score_distribution_summary.csv", [
        "project", "method", "aggregator", "strength", "n", "minimum",
        "q25", "median", "q75", "maximum", "mean", "std_sample",
    ], distribution_rows(samples))
    write_csv(out / "file_coverage_summary.csv", [
        "project", "method", "n_planned", "n_complete", "n_ineligible_or_missing",
        "min_detector_files", "max_detector_files", "all_complete_samples_single_file",
        "max_abs_mean_minus_max", "multi_file_dilution_identifiable",
    ], coverage_rows(samples))
    figures = [] if args.no_figures else make_distribution_figures(samples, out / "figures")
    write_csv(out / "figures_index.csv", ["project", "method", "figure"], figures)
    manifest = {
        "input_files": {
            "generation_status.csv": digest(args.status),
            "file_scores.csv": digest(args.files),
            **({"design.json": digest(args.design)} if args.design else {}),
        },
        "script_sha256": digest(Path(__file__)),
        "design_source": design["source"],
        "planned_runs": len(design["projects"])*len(design["methods"])*len(design["seeds"])*len(design["strengths"]),
        "complete_scored_runs": sum(r["status"] == "complete" for r in samples),
        "ineligible_or_missing_runs": sum(r["status"] != "complete" for r in samples),
        "repository_metric_rows": len(metrics), "macro_metric_rows": len(macro),
        "skipped_metric_rows": len(skipped), "bootstrap_replicates": args.bootstrap,
        "bootstrap_seed": args.bootstrap_seed, "fpr_target": args.fpr,
        "threshold_protocol": "negative-only; >= decision; nextafter kth order statistic",
        "score_orientation": "higher-is-watermarked per file before mean and maximum",
        "bootstrap_protocol": "paired seed blocks within each fixed repository; threshold recalibrated per replicate",
        "software": {"python": sys.version.split()[0], "numpy": np.__version__},
    }
    (out / "analysis_manifest.json").write_text(
        json.dumps(manifest, indent=2, sort_keys=True) + "\n", encoding="utf-8")
    print(json.dumps({k: manifest[k] for k in (
        "planned_runs", "complete_scored_runs", "ineligible_or_missing_runs",
        "repository_metric_rows", "macro_metric_rows", "skipped_metric_rows",
    )}, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
