#!/usr/bin/env python3
"""Pack and verify the published repository snapshots, one ZIP per batch.

Docker evaluation logs and the original per-file CSV manifests stay outside the
archives. ZIP member names are paths relative to the batch configuration, so
each strength and generated repository remains identifiable.
"""

from __future__ import annotations

import argparse
from collections import defaultdict
import csv
import hashlib
import os
from pathlib import Path, PurePosixPath
import stat
import tempfile
import zipfile


ROOT = Path(__file__).resolve().parents[1] / "per_strength_evidence"
ARCHIVE_DIR = ROOT / "snapshot_archives"
INDEX = ROOT / "snapshot_archive_index.csv"
MANIFESTS = (ROOT / "repository_manifest.csv", ROOT / "baseline_repository_manifest.csv")
COLUMNS = ("batch_directory", "archive_file", "file_count", "payload_bytes", "archive_bytes", "archive_sha256")
ZIP_DATE = (1980, 1, 1, 0, 0, 0)


def sha256(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def file_sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def safe_relative(raw: str) -> PurePosixPath:
    if (not raw or raw.startswith("/") or "\\" in raw or "\0" in raw
            or any(part in ("", ".", "..") for part in raw.split("/"))):
        raise ValueError(f"unsafe relative path: {raw!r}")
    return PurePosixPath(raw)


def batch_member(repository_file: str) -> tuple[str, str]:
    parts = safe_relative(repository_file).parts
    if len(parts) < 7 or parts[2] != "results" or parts[1] != f"{parts[0]}_{parts[1].rsplit('_', 1)[-1]}":
        raise ValueError(f"unexpected repository path: {repository_file}")
    configs = [index for index, part in enumerate(parts) if "_rngS=" in part]
    if len(configs) != 1 or configs[0] not in (3, 4) or len(parts) < configs[0] + 4:
        raise ValueError(f"missing or ambiguous batch configuration: {repository_file}")
    index = configs[0]
    if not parts[index + 1].rsplit("_", 1)[-1].replace(".", "", 1).isdigit():
        raise ValueError(f"missing strength directory: {repository_file}")
    return "/".join(parts[:index + 1]), "/".join(parts[index + 1:])


def archive_relative(batch: str) -> str:
    path = safe_relative(batch)
    return (PurePosixPath("snapshot_archives") / path.parent / f"{path.name}.zip").as_posix()


def expected_groups(root: Path = ROOT) -> dict[str, list[dict[str, str]]]:
    groups: dict[str, list[dict[str, str]]] = defaultdict(list)
    seen: set[str] = set()
    for manifest in (root / "repository_manifest.csv", root / "baseline_repository_manifest.csv"):
        with manifest.open(newline="", encoding="utf-8") as stream:
            for row in csv.DictReader(stream):
                relative = safe_relative(row["repository_file"]).as_posix()
                if relative in seen:
                    raise ValueError(f"duplicate repository manifest file: {relative}")
                seen.add(relative)
                batch, member = batch_member(relative)
                if not member:
                    raise ValueError(f"missing ZIP member path: {relative}")
                groups[batch].append({"repository_file": relative, "member": member,
                                      "sha256": row["sha256"], "bytes": row["bytes"]})
    if len(groups) != 302 or len(seen) != 176276:
        raise ValueError(f"snapshot coverage differs: {len(groups)} batches, {len(seen)} files")
    for records in groups.values():
        records.sort(key=lambda row: row["member"])
    return dict(sorted(groups.items()))


def read_index(index_path: Path = INDEX) -> dict[str, dict[str, str]]:
    with index_path.open(newline="", encoding="utf-8") as stream:
        reader = csv.DictReader(stream)
        if tuple(reader.fieldnames or ()) != COLUMNS:
            raise ValueError("snapshot archive index columns differ")
        rows = list(reader)
    by_batch = {row["batch_directory"]: row for row in rows}
    if len(by_batch) != len(rows):
        raise ValueError("duplicate snapshot archive index batch")
    for batch, row in by_batch.items():
        safe_relative(batch)
        if row["archive_file"] != archive_relative(batch):
            raise ValueError(f"snapshot archive path differs from batch identity: {batch}")
    return by_batch


def verify_zip(path: Path, records: list[dict[str, str]]) -> None:
    if path.is_symlink() or not path.is_file():
        raise FileNotFoundError(f"snapshot archive missing or symlink: {path}")
    expected = {record["member"]: record for record in records}
    with zipfile.ZipFile(path) as archive:
        infos = archive.infolist()
        names = [info.filename for info in infos]
        if len(names) != len(set(names)) or set(names) != set(expected):
            raise ValueError(f"snapshot ZIP member set differs: {path}")
        for info in infos:
            safe_relative(info.filename)
            mode = stat.S_IFMT(info.external_attr >> 16)
            if info.is_dir() or mode not in (0, stat.S_IFREG):
                raise ValueError(f"nonregular ZIP member: {path}!{info.filename}")
            record = expected[info.filename]
            data = archive.read(info)
            if len(data) != int(record["bytes"]) or sha256(data) != record["sha256"]:
                raise ValueError(f"snapshot ZIP member differs from manifest: {path}!{info.filename}")


def pack(root: Path = ROOT) -> None:
    groups = expected_groups(root)
    rows: list[dict[str, str]] = []
    for batch, records in groups.items():
        relative = archive_relative(batch)
        target = root / relative
        target.parent.mkdir(parents=True, exist_ok=True)
        fd, temporary = tempfile.mkstemp(prefix=f".{target.name}.", suffix=".tmp", dir=target.parent)
        os.close(fd)
        try:
            with zipfile.ZipFile(temporary, "w", compression=zipfile.ZIP_DEFLATED,
                                 compresslevel=6, allowZip64=True) as archive:
                for record in records:
                    source = root / record["repository_file"]
                    if not source.is_file() or source.is_symlink():
                        raise FileNotFoundError(f"snapshot source missing or symlink: {source}")
                    data = source.read_bytes()
                    if len(data) != int(record["bytes"]) or sha256(data) != record["sha256"]:
                        raise ValueError(f"snapshot source differs from manifest: {source}")
                    info = zipfile.ZipInfo(record["member"], date_time=ZIP_DATE)
                    info.compress_type = zipfile.ZIP_DEFLATED
                    info.create_system = 3
                    info.external_attr = (stat.S_IFREG | 0o644) << 16
                    archive.writestr(info, data, compress_type=zipfile.ZIP_DEFLATED, compresslevel=6)
            verify_zip(Path(temporary), records)
            if target.exists():
                if target.is_symlink() or file_sha256(target) != file_sha256(Path(temporary)):
                    raise ValueError(f"existing snapshot ZIP differs: {target}")
            else:
                os.replace(temporary, target)
            rows.append({"batch_directory": batch, "archive_file": relative,
                         "file_count": str(len(records)),
                         "payload_bytes": str(sum(int(row["bytes"]) for row in records)),
                         "archive_bytes": str(target.stat().st_size),
                         "archive_sha256": file_sha256(target)})
        finally:
            if os.path.exists(temporary):
                os.unlink(temporary)
    path = root / "snapshot_archive_index.csv"
    with path.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=COLUMNS, lineterminator="\n")
        writer.writeheader()
        writer.writerows(rows)
    print(f"Packed {sum(int(row['file_count']) for row in rows)} files in {len(rows)} batch ZIPs")


def verify(root: Path = ROOT, *, require_pruned: bool = False) -> None:
    groups = expected_groups(root)
    rows = read_index(root / "snapshot_archive_index.csv")
    if set(rows) != set(groups):
        raise ValueError("snapshot archive index batch set differs from manifests")
    expected_paths = set()
    for batch, records in groups.items():
        row = rows[batch]
        relative = archive_relative(batch)
        if row["archive_file"] != relative or int(row["file_count"]) != len(records):
            raise ValueError(f"snapshot archive index identity/count differs: {batch}")
        if int(row["payload_bytes"]) != sum(int(record["bytes"]) for record in records):
            raise ValueError(f"snapshot archive payload count differs: {batch}")
        path = root / relative
        expected_paths.add(path)
        if path.stat().st_size != int(row["archive_bytes"]) or file_sha256(path) != row["archive_sha256"]:
            raise ValueError(f"snapshot archive size/SHA differs: {batch}")
        verify_zip(path, records)
        if require_pruned and any((root / record["repository_file"]).exists() for record in records):
            raise ValueError(f"loose repository file remains: {batch}")
    actual_paths = set((root / "snapshot_archives").rglob("*.zip"))
    if actual_paths != expected_paths:
        raise ValueError(f"unlisted snapshot ZIPs: extra={len(actual_paths-expected_paths)}, missing={len(expected_paths-actual_paths)}")
    print(f"Verified {sum(len(records) for records in groups.values())} files in {len(groups)} batch ZIPs")


def prune(root: Path = ROOT) -> None:
    verify(root)
    parents: set[Path] = set()
    count = 0
    for records in expected_groups(root).values():
        for record in records:
            source = root / record["repository_file"]
            if source.exists():
                if source.is_symlink() or not source.is_file():
                    raise ValueError(f"unexpected loose snapshot type: {source}")
                source.unlink()
                count += 1
                parents.add(source.parent)
    for parent in sorted(parents, key=lambda p: len(p.parts), reverse=True):
        while parent != root:
            try:
                parent.rmdir()
            except OSError:
                break
            parent = parent.parent
    verify(root, require_pruned=True)
    print(f"Removed {count} verified loose repository files")


class SnapshotStore:
    """Read one published repository file by its original manifest path."""

    def __init__(self, root: Path = ROOT):
        self.root = root
        self.index = read_index(root / "snapshot_archive_index.csv")
        self.open_archives: dict[str, zipfile.ZipFile] = {}

    def __enter__(self) -> "SnapshotStore":
        return self

    def __exit__(self, *_: object) -> None:
        for archive in self.open_archives.values():
            archive.close()
        self.open_archives.clear()

    def _archive(self, batch: str) -> zipfile.ZipFile:
        if batch not in self.index:
            raise KeyError(f"unlisted snapshot batch: {batch}")
        if batch not in self.open_archives:
            path = self.root / self.index[batch]["archive_file"]
            if path.is_symlink() or not path.is_file():
                raise FileNotFoundError(f"snapshot archive missing or symlink: {path}")
            self.open_archives[batch] = zipfile.ZipFile(path)
        return self.open_archives[batch]

    def read_bytes(self, repository_file: str) -> bytes:
        batch, member = batch_member(repository_file)
        return self._archive(batch).read(member)

    def paths_under(self, repository_directory: str) -> set[str]:
        batch, member = batch_member(repository_directory + "/placeholder")
        prefix = member.removesuffix("placeholder")
        return {f"{batch}/{name}" for name in self._archive(batch).namelist() if name.startswith(prefix)}


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("mode", choices=("pack", "verify", "prune"))
    parser.add_argument("--root", type=Path, default=ROOT)
    parser.add_argument("--require-pruned", action="store_true")
    args = parser.parse_args()
    if args.mode == "pack":
        pack(args.root)
    elif args.mode == "prune":
        prune(args.root)
    else:
        verify(args.root, require_pruned=args.require_pruned)


if __name__ == "__main__":
    main()
