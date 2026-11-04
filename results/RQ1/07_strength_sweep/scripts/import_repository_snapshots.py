#!/usr/bin/env python3
"""Import or verify generated repositories paired with retained RQ1 Docker logs.

Only strength points in ``data/watermark_points.csv`` are selected. The source
archive's nested repository is copied beside each point's existing DTResults
log, excluding its redundant nested DTResults directory. Import never replaces
an existing file with different bytes. Verification needs only the artifact;
the source ZIP can additionally be checked when available.
"""

from __future__ import annotations

import argparse
from collections import Counter
import csv
from decimal import Decimal
import hashlib
import os
from pathlib import Path, PurePosixPath
import stat
import tempfile
import zipfile


SWEEP = Path(__file__).resolve().parents[1]
MASTER = SWEEP / "data/watermark_points.csv"
ROOT = SWEEP / "point_logs_txt"
MANIFEST_NAME = "repository_manifest.csv"
# The full path identifies the project, language, configuration, and strength.
# The archive member is always ``project_level/`` plus this relative path; its
# SHA-256 must equal the published output hash. Keeping only nonredundant fields
# lets Git hosts serve the manifest as an ordinary file.
COLUMNS = ("point_id", "repository_file", "sha256", "bytes")
CODE_SUFFIXES = {".py", ".java", ".cpp", ".cc", ".c", ".h", ".hpp"}


def sha256(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def safe_path(raw: str) -> PurePosixPath:
    path = PurePosixPath(raw)
    if (not raw or raw.startswith("/") or "\\" in raw or "\0" in raw
            or any(part in ("", ".", "..") for part in raw.split("/"))):
        raise ValueError(f"unsafe archive or output path: {raw!r}")
    return path


def load_points(master: Path, root: Path) -> dict[str, dict[str, str]]:
    points: dict[str, dict[str, str]] = {}
    with master.open(newline="", encoding="utf-8") as source:
        rows = list(csv.DictReader(source))
    if not rows:
        raise ValueError("empty point master")
    for row in rows:
        evaluation_log = safe_path(row["evaluation_log"])
        parts = evaluation_log.parts
        if ("DTResults" not in parts or evaluation_log.name != "evaluation.log"
                or parts[0] != row["project"]
                or parts[1] != f"{row['project']}_{row['language']}"):
            raise ValueError(f"invalid selected evaluation log: {evaluation_log}")
        strength_parts = parts[:parts.index("DTResults")]
        if not strength_parts or Decimal(strength_parts[-1].rsplit("_", 1)[-1]) != Decimal(row["strength"]):
            raise ValueError(f"strength path disagrees with master: {evaluation_log}")
        if (row["project"], row["language"]) == ("caro", "python") and Decimal(row["strength"]) > 6:
            raise ValueError(f"Caro/Python point exceeds selected range: {evaluation_log}")
        repository_name = strength_parts[-1].rsplit("_", 1)[0]
        repository_root = PurePosixPath(*strength_parts, repository_name).as_posix()
        source_prefix = f"project_level/{repository_root}/"
        if source_prefix in points:
            raise ValueError(f"two Docker logs selected for one repository: {source_prefix}")
        evaluation_txt = evaluation_log.with_name("evaluation.txt").as_posix()
        if not root.joinpath(*safe_path(evaluation_txt).parts).is_file():
            raise FileNotFoundError(f"selected Docker text log is missing: {evaluation_txt}")
        points[source_prefix] = {
            "point_id": sha256(PurePosixPath(*strength_parts).as_posix().encode())[:20],
            "project": row["project"],
            "language": row["language"],
            "method_config": row["method_config"],
            "strength": row["strength"],
            "evaluation_txt": evaluation_txt,
            "repository_root": repository_root,
        }
    return points


def selected_archive_files(archive: zipfile.ZipFile, points: dict[str, dict[str, str]]):
    selected = []
    outputs = set()
    for info in archive.infolist():
        if info.is_dir():
            continue
        name = info.filename
        parts = name.split("/")
        if len(parts) < 8 or parts[0] != "project_level":
            continue
        # Original Python runs can have an extra seed-group directory.
        source_prefix = None
        for n in (7, 8):
            candidate = "/".join(parts[:n]) + "/"
            if candidate in points:
                source_prefix = candidate
                break
        if source_prefix is None:
            continue
        safe_path(name)
        mode = stat.S_IFMT(info.external_attr >> 16)
        if mode not in (0, stat.S_IFREG):
            raise ValueError(f"nonregular source member: {name}")
        relative = name[len(source_prefix):]
        if not relative or relative.split("/", 1)[0] == "DTResults":
            continue
        safe_path(relative)
        output = name[len("project_level/"):]
        if output in outputs:
            raise ValueError(f"duplicate selected repository file: {output}")
        outputs.add(output)
        selected.append((name, info, output, points[source_prefix]))
    selected.sort(key=lambda item: item[2])
    covered = {point["point_id"] for _, _, _, point in selected}
    if len(covered) != len(points):
        raise ValueError(f"repository coverage is {len(covered)}/{len(points)} points")
    code_points = {
        point["point_id"] for _, _, output, point in selected
        if Path(output).suffix.lower() in CODE_SUFFIXES
    }
    if len(code_points) != len(points):
        raise ValueError(f"source-code coverage is {len(code_points)}/{len(points)} points")
    return selected


def write_manifest_header(stream) -> csv.DictWriter:
    writer = csv.DictWriter(stream, fieldnames=COLUMNS, lineterminator="\n")
    writer.writeheader()
    return writer


def import_files(archive_path: Path, root: Path, manifest: Path, points: dict[str, dict[str, str]]) -> None:
    with zipfile.ZipFile(archive_path) as archive:
        selected = selected_archive_files(archive, points)
        root.mkdir(parents=True, exist_ok=True)
        fd, temporary = tempfile.mkstemp(prefix=".repository_manifest_", suffix=".csv", dir=root)
        counts: Counter[str] = Counter()
        try:
            with os.fdopen(fd, "w", newline="", encoding="utf-8") as stream:
                writer = write_manifest_header(stream)
                for source_member, info, repository_file, point in selected:
                    data = archive.read(info)
                    if len(data) != info.file_size:
                        raise ValueError(f"source size mismatch: {source_member}")
                    source_digest = sha256(data)
                    target = root.joinpath(*safe_path(repository_file).parts)
                    target.parent.mkdir(parents=True, exist_ok=True)
                    if not target.parent.resolve().is_relative_to(root.resolve()):
                        raise ValueError(f"repository path escapes output root: {target}")
                    if target.exists():
                        if target.is_symlink() or target.read_bytes() != data:
                            raise ValueError(f"existing repository file differs: {target}")
                    else:
                        with target.open("xb") as dest:
                            dest.write(data)
                    output_data = target.read_bytes()
                    if output_data != data:
                        raise ValueError(f"copied repository file differs: {target}")
                    output_digest = sha256(output_data)
                    if output_digest != source_digest:
                        raise ValueError(f"source/output hashes differ: {repository_file}")
                    writer.writerow({
                        "point_id": point["point_id"],
                        "repository_file": repository_file,
                        "sha256": output_digest,
                        "bytes": len(output_data),
                    })
                    counts[point["point_id"]] += 1
            if len(counts) != len(points):
                raise ValueError(f"manifest covers {len(counts)}/{len(points)} selected points")
            os.replace(temporary, manifest)
        finally:
            if os.path.exists(temporary):
                os.unlink(temporary)
    print(f"Imported {sum(counts.values())} repository files for {len(counts)} Docker points: {manifest}")


def verify_files(root: Path, manifest: Path, points: dict[str, dict[str, str]],
                 archive_path: Path | None) -> None:
    by_id = {point["point_id"]: point for point in points.values()}
    if len(by_id) != len(points):
        raise ValueError("point ID collision")
    with manifest.open(newline="", encoding="utf-8") as source:
        reader = csv.DictReader(source)
        if tuple(reader.fieldnames or ()) != COLUMNS:
            raise ValueError("repository manifest columns differ")
        rows = list(reader)
    archive = zipfile.ZipFile(archive_path) if archive_path else None
    counts: Counter[str] = Counter()
    code_points: set[str] = set()
    seen: set[str] = set()
    try:
        for row in rows:
            point = by_id.get(row["point_id"])
            if point is None:
                raise ValueError(f"unknown point ID: {row['point_id']}")
            repository_file = safe_path(row["repository_file"]).as_posix()
            if repository_file in seen:
                raise ValueError(f"duplicate repository manifest file: {repository_file}")
            seen.add(repository_file)
            if not repository_file.startswith(point["repository_root"] + "/"):
                raise ValueError(f"repository file outside point: {repository_file}")
            relative = repository_file[len(point["repository_root"]) + 1:]
            if relative.split("/", 1)[0] == "DTResults":
                raise ValueError(f"duplicate nested Docker results: {repository_file}")
            expected_source = "project_level/" + repository_file
            target = root.joinpath(*safe_path(repository_file).parts)
            if not target.is_file() or target.is_symlink():
                raise FileNotFoundError(f"repository file missing or symlink: {target}")
            data = target.read_bytes()
            digest = sha256(data)
            if len(data) != int(row["bytes"]) or digest != row["sha256"]:
                raise ValueError(f"repository output hash/size differs: {repository_file}")
            if archive is not None:
                source_data = archive.read(expected_source)
                if sha256(source_data) != row["sha256"] or source_data != data:
                    raise ValueError(f"source ZIP differs: {expected_source}")
            counts[row["point_id"]] += 1
            if Path(repository_file).suffix.lower() in CODE_SUFFIXES:
                code_points.add(row["point_id"])
        if len(counts) != len(points) or len(code_points) != len(points):
            raise ValueError(f"coverage differs: repositories={len(counts)}, code={len(code_points)}, expected={len(points)}")
        actual = set()
        for point in points.values():
            directory = root.joinpath(*safe_path(point["repository_root"]).parts)
            actual.update(file.relative_to(root).as_posix() for file in directory.rglob("*") if file.is_file())
        if actual != seen:
            raise ValueError(f"snapshot file set differs: extra={len(actual - seen)}, missing={len(seen - actual)}")
    finally:
        if archive is not None:
            archive.close()
    print(f"Verified {len(rows)} repository files for {len(counts)} Docker points: {manifest}")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("mode", choices=("import", "verify"))
    parser.add_argument("--master", type=Path, default=MASTER)
    parser.add_argument("--root", type=Path, default=ROOT)
    parser.add_argument("--manifest", type=Path)
    parser.add_argument("--source-archive", type=Path)
    args = parser.parse_args()
    if args.mode == "import" and args.source_archive is None:
        parser.error("import requires --source-archive")
    manifest = args.manifest or args.root / MANIFEST_NAME
    points = load_points(args.master, args.root)
    if args.mode == "import":
        import_files(args.source_archive, args.root, manifest, points)
    else:
        verify_files(args.root, manifest, points, args.source_archive)


if __name__ == "__main__":
    main()
