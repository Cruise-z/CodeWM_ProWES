#!/usr/bin/env python3
"""Build the shared 20-group AUROC score and metric ledgers.

The archived ZIP supplies 19 complete project-method groups. The remaining
Snake/WLLM group is read from its point records. All source references in the
outputs are relative to ``results/RQ1/08_detectability``; ZIP members use ``!``.
No scores or outcomes are imputed.
"""

from __future__ import annotations

import csv
import hashlib
import math
from collections import defaultdict
from pathlib import Path
import zipfile


ROOT = Path(__file__).resolve().parents[1]
ARCHIVE = ROOT / "original_auroc/source/AUROC.zip"
ARCHIVED_SCORES = ROOT / "original_auroc/derived/per_sample_file_scores.csv"
ARCHIVED_METRICS = ROOT / "original_auroc/analysis/metrics_with_uncertainty.csv"
POINT_SCORES = ROOT / "derived/snake_wllm_scores.csv"
POINT_METRICS = ROOT / "derived/snake_wllm_metrics.csv"
OUTPUT_SCORES = ROOT / "derived/per_sample_scores.csv"
OUTPUT_METRICS = ROOT / "derived/metrics_with_uncertainty.csv"
SNAPSHOTS = ROOT / "auroc/strength_snapshots"
OUTPUT_SNAPSHOT_MANIFEST = ROOT / "auroc/strength_snapshots_manifest.csv"
PROJECTS = ("brick_breaker_game", "tiny_calculator", "tiny_snake_game", "flappy_bird_java")
METHODS = ("wllm", "ewd", "sweet", "stone", "waterfall")
STRENGTHS = (0.0, 0.5, 1.0, 2.0, 3.0)
POSITIVE_STRENGTHS = STRENGTHS[1:]
SCORE_COLUMNS = (
    "project", "method", "seed", "strength", "label", "score", "source_kind",
    "score_record_ref", "score_record_sha256", "source_ref", "source_sha256",
    "detector_ref", "detector_sha256", "snapshot_source_ref",
    "snapshot_detector_ref", "run_record_ref", "generation_complete",
    "source_truncated", "source_finish_reason",
)
METRIC_COLUMNS = (
    "project", "method", "scope", "n_negative", "n_positive", "auroc",
    "fnr5", "threshold", "empirical_fpr", "auroc_ci_lower", "auroc_ci_upper",
    "fnr5_ci_lower", "fnr5_ci_upper", "bootstrap_replicates",
    "fnr5_ci_rule", "scored_truncated_positive", "source_kind",
)


def read_csv(path: Path) -> list[dict[str, str]]:
    with path.open(newline="", encoding="utf-8") as stream:
        return list(csv.DictReader(stream))


def write_csv(path: Path, columns: tuple[str, ...], rows: list[dict[str, object]]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, columns, lineterminator="\n")
        writer.writeheader()
        writer.writerows(rows)


def sha256(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def require_hash(raw: str, data: bytes, context: str) -> None:
    if len(raw) != 64 or sha256(data) != raw:
        raise ValueError(f"SHA-256 mismatch: {context}")


def bool_text(value: str) -> bool:
    if value == "True":
        return True
    if value == "False":
        return False
    raise ValueError(f"invalid boolean value: {value!r}")


def sample_key(row: dict[str, object]) -> tuple[str, str, int, float]:
    return str(row["project"]), str(row["method"]), int(row["seed"]), float(row["strength"])


def validate_sample_identity(row: dict[str, object]) -> None:
    project, method, seed, strength = sample_key(row)
    if project not in PROJECTS or method not in METHODS or seed not in range(100, 120):
        raise ValueError(f"unexpected sample key: {sample_key(row)}")
    if strength not in STRENGTHS or int(row["label"]) != int(strength > 0):
        raise ValueError(f"unexpected strength or label: {sample_key(row)}")
    if not math.isfinite(float(row["score"])):
        raise ValueError(f"nonfinite score: {sample_key(row)}")


def strength_snapshots() -> tuple[list[dict[str, object]], dict[str, str]]:
    """Check every extracted file against its immutable ZIP member."""
    rows: list[dict[str, object]] = []
    member_hashes: dict[str, str] = {}
    with zipfile.ZipFile(ARCHIVE) as archive:
        infos = [info for info in archive.infolist() if not info.is_dir()]
        if len(infos) != 11869 or sum(info.file_size for info in infos) != 29601718:
            raise ValueError("AUROC archive member count or uncompressed size changed")
        for info in sorted(infos, key=lambda item: item.filename):
            member = info.filename
            if (not member.startswith("AUROC/") or Path(member).is_absolute()
                    or ".." in Path(member).parts or member in member_hashes):
                raise ValueError(f"unsafe or duplicate archive member: {member}")
            path = SNAPSHOTS / member
            if not path.is_file() or path.is_symlink():
                raise ValueError(f"missing or linked strength snapshot: {member}")
            zip_data = archive.read(info)
            extracted_data = path.read_bytes()
            if len(extracted_data) != info.file_size or extracted_data != zip_data:
                raise ValueError(f"snapshot differs from ZIP member: {member}")
            digest = sha256(extracted_data)
            member_hashes[member] = digest
            rows.append({
                "path": path.relative_to(ROOT).as_posix(),
                "sha256": digest,
                "bytes": len(extracted_data),
                "zip_member": member,
            })
    actual = {path.relative_to(SNAPSHOTS).as_posix()
              for path in SNAPSHOTS.rglob("*") if path.is_file()}
    if actual != set(member_hashes):
        raise ValueError("extracted strength snapshots contain missing or extra files")
    return rows, member_hashes


def archived_rows(snapshot_hashes: dict[str, str]) -> list[dict[str, object]]:
    rows = read_csv(ARCHIVED_SCORES)
    if len(rows) != 1900:
        raise ValueError(f"expected 1,900 archived scores, found {len(rows)}")
    result: list[dict[str, object]] = []
    cached_score_csv: dict[str, dict[tuple[int, float], dict[str, str]]] = {}
    with zipfile.ZipFile(ARCHIVE) as archive:
        for row in rows:
            validate_sample_identity(row)
            csv_member = row["source_csv"]
            if csv_member not in cached_score_csv:
                csv_bytes = archive.read(csv_member)
                require_hash(row["source_csv_sha256"], csv_bytes, csv_member)
                decoded = csv_bytes.decode("utf-8-sig")
                score_csv_rows = list(csv.DictReader(decoded.splitlines()))
                cached_score_csv[csv_member] = {
                    (int(item["seed"]), float(item["strength"])): item
                    for item in score_csv_rows
                }
                if len(score_csv_rows) != 100 or len(cached_score_csv[csv_member]) != 100:
                    raise ValueError(f"archive score CSV does not have 100 unique states: {csv_member}")
            source_csv_row = cached_score_csv[csv_member][
                (int(row["seed"]), float(row["strength"]))
            ]
            if (int(source_csv_row["label"]) != int(row["label"])
                    or float(source_csv_row["score"]) != float(row["score"])):
                raise ValueError(f"archived CSV score mismatch: {sample_key(row)}")
            source_member, detector_member = row["source_member"], row["detector_member"]
            require_hash(row["source_sha256"], archive.read(source_member), source_member)
            require_hash(row["detector_sha256"], archive.read(detector_member), detector_member)
            if (snapshot_hashes[source_member] != row["source_sha256"]
                    or snapshot_hashes[detector_member] != row["detector_sha256"]):
                raise ValueError(f"snapshot hash differs from score ledger: {sample_key(row)}")
            result.append({
                "project": row["project"], "method": row["method"],
                "seed": int(row["seed"]), "strength": float(row["strength"]),
                "label": int(row["label"]), "score": row["score"],
                "source_kind": "archive",
                "score_record_ref": f"original_auroc/source/AUROC.zip!{csv_member}",
                "score_record_sha256": row["source_csv_sha256"],
                "source_ref": f"original_auroc/source/AUROC.zip!{source_member}",
                "source_sha256": row["source_sha256"],
                "detector_ref": f"original_auroc/source/AUROC.zip!{detector_member}",
                "detector_sha256": row["detector_sha256"],
                "snapshot_source_ref": f"auroc/strength_snapshots/{source_member}",
                "snapshot_detector_ref": f"auroc/strength_snapshots/{detector_member}",
                "run_record_ref": "", "generation_complete": "",
                "source_truncated": "", "source_finish_reason": "",
            })
    if len(cached_score_csv) != 19:
        raise ValueError(f"expected 19 archived score CSVs, found {len(cached_score_csv)}")
    return result


def point_rows() -> list[dict[str, object]]:
    rows = read_csv(POINT_SCORES)
    if len(rows) != 100:
        raise ValueError(f"expected 100 point scores, found {len(rows)}")
    result: list[dict[str, object]] = []
    for row in rows:
        validate_sample_identity(row)
        if (row["project"], row["method"]) != ("tiny_snake_game", "wllm"):
            raise ValueError(f"unexpected point score group: {sample_key(row)}")
        record_ref = row["run_record_path"]
        source_ref, detector_ref = row["source_path"], row["detres_path"]
        if not all(ref.startswith("auroc/runs/") and ".." not in Path(ref).parts
                   for ref in (record_ref, source_ref, detector_ref)):
            raise ValueError(f"nonportable run reference: {sample_key(row)}")
        record_path, source_path, detector_path = (
            ROOT / record_ref, ROOT / source_ref, ROOT / detector_ref
        )
        record_bytes = record_path.read_bytes()
        require_hash(row["source_sha256"], source_path.read_bytes(), source_ref)
        require_hash(row["detres_sha256"], detector_path.read_bytes(), detector_ref)
        import json
        record = json.loads(record_bytes)
        if (record["project"] != row["project"] or record["method"] != row["method"]
                or int(record["seed"]) != int(row["seed"])
                or float(record["strength"]) != float(row["strength"])
                or record["run_id"] != row["run_id"]
                or record["status"] != row["record_status"]):
            raise ValueError(f"run record identity mismatch: {sample_key(row)}")
        matches = [item for item in record["file_scores"]
                   if item["source_sha256"] == row["source_sha256"]
                   and item["detres_sha256"] == row["detres_sha256"]
                   and float(item["oriented_score"]) == float(row["score"])]
        if len(matches) != 1:
            raise ValueError(f"run record score mismatch: {sample_key(row)}")
        complete = bool_text(row["generation_complete"])
        truncated = bool_text(row["source_truncated"])
        if complete != (record["status"] == "complete"):
            raise ValueError(f"generation status mismatch: {sample_key(row)}")
        result.append({
            "project": row["project"], "method": row["method"],
            "seed": int(row["seed"]), "strength": float(row["strength"]),
            "label": int(row["label"]), "score": row["score"],
            "source_kind": "run_record", "score_record_ref": record_ref,
            "score_record_sha256": sha256(record_bytes),
            "source_ref": source_ref, "source_sha256": row["source_sha256"],
            "detector_ref": detector_ref, "detector_sha256": row["detres_sha256"],
            "snapshot_source_ref": source_ref, "snapshot_detector_ref": detector_ref,
            "run_record_ref": record_ref, "generation_complete": str(complete),
            "source_truncated": str(truncated),
            "source_finish_reason": row["source_finish_reason"],
        })
    if sum(row["source_truncated"] == "True" for row in result) != 1:
        raise ValueError("expected exactly one scored truncated source")
    if sum(row["generation_complete"] == "True" for row in result) != 99:
        raise ValueError("expected 99 complete source generations")
    return result


def auc(negative: list[float], positive: list[float]) -> float:
    return sum((a > b) + 0.5 * (a == b) for a in positive for b in negative) / (
        len(negative) * len(positive)
    )


def fnr5(negative: list[float], positive: list[float]) -> tuple[float, float, float]:
    candidates = sorted(set(negative + positive))
    candidates.append(candidates[-1] + 1e-12)
    best_tpr, best_threshold, best_fpr = -1.0, math.nan, math.nan
    for threshold in candidates:
        fpr = sum(value >= threshold for value in negative) / len(negative)
        tpr = sum(value >= threshold for value in positive) / len(positive)
        if fpr <= 0.05 and tpr > best_tpr:
            best_tpr, best_threshold, best_fpr = tpr, threshold, fpr
    if best_tpr < 0:
        raise ValueError("FNR5 threshold selection failed")
    return 1.0 - best_tpr, best_threshold, best_fpr


def metric_rows(scores: list[dict[str, object]]) -> list[dict[str, object]]:
    archived = [row for row in read_csv(ARCHIVED_METRICS)
                if row["status"] == "complete_original_csv"]
    point = read_csv(POINT_METRICS)
    if len(archived) != 95 or len(point) != 5:
        raise ValueError("expected 95 archived and 5 point metric rows")
    scored: dict[tuple[str, str, float], list[float]] = defaultdict(list)
    for item in scores:
        scored[(str(item["project"]), str(item["method"]), float(item["strength"]))].append(
            float(item["score"])
        )
    result: list[dict[str, object]] = []
    for source_kind, rows in (("archive", archived), ("run_record", point)):
        for row in rows:
            key = row["project"], row["method"]
            scope = row["scope"]
            if scope not in {"0.5", "1.0", "2.0", "3.0", "pooled"}:
                raise ValueError(f"unexpected metric scope: {key}/{scope}")
            negative = scored[(*key, 0.0)]
            positive = ([score for strength in POSITIVE_STRENGTHS
                         for score in scored[(*key, strength)]]
                        if scope == "pooled" else scored[(*key, float(scope))])
            if len(negative) != 20 or len(positive) != (80 if scope == "pooled" else 20):
                raise ValueError(f"metric sample coverage mismatch: {key}/{scope}")
            measured_auc = auc(negative, positive)
            measured_fnr, measured_threshold, measured_fpr = fnr5(negative, positive)
            for name, observed, measured in (
                ("auroc", row["auroc"], measured_auc),
                ("historical_fnr5", row["historical_fnr5"], measured_fnr),
                ("historical_threshold", row["historical_threshold"], measured_threshold),
                ("historical_empirical_fpr", row["historical_empirical_fpr"], measured_fpr),
            ):
                if not math.isclose(float(observed), measured, rel_tol=0, abs_tol=1e-10):
                    raise ValueError(f"{name} differs from scores: {key}/{scope}")
            if int(row["n_negative"]) != 20 or int(row["n_positive"]) != len(positive):
                raise ValueError(f"metric count mismatch: {key}/{scope}")
            if source_kind == "run_record":
                truncated = sum(
                    item["source_truncated"] == "True"
                    for item in scores
                    if (item["project"], item["method"]) == key
                    and ((scope == "pooled" and float(item["strength"]) > 0)
                         or (scope != "pooled" and float(item["strength"]) == float(scope)))
                )
                if int(row["scored_truncated_positive"]) != truncated:
                    raise ValueError(f"truncated score count mismatch: {key}/{scope}")
            lower_key = ("negative_only_fnr5_ci_lower" if source_kind == "archive"
                         else "historical_fnr5_ci_lower")
            upper_key = ("negative_only_fnr5_ci_upper" if source_kind == "archive"
                         else "historical_fnr5_ci_upper")
            result.append({
                "project": key[0], "method": key[1], "scope": scope,
                "n_negative": 20, "n_positive": len(positive),
                "auroc": row["auroc"], "fnr5": row["historical_fnr5"],
                "threshold": row["historical_threshold"],
                "empirical_fpr": row["historical_empirical_fpr"],
                "auroc_ci_lower": row["auroc_ci_lower"],
                "auroc_ci_upper": row["auroc_ci_upper"],
                "fnr5_ci_lower": row[lower_key], "fnr5_ci_upper": row[upper_key],
                "bootstrap_replicates": int(row["bootstrap_replicates"]),
                "fnr5_ci_rule": ("negative_only_decision_equivalent"
                                 if source_kind == "archive" else "historical_candidates"),
                "scored_truncated_positive": ("" if source_kind == "archive"
                                             else row["scored_truncated_positive"]),
                "source_kind": source_kind,
            })
    return result


def main() -> None:
    snapshot_rows, snapshot_hashes = strength_snapshots()
    scores = archived_rows(snapshot_hashes) + point_rows()
    keys = [sample_key(row) for row in scores]
    if len(scores) != 2000 or len(set(keys)) != 2000:
        raise ValueError("expected 2,000 unique project-method-seed-strength scores")
    counts: dict[tuple[str, str], int] = defaultdict(int)
    for project, method, _, _ in keys:
        counts[(project, method)] += 1
    expected_groups = {(project, method) for project in PROJECTS for method in METHODS}
    if set(counts) != expected_groups or set(counts.values()) != {100}:
        raise ValueError("expected 20 fully scored project-method grids")
    scores.sort(key=lambda row: (PROJECTS.index(str(row["project"])),
                                 METHODS.index(str(row["method"])),
                                 int(row["seed"]), float(row["strength"])))
    metrics = metric_rows(scores)
    metric_keys = [(row["project"], row["method"], row["scope"]) for row in metrics]
    if len(metrics) != 100 or len(set(metric_keys)) != 100:
        raise ValueError("expected 100 unique AUROC metric rows")
    metrics.sort(key=lambda row: (PROJECTS.index(str(row["project"])),
                                  METHODS.index(str(row["method"])),
                                  ("0.5", "1.0", "2.0", "3.0", "pooled").index(str(row["scope"]))))
    write_csv(OUTPUT_SCORES, SCORE_COLUMNS, scores)
    write_csv(OUTPUT_METRICS, METRIC_COLUMNS, metrics)
    write_csv(OUTPUT_SNAPSHOT_MANIFEST,
              ("path", "sha256", "bytes", "zip_member"), snapshot_rows)
    print(f"AUROC ledgers: {len(scores)} sample scores, {len(metrics)} metric rows, "
          f"{len(expected_groups)} project-method groups, "
          f"{len(snapshot_rows)} verified strength-snapshot files")


if __name__ == "__main__":
    main()
