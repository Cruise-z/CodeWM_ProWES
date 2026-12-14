#!/usr/bin/env python3
"""Recompute small-Java applicability tables from published point evidence.

The unit of observation is a complete generated repository whose Java source
changed from the previous complete generation in the same configuration. Each
configuration uses the fixed 0.1–15.0 strength grid (150 states). Uncertain
Docker outcomes remain visible as ``unclassified``.
"""

from __future__ import annotations

import argparse
import ast
import csv
import hashlib
import json
import math
import re
import tempfile
from collections import Counter, defaultdict
from decimal import Decimal, InvalidOperation
from pathlib import Path
from typing import Any

from evidence_archives import extract_archives


OUTCOMES = ("Pass", "BE", "TE", "RE", "unclassified")
STAGES = ("protocol", "compile", "test", "package", "runtime")
REQUIRED_SOURCE = ("pom.xml", "src/main/java/Main.java", "src/test/java/MainTest.java")
POINT_NAME = re.compile(r"^(?P<task>.+)_(?P<strength>\d+\.\d+)$")
SEED_NAME = re.compile(r"(?:^|_)rngS=(?P<seed>\d+)(?:_|$)")
GRID_SIZE = 150
GRID_STEP = Decimal("0.1")


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def canonical(value: Any) -> bytes:
    return (json.dumps(value, sort_keys=True, separators=(",", ":"),
                       ensure_ascii=False) + "\n").encode("utf-8")


def source_hash(repository: Path) -> str:
    entries = []
    for source in sorted(repository.rglob("*.java")):
        if source.is_symlink() or not source.is_file():
            raise ValueError(f"Missing or linked Java source: {source}")
        entries.append({"path": source.relative_to(repository).as_posix(),
                        "bytes": source.stat().st_size, "sha256": sha256(source)})
    if not entries:
        raise ValueError(f"No Java source in {repository}")
    actual_source = {entry["path"] for entry in entries}
    if actual_source != set(REQUIRED_SOURCE[1:]):
        raise ValueError(f"Java source files violate the three-file protocol: {repository}")
    return hashlib.sha256(canonical(entries)).hexdigest()


def repository_tree_hash(repository: Path) -> str:
    entries = []
    for name in sorted(REQUIRED_SOURCE):
        path = relative_file(repository, name)
        entries.append({"path": name, "bytes": path.stat().st_size,
                        "sha256": sha256(path)})
    return hashlib.sha256(canonical(entries)).hexdigest()


def read_json(path: Path) -> dict[str, Any]:
    if path.is_symlink() or not path.is_file():
        raise ValueError(f"Missing or linked JSON file: {path}")
    value = json.loads(path.read_text(encoding="utf-8"))
    if not isinstance(value, dict):
        raise ValueError(f"Expected a JSON object: {path}")
    return value


def relative_file(root: Path, name: str) -> Path:
    relative = Path(name)
    if relative.is_absolute() or ".." in relative.parts or not relative.parts:
        raise ValueError(f"Unsafe manifest path: {name}")
    path = root / relative
    if path.is_symlink() or not path.is_file():
        raise ValueError(f"Missing or linked manifest member: {path}")
    return path


def verify_manifest(point: Path, manifest: dict[str, Any], repository: Path) -> None:
    expected = manifest.get("files_sha256")
    if not isinstance(expected, dict) or not expected:
        raise ValueError(f"Missing files_sha256 in {point / 'manifest.json'}")
    observed: set[str] = set()
    for name, expected_hash in expected.items():
        if not isinstance(name, str) or not re.fullmatch(r"[0-9a-f]{64}", str(expected_hash)):
            raise ValueError(f"Invalid manifest entry in {point}: {name}")
        file = relative_file(point, name)
        if sha256(file) != expected_hash:
            raise ValueError(f"SHA-256 mismatch: {file}")
        observed.add(name)
    actual = {file.relative_to(point).as_posix() for file in point.rglob("*")
              if file.is_file() and not file.is_symlink()
              and file.name != "manifest.json"}
    if actual != observed:
        missing, extra = sorted(actual - observed), sorted(observed - actual)
        raise ValueError(f"Manifest coverage mismatch at {point}: unlisted={missing[:5]}, absent={extra[:5]}")
    source_digest = manifest.get("source_tree_sha256")
    if not isinstance(source_digest, str) or source_digest != source_hash(repository):
        raise ValueError(f"Java source hash mismatch: {point}")
    if manifest.get("repository_tree_sha256") != repository_tree_hash(repository):
        raise ValueError(f"Repository three-file hash mismatch: {point}")


def verify_baseline(baseline: Path, repository: Path) -> None:
    manifest = read_json(baseline / "baseline_manifest.json")
    files = manifest.get("files_sha256")
    if not isinstance(files, dict) or not files:
        raise ValueError(f"Missing baseline file hashes: {baseline}")
    actual_files = {path.relative_to(repository).as_posix()
                    for path in repository.rglob("*") if path.is_file()}
    if actual_files != set(REQUIRED_SOURCE):
        raise ValueError(f"Baseline violates the three-file protocol: {baseline}")
    for name in REQUIRED_SOURCE:
        path = relative_file(repository, name)
        expected = files.get(f"{repository.name}/{name}", files.get(name))
        if expected != sha256(path):
            raise ValueError(f"Baseline file hash mismatch: {path}")
    expected_source = manifest.get("source_tree_sha256")
    if expected_source != source_hash(repository):
        raise ValueError(f"Baseline source hash mismatch: {baseline}")
    if manifest.get("repository_tree_sha256") != repository_tree_hash(repository):
        raise ValueError(f"Baseline repository hash mismatch: {baseline}")


def verify_generation(point: Path, repository: Path) -> tuple[str, str] | None:
    path = point / "generation_evidence.json"
    if not path.exists():
        return None
    record = read_json(path)
    if (record.get("status") != "complete"
            or record.get("generation_complete") is not True
            or record.get("three_file_protocol") is not True):
        raise ValueError(f"Incomplete generation evidence: {path}")
    files = record.get("files")
    if not isinstance(files, list) or len(files) != len(REQUIRED_SOURCE):
        raise ValueError(f"Invalid generation file inventory: {path}")
    listed: set[str] = set()
    for item in files:
        if not isinstance(item, dict) or not isinstance(item.get("relative_path"), str):
            raise ValueError(f"Invalid generation file record: {path}")
        name = item["relative_path"]
        source = relative_file(repository, name)
        if name in listed:
            raise ValueError(f"Duplicate generated file: {path}: {name}")
        listed.add(name)
        before, after = item.get("generated_source_sha256"), item.get("source_sha256")
        if (item.get("saved") is not True or item.get("truncated") is not False
                or item.get("finish_reason") != "stop"
                or not isinstance(before, str) or not re.fullmatch(r"[0-9a-f]{64}", before)
                or after != sha256(source)):
            raise ValueError(f"Generation/file evidence mismatch: {path}: {name}")
        if before != after and not record.get("postprocessing_rule"):
            raise ValueError(f"Generated file lacks postprocessing record: {path}: {name}")
    if listed != set(REQUIRED_SOURCE):
        raise ValueError(f"Generation file set violates three-file protocol: {path}")
    model = record.get("model")
    if not isinstance(model, dict) or model.get("id") != "Qwen2.5-Coder-32B-Instruct":
        raise ValueError(f"Unexpected generation model identity: {path}")
    for key in ("config_sha256", "index_sha256"):
        value = model.get(key)
        if not isinstance(value, str) or not re.fullmatch(r"[0-9a-f]{64}", value):
            raise ValueError(f"Missing model digest: {path}: {key}")
    return model["config_sha256"], model["index_sha256"]


def verify_codeip_recovery(point: Path, repository: Path) -> None:
    """Independently recover random-message values from each detector sidecar."""
    record = read_json(point / "score_record.json")
    if (record.get("schema_version") != 1 or record.get("method") != "codeip"
            or record.get("mode") != "random"
            or record.get("score_type") != "message_recovery"
            or record.get("score_source") != "released_detect_last_sidecar"
            or record.get("z_score_available") is not False
            or record.get("project_mean") is not None
            or record.get("project_max") is not None):
        raise ValueError(f"Invalid CodeIP random-mode score schema: {point}")
    files = record.get("file_scores")
    if not isinstance(files, list) or len(files) != len(REQUIRED_SOURCE):
        raise ValueError(f"Missing CodeIP per-file recovery records: {point}")
    by_path = {item.get("relative_path"): item for item in files if isinstance(item, dict)}
    if len(by_path) != len(files) or set(by_path) != set(REQUIRED_SOURCE):
        raise ValueError(f"CodeIP recovery file set mismatch: {point}")
    sidecars = {"pom.xml": "pom_wm_detRes.txt",
                "src/main/java/Main.java": "Main_wm_detRes.txt",
                "src/test/java/MainTest.java": "MainTest_wm_detRes.txt"}
    statuses = []
    for relative, sidecar_name in sidecars.items():
        row = by_path[relative]
        sidecar = relative_file(repository, sidecar_name)
        source = relative_file(repository, relative)
        if row.get("source_sha256") != sha256(source) or row.get("detres_sha256") != sha256(sidecar):
            raise ValueError(f"CodeIP source or detector sidecar SHA mismatch: {point}: {relative}")
        try:
            literal = ast.literal_eval(sidecar.read_text(encoding="utf-8"))
        except (SyntaxError, ValueError, UnicodeError) as exc:
            raise ValueError(f"Unparseable CodeIP detector sidecar: {sidecar}") from exc
        if not isinstance(literal, dict) or set(literal) != {"CodeipLogitsProcessor[0]"}:
            raise ValueError(f"Unexpected CodeIP detector envelope: {sidecar}")
        payload = literal["CodeipLogitsProcessor[0]"]
        if not isinstance(payload, dict):
            raise ValueError(f"Unexpected CodeIP detector payload: {sidecar}")
        if set(payload) == {"error"}:
            if (not isinstance(payload["error"], str)
                    or not payload["error"].startswith("detection_failed: OutOfMemoryError:")
                    or row.get("status") != "detector_error"
                    or row.get("error_type") != "OutOfMemoryError"
                    or any(row.get(name) is not None for name in
                           ("bit_accuracy", "exact_match", "available_message_num"))):
                raise ValueError(f"CodeIP detector error mismatch: {sidecar}")
        elif (set(payload) == {"mode", "available_message_num", "bit_accuracy", "exact_match"}
              and payload["mode"] == "random"):
            if (type(payload["available_message_num"]) is not int
                    or payload["available_message_num"] < 0
                    or type(payload["bit_accuracy"]) not in {int, float}
                    or not math.isfinite(payload["bit_accuracy"])
                    or not 0 <= payload["bit_accuracy"] <= 1
                    or type(payload["exact_match"]) is not bool
                    or type(row.get("available_message_num")) is not int
                    or type(row.get("bit_accuracy")) not in {int, float}
                    or type(row.get("exact_match")) is not bool
                    or row.get("status") != "decoded" or row.get("error_type") is not None
                    or row.get("bit_accuracy") != payload["bit_accuracy"]
                    or row.get("exact_match") != payload["exact_match"]
                    or row.get("available_message_num") != payload["available_message_num"]):
                raise ValueError(f"CodeIP decoded recovery mismatch: {sidecar}")
        else:
            raise ValueError(f"Unexpected CodeIP random-mode fields: {sidecar}")
        statuses.append(row["status"])
    if (record.get("status") != ("recovery_complete" if all(s == "decoded" for s in statuses)
                                 else "recovery_partial")
            or {path.name for path in repository.glob("*_wm_detRes.txt")} != set(sidecars.values())):
        raise ValueError(f"CodeIP detector status or sidecar inventory mismatch: {point}")
    digest = hashlib.sha256()
    for relative in sorted(REQUIRED_SOURCE[1:]):
        digest.update(relative.encode("utf-8"))
        digest.update(b"\0")
        digest.update(bytes.fromhex(sha256(relative_file(repository, relative))))
        digest.update(b"\0")
    if record.get("score_tree_sha256") != digest.hexdigest():
        raise ValueError(f"CodeIP Java-score tree hash mismatch: {point}")


def log_text(point: Path, stage: str) -> str:
    path = point / "stage_logs" / f"{stage}.log"
    if path.is_symlink() or not path.is_file():
        return ""
    return path.read_text(encoding="utf-8", errors="replace")


def classify_phase(phase: dict[str, Any], point: Path) -> tuple[str, str | None]:
    """Classify complete phase sequences using stage and failure evidence."""
    if phase.get("schema_version") != 1 or phase.get("protocol") != "java_three_file_staged_v1":
        return "unclassified", None
    stages = phase.get("stages")
    if not isinstance(stages, dict) or set(stages) != set(STAGES):
        return "unclassified", None
    terminal = phase.get("terminal_stage")
    if terminal not in STAGES:
        return "unclassified", None
    ordered = [stages[name] for name in STAGES]
    if any(not isinstance(value, dict) for value in ordered):
        return "unclassified", terminal
    statuses = [stage.get("status") for stage in ordered]
    codes = [stage.get("exit_code") for stage in ordered]
    if any(status not in {"pending", "running", "pass", "fail", "timeout"}
           for status in statuses):
        return "unclassified", terminal
    overall = phase.get("overall_exit_code")
    if type(overall) is not int:
        return "unclassified", terminal
    for name, stage in zip(STAGES, ordered):
        if stage.get("status") in {"pass", "fail", "timeout"}:
            if (type(stage.get("exit_code")) is not int
                    or not all(isinstance(stage.get(field), str) and stage[field]
                               for field in ("command", "started_utc", "finished_utc"))
                    or not (point / "stage_logs" / f"{name}.log").is_file()):
                return "unclassified", terminal
        elif stage.get("exit_code") is not None:
            return "unclassified", terminal
    if terminal == "runtime" and statuses[-1] in {"pass", "fail", "timeout"}:
        runtime = stages["runtime"]
        runtime_status_path = point / "runtime" / "java_status.json"
        if runtime.get("runtime_status_integrity") != "matching" or not runtime_status_path.is_file():
            return "unclassified", terminal
        runtime_status = read_json(runtime_status_path)
        if (runtime_status.get("phase") != "runtime_check"
                or runtime_status.get("evaluator_exit_code") != runtime.get("evaluator_exit_code")
                or runtime_status.get("process_exit_code") != runtime.get("process_exit_code")
                or runtime_status.get("reason") != runtime.get("runtime_reason")):
            return "unclassified", terminal
        if (runtime["status"] == "pass") != (runtime_status.get("status") == "success"):
            return "unclassified", terminal
        if runtime["status"] != "pass" and runtime_status.get("status") != "runtime_error":
            return "unclassified", terminal
    if (all(status == "pass" for status in statuses) and terminal == "runtime"
            and all(code == 0 for code in codes) and overall == 0
            and phase.get("error_kind") in (None, "none")):
        return "Pass", terminal
    failures = [index for index, status in enumerate(statuses)
                if status in {"fail", "timeout"}]
    if len(failures) != 1:
        return "unclassified", terminal
    index = failures[0]
    if (STAGES[index] != terminal or overall == 0
            or any(status != "pass" or code != 0
                   for status, code in zip(statuses[:index], codes[:index]))
            or any(status != "pending" or code is not None
                   for status, code in zip(statuses[index + 1:], codes[index + 1:]))
            or type(codes[index]) is not int or codes[index] == 0):
        return "unclassified", terminal
    if terminal == "test" and statuses[index] == "timeout":
        return "TE", terminal
    terminal_log = log_text(point, terminal)
    if (terminal == "test"
            and "Error occurred in starting fork" in terminal_log
            and "The forked VM terminated without properly saying goodbye" in terminal_log
            and "--add-modules" in terminal_log
            and "Tests run:" not in terminal_log):
        return "BE", terminal
    if (terminal == "compile"
            and "Could not resolve dependencies" in terminal_log
            and "Could not transfer artifact" in terminal_log):
        return "BE", terminal
    if any(marker in terminal_log for marker in (
            "Remote host terminated the handshake", "SSL peer shut down incorrectly",
            "Could not transfer artifact", "Connection timed out", "UnknownHostException")):
        return "unclassified", terminal
    if any(marker in terminal_log for marker in (
            "Some problems were encountered while processing the POMs",
            "Unable to parse configuration of mojo", "invalid flag: --encoding",
            "java.lang.ClassNotFoundException: org.apache.maven.plugin.surefire.log.api.ConsoleLogger",
            "for parallel='all'",
            "Could not resolve dependencies", "DependencyResolutionException",
            "PluginResolutionException", "Non-resolvable parent POM",
            "Could not find goal", "MojoNotFoundException",
            "Could not find artifact", "was not found in https://repo.maven.apache.org/maven2")):
        return "BE", terminal
    if terminal == "test" and any(marker in terminal_log for marker in (
            "surefire-reports", "maven-surefire-plugin", "There are test failures",
            "Tests run:", "Failures:", "Errors:")):
        return "TE", terminal
    if phase.get("error_kind") == "program":
        return {"protocol": "BE", "compile": "BE", "test": "TE",
                "package": "BE", "runtime": "RE"}[terminal], terminal
    return "unclassified", terminal


def accepted_outcome(point: Path, phase: dict[str, Any], classification: dict[str, Any]) -> tuple[str, str]:
    published = classification.get("outcome")
    if published not in OUTCOMES:
        raise ValueError(f"Unknown outcome in {point / 'classification.json'}: {published}")
    derived, terminal = classify_phase(phase, point)
    if classification.get("terminal_stage") != terminal:
        raise ValueError(f"Terminal stage mismatch: {point}")
    if published != derived:
        raise ValueError(f"Classification disagrees with staged evidence: {point}: {published} vs {derived}")
    reason = classification.get("reason")
    if not isinstance(reason, str) or not reason:
        raise ValueError(f"Missing classification reason: {point}")
    if not isinstance(classification.get("job_id"), str) or not re.fullmatch(
            r"[0-9a-f]{64}", classification["job_id"]):
        raise ValueError(f"Missing job ID: {point}")
    return published, reason


def point_rows(package: Path, evidence: Path, *, verify: bool) -> tuple[list[dict[str, Any]], list[dict[str, str]]]:
    if not evidence.is_dir():
        raise ValueError(f"Evidence directory missing: {evidence}")
    qualified: dict[str, dict[str, Any]] = {}
    if verify:
        architecture_index = read_json(package / "final_architectures" / "INDEX.json")
        architecture_projects = architecture_index.get("projects")
        if (architecture_index.get("schema_version") != 1
                or not isinstance(architecture_projects, list)
                or architecture_index.get("project_count") != len(architecture_projects)):
            raise ValueError("Invalid selected-architecture index")
        qualified = {item.get("project"): item for item in architecture_projects
                     if isinstance(item, dict)}
        if len(qualified) != len(architecture_projects):
            raise ValueError("Duplicate project in selected-architecture index")
    rows: list[dict[str, Any]] = []
    inventory: list[dict[str, str]] = []
    generation_models: set[tuple[str, str]] = set()
    generation_record_count = 0
    for config_file in sorted(evidence.rglob("batch_config.json")):
        batch = config_file.parent
        configuration = read_json(config_file)
        method_config = configuration.get("method")
        method = method_config.get("name") if isinstance(method_config, dict) else None
        if not isinstance(method, str) or not method:
            raise ValueError(f"Missing method name: {config_file}")
        batch_manifest = read_json(batch / "batch_manifest.json")
        project = batch_manifest.get("project")
        if not isinstance(project, str) or not project:
            raise ValueError(f"Missing project: {batch / 'batch_manifest.json'}")
        seed_match = SEED_NAME.search(batch.name)
        if not seed_match:
            raise ValueError(f"Missing RNG seed in batch path: {batch}")
        seed = seed_match.group("seed")
        if batch_manifest.get("batch") != batch.name:
            raise ValueError(f"Batch manifest identity mismatch: {batch}")
        inventory.append({"project": project, "method": method,
                          "method_config": batch.name, "rng_seed": seed})
        baseline_dirs = [directory for directory in batch.iterdir()
                         if directory.is_dir() and directory.name.endswith("_0.0")]
        if len(baseline_dirs) != 1:
            raise ValueError(f"Expected one baseline directory: {batch}")
        baseline = baseline_dirs[0]
        task = baseline.name[:-4]
        baseline_repo = baseline / task
        if verify:
            verify_baseline(baseline, baseline_repo)
            baseline_manifest = read_json(baseline / "baseline_manifest.json")
            selected = qualified.get(project)
            if batch_manifest.get("baseline") != baseline_manifest:
                raise ValueError(f"Batch baseline index mismatch: {batch}")
            if (not isinstance(selected, dict)
                    or selected.get("qualification_outcome") != "Pass"
                    or str(selected.get("seed")) != seed
                    or selected.get("qualified_source_tree_sha256") != baseline_manifest.get("source_tree_sha256")):
                raise ValueError(f"Batch baseline differs from selected qualified architecture: {batch}")
        previous_source_hash = read_json(baseline / "baseline_manifest.json")["source_tree_sha256"]
        indexed = batch_manifest.get("points")
        if not isinstance(indexed, list):
            raise ValueError(f"Missing batch point index: {batch}")
        by_name = {item.get("directory"): item for item in indexed if isinstance(item, dict)}
        if len(by_name) != len(indexed):
            raise ValueError(f"Duplicate or invalid batch point index: {batch}")
        seen_strengths: set[Decimal] = set()
        candidate_points = [path for path in batch.iterdir() if path.is_dir() and path != baseline]
        for point in sorted(candidate_points, key=lambda path: Decimal(
                POINT_NAME.fullmatch(path.name).group("strength"))
                if POINT_NAME.fullmatch(path.name) else Decimal("-1")):
            match = POINT_NAME.fullmatch(point.name)
            if not match or match.group("task") != task:
                raise ValueError(f"Unexpected strength directory: {point}")
            try:
                strength = Decimal(match.group("strength"))
            except InvalidOperation as exc:
                raise ValueError(f"Bad strength: {point}") from exc
            if (not strength.is_finite() or strength < GRID_STEP
                    or strength > GRID_STEP * GRID_SIZE or strength % GRID_STEP):
                raise ValueError(f"Strength outside fixed grid: {point}")
            if strength in seen_strengths:
                raise ValueError(f"Duplicate strength in {batch}: {strength}")
            seen_strengths.add(strength)
            repository = point / task
            for name in REQUIRED_SOURCE:
                relative_file(repository, name)
            manifest = read_json(point / "manifest.json")
            if verify:
                verify_manifest(point, manifest, repository)
                if manifest.get("source_tree_sha256") == previous_source_hash:
                    raise ValueError(f"Published point has no effective Java-source change: {point}")
                model_digests = verify_generation(point, repository)
                if model_digests is not None:
                    generation_models.add(model_digests)
                    generation_record_count += 1
                    generated = read_json(point / "generation_evidence.json")
                    if (generated.get("project") != project
                            or generated.get("method") != method
                            or str(generated.get("seed")) != seed
                            or Decimal(str(generated.get("strength"))) != strength
                            or generated.get("source_tree_sha256") != manifest.get("source_tree_sha256")):
                        raise ValueError(f"Generation metadata differs from published point: {point}")
                if method == "codeip":
                    verify_codeip_recovery(point, repository)
            previous_source_hash = manifest.get("source_tree_sha256")
            phase = read_json(point / "phase_status.json")
            classification = read_json(point / "classification.json")
            outcome, reason = accepted_outcome(point, phase, classification)
            indexed_point = by_name.get(point.name)
            if not isinstance(indexed_point, dict):
                raise ValueError(f"Point absent from batch index: {point}")
            if verify and (manifest.get("project") != project
                           or manifest.get("method") != method
                           or str(manifest.get("seed")) != seed
                           or Decimal(str(manifest.get("strength"))) != strength
                           or manifest.get("classification") != classification
                           or manifest.get("repository_tree_sha256") != classification["job_id"]
                           or indexed_point.get("source_tree_sha256") != manifest.get("source_tree_sha256")
                           or indexed_point.get("job_id") != classification["job_id"]
                           or indexed_point.get("outcome") != outcome):
                raise ValueError(f"Point index or metadata mismatch: {point}")
            rows.append({
                "project": project, "method": method, "method_config": batch.name,
                "rng_seed": seed, "strength": str(strength),
                "source_tree_sha256": manifest.get("source_tree_sha256", ""),
                "job_id": classification["job_id"], "outcome": outcome,
                "terminal_stage": classification.get("terminal_stage") or "",
                "reason": reason,
                "point_path": point.relative_to(evidence).as_posix(),
            })
        if {f"{task}_{strength}" for strength in seen_strengths} != set(by_name):
            raise ValueError(f"Batch point index coverage mismatch: {batch}")
    if not inventory:
        raise ValueError(f"No batch evidence under {evidence}")
    if len({tuple(item.values()) for item in inventory}) != len(inventory):
        raise ValueError("Duplicate batch identity in evidence tree")
    if verify:
        if {item["project"] for item in inventory} != set(qualified):
            raise ValueError("Selected-architecture and sweep project sets differ")
        if (generation_record_count not in {0, len(rows)}
                or len(generation_models) > 1):
            raise ValueError("Generation evidence coverage or model digests differ across points")
        manifest = read_json(evidence / "MANIFEST.json")
        expected_batches = {str(item) for item in manifest.get("batches", [])}
        actual_batches = {config.parent.relative_to(evidence).as_posix()
                          for config in evidence.rglob("batch_config.json")}
        if (expected_batches != actual_batches or manifest.get("batch_count") != len(inventory)
                or manifest.get("positive_point_count") != len(rows)):
            raise ValueError("Top-level evidence manifest coverage mismatch")
    return rows, inventory


def rate(numerator: int, denominator: int) -> str:
    return f"{numerator / denominator:.8f}" if denominator else ""


def mean_decimal(values: list[Decimal]) -> str:
    return f"{sum(values) / Decimal(len(values)):.8f}" if values else ""


def summarize(rows: list[dict[str, Any]], inventory: list[dict[str, str]], *,
              group: str) -> list[dict[str, Any]]:
    groups: dict[tuple[str, ...], list[dict[str, Any]]] = defaultdict(list)
    group_batches: dict[tuple[str, ...], set[tuple[str, str, str]]] = defaultdict(set)
    for batch in inventory:
        key = ((batch["project"], batch["method"], batch["method_config"], batch["rng_seed"])
               if group == "batch" else (batch["method"],))
        group_batches[key].add((batch["project"], batch["method_config"], batch["rng_seed"]))
        groups[key] = []
    for row in rows:
        key = ((row["project"], row["method"], row["method_config"], row["rng_seed"])
               if group == "batch" else (row["method"],))
        groups[key].append(row)
    output: list[dict[str, Any]] = []
    for key, points in sorted(groups.items()):
        counts = Counter(point["outcome"] for point in points)
        batches = group_batches[key]
        denominator = GRID_SIZE * len(batches)
        effective = len(points)
        classified = sum(counts[outcome] for outcome in OUTCOMES[:-1])
        strength_values = [Decimal(point["strength"]) for point in points]
        if group == "batch":
            eei_lower = str(min(strength_values)) if strength_values else ""
            eei_upper = str(max(strength_values)) if strength_values else ""
        else:
            by_project: dict[str, list[Decimal]] = defaultdict(list)
            for point in points:
                by_project[point["project"]].append(Decimal(point["strength"]))
            eei_lower = mean_decimal([min(values) for values in by_project.values()])
            eei_upper = mean_decimal([max(values) for values in by_project.values()])
        entry: dict[str, Any] = ({"project": key[0], "method": key[1],
                                 "method_config": key[2], "rng_seed": key[3]}
                                if group == "batch" else {"method": key[0]})
        entry.update({
            "batches": len(batches), "grid_points": denominator,
            "effective_points": effective, "classified_points": classified,
            **{name: counts[name] for name in OUTCOMES},
            "S_delta": rate(effective, denominator),
            "WIPR": rate(denominator - effective, denominator),
            "pPass": rate(counts["Pass"], denominator),
            "pBE": rate(counts["BE"], denominator),
            "pTE": rate(counts["TE"], denominator),
            "pRE": rate(counts["RE"], denominator),
            "pUnclassified": rate(counts["unclassified"], denominator),
            "pErr": rate(counts["BE"] + counts["TE"] + counts["RE"], denominator),
            "EAR": rate(counts["Pass"], effective),
            "EAR_classified_only": rate(counts["Pass"], classified),
            "EEI_lower": eei_lower,
            "EEI_upper": eei_upper,
        })
        output.append(entry)
    return output


def write_csv(path: Path, rows: list[dict[str, Any]]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", encoding="utf-8", newline="") as stream:
        writer = csv.DictWriter(stream, fieldnames=list(rows[0]))
        writer.writeheader()
        writer.writerows(rows)


def run_ai_assistance(evidence: Path, rows: list[dict[str, Any]], *,
                      point_path: str, config: Path | None,
                      output: Path) -> dict[str, Any]:
    """Request advisory analysis for one point already accepted by this run."""
    selected = [row for row in rows if row["point_path"] == point_path]
    if len(selected) != 1:
        raise ValueError("--ai-point must match exactly one verified point_path")
    # Import only for an explicitly requested AI call. The helper verifies
    # the point again and writes a sidecar, never a classification.json.
    from ai_log_assist import DEFAULT_CONFIG, analyze_point
    point = evidence / selected[0]["point_path"]
    record = analyze_point(point, config or DEFAULT_CONFIG, output,
                           expected_outcome=selected[0]["outcome"])
    if record["published_outcome"] != selected[0]["outcome"]:
        raise ValueError("AI advice point differs from the recomputed outcome")
    return record


def main() -> None:
    package = Path(__file__).resolve().parents[1]
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--package", type=Path, default=package,
                        help="small-Java evidence package")
    parser.add_argument("--input-root", type=Path,
                        help="published per-strength evidence directory; defaults to <package>/per_strength_evidence")
    parser.add_argument("--output", type=Path,
                        help="output directory; defaults to <package>/derived")
    parser.add_argument("--verify", action="store_true",
                        help="verify published file SHA-256 and Java source hashes")
    parser.add_argument("--ai-point", type=str,
                        help="one point_path from point_outcomes.csv for optional GPT-4o log review")
    parser.add_argument("--call-ai", action="store_true",
                        help="explicitly send only --ai-point Docker log excerpt through paid aiAPI")
    parser.add_argument("--aiapi-config", type=Path,
                        help="aiAPI INI; only read with --call-ai")
    parser.add_argument("--ai-output", type=Path,
                        help="separate JSON advice path outside the artifact package")
    args = parser.parse_args()
    if args.call_ai:
        if not args.verify or not args.ai_point or args.ai_output is None:
            parser.error("--call-ai requires --verify, --ai-point and --ai-output")
    elif args.ai_point is not None or args.ai_output is not None or args.aiapi_config is not None:
        parser.error("AI options require --call-ai")
    package = args.package.resolve()
    evidence = args.input_root.resolve() if args.input_root else package / "per_strength_evidence"
    output = args.output.resolve() if args.output else package / "derived"
    if args.call_ai and args.ai_output.resolve().is_relative_to(package):
        parser.error("--ai-output must be outside the artifact package")
    if args.input_root is None and (evidence / "ARCHIVES.json").is_file():
        with tempfile.TemporaryDirectory(prefix="rq1-small-java-recompute-") as temporary:
            extracted = extract_archives(evidence, Path(temporary))
            rows, inventory = point_rows(package, extracted, verify=args.verify)
            if args.call_ai:
                advice = run_ai_assistance(extracted, rows, point_path=args.ai_point,
                                           config=args.aiapi_config, output=args.ai_output)
    else:
        rows, inventory = point_rows(package, evidence, verify=args.verify)
        if args.call_ai:
            advice = run_ai_assistance(evidence, rows, point_path=args.ai_point,
                                       config=args.aiapi_config, output=args.ai_output)
    if rows:
        write_csv(output / "point_outcomes.csv", rows)
    write_csv(output / "summary_by_batch.csv", summarize(rows, inventory, group="batch"))
    write_csv(output / "summary_by_method.csv", summarize(rows, inventory, group="method"))
    result = {"batches": len(inventory), "points": len(rows),
              "outcomes": dict(Counter(row["outcome"] for row in rows)),
              "output": str(output)}
    if args.call_ai:
        result["ai_advice_output"] = str(args.ai_output.resolve())
        result["ai_advice_status"] = advice["consistency"]["status"]
    print(json.dumps(result, sort_keys=True))


if __name__ == "__main__":
    main()
