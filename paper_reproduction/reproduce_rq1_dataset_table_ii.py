#!/usr/bin/env python3
"""Recompute main-text Table II from the selected Java repository snapshots.

The paper counts canonical repository files, Java method symbols reported by
Universal Ctags, and physical lines in Java source files (including blank and
comment lines). The per-file inventory records the exact sources used.
"""

from __future__ import annotations

import argparse
import csv
import hashlib
import json
import subprocess
from collections import Counter
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
TASKS = ROOT / "RQ1/01_task_specs/manifest.json"
SMALL = ROOT / "results/RQ1/09_small_java_strength_sweep/final_architectures"
MEDIUM = ROOT / "results/RQ1/05_baseline_qualification"
DEFAULT_OUTPUT = ROOT / "paper_reproduction/tables/RQ1/dataset"
PROTOCOL_FILES = ("pom.xml", "src/main/java/Main.java", "src/test/java/MainTest.java")


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def all_files(repository: Path) -> list[Path]:
    if repository.is_symlink() or not repository.is_dir():
        raise ValueError(f"Missing or symlinked repository: {repository}")
    paths = sorted(path for path in repository.rglob("*") if path.is_file())
    if not paths or any(path.is_symlink() for path in paths):
        raise ValueError(f"Empty repository or symlinked file: {repository}")
    return paths


def method_counts(java_files: list[Path]) -> Counter[Path]:
    if not java_files:
        raise ValueError("No Java source files")
    command = ["ctags", "--output-format=json", "--fields=+K", "-o", "-",
               *(str(path.resolve()) for path in java_files)]
    run = subprocess.run(command, check=True, capture_output=True, text=True)
    known = {path.resolve() for path in java_files}
    counts: Counter[Path] = Counter()
    for line in run.stdout.splitlines():
        record = json.loads(line)
        if record.get("_type") != "tag":
            continue
        path = Path(record["path"]).resolve()
        if path not in known:
            raise ValueError(f"Ctags reported an unexpected source: {path}")
        if record.get("kind") == "method":
            counts[path] += 1
    return counts


def inventory(project_id: int, project: str, size: str, repository: Path,
              expected_hashes: dict[str, str] | None = None) -> tuple[dict[str, int], list[dict[str, object]]]:
    files = all_files(repository)
    relative_files = {path.relative_to(repository).as_posix(): path for path in files}
    if expected_hashes is not None and set(relative_files) != set(expected_hashes):
        raise ValueError(f"Qualified file set differs from the selected index: {project}")
    java_files = [path for path in files if path.suffix == ".java"]
    methods = method_counts(java_files)
    rows = []
    for relative, path in relative_files.items():
        digest = sha256(path)
        if expected_hashes is not None and digest != expected_hashes[relative]:
            raise ValueError(f"Qualified file hash differs from the selected index: {path}")
        is_source = path.suffix == ".java"
        rows.append({
            "project_id": project_id,
            "project": project,
            "size": size,
            "source_path": path.relative_to(ROOT).as_posix(),
            "repository_file": relative,
            "sha256": digest,
            "physical_source_lines": len(path.read_bytes().splitlines()) if is_source else "",
            "ctags_method_symbols": methods[path.resolve()] if is_source else "",
        })
    return ({"files": len(files), "functions": sum(methods.values()),
             "loc": sum(int(row["physical_source_lines"]) for row in rows
                        if row["physical_source_lines"] != "")}, rows)


def write_csv(path: Path, rows: list[dict[str, object]]) -> None:
    if not rows:
        raise ValueError(f"No rows for {path}")
    with path.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=list(rows[0]), lineterminator="\n")
        writer.writeheader()
        writer.writerows(rows)


def write_tex(path: Path, rows: list[dict[str, object]]) -> None:
    lines = [
        r"\begin{table*}[t]", r"\centering", r"\small",
        r"\caption{Dataset statistics of metaProjectDEV, measured from selected Java repositories.}",
        r"\begin{tabular}{rllrrrrrr}", r"\toprule",
        r"ID & Category & Task & \multicolumn{3}{c}{Small} & \multicolumn{3}{c}{Medium} \\",
        r" & & & Files & Functions & LOC & Files & Functions & LOC \\",
        r"\midrule",
    ]
    for row in rows:
        task = str(row["task_name"]).replace("&", r"\&").replace("_", r"\_")
        category = str(row["category"]).replace("&", r"\&")
        cells = [str(row["project_id"]), category, task]
        cells += [str(row[key]) for key in ("small_files", "small_functions", "small_loc",
                                                "medium_files", "medium_functions", "medium_loc")]
        lines.append(" & ".join(cells) + r" \\")
    lines += [r"\bottomrule", r"\end{tabular}", r"\end{table*}", ""]
    path.write_text("\n".join(lines), encoding="utf-8")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--output-dir", type=Path, default=DEFAULT_OUTPUT)
    args = parser.parse_args()
    output = args.output_dir.resolve()
    output.mkdir(parents=True, exist_ok=True)

    projects = json.loads(TASKS.read_text(encoding="utf-8"))["projects"]
    selected = json.loads((SMALL / "INDEX.json").read_text(encoding="utf-8"))["projects"]
    selected_by_project = {row["project"]: row for row in selected}
    with (MEDIUM / "indexes/accepted_ledger.csv").open(newline="", encoding="utf-8") as stream:
        medium_by_project = {row["project"]: row for row in csv.DictReader(stream)
                             if row["language"] == "java"}
    if len(projects) != 14 or len(selected_by_project) != 14:
        raise ValueError("Expected 14 task and selected-small-project records")
    if len(medium_by_project) != 14:
        raise ValueError("Expected 14 accepted medium Java repositories")

    table = []
    per_file = []
    for task in projects:
        number = int(task["project_id"])
        project = f"p{number:02d}_{task['slug']}_java"
        selected_row = selected_by_project[project]
        indexed = {}
        prefix = f"qualified_baselines/{project}/evaluated_repository/{project}/"
        for item in selected_row["files"]:
            if item["path"].startswith(prefix):
                indexed[item["path"].removeprefix(prefix)] = item["sha256"]
        if set(indexed) != set(PROTOCOL_FILES):
            raise ValueError(f"Unexpected small Java protocol files: {project}")
        small_repo = SMALL / "qualified_baselines" / project / "evaluated_repository" / project
        small_counts, small_files = inventory(number, project, "small", small_repo, indexed)

        medium_record = medium_by_project[f"p{number:02d}_{task['slug']}"]
        medium_repo = MEDIUM / medium_record["repository_path"]
        medium_counts, medium_files = inventory(number, project, "medium", medium_repo)
        table.append({
            "project_id": number, "category": task["category"],
            "task_name": task["task_name"], "language": "Java",
            "small_files": small_counts["files"],
            "small_functions": small_counts["functions"], "small_loc": small_counts["loc"],
            "medium_files": medium_counts["files"],
            "medium_functions": medium_counts["functions"], "medium_loc": medium_counts["loc"],
            "small_rng_seed": selected_row["seed"],
            "medium_rng_seed": medium_record["rng_seed"],
        })
        per_file += small_files + medium_files

    if len(table) != 14 or len(per_file) < 14 * 6:
        raise ValueError("Incomplete Java dataset inventory")
    write_csv(output / "table_ii.csv", table)
    write_csv(output / "table_ii_source_inventory.csv", per_file)
    write_tex(output / "table_ii.tex", table)
    print(f"Recomputed Table II: {len(table)} Java tasks, {len(per_file)} source files")


if __name__ == "__main__":
    main()
