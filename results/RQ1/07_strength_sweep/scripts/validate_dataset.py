#!/usr/bin/env python3
import argparse
import csv
import hashlib
import json
import math
import re
from collections import Counter
from decimal import Decimal
from pathlib import Path
from pathlib import PurePosixPath

from import_baseline_snapshots import expected_points as baseline_expected_points, verify_baselines


REQUIRED_COLUMNS = (
    "watermark_method",
    "project",
    "language",
    "seed_group",
    "method_config",
    "strength",
    "log_category",
    "category",
    "classification_source",
    "embedded",
    "evaluation_log",
)
OUTCOMES = {"Pass", "BE", "TE", "RE"}
VALID_CATEGORIES = OUTCOMES
VALID_SOURCES = {"direct_log"}
MAX_STRENGTH = Decimal("15.0")
RNG_SEED_RE = re.compile(r"(?:^|_)rngS=([^_]+)")
PROJECT_NAME_RE = re.compile(r"^(.+)_(?:codeip|ewd|stone|sweet|waterfall|wllm)_T=")
BATCH_LABELS = {
    "BE": "[Build Error]",
    "TE": "[Test Error]",
    "RE": "[Runtime Error]",
    "Pass": "[Pass]",
}


def sha256(path):
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def code_snapshot_hash(repository):
    """Rebuild the campaign's source-file hash for a generated repository."""
    files = sorted(
        path for path in repository.rglob("*.py")
        if path.is_file() and not path.is_symlink()
        and "DTResults" not in path.relative_to(repository).parts
    )
    if not files:
        return None
    digest = hashlib.sha256(b"codewm-source-snapshot-v1\0")
    for path in files:
        relative = path.relative_to(repository).as_posix().encode("utf-8")
        digest.update(len(relative).to_bytes(8, byteorder="big"))
        digest.update(relative)
        digest.update(bytes.fromhex(sha256(path)))
    return digest.hexdigest()


def main():
    package_root = Path(__file__).resolve().parents[1]
    parser = argparse.ArgumentParser(description="Validate the released master watermark table.")
    parser.add_argument("--input", type=Path, default=package_root / "data" / "watermark_points.csv")
    parser.add_argument("--metadata", type=Path, default=package_root / "metadata.json")
    parser.add_argument("--manifest", type=Path, default=package_root / "per_strength_evidence" / "manifest.csv")
    parser.add_argument("--audit", type=Path, default=package_root / "audit" / "classification_audit.csv")
    parser.add_argument("--verify-log-sha256", action="store_true",
                        help="Hash every standalone execution log (about 1.27 GB)")
    args = parser.parse_args()

    input_path = args.input.resolve()
    metadata = json.loads(args.metadata.resolve().read_text(encoding="utf-8"))
    with input_path.open(encoding="utf-8", newline="") as handle:
        reader = csv.DictReader(handle)
        columns = tuple(reader.fieldnames or ())
        rows = list(reader)

    errors = []
    if columns != REQUIRED_COLUMNS:
        errors.append(f"columns differ: {columns}")
    if len(rows) != metadata["row_count"]:
        errors.append(f"row count {len(rows)} != {metadata['row_count']}")
    if sha256(input_path) != metadata["master_table_sha256"]:
        errors.append("master table SHA-256 differs from metadata")

    with args.manifest.resolve().open(encoding="utf-8", newline="") as handle:
        manifest = list(csv.DictReader(handle))
    if len(manifest) != len(rows):
        errors.append(f"manifest row count {len(manifest)} != point row count {len(rows)}")
    if sha256(args.manifest.resolve()) != metadata["point_logs"]["manifest_sha256"]:
        errors.append("point-log manifest SHA-256 differs from metadata")
    with args.audit.resolve().open(encoding="utf-8", newline="") as handle:
        audit = list(csv.DictReader(handle))
    if len(audit) != len(rows):
        errors.append(f"classification audit row count {len(audit)} != point row count {len(rows)}")

    category_counts = Counter(row["category"] for row in rows)
    source_counts = Counter(row["classification_source"] for row in rows)
    if {**dict(category_counts), "Excluded": 0} != metadata["category_counts"]:
        errors.append(f"category counts differ: {dict(category_counts)}")
    if dict(source_counts) != metadata["classification_source_counts"]:
        errors.append(f"classification source counts differ: {dict(source_counts)}")
    if sorted({row["watermark_method"] for row in rows}) != metadata["watermark_methods"]:
        errors.append("watermark methods differ from metadata")
    if sorted({row["project"] for row in rows}) != metadata["projects"]:
        errors.append("projects differ from metadata")
    if sorted({row["language"] for row in rows}) != metadata["languages"]:
        errors.append("languages differ from metadata")

    seen = set()
    for line_number, row in enumerate(rows, start=2):
        key = (
            row["watermark_method"], row["project"], row["language"], row["seed_group"],
            row["method_config"], row["strength"],
        )
        if key in seen:
            errors.append(f"duplicate point at CSV line {line_number}: {key}")
        seen.add(key)
        if row["category"] not in VALID_CATEGORIES:
            errors.append(f"invalid category at CSV line {line_number}: {row['category']}")
        if row["log_category"] not in OUTCOMES:
            errors.append(f"invalid log category at CSV line {line_number}: {row['log_category']}")
        try:
            if not math.isfinite(float(row["strength"])):
                raise ValueError
        except ValueError:
            errors.append(f"invalid strength at CSV line {line_number}: {row['strength']}")
        if row["embedded"] != "yes":
            errors.append(f"non-embedded row at CSV line {line_number}")
        if not RNG_SEED_RE.search(row["method_config"]):
            errors.append(f"missing rngS in method_config at CSV line {line_number}")
        source = row["classification_source"]
        if row["category"] != row["log_category"]:
            errors.append(f"direct log/category mismatch at CSV line {line_number}")
        if source not in VALID_SOURCES:
            errors.append(f"invalid classification source at CSV line {line_number}: {source}")

    by_log = {entry["source_log"].removeprefix("project_level/"): entry for entry in manifest}
    if len(by_log) != len(manifest):
        errors.append("duplicate source log in standalone manifest")
    by_audit = {entry["evaluation_log"]: entry for entry in audit}
    if len(by_audit) != len(audit):
        errors.append("duplicate selected log in classification audit")
    for line_number, row in enumerate(rows, start=2):
        entry = by_log.get(row["evaluation_log"])
        if entry is None:
            errors.append(f"point missing from standalone manifest at line {line_number}")
            continue
        for column in (*REQUIRED_COLUMNS[:9],):
            if entry.get(column) != row[column]:
                errors.append(f"manifest {column} mismatch at CSV line {line_number}")
        expected = PurePosixPath(row["evaluation_log"]).with_name("evaluation.txt").as_posix()
        if entry["output_txt"] != expected:
            errors.append(f"standalone log path mismatch at CSV line {line_number}")
            continue
        classified = by_audit.get(row["evaluation_log"])
        if classified is None or classified["category"] != row["log_category"]:
            errors.append(f"classification audit mismatch at CSV line {line_number}")
        elif json.loads(classified["evidence_json"])["log_sha256"] != entry["sha256"]:
            errors.append(f"classification audit hash mismatch at CSV line {line_number}")
        path = package_root / "per_strength_evidence" / expected
        if not path.is_file():
            errors.append(f"standalone log missing at CSV line {line_number}")
        elif args.verify_log_sha256 and sha256(path) != entry["sha256"]:
            errors.append(f"standalone log hash differs at CSV line {line_number}")

    snapshot_meta = metadata["repository_snapshots"]
    snapshot_manifest_path = package_root / snapshot_meta["manifest"]
    if sha256(snapshot_manifest_path) != snapshot_meta["manifest_sha256"]:
        errors.append("Repository-snapshot manifest SHA-256 differs from metadata")
    with snapshot_manifest_path.open(encoding="utf-8", newline="") as handle:
        reader = csv.DictReader(handle)
        if tuple(reader.fieldnames or ()) != ("point_id", "repository_file", "sha256", "bytes"):
            errors.append("Repository-snapshot manifest columns differ")
        snapshot_rows = list(reader)
    if len(snapshot_rows) != snapshot_meta["repository_file_count"]:
        errors.append("Repository-snapshot file count differs from metadata")
    expected_snapshot_ids = {
        hashlib.sha256(row["evaluation_log"].split("/DTResults/", 1)[0].encode()).hexdigest()[:20]
        for row in rows
    }
    observed_snapshot_ids = {row["point_id"] for row in snapshot_rows}
    if (len(expected_snapshot_ids) != snapshot_meta["docker_point_count"]
            or observed_snapshot_ids != expected_snapshot_ids):
        errors.append("Repository-snapshot point coverage differs from Docker master")
    seen_snapshot_files = set()
    for snapshot in snapshot_rows:
        relative = PurePosixPath(snapshot["repository_file"])
        if (relative.is_absolute() or ".." in relative.parts
                or relative.as_posix() in seen_snapshot_files):
            errors.append(f"Unsafe or duplicate repository snapshot: {relative}")
            continue
        seen_snapshot_files.add(relative.as_posix())
        digest = snapshot["sha256"]
        if len(digest) != 64 or any(character not in "0123456789abcdef" for character in digest):
            errors.append(f"Invalid repository snapshot digest: {relative}")
        if not (package_root / snapshot_meta["directory"] / relative).is_file():
            errors.append(f"Repository snapshot file missing: {relative}")

    state_meta = metadata["caro_python_strength_states"]
    with (package_root / state_meta["table"]).open(encoding="utf-8", newline="") as handle:
        states = list(csv.DictReader(handle))
    if len(states) != state_meta["all_strength_states"]:
        errors.append("Caro/Python strength-state count differs from metadata")
    state_keys = [(state["method_config"], state["strength"]) for state in states]
    if len(state_keys) != len(set(state_keys)):
        errors.append("Duplicate Caro/Python strength state")
    states_by_strength = {
        (state["method_config"], Decimal(state["strength"])): state
        for state in states
    }
    state_configs = Counter(state["method_config"] for state in states)
    if len(state_configs) != 20 or set(state_configs.values()) != {151}:
        errors.append("Caro/Python state grid is not 20 configurations by 151 strengths")
    expected_grid = {Decimal(index) / 10 for index in range(151)}
    for config in state_configs:
        actual_grid = {Decimal(state["strength"]) for state in states if state["method_config"] == config}
        if actual_grid != expected_grid:
            errors.append(f"Caro/Python strength grid differs from 0.0–15.0: {config}")
    positive_states = [state for state in states if state["positive"] == "True"]
    if len(positive_states) != state_meta["positive_strength_states"]:
        errors.append("Caro/Python positive strength-state count differs from metadata")
    positive_counts = Counter(state["category"] for state in positive_states)
    if positive_counts != Counter(state_meta["attempt_category_counts"]):
        errors.append("Caro/Python attempt category counts differ from metadata")
    subtype_counts = Counter(state["be_subtype"] for state in positive_states if state["be_subtype"])
    if dict(subtype_counts) != state_meta["be_subtype_counts"]:
        errors.append("Caro/Python BE subtype counts differ from metadata")
    if positive_counts["BE"] != subtype_counts["generation_incomplete"] + subtype_counts["docker_build_or_configuration"]:
        errors.append("Caro/Python BE count does not equal its two subtypes")
    baselines = [state for state in states if state["positive"] == "False"]
    if len(baselines) != 20 or any(
        state["category"] != "NotEvaluated" or state["tested"] != "False"
        or state["generation_evidence_json"] or state["be_subtype"]
        for state in baselines
    ):
        errors.append("Caro/Python baseline state accounting differs")
    caro_points = {
        row["evaluation_log"]: row for row in rows
        if row["project"] == "caro" and row["language"] == "python"
    }
    if any(not Decimal("0") < Decimal(row["strength"]) <= MAX_STRENGTH
           for row in caro_points.values()):
        errors.append("Caro/Python point table contains a strength outside (0, 15.0]")
    tested_states = [
        state for state in states
        if state["positive"] == "True" and state["tested"] == "True"
    ]
    tested_logs = [state["evaluation_log"] for state in tested_states]
    if len(tested_states) != state_meta["docker_tested_positive_points"]:
        errors.append("Caro/Python tested strength-state count differs from metadata")
    if len(tested_logs) != len(set(tested_logs)) or set(tested_logs) != set(caro_points):
        errors.append("Caro/Python tested strength states do not match the point table")
    for state in tested_states:
        point = caro_points.get(state["evaluation_log"])
        if point and state["category"] != point["category"]:
            errors.append(f"Caro/Python strength-state outcome differs: {state['evaluation_log']}")
        if state["generation_complete"] != "True" or state["skipped"] != "False" or state["generation_evidence_json"]:
            errors.append(f"Invalid Docker-tested state: {state['method_config']} {state['strength']}")
        expected_subtype = "docker_build_or_configuration" if state["category"] == "BE" else ""
        if state["be_subtype"] != expected_subtype:
            errors.append(f"Invalid tested BE subtype: {state['method_config']} {state['strength']}")
        if state["evaluation_log"]:
            point_directory = state["evaluation_log"].split("/DTResults/", 1)[0]
            repository = package_root / "per_strength_evidence" / point_directory / "caro_game"
            if code_snapshot_hash(repository) != state["source_snapshot_hash"]:
                errors.append(f"Caro/Python generated-source hash differs: {state['method_config']} {state['strength']}")

    generation_states = [state for state in positive_states if state["be_subtype"] == "generation_incomplete"]
    skipped_states = [state for state in positive_states if state["category"] == "NotEvaluated"]
    if len(generation_states) != state_meta["generation_truncated_positive_points"]:
        errors.append("Generation-incomplete Caro/Python state count differs from metadata")
    if len(skipped_states) != state_meta["positive_skipped_or_unchanged_points"]:
        errors.append("Skipped/unchanged Caro/Python state count differs from metadata")
    for state in skipped_states:
        if (state["tested"] != "False" or state["skipped"] != "True"
                or state["generation_complete"] != "True" or state["be_subtype"]
                or state["generation_evidence_json"] or state["evaluation_log"]):
            errors.append(f"Invalid skipped state: {state['method_config']} {state['strength']}")
        previous = states_by_strength.get((
            state["method_config"], Decimal(state["strength"]) - Decimal("0.1")
        ))
        if (previous is None or not state["source_snapshot_hash"]
                or state["source_snapshot_hash"] != previous["source_snapshot_hash"]):
            errors.append(f"Skipped Caro/Python source differs from preceding strength: {state['method_config']} {state['strength']}")

    evidence_manifest_path = package_root / state_meta["generation_status_manifest"]
    if sha256(evidence_manifest_path) != state_meta["generation_status_manifest_sha256"]:
        errors.append("Generation-status manifest SHA-256 differs from metadata")
    with evidence_manifest_path.open(encoding="utf-8", newline="") as handle:
        evidence_manifest = list(csv.DictReader(handle))
    if len(evidence_manifest) != len(generation_states):
        errors.append("Generation-status manifest count differs from BE states")
    evidence_by_path = {entry["output_json"]: entry for entry in evidence_manifest}
    if len(evidence_by_path) != len(evidence_manifest):
        errors.append("Duplicate generation-status evidence path")
    if set(evidence_by_path) != {state["generation_evidence_json"] for state in generation_states}:
        errors.append("Generation-incomplete states do not match evidence manifest")
    actual_evidence_paths = {
        path.relative_to(package_root).as_posix()
        for path in (package_root / "per_strength_evidence").rglob("generation_status.json")
    }
    if actual_evidence_paths != set(evidence_by_path):
        errors.append("Packaged generation-status files do not match evidence manifest")
    for state in generation_states:
        label = f"{state['method_config']} {state['strength']}"
        if (state["category"] != "BE" or state["tested"] != "False"
                or state["skipped"] != "False" or state["generation_complete"] != "False"
                or state["runner_status"] != "generation_truncated"
                or state["evaluation_log"] or state["source_snapshot_hash"]):
            errors.append(f"Invalid generation-stage BE: {label}")
        relative = PurePosixPath(state["generation_evidence_json"])
        if relative.is_absolute() or ".." in relative.parts or not relative.parts:
            errors.append(f"Unsafe generation evidence path: {label}")
            continue
        entry = evidence_by_path.get(relative.as_posix())
        path = package_root / relative
        if entry is None or not path.is_file():
            errors.append(f"Missing generation evidence: {label}")
            continue
        if sha256(path) != entry["sha256"] or path.stat().st_size != int(entry["bytes"]):
            errors.append(f"Generation evidence hash or length differs: {label}")
            continue
        status = json.loads(path.read_text(encoding="utf-8"))
        report = status["generation_report"]
        seed = RNG_SEED_RE.search(state["method_config"])
        if (status["processor"] != state["method"] or status["wmS"] != state["strength"]
                or seed is None or str(status["rng_seed"]) != seed.group(1)
                or report["request_succeeded"] is not True
                or report["generation_complete"] is not False
                or report["aborted_on_truncation"] is not True
                or not any(file.get("truncated") is True for file in report["files"])):
            errors.append(f"Generation status disagrees with state: {label}")

    grouped = {}
    for row in rows:
        key = (row["project"], row["language"], row["method_config"])
        grouped.setdefault(key, Counter())[row["category"]] += 1
    batch_meta = metadata["batch_summary_records"]
    batch_paths = list((package_root / "data").rglob("*batch_summary_rngS=*.json"))
    if len(batch_paths) != batch_meta["count"] or len(grouped) != batch_meta["count"]:
        errors.append("Batch-summary count differs from classified parameter runs")
    batch_keys = set()
    for path in batch_paths:
        relative = path.relative_to(package_root / "data")
        if len(relative.parts) != 4:
            errors.append(f"Unexpected batch-summary path: {relative}")
            continue
        project, language, config = relative.parts[:3]
        key = (project, language, config)
        if key in batch_keys or key not in grouped:
            errors.append(f"Duplicated or unknown batch-summary group: {relative}")
            continue
        batch_keys.add(key)
        payload = json.loads(path.read_text(encoding="utf-8"))
        project_name = PROJECT_NAME_RE.match(config)
        seed = RNG_SEED_RE.search(config)
        if (project_name is None or seed is None or payload.get("project_name") != project_name.group(1)
                or str(payload.get("rng_seed")) != seed.group(1) or payload.get("language") != language
                or path.name != f"{project_name.group(1)}_batch_summary_rngS={seed.group(1)}.json"):
            errors.append(f"Batch-summary identity differs from point group: {relative}")
        expected_counts = {label: grouped[key][category] for category, label in BATCH_LABELS.items()}
        if payload.get("counts") != expected_counts:
            errors.append(f"Batch-summary outcomes differ from point logs: {relative}")
        if (payload.get("source") != batch_meta["source"]
                or payload.get("master_table_sha256") != metadata["master_table_sha256"]):
            errors.append(f"Batch-summary provenance differs from master: {relative}")
    if batch_keys != set(grouped):
        errors.append("Some classified parameter runs have no batch summary")

    baseline_meta = metadata["baseline_snapshots"]
    baseline_index_path = package_root / baseline_meta["index"]
    baseline_manifest_path = package_root / baseline_meta["manifest"]
    if sha256(baseline_index_path) != baseline_meta["index_sha256"]:
        errors.append("Strength-0.0 index SHA-256 differs from metadata")
    if sha256(baseline_manifest_path) != baseline_meta["manifest_sha256"]:
        errors.append("Strength-0.0 file manifest SHA-256 differs from metadata")
    with baseline_index_path.open(encoding="utf-8", newline="") as handle:
        baseline_index = list(csv.DictReader(handle))
    with baseline_manifest_path.open(encoding="utf-8", newline="") as handle:
        baseline_files = list(csv.DictReader(handle))
    if (len(baseline_index) != baseline_meta["parameter_run_count"]
            or len(baseline_index) != len(grouped)):
        errors.append("Strength-0.0 repository count differs from parameter runs")
    if len(baseline_files) != baseline_meta["repository_file_count"]:
        errors.append("Strength-0.0 file count differs from metadata")
    try:
        verify_baselines(baseline_expected_points(), None)
    except (OSError, ValueError, KeyError) as exc:
        errors.append(f"Strength-0.0 repository verification failed: {exc}")

    evaluated = sum(category_counts[category] for category in OUTCOMES)
    if evaluated != metadata["evaluated_row_count"]:
        errors.append(f"evaluated row count {evaluated} != {metadata['evaluated_row_count']}")
    if metadata["excluded_row_count"] != 0 or evaluated != len(rows):
        errors.append("The analysis must include every classified Docker log")
    if errors:
        print("Dataset validation failed:")
        for error in errors[:50]:
            print(f"- {error}")
        if len(errors) > 50:
            print(f"- ... and {len(errors) - 50} more")
        raise SystemExit(1)
    print(
        f"Validation passed: {len(rows)} rows, {evaluated} evaluated outcomes, "
        "all classified Docker logs included."
    )


if __name__ == "__main__":
    main()
