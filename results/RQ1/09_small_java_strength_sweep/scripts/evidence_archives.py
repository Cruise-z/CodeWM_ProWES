#!/usr/bin/env python3
"""Package and safely extract the small-Java per-batch evidence archives."""

from __future__ import annotations

import argparse
import hashlib
import json
import os
import stat
import tempfile
import zipfile
from pathlib import Path, PurePosixPath


INDEX_NAME = "ARCHIVES.json"
MANIFEST_NAME = "MANIFEST.json"


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def safe_name(name: str) -> PurePosixPath:
    if not name or "\\" in name or name.startswith("/") or "//" in name:
        raise ValueError(f"Unsafe archive path: {name!r}")
    value = PurePosixPath(name)
    if (value.is_absolute() or any(part in {"", ".", ".."} for part in value.parts)
            or value.as_posix() != name):
        raise ValueError(f"Unsafe archive path: {name!r}")
    return value


def manifest_batches(evidence: Path) -> list[str]:
    document = json.loads((evidence / MANIFEST_NAME).read_text(encoding="utf-8"))
    batches = document.get("batches")
    if not isinstance(batches, list) or not batches:
        raise ValueError("Missing batch list in MANIFEST.json")
    if len(batches) != len(set(batches)) or document.get("batch_count") != len(batches):
        raise ValueError("Invalid batch count in MANIFEST.json")
    for name in batches:
        if not isinstance(name, str):
            raise ValueError("Non-string batch path in MANIFEST.json")
        safe_name(name)
    return batches


def batch_files(batch: Path) -> list[Path]:
    files: list[Path] = []
    for directory, dirs, names in os.walk(batch, followlinks=False):
        for name in dirs:
            if (Path(directory) / name).is_symlink():
                raise ValueError(f"Linked evidence directory: {Path(directory) / name}")
        for name in names:
            path = Path(directory) / name
            if path.is_symlink() or not path.is_file():
                raise ValueError(f"Linked or non-file evidence member: {path}")
            files.append(path)
    return sorted(files)


def write_archive(evidence: Path, batch_name: str, archive: Path) -> dict:
    batch = evidence / batch_name
    if not batch.is_dir():
        raise ValueError(f"Missing batch directory: {batch}")
    files = batch_files(batch)
    if not files or not (batch / "batch_config.json").is_file():
        raise ValueError(f"Incomplete batch evidence: {batch}")
    archive.parent.mkdir(parents=True, exist_ok=True)
    temporary = archive.with_suffix(".zip.tmp")
    hashes: dict[str, str] = {}
    bytes_total = 0
    try:
        with zipfile.ZipFile(temporary, "w", compression=zipfile.ZIP_DEFLATED,
                             compresslevel=6, allowZip64=True) as destination:
            for source in files:
                name = source.relative_to(evidence).as_posix()
                safe_name(name)
                payload = source.read_bytes()
                bytes_total += len(payload)
                hashes[name] = hashlib.sha256(payload).hexdigest()
                member = zipfile.ZipInfo(name, date_time=(1980, 1, 1, 0, 0, 0))
                member.compress_type = zipfile.ZIP_DEFLATED
                member.external_attr = (stat.S_IFREG | 0o644) << 16
                destination.writestr(member, payload, compress_type=zipfile.ZIP_DEFLATED,
                                     compresslevel=6)
        with zipfile.ZipFile(temporary) as check:
            names = check.namelist()
            if len(names) != len(hashes) or set(names) != set(hashes):
                raise ValueError(f"Archive inventory mismatch: {temporary}")
            for name in names:
                if hashlib.sha256(check.read(name)).hexdigest() != hashes[name]:
                    raise ValueError(f"Archive payload mismatch: {temporary}!{name}")
        temporary.replace(archive)
    finally:
        temporary.unlink(missing_ok=True)
    return {"batch": batch_name, "path": archive.relative_to(evidence).as_posix(),
            "sha256": sha256(archive), "bytes": archive.stat().st_size,
            "member_count": len(files), "uncompressed_bytes": bytes_total}


def pack(evidence: Path) -> dict:
    batches = manifest_batches(evidence)
    archive_root = evidence / "archives"
    if (evidence / INDEX_NAME).exists():
        raise ValueError("Archive index already exists; refusing to overwrite")
    records = []
    for number, name in enumerate(batches, 1):
        archive = archive_root / f"{name}.zip"
        records.append(write_archive(evidence, name, archive))
        if number % 20 == 0 or number == len(batches):
            print(f"packaged {number}/{len(batches)} batches", flush=True)
    index = {"schema_version": 1, "batch_count": len(batches), "archives": records}
    (evidence / INDEX_NAME).write_text(json.dumps(index, indent=2, sort_keys=True)
                                       + "\n", encoding="utf-8")
    return index


def extract_archives(evidence: Path, destination: Path) -> Path:
    """Verify each archive, then restore the original tree under destination."""
    batches = manifest_batches(evidence)
    index = json.loads((evidence / INDEX_NAME).read_text(encoding="utf-8"))
    records = index.get("archives")
    if (index.get("schema_version") != 1 or index.get("batch_count") != len(batches)
            or not isinstance(records, list) or len(records) != len(batches)):
        raise ValueError("Invalid per-batch archive index")
    indexed = {row.get("batch"): row for row in records if isinstance(row, dict)}
    if len(indexed) != len(records) or set(indexed) != set(batches):
        raise ValueError("Archive index does not match the batch manifest")
    actual_archives = {path.relative_to(evidence).as_posix()
                       for path in (evidence / "archives").rglob("*.zip")}
    expected_archives = {f"archives/{name}.zip" for name in batches}
    if actual_archives != expected_archives:
        raise ValueError("Archive file coverage differs from the batch manifest")
    destination.mkdir(parents=True, exist_ok=True)
    (destination / MANIFEST_NAME).write_bytes((evidence / MANIFEST_NAME).read_bytes())
    for name in batches:
        row = indexed[name]
        expected_path = f"archives/{name}.zip"
        if row.get("path") != expected_path:
            raise ValueError(f"Wrong archive path for {name}")
        archive = evidence / expected_path
        if (archive.is_symlink() or not archive.is_file()
                or archive.stat().st_size != row.get("bytes")
                or sha256(archive) != row.get("sha256")):
            raise ValueError(f"Archive checksum mismatch: {archive}")
        with zipfile.ZipFile(archive) as source:
            infos = source.infolist()
            if not infos or len(infos) != row.get("member_count"):
                raise ValueError(f"Archive member count mismatch: {archive}")
            seen: set[str] = set()
            uncompressed_bytes = 0
            for member in infos:
                member_name = member.filename
                safe_name(member_name)
                if (not member_name.startswith(name + "/") or member_name in seen
                        or member.is_dir()):
                    raise ValueError(f"Unexpected archive member: {archive}!{member_name}")
                mode = member.external_attr >> 16
                if mode and not stat.S_ISREG(mode):
                    raise ValueError(f"Non-regular archive member: {archive}!{member_name}")
                seen.add(member_name)
                uncompressed_bytes += member.file_size
                if uncompressed_bytes > row.get("uncompressed_bytes", -1):
                    raise ValueError(f"Uncompressed archive size exceeds index: {archive}")
                target = destination / member_name
                target.parent.mkdir(parents=True, exist_ok=True)
                with source.open(member) as src, target.open("xb") as dst:
                    while block := src.read(1024 * 1024):
                        dst.write(block)
            if uncompressed_bytes != row.get("uncompressed_bytes"):
                raise ValueError(f"Uncompressed archive size mismatch: {archive}")
    return destination


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--evidence", type=Path,
                        default=Path(__file__).resolve().parents[1] / "per_strength_evidence")
    parser.add_argument("--pack", action="store_true", help="package intact batch directories")
    parser.add_argument("--verify", action="store_true", help="check and extract all archives")
    args = parser.parse_args()
    if args.pack == args.verify:
        parser.error("choose exactly one of --pack or --verify")
    if args.pack:
        index = pack(args.evidence)
        print(f"Created {index['batch_count']} verified archives")
    else:
        with tempfile.TemporaryDirectory(prefix="rq1-small-java-archives-") as temporary:
            extract_archives(args.evidence, Path(temporary))
        print(f"Verified {len(manifest_batches(args.evidence))} batch archives")


if __name__ == "__main__":
    main()
