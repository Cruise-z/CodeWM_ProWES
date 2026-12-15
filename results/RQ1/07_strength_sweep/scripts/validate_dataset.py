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
from snapshot_archives import SnapshotStore, verify as verify_snapshot_archives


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


def code_snapshot_hash(repository, store):
    """Rebuild the campaign's source-file hash for a generated repository."""
    files = sorted(path for path in store.paths_under(repository)
                   if path.endswith(".py") and "DTResults" not in path[len(repository) + 1:].split("/"))
    if not files:
        return None
    digest = hashlib.sha256(b"codewm-source-snapshot-v1\0")
    for path in files:
        relative = path[len(repository) + 1:].encode("utf-8")
        digest.update(len(relative).to_bytes(8, byteorder="big"))
        digest.update(relative)
        digest.update(bytes.fromhex(hashlib.sha256(store.read_bytes(path)).hexdigest()))
    return digest.hexdigest()


def main():
    package_root = Path(__file__).resolve().parents[1]
    parser = argparse.ArgumentParser(description="Validate the released master watermark table.")
    parser.add_argument("--input", type=Path, default=package_root / "data" / "watermark_points.csv")
    parser.add_argument("--metadata", type=Path, default=package_root / "metadata.json")
    parser.add_argument("--manifest", type=Path, default=package_root / "per_strength_evidence" / "manifest.csv")
    parser.add_argument("--audit", type=Path, default=package_root / "audit" / "classification_audit.csv")
    parser.add_argument("--verify-log-sha256", action="store_true",
                        help="Also rehash archived execution logs (archive reads already verify the manifest)")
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

    archive_root = package_root / "per_strength_evidence"
    by_log = {entry["source_log"].removeprefix("project_level/"): entry for entry in manifest}
    if len(by_log) != len(manifest):
        errors.append("duplicate source log in point-log manifest")
    by_audit = {entry["evaluation_log"]: entry for entry in audit}
    if len(by_audit) != len(audit):
        errors.append("duplicate selected log in classification audit")
    with SnapshotStore(archive_root) as log_store:
        for line_number, row in enumerate(rows, start=2):
            entry = by_log.get(row["evaluation_log"])
            if entry is None:
                errors.append(f"point missing from log manifest at line {line_number}")
                continue
            for column in (*REQUIRED_COLUMNS[:9],):
                if entry.get(column) != row[column]:
                    errors.append(f"manifest {column} mismatch at CSV line {line_number}")
            expected = PurePosixPath(row["evaluation_log"]).with_name("evaluation.txt").as_posix()
            if entry["output_txt"] != expected:
                errors.append(f"archived log path mismatch at CSV line {line_number}")
                continue
            classified = by_audit.get(row["evaluation_log"])
            if classified is None or classified["category"] != row["log_category"]:
                errors.append(f"classification audit mismatch at CSV line {line_number}")
            elif json.loads(classified["evidence_json"])["log_sha256"] != entry["sha256"]:
                errors.append(f"classification audit hash mismatch at CSV line {line_number}")
            try:
                data = log_store.read_log_bytes(expected)
            except (OSError, ValueError, KeyError) as exc:
                errors.append(f"archived log missing or invalid at CSV line {line_number}: {exc}")
                continue
            if len(data) != int(entry["bytes"]):
                errors.append(f"archived log length differs at CSV line {line_number}")
            if args.verify_log_sha256 and hashlib.sha256(data).hexdigest() != entry["sha256"]:
                errors.append(f"archived log hash differs at CSV line {line_number}")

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
    archive_meta = metadata.get("snapshot_archives", {})
    archive_index = archive_root / "snapshot_archive_index.csv"
    if (archive_meta.get("index") != "per_strength_evidence/snapshot_archive_index.csv"
            or archive_meta.get("index_sha256") != sha256(archive_index)
            or archive_meta.get("archive_count") != 302
            or archive_meta.get("repository_file_count") != len(snapshot_rows) + metadata["baseline_snapshots"]["repository_file_count"]):
        errors.append("Snapshot archive index metadata differs")
    try:
        verify_snapshot_archives(archive_root, require_pruned=True)
    except (OSError, ValueError, KeyError) as exc:
        errors.append(f"Snapshot archive verification failed: {exc}")
    store = SnapshotStore(archive_root)

    state_meta = metadata["caro_python_strength_states"]
    if (metadata.get("positive_strengths_per_parameter_run") != 150
            or metadata.get("planned_positive_strength_states") != 150 * metadata["parameter_run_count"]
            or metadata.get("recorded_effective_response_points") != len(rows)
            or metadata.get("no_recorded_effective_response_points") != metadata["planned_positive_strength_states"] - len(rows)):
        errors.append("Fixed strength-grid accounting differs from metadata")
    if (state_meta.get("planned_positive_strength_states") != 3000
            or state_meta.get("effective_response_points") != state_meta["docker_tested_positive_points"]
            or state_meta.get("no_effective_response_points") != 3000 - state_meta["effective_response_points"]
            or state_meta["strength_grid"].get("positive_points_per_configuration") != 150):
        errors.append("Caro/Python fixed strength-grid accounting differs from metadata")
    with (package_root / state_meta["table"]).open(encoding="utf-8", newline="") as handle:
        states = list(csv.DictReader(handle))
    if len(states) != state_meta["all_strength_states"]:
        errors.append("Caro/Python strength-state count differs from metadata")
    state_keys = [(state["method_config"], state["strength"]) for state in states]
    if len(state_keys) != len(set(state_keys)):
        errors.append("Duplicate Caro/Python strength state")
    state_configs = Counter(state["method_config"] for state in states)
    if len(state_configs) != 20:
        errors.append("Caro/Python retained states do not cover 20 configurations")
    states_by_config = {}
    for state in states:
        strength = Decimal(state["strength"])
        if (strength < 0 or strength > MAX_STRENGTH or strength * 10 != (strength * 10).to_integral_value()
                or state["generation_complete"] != "True"):
            errors.append(f"Non-complete or off-grid retained state: {state['method_config']} {state['strength']}")
        states_by_config.setdefault(state["method_config"], []).append(state)
    for config, config_states in states_by_config.items():
        config_states.sort(key=lambda state: Decimal(state["strength"]))
        if Decimal(config_states[0]["strength"]) != 0:
            errors.append(f"Missing Caro/Python baseline: {config}")
    positive_states = [state for state in states if state["positive"] == "True"]
    if len(positive_states) != state_meta["positive_strength_states"]:
        errors.append("Caro/Python positive strength-state count differs from metadata")
    positive_counts = Counter(state["category"] for state in positive_states)
    if positive_counts != Counter(state_meta["attempt_category_counts"]):
        errors.append("Caro/Python attempt category counts differ from metadata")
    subtype_counts = Counter(state["be_subtype"] for state in positive_states if state["be_subtype"])
    if dict(subtype_counts) != state_meta["be_subtype_counts"]:
        errors.append("Caro/Python BE subtype counts differ from metadata")
    if positive_counts["BE"] != subtype_counts["docker_build_or_configuration"]:
        errors.append("Caro/Python BE count does not equal Docker BE subtype")
    baselines = [state for state in states if state["positive"] == "False"]
    if len(baselines) != 20 or any(
        state["category"] != "NotEvaluated" or state["tested"] != "False"
        or state["be_subtype"]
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
    if (len(caro_points) != state_meta["effective_response_points"]
            or len(caro_points) + state_meta["no_effective_response_points"] != state_meta["planned_positive_strength_states"]):
        errors.append("Caro/Python recorded response and strength-grid complement differ")
    if len(tested_logs) != len(set(tested_logs)) or set(tested_logs) != set(caro_points):
        errors.append("Caro/Python tested strength states do not match the point table")
    for state in tested_states:
        point = caro_points.get(state["evaluation_log"])
        if point and state["category"] != point["category"]:
            errors.append(f"Caro/Python strength-state outcome differs: {state['evaluation_log']}")
        if state["generation_complete"] != "True" or state["skipped"] != "False":
            errors.append(f"Invalid Docker-tested state: {state['method_config']} {state['strength']}")
        expected_subtype = "docker_build_or_configuration" if state["category"] == "BE" else ""
        if state["be_subtype"] != expected_subtype:
            errors.append(f"Invalid tested BE subtype: {state['method_config']} {state['strength']}")
        if state["evaluation_log"]:
            point_directory = state["evaluation_log"].split("/DTResults/", 1)[0]
            repository = point_directory + "/caro_game"
            if code_snapshot_hash(repository, store) != state["source_snapshot_hash"]:
                errors.append(f"Caro/Python generated-source hash differs: {state['method_config']} {state['strength']}")
    store.__exit__(None, None, None)

    skipped_states = [state for state in positive_states if state["category"] == "NotEvaluated"]
    if len(skipped_states) != state_meta["positive_skipped_or_unchanged_points"]:
        errors.append("Skipped/unchanged Caro/Python state count differs from metadata")
    for state in skipped_states:
        if (state["tested"] != "False" or state["skipped"] != "True"
                or state["generation_complete"] != "True" or state["be_subtype"]
                or state["evaluation_log"]):
            errors.append(f"Invalid skipped state: {state['method_config']} {state['strength']}")
        prior_states = [candidate for candidate in states_by_config[state["method_config"]]
                        if Decimal(candidate["strength"]) < Decimal(state["strength"])]
        previous = prior_states[-1] if prior_states else None
        if (previous is None or not state["source_snapshot_hash"]
                or state["source_snapshot_hash"] != previous["source_snapshot_hash"]):
            errors.append(f"Skipped Caro/Python source differs from preceding retained state: {state['method_config']} {state['strength']}")
    if any((package_root / "per_strength_evidence").rglob("generation_status.json")):
        errors.append("Unselected generation status file remains in complete-output evidence")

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
