#!/usr/bin/env python3
"""Extract or verify selected RQ1 evaluation logs as standalone text files.

The point CSV is the selection ledger. Every output file retains the selected
log's directory hierarchy and byte content; only its extension changes to .txt.
"""

from __future__ import annotations

import argparse
from collections import Counter
from contextlib import ExitStack
import csv
import hashlib
import json
import os
from pathlib import Path, PurePosixPath
import shutil
import tempfile
import zipfile


SWEEP = Path(__file__).resolve().parents[1]
DEFAULT_MASTER = SWEEP / "data/watermark_points.csv"
DEFAULT_AUDIT = SWEEP / "audit/classification_audit.csv"
MANIFEST_COLUMNS = (
    "watermark_method", "project", "language", "seed_group", "method_config",
    "strength", "category", "log_category", "classification_source",
    "source_log", "output_txt", "bytes", "sha256",
)


def file_sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def read_rows(path: Path) -> list[dict[str, str]]:
    with path.open("r", newline="", encoding="utf-8") as stream:
        return list(csv.DictReader(stream))


def checked_log_path(row: dict[str, str]) -> PurePosixPath:
    raw = row["evaluation_log"]
    path = PurePosixPath(raw)
    parts = path.parts
    if (
        path.is_absolute() or ".." in parts or len(parts) < 7
        or parts[0] != row["project"]
        or parts[1] != f"{row['project']}_{row['language']}"
        or parts[2] != "results" or path.name != "evaluation.log"
        or (
            (parts[3] != row["method_config"])
            and not (
                len(parts) > 4 and parts[3] == row["seed_group"]
                and parts[4] == row["method_config"]
            )
        )
        or "DTResults" not in parts
    ):
        raise ValueError(f"Invalid point log path: {raw}")
    return path


def copy_and_hash(source, target: Path) -> tuple[int, str]:
    target.parent.mkdir(parents=True, exist_ok=True)
    digest = hashlib.sha256()
    size = 0
    with target.open("xb") as dest:
        while chunk := source.read(1024 * 1024):
            dest.write(chunk)
            digest.update(chunk)
            size += len(chunk)
    return size, digest.hexdigest()


def hash_stream(source) -> tuple[int, str]:
    digest = hashlib.sha256()
    size = 0
    while chunk := source.read(1024 * 1024):
        digest.update(chunk)
        size += len(chunk)
    return size, digest.hexdigest()


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--master", type=Path, default=DEFAULT_MASTER)
    parser.add_argument("--audit", type=Path, default=DEFAULT_AUDIT)
    parser.add_argument(
        "--source-archive", type=Path,
        help="Complete source ZIP containing project_level/<selected evaluation.log>",
    )
    parser.add_argument("--output", type=Path, default=SWEEP / "per_strength_evidence")
    parser.add_argument("--expected-count", type=int,
                        help="Optional check for the expected number of classified Docker logs")
    parser.add_argument(
        "--refresh-manifest", action="store_true",
        help="Verify existing evaluation.txt files and update metadata without copying logs",
    )
    args = parser.parse_args()
    if not args.refresh_manifest and args.source_archive is None:
        parser.error("--source-archive is required when extracting logs")

    master = read_rows(args.master)
    audit = read_rows(args.audit)
    if (args.expected_count is not None and len(master) != args.expected_count) or len(audit) != len(master):
        raise ValueError(f"Unexpected point coverage: master={len(master)}, audit={len(audit)}")
    audit_by_path = {row["evaluation_log"]: row for row in audit}
    if len(audit_by_path) != len(audit):
        raise ValueError("Duplicate paths in classification audit")
    paths = [checked_log_path(row) for row in master]
    if len(set(paths)) != len(paths) or set(map(str, paths)) != set(audit_by_path):
        raise ValueError("Master and audit point logs are not one-to-one")
    if args.refresh_manifest and not args.output.is_dir():
        raise FileNotFoundError(f"Existing point log folder is missing: {args.output}")
    if not args.refresh_manifest and args.output.exists():
        raise FileExistsError(f"Output already exists: {args.output}")

    args.output.parent.mkdir(parents=True, exist_ok=True)
    stage = Path(tempfile.mkdtemp(prefix=".per_strength_evidence_build_", dir=args.output.parent))
    manifest: list[dict[str, str | int]] = []
    try:
        with ExitStack() as stack:
            archive = None if args.refresh_manifest else stack.enter_context(zipfile.ZipFile(args.source_archive))
            names = set() if archive is None else set(archive.namelist())
            for row, relative in zip(master, paths, strict=True):
                audit_row = audit_by_path[str(relative)]
                evidence = json.loads(audit_row["evidence_json"])
                expected_hash = evidence["log_sha256"]
                expected_size = int(evidence["log_bytes"])
                if row["log_category"] != audit_row["category"]:
                    raise ValueError(f"Direct log category disagrees with audit: {relative}")

                member = f"project_level/{relative}"
                output_relative = relative.with_name("evaluation.txt")
                target_root = args.output if args.refresh_manifest else stage
                target = target_root.joinpath(*output_relative.parts)
                if args.refresh_manifest:
                    with target.open("rb") as source:
                        size, digest = hash_stream(source)
                else:
                    if member not in names:
                        raise FileNotFoundError(f"Source ZIP has no selected log: {member}")
                    with archive.open(member) as source:
                        size, digest = copy_and_hash(source, target)
                if size != expected_size or digest != expected_hash:
                    raise ValueError(f"Extracted log differs from classification audit: {relative}")
                manifest.append({
                    "watermark_method": row["watermark_method"],
                    "project": row["project"],
                    "language": row["language"],
                    "seed_group": row["seed_group"],
                    "method_config": row["method_config"],
                    "strength": row["strength"],
                    "category": row["category"],
                    "log_category": row["log_category"],
                    "classification_source": row["classification_source"],
                    "source_log": member,
                    "output_txt": output_relative.as_posix(),
                    "bytes": size,
                    "sha256": digest,
                })

        if args.refresh_manifest:
            actual = {
                path.relative_to(args.output).as_posix()
                for path in args.output.rglob("evaluation.txt")
            }
            selected = {str(path.with_name("evaluation.txt")) for path in paths}
            if actual != selected:
                raise ValueError(
                    f"Existing folder does not match the selected logs: "
                    f"missing={len(selected - actual)}, extra={len(actual - selected)}"
                )

        with (stage / "manifest.csv").open("w", newline="", encoding="utf-8") as stream:
            writer = csv.DictWriter(stream, fieldnames=MANIFEST_COLUMNS)
            writer.writeheader()
            writer.writerows(manifest)
        report = {
            "selected_point_logs": len(manifest),
            "category_counts": dict(Counter(str(r["category"]) for r in manifest)),
            "log_category_counts": dict(Counter(str(r["log_category"]) for r in manifest)),
            "uncompressed_log_bytes": sum(int(r["bytes"]) for r in manifest),
            "master_sha256": file_sha256(args.master),
            "classification_audit_sha256": file_sha256(args.audit),
            "manifest_sha256": file_sha256(stage / "manifest.csv"),
            "content_verified_against_classification_audit": True,
        }
        (stage / "extraction_report.json").write_text(
            json.dumps(report, indent=2, sort_keys=True) + "\n", encoding="utf-8"
        )
        readme = (
            "# RQ1 per-strength evidence: Docker logs\n\n"
            "This folder contains the `evaluation.log` for every point with an execution log "
            "listed in `data/watermark_points.csv`, saved byte for byte as `evaluation.txt`. "
            "Its directory path identifies the project, language, method configuration, "
            "strength, and evaluation run. `manifest.csv` maps every text file to its "
            "source log, point labels, byte count, and SHA-256 hash. `log_category` is the "
            "direct outcome from the execution log; `category` is the analysis label. "
            "Every classified Docker log is included in the aggregates.\n\n"
            "The `evaluation.txt` files are execution logs, not watermark detector "
            "scores. Only strengths with a selected Docker execution log have an "
            "`evaluation.txt`; repository snapshots and generation-status records "
            "use separate manifests in this evidence folder.\n"
        )
        if not args.refresh_manifest:
            (stage / "README.md").write_text(readme, encoding="utf-8")
        if args.refresh_manifest:
            # Preserve the combined point-evidence README when refreshing only
            # the Docker-log inventory.
            for name in ("manifest.csv", "extraction_report.json"):
                os.replace(stage / name, args.output / name)
            stage.rmdir()
        else:
            stage.rename(args.output)
        print(json.dumps(report, indent=2, sort_keys=True))
    except BaseException:
        shutil.rmtree(stage)
        raise


if __name__ == "__main__":
    main()
