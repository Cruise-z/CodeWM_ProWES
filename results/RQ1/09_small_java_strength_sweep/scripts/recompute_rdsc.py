#!/usr/bin/env python3
"""Recompute small-Java RDSC from released per-file detector evidence.

For each changed, complete positive-strength repository, average the two Java
source-file scores and compare that mean with its matching strength-0.0 mean.
Within each batch, average relative score changes with strength weights. The
published method summary first averages configurations within each project,
then gives all 14 projects equal weight. This script uses the manuscript's
zero-denominator guard (1e-12); it does not change the metric's denominator.
"""

from __future__ import annotations

import argparse
import ast
import csv
import hashlib
import json
import math
import re
import zipfile
from collections import Counter, defaultdict
from pathlib import Path
from statistics import mean

JAVA_FILES = ("src/main/java/Main.java", "src/test/java/MainTest.java")
EPSILON = 1e-12


def sha(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def score_value(sidecar: bytes, field: str) -> float:
    payload = ast.literal_eval(sidecar.decode("utf-8"))
    if not isinstance(payload, dict) or len(payload) != 1:
        raise ValueError("Detector sidecar has an unexpected envelope")
    inner = next(iter(payload.values()))
    if not isinstance(inner, dict) or type(inner.get(field)) not in (int, float):
        raise ValueError(f"Detector sidecar has no numeric {field}")
    value = float(inner[field])
    if not math.isfinite(value):
        raise ValueError("Detector sidecar score is not finite")
    return value


def numeric(value: object, description: str) -> float:
    if type(value) not in (int, float, str):
        raise ValueError(f"Invalid {description}: {value!r}")
    result = float(value)
    if not math.isfinite(result):
        raise ValueError(f"Nonfinite {description}: {value!r}")
    return result


def equal(a: float, b: float) -> bool:
    return math.isclose(a, b, rel_tol=1e-12, abs_tol=1e-12)


def fmt(value: float | None) -> str:
    return "" if value is None else format(value, ".12g")


def read_baselines(evidence: Path) -> dict[tuple[str, str], dict[str, dict[str, str]]]:
    path = evidence / "baseline_scores.csv"
    with path.open(newline="", encoding="utf-8") as stream:
        rows = list(csv.DictReader(stream))
    if not rows:
        raise ValueError("No baseline detector scores")
    grouped: dict[tuple[str, str], dict[str, dict[str, str]]] = defaultdict(dict)
    with zipfile.ZipFile(evidence / "baseline_detector_sidecars.zip") as raw_zip:
        members = raw_zip.namelist()
        if len(members) != len(set(members)) or len(members) != len(rows):
            raise ValueError("Baseline detector sidecar inventory mismatch")
        used = set()
        for row in rows:
            key = row["project"], row["config_id"]
            relative = row["relative_path"]
            if relative not in JAVA_FILES or relative in grouped[key]:
                raise ValueError(f"Duplicate/invalid baseline file: {key} {relative}")
            if row["status"] != "scored" or row["score_direction"] != "higher":
                raise ValueError(f"Invalid baseline score status/direction: {key}")
            member = row["detres_member"]
            if (member != f"{key[0]}/{key[1]}/{Path(relative).stem}_wm_detRes.txt"
                    or member in used or member not in members):
                raise ValueError(f"Baseline detector member mismatch: {key} {member}")
            payload = raw_zip.read(member)
            if sha(payload) != row["detres_sha256"]:
                raise ValueError(f"Baseline detector SHA mismatch: {member}")
            score = score_value(payload, row["score_field"])
            if not equal(score, numeric(row["raw_score"], "baseline raw score")) or not equal(
                    score, numeric(row["oriented_score"], "baseline oriented score")):
                raise ValueError(f"Baseline detector score mismatch: {member}")
            grouped[key][relative] = row
            used.add(member)
        if used != set(members):
            raise ValueError("Unindexed baseline detector sidecar")
    if any(set(files) != set(JAVA_FILES) for files in grouped.values()):
        raise ValueError("Incomplete baseline file-score pair")
    return grouped


def write_csv(path: Path, rows: list[dict[str, object]], columns: tuple[str, ...]) -> None:
    with path.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=columns)
        writer.writeheader()
        writer.writerows(rows)


def recompute(package: Path, output: Path) -> dict[str, int]:
    evidence = package / "per_strength_evidence"
    baselines = read_baselines(evidence)
    archive_index = json.loads((evidence / "ARCHIVES.json").read_text(encoding="utf-8"))
    manifest = json.loads((evidence / "MANIFEST.json").read_text(encoding="utf-8"))
    archives = archive_index.get("archives")
    if (archive_index.get("schema_version") != 1 or not isinstance(archives, list)
            or len(archives) != archive_index.get("batch_count")
            or {r.get("batch") for r in archives} != set(manifest.get("batches", []))):
        raise ValueError("Batch archive index/manifest mismatch")
    point_rows: list[dict[str, object]] = []
    batch_rows: list[dict[str, object]] = []
    seen_baselines: set[tuple[str, str]] = set()
    for archive in sorted(archives, key=lambda r: r["batch"]):
        batch = archive["batch"]
        path = evidence / archive["path"]
        if path.stat().st_size != archive["bytes"] or sha(path.read_bytes()) != archive["sha256"]:
            raise ValueError(f"Batch archive checksum mismatch: {path}")
        with zipfile.ZipFile(path) as source:
            names = source.namelist()
            if len(names) != archive["member_count"] or len(names) != len(set(names)):
                raise ValueError(f"Batch archive inventory mismatch: {path}")
            config = json.loads(source.read(f"{batch}/batch_config.json"))
            method = config["method"]["name"]
            if method == "codeip":
                continue  # Random-message recovery has no continuous detector score.
            cid = config["config_id"]
            batch_manifest = json.loads(source.read(f"{batch}/batch_manifest.json"))
            project = batch_manifest["project"]
            seed = str(batch_manifest["baseline"]["seed"])
            key = project, cid
            baseline_names = [name for name in names if name.endswith("/baseline_manifest.json")]
            if len(baseline_names) != 1:
                raise ValueError(f"Missing or duplicate baseline manifest: {path}")
            baseline_name = baseline_names[0]
            baseline_prefix = baseline_name.removesuffix("baseline_manifest.json")
            baseline_manifest = json.loads(source.read(baseline_name))
            if (baseline_manifest != batch_manifest["baseline"]
                    or baseline_manifest["project"] != project
                    or baseline_manifest["config_id"] != cid):
                raise ValueError(f"Baseline identity mismatch: {path}")
            task = baseline_prefix.rstrip("/").split("/")[-1].removesuffix("_0.0")
            file_rows = baselines.get(key)
            if file_rows is not None:
                seen_baselines.add(key)
                baseline_scores = []
                for relative in JAVA_FILES:
                    file_row = file_rows[relative]
                    code = source.read(f"{baseline_prefix}{task}/{relative}")
                    source_digest = sha(code)
                    if (file_row["batch"] != batch or file_row["project"] != project
                            or file_row["method"] != method or file_row["rng_seed"] != seed
                            or file_row["source_sha256"] != source_digest
                            or baseline_manifest["files_sha256"][f"{task}/{relative}"] != source_digest
                            or file_row["score_field"] != config["method"]["score_field"]):
                        raise ValueError(f"Baseline score/source mapping mismatch: {path} {relative}")
                    baseline_scores.append(numeric(file_row["oriented_score"], "baseline score"))
                s0 = mean(baseline_scores)
            else:
                s0 = None
            weighted_numerator = 0.0
            weight_sum = 0.0
            effective = 0
            excluded = Counter()
            indexed = batch_manifest["points"]
            for point in indexed:
                strength = numeric(point["strength"], "strength")
                if not (0 < strength <= 15 and equal(strength * 10, round(strength * 10))):
                    raise ValueError(f"Invalid strength: {path} {strength}")
                point_prefix = f"{batch}/{point['directory']}/"
                score_record = json.loads(source.read(point_prefix + "score_record.json"))
                effective += 1
                sd = None
                if score_record.get("status") == "complete":
                    file_scores = score_record.get("file_scores")
                    if not isinstance(file_scores, list) or len(file_scores) != 2:
                        raise ValueError(f"Incomplete file-score pair: {path} {point_prefix}")
                    scores = []
                    for item in file_scores:
                        relative = item.get("relative_path")
                        if (relative not in JAVA_FILES or item.get("status") != "scored"
                                or item.get("score_direction") != "higher"
                                or item.get("score_field") != config["method"]["score_field"]):
                            raise ValueError(f"Invalid positive file score: {path} {point_prefix}")
                        code = source.read(f"{point_prefix}{task}/{relative}")
                        sidecar = source.read(f"{point_prefix}{task}/{Path(relative).stem}_wm_detRes.txt")
                        if sha(code) != item["source_sha256"] or sha(sidecar) != item["detres_sha256"]:
                            raise ValueError(f"Positive source/detector SHA mismatch: {path} {point_prefix}")
                        raw_score = score_value(sidecar, item["score_field"])
                        if not equal(raw_score, numeric(item["raw_score"], "raw score")):
                            raise ValueError(f"Positive score/sidecar mismatch: {path} {point_prefix}")
                        oriented = numeric(item["oriented_score"], "oriented score")
                        if not equal(oriented, raw_score):
                            raise ValueError(f"Unexpected score orientation: {path} {point_prefix}")
                        scores.append(oriented)
                    if len({item["relative_path"] for item in file_scores}) != 2:
                        raise ValueError(f"Duplicate positive source file: {path} {point_prefix}")
                    sd = mean(scores)
                    if not equal(sd, numeric(score_record["project_mean"], "project mean")):
                        raise ValueError(f"Positive project mean mismatch: {path} {point_prefix}")
                elif score_record.get("status") != "score_incomplete":
                    raise ValueError(f"Unexpected score status: {path} {point_prefix}")
                exclusion = ""
                rdsc = None
                if s0 is None:
                    exclusion = "missing_baseline_score"
                    if sd is None:
                        exclusion += ";missing_positive_score"
                elif abs(s0) < EPSILON:
                    exclusion = "baseline_below_epsilon"
                elif sd is None:
                    exclusion = "missing_positive_score"
                else:
                    rdsc = (sd - s0) / abs(s0)
                    weighted_numerator += strength * rdsc
                    weight_sum += strength
                if exclusion:
                    for reason in exclusion.split(";"):
                        excluded[reason] += 1
                point_rows.append({"project": project, "method": method, "config_id": cid,
                                   "batch": batch, "rng_seed": seed, "strength": fmt(strength),
                                   "score_status": score_record["status"], "baseline_score": fmt(s0),
                                   "positive_score": fmt(sd), "RDSC": fmt(rdsc),
                                   "exclusion": exclusion})
            scored = sum(1 for row in point_rows[-effective:] if row["RDSC"])
            value = weighted_numerator / weight_sum if weight_sum else None
            batch_rows.append({"project": project, "method": method, "config_id": cid,
                               "batch": batch, "rng_seed": seed,
                               "effective_points": effective, "paired_score_points": scored,
                               "excluded_points": effective - scored, "baseline_score": fmt(s0),
                               "RDSC_weighted": fmt(value),
                               "status": "complete" if scored == effective else "incomplete"})
    if seen_baselines != set(baselines):
        raise ValueError(f"Unmatched baseline score pairs: {set(baselines) - seen_baselines}")
    project_groups: dict[tuple[str, str], list[dict[str, object]]] = defaultdict(list)
    for row in batch_rows:
        project_groups[row["project"], row["method"]].append(row)
    project_rows = []
    for (project, method), rows in sorted(project_groups.items()):
        vals = [numeric(row["RDSC_weighted"], "batch RDSC") for row in rows
                if row["RDSC_weighted"]]
        project_rows.append({"project": project, "method": method,
                             "batches": len(rows), "scored_batches": len(vals),
                             "excluded_batches": len(rows) - len(vals),
                             "effective_points": sum(int(row["effective_points"]) for row in rows),
                             "paired_score_points": sum(int(row["paired_score_points"]) for row in rows),
                             "RDSC_config_mean": fmt(mean(vals) if vals else None)})
    method_groups: dict[str, list[dict[str, object]]] = defaultdict(list)
    for row in project_rows:
        method_groups[str(row["method"])].append(row)
    method_rows = []
    for method, rows in sorted(method_groups.items()):
        vals = [numeric(row["RDSC_config_mean"], "project RDSC") for row in rows
                if row["RDSC_config_mean"]]
        method_rows.append({"method": method, "projects": len(rows),
                            "scored_projects": len(vals),
                            "batches": sum(int(row["batches"]) for row in rows),
                            "scored_batches": sum(int(row["scored_batches"]) for row in rows),
                            "effective_points": sum(int(row["effective_points"]) for row in rows),
                            "paired_score_points": sum(int(row["paired_score_points"]) for row in rows),
                            "RDSC_project_macro": fmt(mean(vals) if vals else None)})
    output.mkdir(parents=True, exist_ok=True)
    write_csv(output / "rdsc_points.csv", point_rows,
              ("project", "method", "config_id", "batch", "rng_seed", "strength",
               "score_status", "baseline_score", "positive_score", "RDSC", "exclusion"))
    write_csv(output / "rdsc_by_batch.csv", batch_rows,
              ("project", "method", "config_id", "batch", "rng_seed", "effective_points",
               "paired_score_points", "excluded_points", "baseline_score", "RDSC_weighted", "status"))
    write_csv(output / "rdsc_by_project_method.csv", project_rows,
              ("project", "method", "batches", "scored_batches", "excluded_batches",
               "effective_points", "paired_score_points", "RDSC_config_mean"))
    write_csv(output / "rdsc_by_method.csv", method_rows,
              ("method", "projects", "scored_projects", "batches", "scored_batches",
               "effective_points", "paired_score_points", "RDSC_project_macro"))
    counts = Counter(reason for row in point_rows for reason in str(row["exclusion"]).split(";") if reason)
    report = {"schema_version": 1, "formula": "sum(delta*(s_delta-s_0)/abs(s_0))/sum(delta)",
              "epsilon": EPSILON, "baseline_score_pairs": len(baselines),
              "continuous_score_batches": len(batch_rows), "effective_points": len(point_rows),
              "paired_score_points": sum(bool(row["RDSC"]) for row in point_rows),
              "exclusion_reason_counts": dict(sorted(counts.items())),
              "aggregation": "strength_weighted_within_batch_then_config_mean_then_project_macro"}
    (output / "rdsc_coverage.json").write_text(json.dumps(report, indent=2, sort_keys=True) + "\n",
                                                encoding="utf-8")
    return {"batches": len(batch_rows), "points": len(point_rows),
            "paired_points": report["paired_score_points"], **counts}


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--package", type=Path, default=Path(__file__).resolve().parents[1])
    parser.add_argument("--output", type=Path)
    args = parser.parse_args()
    package = args.package.resolve()
    output = args.output.resolve() if args.output else package / "derived"
    print(json.dumps(recompute(package, output), sort_keys=True))


if __name__ == "__main__":
    main()
