#!/usr/bin/env python3
"""Recompute historical AUROC evidence from the original per-sample CSVs.

This analysis deliberately leaves Snake/WLLM blank: its complete CSV is not
present in AUROC.zip, and its partial source snapshots disagree with the
historical aggregate log. Historical FNR5 and the new negative-only threshold
are separate columns; the latter is used for paired-seed bootstrap intervals.
"""

from __future__ import annotations

import argparse
import csv
import hashlib
import io
import json
import math
import os
from pathlib import Path
import tempfile
import zipfile
from collections import Counter

# Keep plotting caches writable in restricted reviewer environments.
os.environ.setdefault("MPLCONFIGDIR", str(Path(tempfile.gettempdir()) / "rq1_auroc_matplotlib"))
os.environ.setdefault("XDG_CACHE_HOME", str(Path(tempfile.gettempdir()) / "rq1_auroc_cache"))

import matplotlib

matplotlib.use("Agg")
import matplotlib.pyplot as plt
import numpy as np


HERE = Path(__file__).resolve().parents[1]
DEFAULT_ZIP = HERE / "source/AUROC.zip"
DEFAULT_OUT = HERE / "analysis"
PROJECTS = (
    "brick_breaker_game", "flappy_bird_java", "tiny_calculator", "tiny_snake_game",
)
PROJECT_LABELS = {
    "brick_breaker_game": "Brick Breaker",
    "flappy_bird_java": "Flappy Bird",
    "tiny_calculator": "Calculator",
    "tiny_snake_game": "Snake Game",
}
METHODS = ("wllm", "sweet", "ewd", "stone", "waterfall")
STRENGTHS = (0.0, 0.5, 1.0, 2.0, 3.0)
SEEDS = tuple(range(100, 120))
SCOPE_STRENGTHS = (0.5, 1.0, 2.0, 3.0, "pooled")
SCORE_COLUMNS = (
    "project", "method", "seed", "strength", "label", "score", "source_csv",
    "original_result_path",
)
METRIC_COLUMNS = (
    "project", "method", "scope", "n_negative", "n_positive", "auroc",
    "historical_fnr5", "historical_threshold", "historical_empirical_fpr",
    "negative_only_fnr5", "negative_only_threshold", "negative_only_empirical_fpr",
    "auroc_ci_lower", "auroc_ci_upper", "negative_only_fnr5_ci_lower",
    "negative_only_fnr5_ci_upper", "bootstrap_replicates", "status",
)
MACRO_COLUMNS = (
    "method", "scope", "projects_required", "projects_available", "macro_auroc",
    "macro_auroc_ci_lower", "macro_auroc_ci_upper", "macro_negative_only_fnr5",
    "macro_negative_only_fnr5_ci_lower", "macro_negative_only_fnr5_ci_upper",
    "bootstrap_replicates", "status",
)
PER_FILE_COLUMNS = (
    "project", "method", "scope", "n_negative", "n_positive",
    "scored_java_files_per_sample", "per_file_auroc", "repository_mean_auroc",
    "repository_max_auroc", "per_file_historical_fnr5",
    "repository_mean_historical_fnr5", "repository_max_historical_fnr5",
    "status",
)


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def write_csv(path: Path, columns: tuple[str, ...], rows: list[dict]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", encoding="utf-8", newline="") as stream:
        writer = csv.DictWriter(stream, fieldnames=columns, extrasaction="ignore")
        writer.writeheader()
        writer.writerows(rows)


def auc(negative: np.ndarray, positive: np.ndarray) -> float:
    """Mann-Whitney AUROC, with half credit for a tied pair."""
    comparisons = positive[:, None] - negative[None, :]
    return float(np.mean((comparisons > 0) + 0.5 * (comparisons == 0)))


def historical_fnr5(negative: np.ndarray, positive: np.ndarray) -> tuple[float, float, float]:
    """Exact candidate and tie order of historical detection_eval.py.

    That code allowed *both* positive and negative scores to supply threshold
    candidates, then maximized TPR subject to empirical FPR <= 5%.
    """
    candidates = sorted(set(map(float, np.concatenate([negative, positive]))))
    candidates.append(candidates[-1] + 1e-12)
    best_tpr = -1.0
    best_threshold = candidates[-1]
    best_fpr = math.nan
    for threshold in candidates:
        fpr = float(np.mean(negative >= threshold))
        tpr = float(np.mean(positive >= threshold))
        if fpr <= 0.05 and tpr > best_tpr:
            best_tpr = tpr
            best_threshold = threshold
            best_fpr = fpr
    if best_tpr < 0:
        raise AssertionError("historical threshold selection failed")
    return 1.0 - best_tpr, best_threshold, best_fpr


def negative_only_fnr5(negative: np.ndarray, positive: np.ndarray) -> tuple[float, float, float]:
    """Choose a threshold strictly above the second-highest negative score."""
    if len(negative) != 20:
        raise ValueError("5% calibration requires exactly 20 negative seeds")
    second_highest = float(np.sort(negative)[-2])
    threshold = float(np.nextafter(second_highest, math.inf))
    return float(np.mean(positive < threshold)), threshold, float(np.mean(negative >= threshold))


def bootstrap_group(
    score_matrix: np.ndarray, replicates: int, rng: np.random.Generator,
) -> dict[str, dict[str, np.ndarray]]:
    """Resample the same 20 seed positions across baseline and all strengths."""
    if score_matrix.shape != (5, 20):
        raise ValueError(f"unexpected score matrix shape: {score_matrix.shape}")
    output = {str(scope): {"auroc": np.empty(replicates),
                           "negative_only_fnr5": np.empty(replicates)}
              for scope in SCOPE_STRENGTHS}
    for start in range(0, replicates, 256):
        stop = min(replicates, start + 256)
        idx = rng.integers(0, 20, size=(stop - start, 20))
        negative = score_matrix[0, idx]
        threshold = np.nextafter(np.sort(negative, axis=1)[:, -2], math.inf)
        for scope in SCOPE_STRENGTHS:
            if scope == "pooled":
                positive = score_matrix[1:, idx].transpose(1, 0, 2).reshape(stop - start, 80)
            else:
                positive = score_matrix[STRENGTHS.index(scope), idx]
            comparisons = positive[:, :, None] - negative[:, None, :]
            a = np.mean((comparisons > 0) + 0.5 * (comparisons == 0), axis=(1, 2))
            f = np.mean(positive < threshold[:, None], axis=1)
            output[str(scope)]["auroc"][start:stop] = a
            output[str(scope)]["negative_only_fnr5"][start:stop] = f
    return output


def read_archive(path: Path) -> tuple[dict[tuple[str, str], np.ndarray], list[dict], dict]:
    if not path.is_file():
        raise FileNotFoundError(path)
    matrix_by_group: dict[tuple[str, str], np.ndarray] = {}
    score_rows: list[dict] = []
    summaries: dict[tuple[str, str], dict] = {}
    with zipfile.ZipFile(path) as archive:
        if archive.testzip() is not None:
            raise ValueError("source ZIP CRC check failed")
        source_files_by_state = Counter(
            tuple(Path(name).parts[-4:-2])
            for name in archive.namelist()
            if name.endswith("_wm.java")
        )
        for name in sorted(archive.namelist()):
            if not name.endswith(".csv") or "/det_eval_" not in name:
                continue
            base = name[:-4]
            summary_name = base + "_summary.json"
            if summary_name not in archive.namelist():
                raise ValueError(f"missing matching summary JSON: {name}")
            summary = json.loads(archive.read(summary_name))
            group = (str(summary["project"]), str(summary["method"]).lower())
            if group in matrix_by_group:
                raise ValueError(f"duplicate project/method CSV: {group}")
            if group[0] not in PROJECTS or group[1] not in METHODS:
                raise ValueError(f"unexpected project/method: {group}")
            if tuple(map(int, summary["seeds"])) != SEEDS:
                raise ValueError(f"seed list differs from 100..119: {group}")
            if tuple(map(float, summary["strengths"])) != STRENGTHS:
                raise ValueError(f"strength grid differs: {group}")
            rows = list(csv.DictReader(io.StringIO(archive.read(name).decode("utf-8-sig"))))
            if len(rows) != 100:
                raise ValueError(f"expected 100 rows in {name}, found {len(rows)}")
            matrix = np.full((5, 20), np.nan)
            for row in rows:
                if set(row) != {"seed", "strength", "label", "score", "path"}:
                    raise ValueError(f"unexpected CSV schema: {name}")
                seed = int(row["seed"])
                strength = float(row["strength"])
                if seed not in SEEDS or strength not in STRENGTHS:
                    raise ValueError(f"outside planned grid: {name}: {row}")
                label = int(row["label"])
                if label != int(strength != 0):
                    raise ValueError(f"label/strength mismatch: {name}: {row}")
                value = float(row["score"])
                if not math.isfinite(value):
                    raise ValueError(f"nonfinite score: {name}: {row}")
                state_key = tuple(Path(row["path"]).parts[-2:])
                if source_files_by_state[state_key] != 1:
                    raise ValueError(f"expected exactly one scored Java source: {name}: {row}")
                i, j = STRENGTHS.index(strength), seed - 100
                if math.isfinite(matrix[i, j]):
                    raise ValueError(f"duplicate seed/strength: {name}: {row}")
                matrix[i, j] = value
                score_rows.append({"project": group[0], "method": group[1],
                                   "seed": seed, "strength": strength,
                                   "label": label, "score": value,
                                   "source_csv": name,
                                   "original_result_path": row["path"]})
            if not np.all(np.isfinite(matrix)):
                raise ValueError(f"missing grid scores: {name}")
            matrix_by_group[group] = matrix
            summaries[group] = summary
    expected_groups = {(p, m) for p in PROJECTS for m in METHODS}
    if set(matrix_by_group) != expected_groups - {("tiny_snake_game", "wllm")}:
        raise ValueError(f"unexpected group coverage: {sorted(set(matrix_by_group))}")
    return matrix_by_group, score_rows, summaries


def verify_summary(group: tuple[str, str], matrix: np.ndarray, summary: dict) -> None:
    negative = matrix[0]
    pooled = matrix[1:].reshape(-1)
    if not math.isclose(auc(negative, pooled), float(summary["overall"]["auroc"]), abs_tol=1e-12):
        raise ValueError(f"overall AUROC disagrees with source summary: {group}")
    by_strength = {float(row["strength"]): row for row in summary["per_strength"]}
    for strength in STRENGTHS[1:]:
        observed_auc = auc(negative, matrix[STRENGTHS.index(strength)])
        observed_fnr, threshold, _ = historical_fnr5(negative, matrix[STRENGTHS.index(strength)])
        original = by_strength[strength]
        if not math.isclose(observed_auc, float(original["auroc"]), abs_tol=1e-12):
            raise ValueError(f"per-strength AUROC disagrees: {group} {strength}")
        if not math.isclose(1 - observed_fnr, float(original["tpr@fpr=0.05"]), abs_tol=1e-12):
            raise ValueError(f"per-strength TPR5 disagrees: {group} {strength}")
        if not math.isclose(threshold, float(original["thr@fpr=0.05"]), abs_tol=1e-12):
            raise ValueError(f"per-strength threshold disagrees: {group} {strength}")


def verify_artifact_table(metric_rows: list[dict]) -> tuple[int, int]:
    """Check supported historical cells against the existing rounded table."""
    table_path = HERE.parent / "derived/detectability_values.csv"
    with table_path.open(encoding="utf-8-sig", newline="") as stream:
        published = {(row["Repository"], row["Method"].lower()): row
                     for row in csv.DictReader(stream)}
    auc_cells = 0
    fnr_cells = 0
    for row in metric_rows:
        if row["status"] != "complete_original_csv":
            continue
        source = published[(PROJECT_LABELS[row["project"]], row["method"])]
        column = "Pool" if row["scope"] == "pooled" else f"AUROC_{row['scope']}"
        if abs(float(source[column]) - 100 * row["auroc"]) > 0.00501:
            raise ValueError(f"artifact AUROC disagrees: {row['project']} {row['method']} {row['scope']}")
        auc_cells += 1
        if row["scope"] == "pooled":
            if abs(float(source["FNR5"]) - 100 * row["historical_fnr5"]) > 0.00501:
                raise ValueError(f"artifact FNR5 disagrees: {row['project']} {row['method']}")
            fnr_cells += 1
    return auc_cells, fnr_cells


def plot_ecdf(matrix_by_group: dict, out_dir: Path) -> None:
    out_dir.mkdir(parents=True, exist_ok=True)
    colors = ["#202020", "#0072B2", "#D55E00", "#009E73", "#CC79A7"]
    for method in METHODS:
        fig, axes = plt.subplots(2, 2, figsize=(11, 8), constrained_layout=True)
        for project, ax in zip(PROJECTS, axes.flat):
            matrix = matrix_by_group.get((project, method))
            if matrix is None:
                ax.text(0.5, 0.5, "Original per-sample CSV unavailable",
                        ha="center", va="center", transform=ax.transAxes)
            else:
                for strength, values, color in zip(STRENGTHS, matrix, colors):
                    ordered = np.sort(values)
                    y = np.arange(1, len(ordered) + 1) / len(ordered)
                    ax.step(ordered, y, where="post", label=f"δ={strength:g}", color=color)
                ax.set_ylim(0, 1.04)
                ax.grid(alpha=0.2)
            ax.set_title(PROJECT_LABELS[project])
            ax.set_xlabel("Detector score (higher = stronger signal)")
            ax.set_ylabel("Empirical CDF")
        axes.flat[0].legend(loc="lower right", frameon=False, fontsize=8)
        fig.suptitle(f"Historical two-file small-project scores: {method.upper()}")
        fig.savefig(out_dir / f"score_ecdf_{method}.pdf")
        fig.savefig(out_dir / f"score_ecdf_{method}.png", dpi=150)
        plt.close(fig)


def analyze(path: Path, out: Path, replicates: int, seed: int) -> dict:
    if replicates < 1:
        raise ValueError("bootstrap replicates must be positive")
    matrix_by_group, score_rows, summaries = read_archive(path)
    out.mkdir(parents=True, exist_ok=True)
    rng = np.random.default_rng(seed)
    metric_rows: list[dict] = []
    draw_by_group: dict[tuple[str, str], dict] = {}
    for project in PROJECTS:
        for method in METHODS:
            group = (project, method)
            matrix = matrix_by_group.get(group)
            if matrix is None:
                for scope in SCOPE_STRENGTHS:
                    metric_rows.append({"project": project, "method": method,
                                        "scope": scope, "status": "missing_original_csv"})
                continue
            verify_summary(group, matrix, summaries[group])
            draws = bootstrap_group(matrix, replicates, rng)
            draw_by_group[group] = draws
            negative = matrix[0]
            for scope in SCOPE_STRENGTHS:
                positive = matrix[1:].reshape(-1) if scope == "pooled" else matrix[STRENGTHS.index(scope)]
                legacy_fnr, legacy_threshold, legacy_fpr = historical_fnr5(negative, positive)
                calibrated_fnr, calibrated_threshold, calibrated_fpr = negative_only_fnr5(negative, positive)
                d = draws[str(scope)]
                metric_rows.append({
                    "project": project, "method": method, "scope": scope,
                    "n_negative": len(negative), "n_positive": len(positive),
                    "auroc": auc(negative, positive),
                    "historical_fnr5": legacy_fnr,
                    "historical_threshold": legacy_threshold,
                    "historical_empirical_fpr": legacy_fpr,
                    "negative_only_fnr5": calibrated_fnr,
                    "negative_only_threshold": calibrated_threshold,
                    "negative_only_empirical_fpr": calibrated_fpr,
                    "auroc_ci_lower": float(np.quantile(d["auroc"], 0.025)),
                    "auroc_ci_upper": float(np.quantile(d["auroc"], 0.975)),
                    "negative_only_fnr5_ci_lower": float(np.quantile(d["negative_only_fnr5"], 0.025)),
                    "negative_only_fnr5_ci_upper": float(np.quantile(d["negative_only_fnr5"], 0.975)),
                    "bootstrap_replicates": replicates, "status": "complete_original_csv",
                })

    macro_rows: list[dict] = []
    for method in METHODS:
        for scope in SCOPE_STRENGTHS:
            chosen = [r for r in metric_rows if r["method"] == method and r["scope"] == scope
                      and r["status"] == "complete_original_csv"]
            if len(chosen) != len(PROJECTS):
                macro_rows.append({"method": method, "scope": scope,
                                   "projects_required": len(PROJECTS),
                                   "projects_available": len(chosen),
                                   "status": "missing_project_original_csv"})
                continue
            a_draws = np.mean([draw_by_group[(p, method)][str(scope)]["auroc"] for p in PROJECTS], axis=0)
            f_draws = np.mean([draw_by_group[(p, method)][str(scope)]["negative_only_fnr5"]
                               for p in PROJECTS], axis=0)
            macro_rows.append({
                "method": method, "scope": scope, "projects_required": len(PROJECTS),
                "projects_available": len(chosen),
                "macro_auroc": float(np.mean([r["auroc"] for r in chosen])),
                "macro_auroc_ci_lower": float(np.quantile(a_draws, 0.025)),
                "macro_auroc_ci_upper": float(np.quantile(a_draws, 0.975)),
                "macro_negative_only_fnr5": float(np.mean([r["negative_only_fnr5"] for r in chosen])),
                "macro_negative_only_fnr5_ci_lower": float(np.quantile(f_draws, 0.025)),
                "macro_negative_only_fnr5_ci_upper": float(np.quantile(f_draws, 0.975)),
                "bootstrap_replicates": replicates, "status": "complete_four_project_macro",
            })
    auc_cells, fnr_cells = verify_artifact_table(metric_rows)
    per_file_rows = []
    for row in metric_rows:
        common = {"project": row["project"], "method": row["method"],
                  "scope": row["scope"], "status": row["status"]}
        if row["status"] == "complete_original_csv":
            common.update({
                "n_negative": row["n_negative"], "n_positive": row["n_positive"],
                "scored_java_files_per_sample": 1,
                "per_file_auroc": row["auroc"],
                "repository_mean_auroc": row["auroc"],
                "repository_max_auroc": row["auroc"],
                "per_file_historical_fnr5": row["historical_fnr5"],
                "repository_mean_historical_fnr5": row["historical_fnr5"],
                "repository_max_historical_fnr5": row["historical_fnr5"],
            })
        per_file_rows.append(common)
    write_csv(out / "score_distribution.csv", SCORE_COLUMNS, score_rows)
    write_csv(out / "metrics_with_uncertainty.csv", METRIC_COLUMNS, metric_rows)
    write_csv(out / "macro_metrics_with_uncertainty.csv", MACRO_COLUMNS, macro_rows)
    write_csv(out / "per_file_vs_repository.csv", PER_FILE_COLUMNS, per_file_rows)
    plot_ecdf(matrix_by_group, out / "figures")
    try:
        source_reference = path.resolve().relative_to(HERE.resolve()).as_posix()
    except ValueError:
        source_reference = str(path)
    report = {
        "source_archive": source_reference, "source_archive_sha256": sha256(path),
        "groups_expected": len(PROJECTS) * len(METHODS),
        "groups_complete": len(matrix_by_group),
        "missing_groups": [{"project": "tiny_snake_game", "method": "wllm",
                            "reason": "CSV and summary JSON unavailable; 70 partial sidecars disagree with aggregate log"}],
        "sample_scores": len(score_rows),
        "scored_java_files_per_complete_sample": 1,
        "artifact_auroc_cells_reconciled": auc_cells,
        "artifact_pooled_fnr5_cells_reconciled": fnr_cells,
        "historical_threshold_rule": "all unique positive and negative scores plus max+1e-12; maximize TPR subject to empirical FPR<=0.05",
        "alternative_threshold_rule": "next representable float above second-highest of 20 negative scores only",
        "bootstrap_replicates": replicates,
        "bootstrap_seed": seed,
        "bootstrap_unit": "paired RNG seed within each project/method; independent resampling across projects for macro",
        "score_direction": "higher is stronger watermark signal",
        "input_scope": "historical two-file small-project detector experiment, not manuscript three-file Java protocol",
    }
    (out / "analysis_report.json").write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    return report


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--zip", type=Path, default=DEFAULT_ZIP)
    parser.add_argument("--out", type=Path, default=DEFAULT_OUT)
    parser.add_argument("--bootstrap", type=int, default=10_000)
    parser.add_argument("--seed", type=int, default=20261104)
    args = parser.parse_args()
    print(json.dumps(analyze(args.zip, args.out, args.bootstrap, args.seed), indent=2))


if __name__ == "__main__":
    main()
