#!/usr/bin/env python3
"""Verify the selected Java architecture inputs and qualified baselines."""

from __future__ import annotations

import hashlib
import json
import re
from pathlib import Path


ROOT = Path(__file__).resolve().parent
SOURCE_FILES = ("pom.xml", "src/main/java/Main.java", "src/test/java/MainTest.java")


def digest(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(chunk)
    return h.hexdigest()


def read_json(path: Path) -> dict:
    if path.is_symlink() or not path.is_file():
        raise ValueError(f"missing or symlinked record: {path}")
    obj = json.loads(path.read_text(encoding="utf-8"))
    if not isinstance(obj, dict):
        raise ValueError(f"JSON object required: {path}")
    return obj


def rows(root: Path) -> list[dict]:
    if root.is_symlink() or not root.is_dir():
        raise ValueError(f"missing or symlinked directory: {root}")
    result = []
    for path in sorted(root.rglob("*")):
        if path.is_symlink():
            raise ValueError(f"symlinked input: {path}")
        if path.is_file():
            result.append({"path": path.relative_to(root).as_posix(),
                           "bytes": path.stat().st_size, "sha256": digest(path)})
    return result


def tree_hash(root: Path) -> str:
    payload = (json.dumps(rows(root), sort_keys=True, separators=(",", ":"),
                          ensure_ascii=False) + "\n").encode("utf-8")
    return hashlib.sha256(payload).hexdigest()


def source_hash(root: Path) -> str:
    selected = [row for row in rows(root) if row["path"].endswith(".java")]
    payload = (json.dumps(selected, sort_keys=True, separators=(",", ":"),
                          ensure_ascii=False) + "\n").encode("utf-8")
    return hashlib.sha256(payload).hexdigest()


def verify() -> None:
    index = read_json(ROOT / "INDEX.json")
    projects = index.get("projects")
    if (index.get("schema_version") != 1 or index.get("project_count") != 14
            or not isinstance(projects, list) or len(projects) != 14):
        raise ValueError("expected 14 selected Java architecture records")
    names: set[str] = set()
    indexed: set[str] = set()
    for item in projects:
        project = item.get("project")
        if (not isinstance(project, str)
                or re.fullmatch(r"p\d\d_[a-z0-9_]+_java", project) is None
                or project in names):
            raise ValueError(f"invalid or duplicate project: {project}")
        names.add(project)
        if item.get("architecture_unit") != f"units/{project}":
            raise ValueError(f"architecture path mismatch: {project}")
        if item.get("qualification_outcome") != "Pass" or not isinstance(item.get("seed"), int):
            raise ValueError(f"selected seed or baseline outcome invalid: {project}")
        for entry in item.get("files", []):
            relative = Path(entry["path"])
            if (relative.is_absolute() or ".." in relative.parts
                    or relative.as_posix() in indexed):
                raise ValueError(f"invalid or duplicate file path: {relative}")
            indexed.add(relative.as_posix())
            path = ROOT / relative
            if (path.is_symlink() or not path.is_file()
                    or path.stat().st_size != entry["bytes"]
                    or digest(path) != entry["sha256"]):
                raise ValueError(f"indexed file differs: {relative}")
        unit = ROOT / item["architecture_unit"]
        prompt_path = unit / "prompt.txt"
        prompt = prompt_path.read_text(encoding="utf-8")
        team = read_json(unit / "team.json")
        config = read_json(unit / "model_config.json")
        if (digest(prompt_path) != item["architecture_prompt_sha256"]
                or digest(unit / "team.json") != item["architecture_team_sha256"]
                or digest(unit / "model_config.json") != item["architecture_model_config_sha256"]
                or config.get("requested_model") != "gpt-5"):
            raise ValueError(f"selected architecture input mismatch: {project}")
        todos = team.get("env", {}).get("roles", {}).get("Engineer", {}).get("code_todos")
        if (not isinstance(todos, list)
                or [x.get("i_context", {}).get("filename") for x in todos] != list(SOURCE_FILES)):
            raise ValueError(f"three-file action contract mismatch: {project}")
        for todo in todos:
            context = json.loads(todo["i_context"]["content"])
            for section in ("design_doc", "task_doc"):
                doc = json.loads(context[section]["content"])
                if doc.get("Normative Architecture Requirements", prompt) != prompt:
                    raise ValueError(f"task requirements mismatch: {project}")
        initial = unit / "initial_repository" / project
        if (tree_hash(initial) != item["initial_repository_tree_sha256"]
                or (initial / "docs" / "requirement.txt").read_text(encoding="utf-8") != prompt):
            raise ValueError(f"initial architecture input mismatch: {project}")
        baseline = ROOT / "qualified_baselines" / project
        repository = baseline / "evaluated_repository" / project
        if ({row["path"] for row in rows(repository)} != set(SOURCE_FILES)
                or tree_hash(repository) != item["qualified_repository_tree_sha256"]
                or source_hash(repository) != item["qualified_source_tree_sha256"]):
            raise ValueError(f"qualified repository mismatch: {project}")
        record = read_json(baseline / "baseline_evidence.json")
        if (digest(baseline / "baseline_evidence.json") != item["baseline_evidence_sha256"]
                or record.get("project") != project
                or record.get("rng_seed") != item["seed"]
                or record.get("generation_complete") is not True
                or record.get("three_file_protocol") is not True
                or record.get("docker_outcome") != "Pass"
                or record.get("docker_return_code") != 0
                or record.get("source_tree_sha256") != item["qualified_source_tree_sha256"]
                or record.get("repository_tree_sha256") != item["qualified_repository_tree_sha256"]
                or any(record.get("protocol_file_sha256", {}).get(f) != digest(repository / f)
                       for f in SOURCE_FILES)):
            raise ValueError(f"selected baseline evidence mismatch: {project}")
    actual = {path.relative_to(ROOT).as_posix() for path in ROOT.rglob("*")
              if path.is_file() and path.suffix not in {".pyc", ".pyo"}
              and "__pycache__" not in path.parts}
    extras = actual - indexed - {"INDEX.json", "README.md", "verify.py", "replay.py"}
    missing = indexed - actual
    if extras or missing:
        raise ValueError(f"unindexed files={sorted(extras)}; missing files={sorted(missing)}")
    print(f"PASS: {len(names)} selected architectures, seeds, and qualified baselines; {len(indexed)} indexed files")


if __name__ == "__main__":
    verify()
