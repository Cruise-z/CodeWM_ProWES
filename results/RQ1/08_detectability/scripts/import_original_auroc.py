#!/usr/bin/env python3
"""Verify and stage the recovered original AUROC archive without changing scores.

The source ZIP is preserved byte-for-byte.  Its CSV/JSON summaries and aggregate
logs are made directly browsable, while repository snapshots remain in the ZIP.
Every normalized score row points to its original detector payload and source
member inside the preserved archive.
"""

from __future__ import annotations

import argparse
import ast
from collections import Counter, defaultdict
import csv
import hashlib
import io
import json
import math
from pathlib import Path, PurePosixPath
import re
import shutil
import stat
import zipfile


EXPECTED_ARCHIVE_SHA256 = "fb5f82e54805af74333941d861bf685fa558b2ec18498959c9b19562a4b935f0"
ROOT = Path(__file__).resolve().parents[1] / "original_auroc"
SEEDS = tuple(range(100, 120))
STRENGTHS = (0.0, 0.5, 1.0, 2.0, 3.0)
PROJECTS = ("brick_breaker_game", "flappy_bird_java", "tiny_calculator", "tiny_snake_game")
METHODS = ("wllm", "sweet", "ewd", "stone", "waterfall")
FIELDS = {"wllm": "z_score", "sweet": "z_score", "ewd": "score",
          "stone": "score", "waterfall": "q_score"}
SCORE_FIELDS = (
    "project", "method", "seed", "strength", "label", "score",
    "source_csv", "source_csv_sha256", "original_results_path",
    "detector_member", "detector_sha256", "detector_score_field",
    "source_member", "source_sha256",
)
PARTIAL_FIELDS = (
    "project", "method", "seed", "strength", "detector_score", "detector_member",
    "detector_sha256", "source_member", "source_sha256", "reason",
)


def digest(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def file_digest(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def csv_bytes(fields: tuple[str, ...], rows: list[dict]) -> bytes:
    stream = io.StringIO(newline="")
    writer = csv.DictWriter(stream, fieldnames=fields, lineterminator="\n")
    writer.writeheader()
    writer.writerows(rows)
    return stream.getvalue().encode("utf-8")


def member_is_safe(info: zipfile.ZipInfo) -> bool:
    path = PurePosixPath(info.filename)
    return (not path.is_absolute() and not info.filename.startswith("/")
            and not any(part in {"", ".", ".."} for part in path.parts)
            and not ":" in path.parts[0] and "\\" not in info.filename
            and not stat.S_ISLNK(info.external_attr >> 16)
            and not info.flag_bits & 1)


def score_from_payload(data: bytes, method: str) -> float:
    obj = ast.literal_eval(data.decode("utf-8"))
    if not isinstance(obj, dict):
        raise ValueError("detector payload is not a dictionary")
    field = FIELDS[method]
    values = [float(payload[field]) for payload in obj.values()
              if isinstance(payload, dict) and field in payload]
    if len(values) != 1 or not math.isfinite(values[0]):
        raise ValueError(f"expected one finite {field} in detector payload")
    return values[0]


def auroc(pos: list[float], neg: list[float]) -> float:
    if not pos or not neg:
        raise ValueError("both classes are required")
    return sum(1.0 if p > n else 0.5 if p == n else 0.0
               for p in pos for n in neg) / (len(pos) * len(neg))


def state_key_from_member(name: str) -> tuple[str, str]:
    parts = PurePosixPath(name).parts
    if len(parts) not in {6, 7, 8} or parts[:1] != ("AUROC",):
        raise ValueError(f"unexpected point member path: {name}")
    return parts[-4], parts[-3]


def collect(archive: zipfile.ZipFile) -> tuple[list[dict], list[dict], dict, dict[str, bytes]]:
    infos = archive.infolist()
    names = [info.filename for info in infos]
    if len(names) != len(set(names)) or not all(member_is_safe(info) for info in infos):
        raise ValueError("unsafe or duplicate ZIP member")
    if archive.testzip() is not None:
        raise ValueError("ZIP CRC verification failed")
    members = {info.filename for info in infos if not info.is_dir()}
    sidecars: dict[tuple[str, str], str] = {}
    for name in members:
        if name.endswith("_wm_detRes.txt") and not PurePosixPath(name).name.startswith("pom_"):
            key = state_key_from_member(name)
            if key in sidecars:
                raise ValueError(f"duplicate source detector payload: {key}")
            sidecars[key] = name
    if len(sidecars) != 1970:
        raise ValueError(f"expected 1970 distinct source detector payloads, found {len(sidecars)}")

    output_files: dict[str, bytes] = {}
    rows: list[dict] = []
    coverage: dict[str, dict] = {}
    used: set[tuple[str, str]] = set()
    csv_names = sorted(name for name in members if PurePosixPath(name).name.startswith("det_eval_")
                       and name.endswith(".csv"))
    if len(csv_names) != 19:
        raise ValueError(f"expected 19 original CSVs, found {len(csv_names)}")
    for csv_name in csv_names:
        raw_csv = archive.read(csv_name)
        csv_rows = list(csv.DictReader(io.StringIO(raw_csv.decode("utf-8-sig"))))
        if len(csv_rows) != 100:
            raise ValueError(f"expected 100 rows in {csv_name}")
        summary_name = csv_name[:-4] + "_summary.json"
        if summary_name not in members:
            raise ValueError(f"missing paired summary: {summary_name}")
        summary = json.loads(archive.read(summary_name))
        project, method = summary["project"], summary["method"]
        group = f"{project}/{method}"
        if project not in PROJECTS or method not in METHODS or group in coverage:
            raise ValueError(f"invalid or duplicate project/method: {group}")
        if tuple(summary["seeds"]) != SEEDS or tuple(map(float, summary["strengths"])) != STRENGTHS:
            raise ValueError(f"unexpected seed/strength grid in {summary_name}")
        if summary["score_field"] != FIELDS[method] or summary.get("detres_agg") != "mean":
            raise ValueError(f"unexpected score rule in {summary_name}")
        found_states: set[tuple[int, float]] = set()
        values: dict[float, list[float]] = defaultdict(list)
        for row in csv_rows:
            seed, strength, label = int(row["seed"]), float(row["strength"]), int(row["label"])
            score = float(row["score"])
            if seed not in SEEDS or strength not in STRENGTHS or label != int(strength > 0):
                raise ValueError(f"invalid state/label in {csv_name}: {row}")
            if not math.isfinite(score) or (seed, strength) in found_states:
                raise ValueError(f"duplicate or nonfinite score in {csv_name}: {row}")
            found_states.add((seed, strength))
            path_parts = PurePosixPath(row["path"]).parts
            key = path_parts[-2], path_parts[-1]
            member = sidecars.get(key)
            if member is None or key in used:
                raise ValueError(f"missing or reused detector payload for {row['path']}")
            if f"rngS={seed}" not in key[0] or key[1] != f"{project}_{int(strength) if strength.is_integer() else strength}":
                raise ValueError(f"CSV path disagrees with state: {row['path']}")
            payload = archive.read(member)
            observed = score_from_payload(payload, method)
            if observed != score:
                raise ValueError(f"CSV and detector score differ: {csv_name}, {row}")
            source = member[:-len("_wm_detRes.txt")] + "_wm.java"
            if source not in members:
                raise ValueError(f"missing generated source: {source}")
            used.add(key)
            values[strength].append(score)
            rows.append({
                "project": project, "method": method, "seed": seed,
                "strength": strength, "label": label, "score": row["score"],
                "source_csv": csv_name, "source_csv_sha256": digest(raw_csv),
                "original_results_path": row["path"],
                "detector_member": member, "detector_sha256": digest(payload),
                "detector_score_field": FIELDS[method],
                "source_member": source, "source_sha256": digest(archive.read(source)),
            })
        if found_states != {(seed, strength) for seed in SEEDS for strength in STRENGTHS}:
            raise ValueError(f"incomplete CSV grid: {csv_name}")
        neg = values[0.0]
        positive = [x for strength in STRENGTHS[1:] for x in values[strength]]
        if abs(auroc(positive, neg) - float(summary["overall"]["auroc"])) > 1e-12:
            raise ValueError(f"pooled AUROC mismatch: {summary_name}")
        for item in summary["per_strength"]:
            strength = float(item["strength"])
            if abs(auroc(values[strength], neg) - float(item["auroc"])) > 1e-12:
                raise ValueError(f"per-strength AUROC mismatch: {summary_name}, {strength}")
        coverage[group] = {"status": "complete", "rows": 100, "csv": csv_name,
                           "summary": summary_name, "source_payloads_verified": 100}
        output_files[f"raw_metrics/{PurePosixPath(csv_name).name}"] = raw_csv
        output_files[f"raw_metrics/{PurePosixPath(summary_name).name}"] = archive.read(summary_name)

    if len(rows) != 1900 or len(coverage) != 19:
        raise ValueError("complete groups do not account for 1900 rows")
    partial: list[dict] = []
    for key in sorted(sidecars.keys() - used):
        member = sidecars[key]
        if not key[0].startswith("tiny_snake_game_wllm_"):
            raise ValueError(f"unaccounted detector payload: {member}")
        seed_match = re.search(r"rngS=(\d+)", key[0])
        strength_match = re.fullmatch(r"tiny_snake_game_(\d+(?:\.\d+)?)", key[1])
        if seed_match is None or strength_match is None:
            raise ValueError(f"cannot parse partial state: {member}")
        seed, strength = int(seed_match.group(1)), float(strength_match.group(1))
        if seed not in SEEDS or strength not in STRENGTHS:
            raise ValueError(f"unexpected partial state: {member}")
        source = member[:-len("_wm_detRes.txt")] + "_wm.java"
        if source not in members:
            raise ValueError(f"missing partial source: {source}")
        payload = archive.read(member)
        partial.append({
            "project": "tiny_snake_game", "method": "wllm", "seed": seed,
            "strength": strength, "detector_score": repr(score_from_payload(payload, "wllm")),
            "detector_member": member, "detector_sha256": digest(payload),
            "source_member": source, "source_sha256": digest(archive.read(source)),
            "reason": "No original CSV/summary; raw points do not reproduce published Snake/WLLM values",
        })
    if len(partial) != 70:
        raise ValueError(f"expected 70 partial Snake/WLLM states, found {len(partial)}")
    partial_states = {(int(row["seed"]), float(row["strength"])) for row in partial}
    if len(partial_states) != 70:
        raise ValueError("duplicate partial Snake/WLLM state")
    missing = sorted((seed, strength) for seed in SEEDS for strength in STRENGTHS
                     if (seed, strength) not in partial_states)
    coverage["tiny_snake_game/wllm"] = {
        "status": "partial_unreconciled", "rows": 70, "csv": None, "summary": None,
        "missing_states": [{"seed": seed, "strength": strength} for seed, strength in missing],
    }
    if len(missing) != 30:
        raise ValueError("unexpected partial missing count")

    log_names = sorted(name for name in members if PurePosixPath(name).name.startswith("log")
                       and name.endswith(".txt"))
    if len(log_names) != 10:
        raise ValueError(f"expected 10 aggregate logs, found {len(log_names)}")
    for name in log_names:
        relative = PurePosixPath(name).relative_to("AUROC")
        output_files[f"raw_logs/{relative.as_posix()}"] = archive.read(name)
    rows.sort(key=lambda item: (item["project"], item["method"], int(item["seed"]), float(item["strength"])))
    partial.sort(key=lambda item: (int(item["seed"]), float(item["strength"])))
    report = {
        "schema_version": 1, "source_archive_sha256": EXPECTED_ARCHIVE_SHA256,
        "source_archive_members": len(infos), "source_archive_files": len(members),
        "complete_groups": 19, "complete_score_rows": len(rows),
        "complete_score_sidecar_matches": len(rows), "partial_groups": 1,
        "partial_snake_wllm_rows": len(partial), "partial_snake_wllm_missing_states": len(missing),
        "groups": dict(sorted(coverage.items())),
        "notes": ["The nested Snake/WLLM ZIP duplicates the 70 outer point snapshots.",
                  "RDSC high-resolution scores are absent.",
                  "No Docker/mvn test evidence or three-file Java protocol files are present."],
    }
    return rows, partial, report, output_files


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--source", type=Path, required=True, help="original AUROC.zip")
    parser.add_argument("--output", type=Path, default=ROOT)
    parser.add_argument("--verify", action="store_true", help="read-only check against staged evidence")
    args = parser.parse_args()
    source = args.source.resolve()
    if file_digest(source) != EXPECTED_ARCHIVE_SHA256:
        raise ValueError("AUROC.zip SHA-256 differs from the audited source")
    with zipfile.ZipFile(source) as archive:
        rows, partial, report, output_files = collect(archive)
    out = args.output.resolve()
    expected = {
        "source/AUROC.zip": None,
        **output_files,
        "derived/per_sample_file_scores.csv": csv_bytes(SCORE_FIELDS, rows),
        "derived/partial_snake_wllm.csv": csv_bytes(PARTIAL_FIELDS, partial),
        "derived/coverage.json": (json.dumps(report, ensure_ascii=False, indent=2) + "\n").encode("utf-8"),
    }
    if args.verify:
        for relative, data in sorted(expected.items()):
            path = out / relative
            if not path.is_file():
                raise ValueError(f"staged evidence missing: {path}")
            if data is None:
                if file_digest(path) != EXPECTED_ARCHIVE_SHA256:
                    raise ValueError("staged AUROC.zip SHA-256 differs from audited source")
            elif path.read_bytes() != data:
                raise ValueError(f"staged evidence differs from source archive: {path}")
        print(json.dumps({"verified": True, "staged_files": len(expected),
                          "complete_groups": 19, "complete_rows": len(rows),
                          "partial_snake_wllm_rows": len(partial)}, sort_keys=True))
        return
    (out / "source").mkdir(parents=True, exist_ok=True)
    copied = out / "source/AUROC.zip"
    if copied.exists() and file_digest(copied) != EXPECTED_ARCHIVE_SHA256:
        raise ValueError("an existing staged AUROC.zip differs from the audited source")
    if not copied.exists():
        shutil.copyfile(source, copied)
    for relative, data in sorted(output_files.items()):
        path = out / relative
        path.parent.mkdir(parents=True, exist_ok=True)
        if path.exists() and path.read_bytes() != data:
            raise ValueError(f"existing staged raw evidence differs: {path}")
        if not path.exists():
            path.write_bytes(data)
    for relative, data in expected.items():
        if relative.startswith("derived/"):
            path = out / relative
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_bytes(data)
    print(json.dumps({"output": str(out), "archive_sha256": EXPECTED_ARCHIVE_SHA256,
                      "complete_groups": 19, "complete_rows": len(rows),
                      "partial_snake_wllm_rows": len(partial)}, sort_keys=True))


if __name__ == "__main__":
    main()
