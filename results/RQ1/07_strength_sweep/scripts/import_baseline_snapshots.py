#!/usr/bin/env python3
"""Import and verify the RQ1 strength-0.0 repository snapshots.

The baseline repositories are kept beside the positive-strength repositories,
but have separate manifests because no Docker evaluation is attached to these
snapshots. ``verify`` needs only the artifact; ``--archive`` additionally checks
each file against the original ZIP. The repository digest in the index hashes
sorted ``repository_file<TAB>sha256<TAB>bytes<LF>`` records.
"""

from __future__ import annotations

import argparse
from collections import defaultdict
import csv
from decimal import Decimal
import hashlib
import io
import os
from pathlib import Path, PurePosixPath
import stat
import tempfile
import zipfile


SWEEP = Path(__file__).resolve().parents[1]
ROOT = SWEEP / "per_strength_evidence"
MASTER = SWEEP / "data/watermark_points.csv"
DATA = SWEEP / "data"
SOURCE_SHA256 = "0518941a51597c54dff697774f80180017a00c16e774932147e970f9cefee725"
EXPECTED_BATCHES = 302
FILE_MANIFEST = ROOT / "baseline_repository_manifest.csv"
INDEX = ROOT / "baseline_strength_index.csv"
FILE_COLUMNS = ("point_id", "source_member", "repository_file", "sha256", "bytes")
INDEX_COLUMNS = (
    "point_id", "project", "language", "seed_group", "method_config",
    "strength", "repository_directory", "file_count", "repository_sha256",
    "source_archive_sha256",
)
CODE_SUFFIXES = {".py", ".java", ".cpp", ".cc", ".c", ".h", ".hpp"}


def digest_file(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(4 * 1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def safe_path(raw: str) -> PurePosixPath:
    if (not raw or raw.startswith("/") or "\\" in raw or "\0" in raw
            or any(part in ("", ".", "..") for part in raw.split("/"))):
        raise ValueError(f"unsafe path: {raw!r}")
    return PurePosixPath(raw)


def read_csv(path: Path, columns: tuple[str, ...]) -> list[dict[str, str]]:
    with path.open(newline="", encoding="utf-8") as stream:
        reader = csv.DictReader(stream)
        if reader.fieldnames != list(columns):
            raise ValueError(f"unexpected columns in {path}: {reader.fieldnames}")
        rows = list(reader)
    if any(None in row or any(value is None for value in row.values()) for row in rows):
        raise ValueError(f"malformed CSV row in {path}")
    return rows


def expected_points() -> dict[str, dict[str, str]]:
    """Use the published point master to identify all batch configurations."""
    expected: dict[str, dict[str, str]] = {}
    by_config: dict[tuple[str, str, str, str], str] = {}
    with MASTER.open(newline="", encoding="utf-8") as stream:
        rows = list(csv.DictReader(stream))
    if not rows:
        raise ValueError("the positive-strength point master is empty")
    for row in rows:
        project, language = row["project"], row["language"]
        seed_group, config = row["seed_group"], row["method_config"]
        log_path = safe_path(row["evaluation_log"])
        parts = log_path.parts
        if (len(parts) < 7 or parts[0] != project
                or parts[1] != f"{project}_{language}"
                or parts[2] != "results" or "DTResults" not in parts
                or log_path.name != "evaluation.log"):
            raise ValueError(f"unexpected Docker log path: {log_path}")
        index = parts.index("DTResults")
        strength_dir = parts[index - 1]
        repo_name, strength = strength_dir.rsplit("_", 1)
        if Decimal(strength) != Decimal(row["strength"]):
            raise ValueError(f"strength mismatch: {log_path}")
        config_parts = parts[3:index - 1]
        if config_parts not in ((config,), (seed_group, config)):
            raise ValueError(f"configuration path mismatch: {log_path}")
        baseline_dir = PurePosixPath(*parts[:index - 1], f"{repo_name}_0.0")
        repository_dir = (baseline_dir / repo_name).as_posix()
        source_prefix = f"project_level/{repository_dir}/"
        key = project, language, seed_group, config
        if key in by_config and by_config[key] != source_prefix:
            raise ValueError(f"conflicting baseline path for configuration: {key}")
        by_config[key] = source_prefix
        point_id = hashlib.sha256(baseline_dir.as_posix().encode()).hexdigest()[:20]
        expected[source_prefix] = {
            "point_id": point_id, "project": project, "language": language,
            "seed_group": seed_group, "method_config": config,
            "strength": "0.0", "repository_directory": repository_dir,
        }
    if len(by_config) != EXPECTED_BATCHES or len(expected) != EXPECTED_BATCHES:
        raise ValueError(f"expected {EXPECTED_BATCHES} configurations; got {len(by_config)} / {len(expected)}")

    # Each batch's retained summary must agree with the configuration set.
    summaries = list(DATA.glob("*/*/*/*batch_summary*.json"))
    summary_keys = {(p.relative_to(DATA).parts[0], p.relative_to(DATA).parts[1],
                     p.relative_to(DATA).parts[2]) for p in summaries}
    master_keys = {(a, b, d) for a, b, _, d in by_config}
    if (len(summaries) != EXPECTED_BATCHES or len(summary_keys) != EXPECTED_BATCHES
            or summary_keys != master_keys):
        raise ValueError("batch summary configurations differ from the point master")
    return expected


def validate_archive(archive: zipfile.ZipFile, points: dict[str, dict[str, str]]):
    """Select only regular files in the 302 exact baseline repository prefixes."""
    selected = []
    seen_names = set()
    seen_output = set()
    prefixes = sorted(points, key=len, reverse=True)
    for info in archive.infolist():
        name = info.filename
        safe_path(name[:-1] if info.is_dir() else name)
        if name in seen_names:
            raise ValueError(f"duplicate ZIP member: {name}")
        seen_names.add(name)
        if info.is_dir():
            continue
        mode = stat.S_IFMT(info.external_attr >> 16)
        if mode not in (0, stat.S_IFREG):
            raise ValueError(f"nonregular ZIP member: {name}")
        if "_0.0/" not in name:
            continue
        matches = [prefix for prefix in prefixes if name.startswith(prefix)]
        if len(matches) != 1:
            raise ValueError(f"unmatched or ambiguous baseline ZIP member: {name}")
        output = name.removeprefix("project_level/")
        if output in seen_output:
            raise ValueError(f"duplicate output path: {output}")
        seen_output.add(output)
        selected.append((name, info, output, points[matches[0]]))
    selected.sort(key=lambda item: item[2])
    covered = {point["point_id"] for _, _, _, point in selected}
    code_covered = {point["point_id"] for _, _, path, point in selected
                    if Path(path).suffix.lower() in CODE_SUFFIXES}
    if len(covered) != EXPECTED_BATCHES or len(code_covered) != EXPECTED_BATCHES:
        raise ValueError(f"baseline repository/code coverage: {len(covered)}/{len(code_covered)}/{EXPECTED_BATCHES}")
    return selected


def ensure_target(root: Path, relative: str) -> Path:
    parts = safe_path(relative).parts
    if root.is_symlink():
        raise ValueError(f"output root is a symlink: {root}")
    target = root
    for part in parts[:-1]:
        target = target / part
        if target.is_symlink():
            raise ValueError(f"output parent is a symlink: {target}")
        if target.exists() and not target.is_dir():
            raise ValueError(f"output parent is not a directory: {target}")
    return target / parts[-1]


def canonical_digest(rows: list[dict[str, str]]) -> str:
    payload = "".join(f"{r['repository_file']}\t{r['sha256']}\t{r['bytes']}\n"
                      for r in sorted(rows, key=lambda r: r["repository_file"]))
    return hashlib.sha256(payload.encode("utf-8")).hexdigest()


def make_index(points: dict[str, dict[str, str]], file_rows: list[dict[str, str]]) -> list[dict[str, str]]:
    grouped: dict[str, list[dict[str, str]]] = defaultdict(list)
    for row in file_rows:
        grouped[row["point_id"]].append(row)
    if len(grouped) != EXPECTED_BATCHES:
        raise ValueError(f"file manifest covers {len(grouped)}/{EXPECTED_BATCHES} baselines")
    index = []
    for point in sorted(points.values(), key=lambda point: point["repository_directory"]):
        group = grouped[point["point_id"]]
        index.append({**point, "file_count": str(len(group)),
                      "repository_sha256": canonical_digest(group),
                      "source_archive_sha256": SOURCE_SHA256})
    return index


def csv_bytes(columns: tuple[str, ...], rows: list[dict[str, str]]) -> bytes:
    stream = io.StringIO(newline="")
    writer = csv.DictWriter(stream, fieldnames=columns, lineterminator="\n")
    writer.writeheader()
    writer.writerows(rows)
    return stream.getvalue().encode("utf-8")


def publish_csv(path: Path, data: bytes) -> None:
    if path.exists():
        if path.is_symlink() or path.read_bytes() != data:
            raise ValueError(f"existing manifest differs: {path}")
        return
    fd, temporary = tempfile.mkstemp(prefix=f".{path.name}.", dir=path.parent)
    try:
        with os.fdopen(fd, "wb") as stream:
            stream.write(data)
        if path.exists():
            raise ValueError(f"manifest appeared during import: {path}")
        os.replace(temporary, path)
    finally:
        if os.path.exists(temporary):
            os.unlink(temporary)


def import_baselines(archive_path: Path, points: dict[str, dict[str, str]]) -> None:
    archive_hash = digest_file(archive_path)
    if archive_hash != SOURCE_SHA256:
        raise ValueError(f"unexpected source ZIP SHA-256: {archive_hash}")
    if ROOT.is_symlink():
        raise ValueError(f"output root is a symlink: {ROOT}")
    ROOT.mkdir(parents=True, exist_ok=True)
    file_rows = []
    with zipfile.ZipFile(archive_path) as archive:
        selected = validate_archive(archive, points)
        for source_member, info, relative, point in selected:
            data = archive.read(info)
            if len(data) != info.file_size:
                raise ValueError(f"ZIP member size mismatch: {source_member}")
            target = ensure_target(ROOT, relative)
            target.parent.mkdir(parents=True, exist_ok=True)
            if target.exists() or target.is_symlink():
                if target.is_symlink() or not target.is_file() or target.read_bytes() != data:
                    raise ValueError(f"existing output differs from source: {target}")
            else:
                with target.open("xb") as stream:
                    stream.write(data)
            output_hash = digest_file(target)
            source_hash = hashlib.sha256(data).hexdigest()
            if output_hash != source_hash or target.stat().st_size != len(data):
                raise ValueError(f"source/output mismatch: {relative}")
            file_rows.append({"point_id": point["point_id"],
                              "source_member": source_member, "repository_file": relative,
                              "sha256": output_hash, "bytes": str(len(data))})
    index_rows = make_index(points, file_rows)
    publish_csv(FILE_MANIFEST, csv_bytes(FILE_COLUMNS, file_rows))
    publish_csv(INDEX, csv_bytes(INDEX_COLUMNS, index_rows))
    print(f"Imported {len(index_rows)} baseline repositories, {len(file_rows)} files; ZIP SHA-256 {archive_hash}")


def verify_baselines(points: dict[str, dict[str, str]], archive_path: Path | None) -> None:
    files = read_csv(FILE_MANIFEST, FILE_COLUMNS)
    index = read_csv(INDEX, INDEX_COLUMNS)
    if len(index) != EXPECTED_BATCHES:
        raise ValueError(f"baseline index contains {len(index)}/{EXPECTED_BATCHES} rows")
    expected_by_id = {point["point_id"]: point for point in points.values()}
    if len(expected_by_id) != EXPECTED_BATCHES:
        raise ValueError("baseline point IDs collide")
    seen_index = set()
    for row in index:
        point_id = row["point_id"]
        if point_id in seen_index or point_id not in expected_by_id:
            raise ValueError(f"duplicate or unknown baseline point: {point_id}")
        seen_index.add(point_id)
        expected = expected_by_id[point_id]
        if any(row[key] != value for key, value in expected.items()):
            raise ValueError(f"baseline index disagrees with batch: {point_id}")
        if row["source_archive_sha256"] != SOURCE_SHA256:
            raise ValueError(f"source ZIP hash differs in baseline index: {point_id}")
    seen_files = set()
    grouped: dict[str, list[dict[str, str]]] = defaultdict(list)
    for row in files:
        relative = row["repository_file"]
        if relative in seen_files:
            raise ValueError(f"duplicate baseline file: {relative}")
        seen_files.add(relative)
        point = expected_by_id.get(row["point_id"])
        if point is None or not relative.startswith(point["repository_directory"] + "/"):
            raise ValueError(f"baseline file belongs to wrong point: {relative}")
        if row["source_member"] != "project_level/" + relative:
            raise ValueError(f"source member differs from repository path: {relative}")
        target = ensure_target(ROOT, relative)
        if target.is_symlink() or not target.is_file():
            raise FileNotFoundError(f"baseline file missing or nonregular: {target}")
        if (str(target.stat().st_size) != row["bytes"]
                or digest_file(target) != row["sha256"]):
            raise ValueError(f"baseline output hash/size mismatch: {relative}")
        grouped[row["point_id"]].append(row)
    expected_index = make_index(points, files)
    if index != expected_index:
        raise ValueError("baseline index counts, hashes, or ordering differ from the file manifest")
    for row in index:
        directory = ensure_target(ROOT, row["repository_directory"] + "/placeholder").parent
        actual = set()
        for path in directory.rglob("*"):
            if path.is_symlink():
                raise ValueError(f"symlink inside baseline repository: {path}")
            if path.is_file():
                actual.add(path.relative_to(ROOT).as_posix())
        listed = {record["repository_file"] for record in grouped[row["point_id"]]}
        if actual != listed:
            raise ValueError(f"baseline repository contains unlisted/missing files: {directory}")
    if archive_path is not None:
        archive_hash = digest_file(archive_path)
        if archive_hash != SOURCE_SHA256:
            raise ValueError(f"unexpected source ZIP SHA-256: {archive_hash}")
        with zipfile.ZipFile(archive_path) as archive:
            selected = validate_archive(archive, points)
            by_member = {row["source_member"]: row for row in files}
            if {name for name, *_ in selected} != set(by_member):
                raise ValueError("source ZIP baseline members differ from file manifest")
            for name, info, _, _ in selected:
                data = archive.read(info)
                row = by_member[name]
                if len(data) != int(row["bytes"]) or hashlib.sha256(data).hexdigest() != row["sha256"]:
                    raise ValueError(f"source ZIP member differs from manifest: {name}")
    print(f"Verified {len(index)} baseline repositories, {len(files)} files" +
          (" against source ZIP" if archive_path is not None else " from artifact only"))


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("mode", choices=("import", "verify"))
    parser.add_argument("--archive", type=Path, help="source ZIP; required for import and optional for verify")
    args = parser.parse_args()
    points = expected_points()
    if args.mode == "import":
        if args.archive is None:
            parser.error("import requires --archive PATH")
        import_baselines(args.archive, points)
        verify_baselines(points, args.archive)
    else:
        verify_baselines(points, args.archive)


if __name__ == "__main__":
    main()
