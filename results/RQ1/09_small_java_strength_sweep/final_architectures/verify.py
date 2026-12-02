#!/usr/bin/env python3
"""Verify the selected 14 Java architecture and qualified-baseline records."""

from __future__ import annotations

import hashlib
import json
import re
from pathlib import Path


ROOT = Path(__file__).resolve().parent
SOURCE_FILES = {"pom.xml", "src/main/java/Main.java", "src/test/java/MainTest.java"}


def digest(path: Path) -> str:
    hasher = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            hasher.update(chunk)
    return hasher.hexdigest()


def load(path: Path) -> dict:
    if path.is_symlink() or not path.is_file():
        raise ValueError(f"missing or symlinked record: {path}")
    value = json.loads(path.read_text(encoding="utf-8"))
    if not isinstance(value, dict):
        raise ValueError(f"JSON object required: {path}")
    return value


def rows(root: Path) -> list[dict]:
    if root.is_symlink() or not root.is_dir():
        raise ValueError(f"missing or symlinked directory: {root}")
    files = []
    for path in sorted(root.rglob("*")):
        if path.is_symlink():
            raise ValueError(f"symlinked evidence: {path}")
        if path.is_file():
            files.append({"path": path.relative_to(root).as_posix(),
                          "bytes": path.stat().st_size, "sha256": digest(path)})
    return files


def tree_hash(root: Path) -> str:
    payload = (json.dumps(rows(root), sort_keys=True, separators=(",", ":"),
                          ensure_ascii=False) + "\n").encode("utf-8")
    return hashlib.sha256(payload).hexdigest()


def original_initial_tree_hash(root: Path) -> str:
    entries = []
    for entry in rows(root):
        relative = entry["path"]
        if relative.startswith("_git_metadata/"):
            relative = ".git/" + relative.removeprefix("_git_metadata/")
        entries.append({**entry, "path": relative})
    entries.sort(key=lambda item: item["path"])
    payload = (json.dumps(entries, sort_keys=True, separators=(",", ":"),
                          ensure_ascii=False) + "\n").encode("utf-8")
    return hashlib.sha256(payload).hexdigest()


def source_hash(root: Path) -> str:
    source_rows = [row for row in rows(root) if row["path"].endswith(".java")]
    payload = (json.dumps(source_rows, sort_keys=True, separators=(",", ":"),
                          ensure_ascii=False) + "\n").encode("utf-8")
    return hashlib.sha256(payload).hexdigest()


def verify() -> None:
    index = load(ROOT / "INDEX.json")
    projects = index.get("projects")
    if index.get("project_count") != 14 or not isinstance(projects, list) or len(projects) != 14:
        raise ValueError("expected 14 selected architecture and qualification records")
    listed = set()
    seen = set()
    for item in projects:
        project = item["project"]
        if (not isinstance(project, str)
                or re.fullmatch(r"p\d\d_[a-z0-9_]+_java", project) is None
                or project in seen):
            raise ValueError(f"invalid or duplicate project: {project}")
        seen.add(project)
        unit = ROOT / "units" / project
        qualified = ROOT / "qualified_baselines" / project
        if item["architecture_unit"] != f"units/{project}":
            raise ValueError(f"architecture path mismatch: {project}")
        for record in item["files"]:
            relative = Path(record["path"])
            if (relative.is_absolute() or ".." in relative.parts or not relative.parts
                    or relative.as_posix() in listed):
                raise ValueError(f"invalid or duplicate file path: {relative}")
            listed.add(relative.as_posix())
            path = ROOT / relative
            if (path.is_symlink() or not path.is_file() or path.stat().st_size != record["bytes"]
                    or digest(path) != record["sha256"]):
                raise ValueError(f"file does not match index: {relative}")
        evidence = load(unit / "evidence.json")
        if (digest(unit / "team.json") != item["architecture_team_sha256"]
                or digest(unit / "prompt.txt") != item["architecture_prompt_sha256"]
                or digest(unit / "evidence.json") != item["architecture_evidence_sha256"]
                or digest(unit / "team.json") != evidence["team_json_sha256"]
                or digest(unit / "prompt.txt") != evidence["prompt_sha256"]
                or digest(unit / "model_config.json") != evidence["model_config_sha256"]
                or digest(unit / "model_task_raw.json") != evidence["model_task_raw_sha256"]
                or digest(unit / "raw_response_manifest.json") != evidence["raw_response_manifest_sha256"]):
            raise ValueError(f"architecture checkpoint hash mismatch: {project}")
        responses = load(unit / "raw_response_manifest.json")["responses"]
        if len(responses) != evidence["raw_response_count"]:
            raise ValueError(f"architecture response count mismatch: {project}")
        for response in responses:
            relative = response["path"]
            if not re.fullmatch(r"raw_responses/\d{4}\.json", relative):
                raise ValueError(f"unexpected architecture response path: {relative}")
            if digest(unit / relative) != response["sha256"]:
                raise ValueError(f"architecture response hash mismatch: {project}")
        initial = unit / "initial_repository" / project
        if (item.get("initial_repository_git_metadata") != "_git_metadata"
                or (initial / ".git").exists()
                or original_initial_tree_hash(initial) != item["initial_repository_tree_sha256"]):
            raise ValueError(f"initial repository hash mismatch: {project}")

        baseline = qualified / "evaluated_repository" / project
        if ({row["path"] for row in rows(baseline)} != SOURCE_FILES
                or tree_hash(baseline) != item["qualified_repository_tree_sha256"]
                or source_hash(baseline) != item["qualified_source_tree_sha256"]):
            raise ValueError(f"qualified three-file repository mismatch: {project}")
        generation, docker = load(qualified / "generation_record.json"), load(qualified / "docker_record.json")
        if (generation.get("project") != project or generation.get("seed") != item["seed"]
                or generation.get("attempt") != item["qualification_attempt"]
                or generation.get("generation_complete") is not True
                or generation.get("three_file_protocol") is not True
                or generation.get("method") != "off"
                or generation.get("source_tree_sha256") != item["qualified_source_tree_sha256"]
                or digest(qualified / "generation.log") != generation["generation_log_sha256"]
                or docker.get("outcome") != "Pass" or docker.get("return_code") != 0
                or docker.get("status") != "complete"
                or docker.get("source_tree_sha256") != item["qualified_source_tree_sha256"]
                or docker.get("evaluated_repository_tree_sha256") != item["qualified_repository_tree_sha256"]
                or docker.get("evaluator_log_sha256") != item["qualified_evaluator_log_sha256"]
                or digest(qualified / "evaluator.log") != item["qualified_evaluator_log_sha256"]):
            raise ValueError(f"qualification evidence mismatch: {project}")
    actual = {path.relative_to(ROOT).as_posix() for path in ROOT.rglob("*")
              if path.is_file() and "__pycache__" not in path.parts
              and path.suffix not in {".pyc", ".pyo"}}
    extras = actual - listed - {"INDEX.json", "README.md", "verify.py"}
    missing = listed - actual
    if extras or missing:
        raise ValueError(f"unindexed files={sorted(extras)}; missing files={sorted(missing)}")
    print(f"PASS: {len(seen)} selected architectures and Docker-Pass baselines; {len(listed)} indexed files")


if __name__ == "__main__":
    verify()
