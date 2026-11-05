#!/usr/bin/env python3
"""Compute Snake/WLLM AUROC from saved detector scores and source evidence.

The score unit is a finite per-file detector output. Generation completion is
recorded separately, and the FNR threshold follows detection_eval.py.
"""

from __future__ import annotations

import argparse
import csv
import hashlib
import importlib.util
import json
import math
import os
from pathlib import Path
import sys
import tempfile
from typing import Any


HERE = Path(__file__).resolve().parent
DEFAULT_RUN_ROOT = HERE.parent
os.environ.setdefault("MPLCONFIGDIR", str(Path(tempfile.gettempdir()) / "rq1_snake_matplotlib"))
os.environ.setdefault("XDG_CACHE_HOME", str(Path(tempfile.gettempdir()) / "rq1_snake_cache"))

import matplotlib

matplotlib.use("Agg")
import matplotlib.pyplot as plt
import numpy as np


def find_artifact_root() -> Path:
    for base in [HERE, *HERE.parents]:
        for candidate in (base, base / "CodeWM_ProWES"):
            if (candidate / "RQ1/08_detectability/campaign_design.json").is_file():
                return candidate.resolve()
    raise FileNotFoundError("cannot locate CodeWM_ProWES; use --artifact-root")


def load_module(name: str, file: Path) -> Any:
    spec = importlib.util.spec_from_file_location(name, file)
    if spec is None or spec.loader is None:
        raise ImportError(file)
    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    return module


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def write_csv(path: Path, columns: tuple[str, ...], rows: list[dict]) -> None:
    with path.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=columns)
        writer.writeheader()
        writer.writerows(rows)


def rel(path: Path, root: Path) -> str:
    return path.relative_to(root).as_posix()


def finite_score_rows(record: dict) -> bool:
    files = record.get("file_scores") or []
    if len(files) != 1 or files[0].get("status") != "scored":
        return False
    try:
        return math.isfinite(float(files[0]["raw_score"])) and math.isfinite(
            float(files[0]["oriented_score"]))
    except (KeyError, TypeError, ValueError):
        return False


def read_scores(run_root: Path, artifact: Path, campaign: Any,
                evidence: Any, hist: Any) -> tuple[np.ndarray, list[dict], list[dict], dict]:
    plan_path = run_root / "auroc/campaign_plan.json"
    plan = json.loads(plan_path.read_text(encoding="utf-8"))
    design = json.loads((artifact / "RQ1/08_detectability/campaign_design.json").read_text(encoding="utf-8"))
    if (plan.get("subset") != "tiny_snake_game/wllm/auroc/100_new_states"
            or plan.get("design_sha256") != sha256(artifact / "RQ1/08_detectability/campaign_design.json")
            or plan.get("runner_sha256") != sha256(artifact / "tools/run_rq1_detection_evidence.py")
            or plan.get("historical_runtime_sha256") != campaign.historical_runtime_sha256()):
        raise ValueError("frozen run plan differs from the available artifact sources")
    states = plan["protocols"]["auroc"]
    if len(states) != 100 or {(s["seed"], s["strength"]) for s in states} != {
            (seed, campaign.strength_text(strength))
            for seed in hist.SEEDS for strength in hist.STRENGTHS}:
        raise ValueError("Snake/WLLM state grid is not 20 seeds x 5 strengths")
    attempts = campaign.read_records(run_root, "auroc", states, plan, design)
    if sum(map(len, attempts.values())) != 102:
        raise ValueError("expected 102 immutable run records, including two timed-out attempts")
    matrix = np.full((5, 20), np.nan)
    score_rows: list[dict] = []
    history: list[dict] = []
    selected_statuses: list[str] = []
    selected_catalogs: set[str] = set()
    selected_codegen_hashes: set[str] = set()
    selected_method_hashes: set[str] = set()
    for state in states:
        group = attempts.get(state["key"], [])
        scored = [r for r in group if finite_score_rows(r)]
        if not scored:
            raise ValueError(f"no finite score for {state['key']}")
        selected = max(scored, key=lambda r: int(r["attempt"]))
        for r in group:
            history.append({
                "seed": state["seed"], "strength": state["strength"],
                "attempt": r["attempt"], "run_id": r["run_id"],
                "record_status": r["status"],
                "generation_complete": (r.get("generation_report") or {}).get("generation_complete"),
                "finite_detector_score": finite_score_rows(r),
                "selected_for_score_analysis": r["run_id"] == selected["run_id"],
                "run_record_path": rel(run_root / "auroc/runs" / r["run_id"] / "run_record.json", run_root),
            })
        record = selected
        run_dir = run_root / "auroc/runs" / record["run_id"]
        file_row = record["file_scores"][0]
        if (record["project"] != "tiny_snake_game" or record["method"] != "wllm"
                or record["seed"] != state["seed"]
                or campaign.strength_text(record["strength"]) != state["strength"]
                or record["eligible_filenames"] != ["SnakeGame.java"]
                or record["expected_filenames"] != ["pom.xml", "SnakeGame.java"]
                or file_row["relative_path"] != "SnakeGame.java"
                or record["score_field"] != "z_score" or record["score_direction"] != "higher"
                or record["served_model_config_sha256"] != design["model_config_sha256"]
                or record["expected_model_id"] != design["model_id"]
                or record["runner_sha256"] != plan["runner_sha256"]):
            raise ValueError(f"selected score configuration differs: {record['run_id']}")
        served = record.get("served_model_ids") or []
        if (len(served) != 1
                or Path(served[0]).name.replace("___", ".") != design["model_id"]):
            raise ValueError(f"served Qwen model identity differs: {record['run_id']}")
        source = run_dir / "working/tiny_snake_game/tiny_snake_game/SnakeGame.java"
        detector = source.with_name("SnakeGame_wm_detRes.txt")
        if not source.is_file() or not detector.is_file():
            raise FileNotFoundError(f"missing scored source or detector payload: {run_dir}")
        if sha256(source) != file_row["source_sha256"] or sha256(detector) != file_row["detres_sha256"]:
            raise ValueError(f"saved source/detector hash mismatch: {record['run_id']}")
        source_tree = evidence.tree_sha256({"SnakeGame.java": source})
        if source_tree != record["source_tree_sha256"]:
            raise ValueError(f"source tree hash mismatch: {record['run_id']}")
        parsed = evidence.parse_detres(detector, "z_score", None)
        score = float(file_row["oriented_score"])
        if (not math.isclose(parsed, float(file_row["raw_score"]), rel_tol=1e-12, abs_tol=1e-12)
                or not math.isclose(parsed, score, rel_tol=1e-12, abs_tol=1e-12)):
            raise ValueError(f"detector sidecar score mismatch: {record['run_id']}")
        cleanup = record.get("postprocessing") or {}
        if (cleanup.get("detres_sha256_before", {}).get(detector.name) != file_row["detres_sha256"]
                or cleanup.get("detres_sha256_after", {}).get(detector.name) != file_row["detres_sha256"]):
            raise ValueError(f"postprocessing changed detector payload: {record['run_id']}")
        report = record.get("generation_report") or {}
        files = report.get("files") or []
        if (len(files) != 2 or {f.get("filename") for f in files} != {"pom.xml", "SnakeGame.java"}
                or report.get("saved_file_count") != 2):
            raise ValueError(f"generation file accounting differs: {record['run_id']}")
        truncated = [f for f in files if f.get("truncated") or f.get("finish_reason") == "length"]
        is_special = state["seed"] == 115 and state["strength"] == "3"
        if is_special:
            if (record["status"] != "incomplete" or report.get("generation_complete") is not False
                    or report.get("truncated_files") != ["SnakeGame.java"]
                    or len(truncated) != 1 or truncated[0]["filename"] != "SnakeGame.java"
                    or truncated[0].get("finish_reason") != "length"
                    or (truncated[0].get("usage") or {}).get("completion_tokens") != 4096):
                raise ValueError("seed 115/strength 3 is not the expected scored, truncated output")
        elif (record["status"] != "complete" or not campaign.valid_complete(record)
              or report.get("generation_complete") is not True or truncated
              or any(f.get("finish_reason") != "stop" for f in files)):
            raise ValueError(f"other selected output is not complete: {record['run_id']}")
        i = hist.STRENGTHS.index(float(state["strength"]))
        j = int(state["seed"]) - 100
        matrix[i, j] = score
        selected_statuses.append(record["status"])
        selected_catalogs.add(str(record["catalog_sha256"]))
        selected_codegen_hashes.add(str(record["codegen_sha256"]))
        selected_method_hashes.add(str(record["method_specs_sha256"]))
        score_rows.append({
            "project": "tiny_snake_game", "method": "wllm", "seed": state["seed"],
            "strength": state["strength"], "label": int(float(state["strength"]) > 0),
            "score": score, "run_id": record["run_id"], "attempt": record["attempt"],
            "record_status": record["status"], "generation_complete": report["generation_complete"],
            "source_truncated": bool(truncated),
            "source_finish_reason": next(f["finish_reason"] for f in files
                                         if f["filename"] == "SnakeGame.java"),
            "source_sha256": file_row["source_sha256"],
            "detres_sha256": file_row["detres_sha256"],
            "run_record_path": rel(run_dir / "run_record.json", run_root),
            "source_path": rel(source, run_root), "detres_path": rel(detector, run_root),
        })
    if (not np.all(np.isfinite(matrix)) or selected_statuses.count("complete") != 99
            or selected_statuses.count("incomplete") != 1 or len(score_rows) != 100
            or len(history) != 102 or len(selected_catalogs) != 1
            or len(selected_codegen_hashes) != 1 or len(selected_method_hashes) != 1):
        raise ValueError("100-score/102-attempt completion or frozen-code checks failed")
    score_rows.sort(key=lambda r: (int(r["seed"]), float(r["strength"])))
    history.sort(key=lambda r: (int(r["seed"]), float(r["strength"]), int(r["attempt"])))
    source_info = {
        "attempt_records": len(history), "scored_states": len(score_rows),
        "complete_generations": 99, "scored_truncated_generations": 1,
        "model_id": design["model_id"],
        "model_config_sha256": design["model_config_sha256"],
        "runner_sha256": plan["runner_sha256"],
        "historical_runtime_sha256": plan["historical_runtime_sha256"],
        "method_catalog_sha256": next(iter(selected_catalogs)),
        "codegen_sha256": next(iter(selected_codegen_hashes)),
        "method_specs_sha256": next(iter(selected_method_hashes)),
        "campaign_plan_sha256": sha256(plan_path),
        "truncated_state": {"seed": 115, "strength": 3,
                            "finish_reason": "length", "completion_tokens": 4096,
                            "detector_score": float(matrix[4, 15])},
    }
    return matrix, score_rows, history, source_info


def paired_bootstrap(matrix: np.ndarray, replicates: int, rng: np.random.Generator,
                     hist: Any) -> dict[str, dict[str, np.ndarray]]:
    output = {str(scope): {"auroc": np.empty(replicates), "fnr5": np.empty(replicates)}
              for scope in hist.SCOPE_STRENGTHS}
    for start in range(0, replicates, 256):
        stop = min(start + 256, replicates)
        idx = rng.integers(0, 20, size=(stop - start, 20))
        negative = matrix[0, idx]
        # With 20 negatives and FPR <= 0.05, the original candidate search
        # classifies a positive exactly when its score exceeds the second
        # highest negative. Candidate threshold values differ, decisions do not.
        cutoff = np.sort(negative, axis=1)[:, -2]
        for scope in hist.SCOPE_STRENGTHS:
            if scope == "pooled":
                positive = matrix[1:, idx].transpose(1, 0, 2).reshape(stop - start, 80)
            else:
                positive = matrix[hist.STRENGTHS.index(scope), idx]
            comparison = positive[:, :, None] - negative[:, None, :]
            output[str(scope)]["auroc"][start:stop] = np.mean(
                (comparison > 0) + 0.5 * (comparison == 0), axis=(1, 2))
            output[str(scope)]["fnr5"][start:stop] = np.mean(positive <= cutoff[:, None], axis=1)
    return output


def scope_values(matrix: np.ndarray, scope: float | str, hist: Any) -> tuple[np.ndarray, np.ndarray]:
    negative = matrix[0]
    positive = matrix[1:].reshape(-1) if scope == "pooled" else matrix[hist.STRENGTHS.index(scope)]
    return negative, positive


def analyze(snake_matrix: np.ndarray, original: dict, hist: Any, replicates: int,
            bootstrap_seed: int) -> tuple[list[dict], list[dict], list[dict], dict]:
    rng = np.random.default_rng(bootstrap_seed)
    groups = {**original, ("tiny_snake_game", "wllm"): snake_matrix}
    draws = {project: paired_bootstrap(groups[(project, "wllm")], replicates, rng, hist)
             for project in hist.PROJECTS}
    snake_rows = []
    sensitivity_rows = []
    macro_rows = []
    for scope in hist.SCOPE_STRENGTHS:
        scope_key = str(scope)
        negative, positive = scope_values(snake_matrix, scope, hist)
        fnr, threshold, fpr = hist.historical_fnr5(negative, positive)
        alt_fnr, alt_threshold, _ = hist.negative_only_fnr5(negative, positive)
        if not math.isclose(fnr, alt_fnr, abs_tol=1e-12):
            raise ValueError("historical/negative-only FNR decisions unexpectedly differ")
        d = draws["tiny_snake_game"][scope_key]
        snake_rows.append({
            "project": "tiny_snake_game", "method": "wllm", "scope": scope_key,
            "n_negative": len(negative), "n_positive": len(positive),
            "auroc": hist.auc(negative, positive), "historical_fnr5": fnr,
            "historical_threshold": threshold, "historical_empirical_fpr": fpr,
            "auroc_ci_lower": float(np.quantile(d["auroc"], 0.025)),
            "auroc_ci_upper": float(np.quantile(d["auroc"], 0.975)),
            "historical_fnr5_ci_lower": float(np.quantile(d["fnr5"], 0.025)),
            "historical_fnr5_ci_upper": float(np.quantile(d["fnr5"], 0.975)),
            "bootstrap_replicates": replicates,
            "scored_truncated_positive": int(scope in (3.0, "pooled")),
            "status": "finite_score_protocol",
        })
        # The pooled order is strengths .5, 1, 2, 3, each with seeds 100..119;
        # seed 115 at strength 3 is index 3*20 + 15 = 75.
        if scope == 3.0:
            excluded = np.delete(positive, 15)
        elif scope == "pooled":
            excluded = np.delete(positive, 75)
        else:
            excluded = positive
        fnr_ex, threshold_ex, fpr_ex = hist.historical_fnr5(negative, excluded)
        sensitivity_rows.append({
            "project": "tiny_snake_game", "method": "wllm", "scope": scope_key,
            "excluded_seed": 115, "excluded_strength": 3,
            "n_negative": len(negative), "n_positive": len(excluded),
            "auroc": hist.auc(negative, excluded), "historical_fnr5": fnr_ex,
            "historical_threshold": threshold_ex, "historical_empirical_fpr": fpr_ex,
            "analysis_role": "sensitivity_only_excludes_one_truncated_score",
        })
        project_aucs = []
        project_fnrs = []
        for project in hist.PROJECTS:
            n, p = scope_values(groups[(project, "wllm")], scope, hist)
            project_aucs.append(hist.auc(n, p))
            project_fnrs.append(hist.historical_fnr5(n, p)[0])
        macro_auc_draws = np.mean([draws[p][scope_key]["auroc"] for p in hist.PROJECTS], axis=0)
        macro_fnr_draws = np.mean([draws[p][scope_key]["fnr5"] for p in hist.PROJECTS], axis=0)
        macro_rows.append({
            "method": "wllm", "scope": scope_key, "projects": 4,
            "macro_auroc": float(np.mean(project_aucs)),
            "macro_historical_fnr5": float(np.mean(project_fnrs)),
            "macro_auroc_ci_lower": float(np.quantile(macro_auc_draws, 0.025)),
            "macro_auroc_ci_upper": float(np.quantile(macro_auc_draws, 0.975)),
            "macro_historical_fnr5_ci_lower": float(np.quantile(macro_fnr_draws, 0.025)),
            "macro_historical_fnr5_ci_upper": float(np.quantile(macro_fnr_draws, 0.975)),
            "bootstrap_replicates": replicates,
            "status": "four_project_score_aggregate",
        })
    checks = {"historical_and_negative_only_fnr_point_estimates_equal": True,
              "bootstrap_fnr_decision_rule": "positive_score <= second_highest_resampled_negative; exactly equivalent to historical candidate-search decisions at 20 negatives and FPR<=0.05"}
    return snake_rows, sensitivity_rows, macro_rows, checks


def plot_scores(snake_matrix: np.ndarray, original: dict, hist: Any, out: Path) -> None:
    matrices = {**original, ("tiny_snake_game", "wllm"): snake_matrix}
    colors = ["#202020", "#0072B2", "#D55E00", "#009E73", "#CC79A7"]
    fig, axes = plt.subplots(2, 2, figsize=(11, 8), constrained_layout=True)
    for project, ax in zip(hist.PROJECTS, axes.flat):
        matrix = matrices[(project, "wllm")]
        for strength, values, color in zip(hist.STRENGTHS, matrix, colors):
            ordered = np.sort(values)
            ax.step(ordered, np.arange(1, len(ordered) + 1) / len(ordered),
                    where="post", label=f"delta={strength:g}", color=color)
        ax.set_title(hist.PROJECT_LABELS[project], fontsize=10)
        ax.set_xlabel("Oriented detector score")
        ax.set_ylabel("Empirical CDF")
        ax.set_ylim(0, 1.04)
        ax.grid(alpha=0.2)
    axes.flat[0].legend(loc="lower right", frameon=False, fontsize=8)
    fig.suptitle("WLLM detector score distributions across four repositories")
    fig.savefig(out / "wllm_score_ecdf.pdf")
    fig.savefig(out / "wllm_score_ecdf.png", dpi=150)
    plt.close(fig)

    fig, ax = plt.subplots(figsize=(8, 4.5), constrained_layout=True)
    labels = [f"delta={strength:g}" for strength in hist.STRENGTHS]
    ax.boxplot([snake_matrix[i] for i in range(5)], tick_labels=labels, showfliers=True)
    ax.scatter([5], [snake_matrix[4, 15]], marker="x", s=100, color="#D55E00",
               label="seed 115: scored truncated source")
    ax.set_ylabel("Oriented WLLM detector score")
    ax.set_title("Snake Game / WLLM detector scores")
    ax.legend(frameon=False)
    ax.grid(axis="y", alpha=0.2)
    fig.savefig(out / "snake_wllm_score_boxplot.pdf")
    fig.savefig(out / "snake_wllm_score_boxplot.png", dpi=150)
    plt.close(fig)


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--run-root", type=Path, default=DEFAULT_RUN_ROOT)
    parser.add_argument("--out", type=Path)
    parser.add_argument("--artifact-root", type=Path)
    parser.add_argument("--bootstrap", type=int, default=10000)
    parser.add_argument("--bootstrap-seed", type=int, default=20261104)
    args = parser.parse_args()
    run_root = args.run_root.resolve()
    out = (args.out or (run_root / "derived")).resolve()
    artifact = (args.artifact_root or find_artifact_root()).resolve()
    if args.bootstrap < 1:
        raise ValueError("--bootstrap must be positive")
    if not (artifact / "RQ1/08_detectability/campaign_design.json").is_file():
        raise FileNotFoundError(artifact)
    sys.path.insert(0, str(artifact / "tools"))
    campaign = load_module("rq1_campaign_for_historical", artifact / "tools/run_rq1_detection_campaign.py")
    evidence = load_module("rq1_evidence_for_historical", artifact / "tools/run_rq1_detection_evidence.py")
    hist_path = artifact / "results/RQ1/08_detectability/original_auroc/scripts/analyze_historical_auroc.py"
    hist = load_module("original_auroc_for_historical", hist_path)
    snake_matrix, score_rows, history, source_info = read_scores(
        run_root, artifact, campaign, evidence, hist)
    original_zip = artifact / "results/RQ1/08_detectability/original_auroc/source/AUROC.zip"
    original, _, summaries = hist.read_archive(original_zip)
    if len(original) != 19:
        raise ValueError("expected exactly 19 original complete project-method groups")
    old_metric_rows = []
    for group, matrix in original.items():
        hist.verify_summary(group, matrix, summaries[group])
        for scope in hist.SCOPE_STRENGTHS:
            negative, positive = scope_values(matrix, scope, hist)
            old_metric_rows.append({"project": group[0], "method": group[1],
                                    "scope": scope, "status": "complete_original_csv",
                                    "auroc": hist.auc(negative, positive),
                                    "historical_fnr5": hist.historical_fnr5(negative, positive)[0]})
    verified_auc_cells, verified_fnr_cells = hist.verify_artifact_table(old_metric_rows)
    if (verified_auc_cells, verified_fnr_cells) != (95, 19):
        raise ValueError("original 19 groups no longer reproduce existing artifact table")
    snake, sensitivity, macro, checks = analyze(
        snake_matrix, original, hist, args.bootstrap, args.bootstrap_seed)
    out.mkdir(parents=True, exist_ok=True)
    write_csv(out / "snake_wllm_scores.csv", (
        "project", "method", "seed", "strength", "label", "score", "run_id", "attempt",
        "record_status", "generation_complete", "source_truncated", "source_finish_reason",
        "source_sha256", "detres_sha256", "run_record_path", "source_path", "detres_path"), score_rows)
    write_csv(out / "attempt_history.csv", (
        "seed", "strength", "attempt", "run_id", "record_status", "generation_complete",
        "finite_detector_score", "selected_for_score_analysis", "run_record_path"), history)
    write_csv(out / "snake_wllm_metrics.csv", (
        "project", "method", "scope", "n_negative", "n_positive", "auroc",
        "historical_fnr5", "historical_threshold", "historical_empirical_fpr",
        "auroc_ci_lower", "auroc_ci_upper", "historical_fnr5_ci_lower",
        "historical_fnr5_ci_upper", "bootstrap_replicates", "scored_truncated_positive",
        "status"), snake)
    write_csv(out / "exclude_truncated_sensitivity.csv", (
        "project", "method", "scope", "excluded_seed", "excluded_strength",
        "n_negative", "n_positive", "auroc", "historical_fnr5",
        "historical_threshold", "historical_empirical_fpr", "analysis_role"), sensitivity)
    write_csv(out / "wllm_four_project_macro.csv", (
        "method", "scope", "projects", "macro_auroc", "macro_historical_fnr5",
        "macro_auroc_ci_lower", "macro_auroc_ci_upper",
        "macro_historical_fnr5_ci_lower", "macro_historical_fnr5_ci_upper",
        "bootstrap_replicates", "status"), macro)
    plot_scores(snake_matrix, original, hist, out)
    readme = (
        "# Snake Game/WLLM detector-score analysis\n\n"
        "`snake_wllm_scores.csv` links 100 finite scores to saved run records, Java sources, "
        "detector sidecars, and SHA-256 hashes. `attempt_history.csv` records 102 attempts. "
        "For each planned state, the highest attempt with a finite score is selected. "
        "Generation completion is reported separately: 99 selected states completed, and "
        "the Java source for seed 115 at strength 3 reached the 4096-token limit. Its finite "
        "score is included under the detector's score-only rule; "
        "`exclude_truncated_sensitivity.csv` reports estimates with that score omitted.\n\n"
        "`snake_wllm_metrics.csv` reports AUROC and FNR at 5% FPR. Threshold candidates "
        "come from all observed positive and negative scores; the lowest qualifying "
        "threshold is retained when TPR ties. The 10,000 paired-seed bootstrap intervals "
        "resample seed positions across the five strengths. `wllm_four_project_macro.csv` "
        "combines this repository with the three other archived WLLM score groups. "
        "The inputs have one scored Java file per sample, so per-file, repository-mean, "
        "and repository-max scores coincide.\n\n"
        "Recompute with `SOURCE_DATE_EPOCH=1789538134 python "
        "scripts/recompute_historical_auroc.py --run-root RUN_ROOT "
        "--artifact-root ARTIFACT_ROOT --out OUTPUT_DIR`.\n"
    )
    (out / "snake_wllm_analysis.md").write_text(readme, encoding="utf-8")
    output_names = (
        "snake_wllm_scores.csv", "attempt_history.csv", "snake_wllm_metrics.csv",
        "exclude_truncated_sensitivity.csv", "wllm_four_project_macro.csv",
        "wllm_score_ecdf.pdf", "wllm_score_ecdf.png",
        "snake_wllm_score_boxplot.pdf", "snake_wllm_score_boxplot.png",
        "snake_wllm_analysis.md",
    )
    outputs = [out / name for name in output_names]
    manifest = {
        "status": "verified_score_analysis", "source": source_info,
        "archive_sha256": sha256(original_zip),
        "archive_groups_verified": len(original),
        "archive_auc_cells_verified": verified_auc_cells,
        "archive_pooled_fnr5_cells_verified": verified_fnr_cells,
        "score_rows": len(score_rows), "attempt_history_rows": len(history),
        "bootstrap_replicates": args.bootstrap, "bootstrap_seed": args.bootstrap_seed,
        "threshold_rule": "original detection_eval.py: all positive and negative score candidates; maximize TPR with empirical FPR<=0.05; >= classification; first qualifying TPR tie",
        "checks": checks,
        "source_code_sha256": {"this_script": sha256(Path(__file__).resolve()),
                               "historical_analysis": sha256(hist_path)},
        "output_sha256": {p.name: sha256(p) for p in sorted(outputs)},
    }
    (out / "analysis_manifest.json").write_text(
        json.dumps(manifest, indent=2, sort_keys=True) + "\n", encoding="utf-8")
    print(json.dumps({"status": manifest["status"], "score_rows": len(score_rows),
                      "attempts": len(history), "archive_auc_cells": verified_auc_cells,
                      "archive_fnr_cells": verified_fnr_cells,
                      "snake_pooled_auroc": next(r["auroc"] for r in snake if r["scope"] == "pooled"),
                      "snake_pooled_fnr5": next(r["historical_fnr5"] for r in snake if r["scope"] == "pooled"),
                      "out": str(out)}), flush=True)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
