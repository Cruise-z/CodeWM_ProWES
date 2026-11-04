#!/usr/bin/env python3
"""Generate auditable RQ1 detector samples in isolated per-sample directories.

The generation entry point here is the configurable artifact copy of codeGen.
The historical DT/eval/detection_eval.py is deliberately not imported: its
generation dependency uses a shared hard-coded MetaGPT workspace.
"""

from __future__ import annotations

import argparse
import ast
import asyncio
import contextlib
import csv
import hashlib
import json
import math
import os
import re
import shutil
import stat
import sys
import traceback
import zipfile
from datetime import datetime, timezone
from pathlib import Path, PurePosixPath
from typing import Any
from urllib.parse import urlsplit
from urllib.request import ProxyHandler, Request, build_opener, urlopen


ARTIFACT = Path(__file__).resolve().parents[1]
METHOD_CODE = ARTIFACT / "RQ1/source/DT/codeGen"
GENERATION_CODE = ARTIFACT / "RQ1/source/reproduct/tools"
FRAMEWORK = ARTIFACT / "RQ1/source/reproduct/framework"
SCHEMA_VERSION = 1


def utc_now() -> str:
    return datetime.now(timezone.utc).isoformat(timespec="seconds")


def process_start_ticks(pid: int) -> int:
    """Record the Linux process birth time so a reused PID cannot mask an interrupted run."""
    stat_fields = Path(f"/proc/{pid}/stat").read_text(encoding="utf-8").split(") ", 1)[1].split()
    return int(stat_fields[19])  # field 22, after the command-name field


def file_sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def tree_sha256(files: dict[str, Path]) -> str:
    """Hash relative file names and contents; excludes incidental file metadata."""
    return tree_sha256_from_hashes({name: file_sha256(path) for name, path in files.items()})


def tree_sha256_from_hashes(file_hashes: dict[str, str]) -> str:
    """Compute the canonical tree hash from recorded per-file SHA-256 values."""
    digest = hashlib.sha256()
    for name, content_hash in sorted(file_hashes.items()):
        digest.update(name.encode("utf-8"))
        digest.update(b"\0")
        digest.update(bytes.fromhex(content_hash))
        digest.update(b"\0")
    return digest.hexdigest()


def directory_sha256(root: Path) -> str:
    files = {
        p.relative_to(root).as_posix(): p
        for p in root.rglob("*")
        if p.is_file() and not p.is_symlink()
    }
    return tree_sha256(files)


def canonical_json(value: Any) -> str:
    return json.dumps(value, sort_keys=True, separators=(",", ":"), ensure_ascii=False)


def write_json(path: Path, value: Any) -> None:
    path.write_text(json.dumps(value, indent=2, sort_keys=True, ensure_ascii=False) + "\n")


def safe_relative_filename(raw: str) -> str:
    path = PurePosixPath(str(raw).replace("\\", "/"))
    if path.is_absolute() or not path.parts or any(part in ("", ".", "..") for part in path.parts):
        raise ValueError(f"unsafe action filename: {raw!r}")
    return path.as_posix()


def inspect_team(team_file: Path) -> tuple[list[str], list[str]]:
    obj = json.loads(team_file.read_text(encoding="utf-8"))
    roles = ((obj.get("env") or {}).get("roles") or {})
    engineer = roles.get("Engineer") or roles.get("engineer") or {}
    todos = engineer.get("code_todos") or []
    names = [safe_relative_filename((item.get("i_context") or {}).get("filename")) for item in todos]
    if not names or len(names) != len(set(names)):
        raise ValueError("team.json has no code actions or duplicate action filenames")
    eligible = [name for name in names if Path(name).name != "pom.xml"]
    if not eligible:
        raise ValueError("team.json has no detector-eligible source actions")
    if len({Path(name).stem + "_wm_detRes.txt" for name in eligible}) != len(eligible):
        raise ValueError("two source actions map to the same detector result name")
    return names, eligible


def inspect_zip(archive: Path, project: str) -> list[zipfile.ZipInfo]:
    with zipfile.ZipFile(archive) as zf:
        entries = zf.infolist()
        if not entries:
            raise ValueError("empty input archive")
        for entry in entries:
            name = PurePosixPath(entry.filename)
            if name.is_absolute() or any(part in ("", ".", "..") for part in name.parts):
                raise ValueError(f"unsafe ZIP member: {entry.filename!r}")
            if not name.parts or name.parts[0] != project:
                raise ValueError(f"ZIP root must be {project!r}: {entry.filename!r}")
            mode = (entry.external_attr >> 16) & 0o170000
            if mode == stat.S_IFLNK:
                raise ValueError(f"ZIP symlink not accepted: {entry.filename!r}")
        return entries


def stage_input(args: argparse.Namespace, working: Path) -> Path:
    if args.input_zip:
        with zipfile.ZipFile(args.input_zip) as zf:
            zf.extractall(working)
    else:
        shutil.copytree(args.input_repo, working / args.project, symlinks=False)
    project_path = working / args.project
    if not project_path.is_dir():
        raise RuntimeError("staged input repository is missing")
    return project_path


def stage_metagpt_assets(run_dir: Path) -> None:
    """Keep MetaGPT's relative prompt/schema writes inside this sample."""
    runtime_package = run_dir / "metagpt"
    runtime_package.mkdir()
    for name in ("prompts", "skills"):
        source = FRAMEWORK / "metagpt" / name
        if source.is_dir():
            shutil.copytree(source, runtime_package / name)


def remove_staged_git_metadata(run_dir: Path, project: str) -> dict[str, Any]:
    """Remove only the nested Git metadata copied into this sample's workspace.

    Generated sources, detector result files, and their recorded hashes remain
    untouched. This runs only after generation has exited and scoring has been
    captured, so GitRepository is no longer using the metadata.
    """
    project_path = run_dir / "working" / project
    expected = (run_dir / "working" / project).resolve()
    if project_path.resolve() != expected or expected.parent != (run_dir / "working").resolve():
        raise ValueError("staged Git cleanup path escaped its run directory")
    git_path = project_path / ".git"
    if not git_path.exists():
        return {"removed": False, "sha256": None}
    if git_path.is_symlink():
        raise ValueError("refusing to remove symlinked staged .git metadata")
    fingerprint = directory_sha256(git_path) if git_path.is_dir() else file_sha256(git_path)
    if git_path.is_dir():
        shutil.rmtree(git_path)
    elif git_path.is_file():
        git_path.unlink()
    else:
        raise ValueError("staged .git is neither a file nor directory")
    return {"removed": True, "sha256": fingerprint}


def generated_file_hashes(inner: Path, names: list[str]) -> dict[str, str]:
    return {
        name: file_sha256(path)
        for name in names
        if (path := inner / name).is_file() and not path.is_symlink()
    }


def postprocess_generated_project(project_path: Path, eligible: list[str]) -> dict[str, Any]:
    """Apply the historical leading-H2 cleanup inside the generated code dir.

    The original evaluator scans text files under the generated inner project.
    Detector result payloads are excluded here to preserve the measured score
    bytes exactly; in the historical inputs they do not contain this prefix.
    """
    inner = project_path / project_path.name
    if not inner.is_dir() or inner.is_symlink():
        raise ValueError(f"generated inner project is missing or unsafe: {inner}")
    source_before = generated_file_hashes(inner, eligible)
    detres_names = [Path(name).stem + "_wm_detRes.txt" for name in eligible]
    detres_before = generated_file_hashes(inner, detres_names)
    modified: list[dict[str, str]] = []
    skipped: list[dict[str, str]] = []
    pattern = re.compile(r"\A##[^\r\n]*\r?\n")
    for path in sorted(inner.rglob("*")):
        if not path.is_file() or path.is_symlink() or path.name.endswith("_wm_detRes.txt"):
            continue
        try:
            raw = path.read_bytes()
        except OSError as exc:
            skipped.append({"relative_path": path.relative_to(inner).as_posix(), "reason": str(exc)})
            continue
        if b"\x00" in raw[:4096]:
            continue
        for encoding in ("utf-8", "utf-8-sig", "gb18030"):
            try:
                content = raw.decode(encoding)
                break
            except UnicodeDecodeError:
                continue
        else:
            continue
        match = pattern.match(content)
        if not match:
            continue
        before_hash = hashlib.sha256(raw).hexdigest()
        try:
            path.write_text(content[match.end():], encoding=encoding)
        except OSError as exc:
            skipped.append({"relative_path": path.relative_to(inner).as_posix(), "reason": str(exc)})
            continue
        modified.append({
            "relative_path": path.relative_to(inner).as_posix(),
            "sha256_before": before_hash,
            "sha256_after": file_sha256(path),
        })
    source_after = generated_file_hashes(inner, eligible)
    detres_after = generated_file_hashes(inner, detres_names)
    if detres_before != detres_after:
        raise RuntimeError("detector payload changed during leading-H2 cleanup")
    before_tree = tree_sha256_from_hashes(source_before) if len(source_before) == len(eligible) else None
    after_tree = tree_sha256_from_hashes(source_after) if len(source_after) == len(eligible) else None
    return {
        "rule": "remove_leading_h2_line",
        "scope": "generated_inner_project_only",
        "source_sha256_before": source_before,
        "source_sha256_after": source_after,
        "source_tree_sha256_before": before_tree,
        "source_tree_sha256_after": after_tree,
        "detres_sha256_before": detres_before,
        "detres_sha256_after": detres_after,
        "modified_files": modified,
        "skipped_files": skipped,
    }


def parse_detres(path: Path, field: str, strategy_key: str | None) -> float:
    lines = [line.strip() for line in path.read_text(encoding="utf-8").splitlines() if line.strip()]
    if not lines:
        raise ValueError("empty detector result")
    try:
        obj = json.loads(lines[0])
    except json.JSONDecodeError:
        obj = ast.literal_eval(lines[0])
    if not isinstance(obj, dict):
        raise ValueError("detector result is not a mapping")
    if strategy_key:
        nested = obj.get(strategy_key)
        if not isinstance(nested, dict) or field not in nested:
            raise ValueError(f"missing {strategy_key}.{field}")
        raw = nested[field]
    elif field in obj:
        raw = obj[field]
    else:
        matches = [value[field] for value in obj.values() if isinstance(value, dict) and field in value]
        if len(matches) != 1:
            raise ValueError(f"expected one {field!r} value, found {len(matches)}")
        raw = matches[0]
    score = float(raw)
    if not math.isfinite(score):
        raise ValueError("non-finite detector score")
    return score


def unique_find(root: Path, relative_name: str) -> Path:
    exact = root / root.name / relative_name
    if exact.is_file():
        return exact
    raise ValueError(f"expected generated file at {exact}; found none")


@contextlib.contextmanager
def pushd(path: Path):
    previous = Path.cwd()
    os.chdir(path)
    try:
        yield
    finally:
        os.chdir(previous)


@contextlib.contextmanager
def temporary_env(name: str, value: str):
    previous = os.environ.get(name)
    os.environ[name] = value
    try:
        yield
    finally:
        if previous is None:
            os.environ.pop(name, None)
        else:
            os.environ[name] = previous


def collect_file_scores(
    project_path: Path,
    eligible: list[str],
    run_id: str,
    field: str,
    strategy_key: str | None,
    direction: str,
) -> tuple[list[dict[str, Any]], list[str], str | None]:
    rows: list[dict[str, Any]] = []
    errors: list[str] = []
    source_files: dict[str, Path] = {}
    expected_detres = {Path(name).stem + "_wm_detRes.txt" for name in eligible}
    observed = {
        p.name for p in project_path.rglob("*_wm_detRes.txt")
        if p.name != "pom_wm_detRes.txt"
    }
    extras = sorted(observed - expected_detres)
    if extras:
        errors.append(f"unexpected detector files: {extras}")
    for relative_name in eligible:
        row: dict[str, Any] = {
            "run_id": run_id,
            "relative_path": relative_name,
            "source_sha256": "",
            "detres_sha256": "",
            "raw_score": "",
            "score_direction": direction,
            "oriented_score": "",
            "score_field": field,
            "strategy_key": strategy_key or "",
            "status": "missing",
        }
        try:
            source = unique_find(project_path, relative_name)
            source_files[relative_name] = source
            row["source_sha256"] = file_sha256(source)
            detres = unique_find(project_path, Path(relative_name).stem + "_wm_detRes.txt")
            row["detres_sha256"] = file_sha256(detres)
            raw = parse_detres(detres, field, strategy_key)
            row["raw_score"] = raw
            row["oriented_score"] = raw if direction == "higher" else -raw
            row["status"] = "scored"
        except (FileNotFoundError, ValueError, OSError) as exc:
            row["status"] = "invalid"
            errors.append(f"{relative_name}: {exc}")
        rows.append(row)
    source_hash = tree_sha256(source_files) if len(source_files) == len(eligible) else None
    return rows, errors, source_hash


def method_modules() -> tuple[Any, Any]:
    if str(METHOD_CODE) not in sys.path:
        sys.path.insert(0, str(METHOD_CODE))
    from method_server_contract import fetch_method_catalog, require_deployed_method
    from method_specs import build_method_params, zero_strength_contract_for
    return (fetch_method_catalog, require_deployed_method), (build_method_params, zero_strength_contract_for)


def served_model_ids(base_url: str) -> list[str]:
    url = base_url.rstrip("/") + "/models"
    request = Request(url, headers={"Accept": "application/json"})
    hostname = (urlsplit(url).hostname or "").lower()
    opener = build_opener(ProxyHandler({})) if hostname in {"localhost", "127.0.0.1", "::1"} else None
    response_context = opener.open(request, timeout=15) if opener else urlopen(request, timeout=15)
    with response_context as response:
        obj = json.loads(response.read().decode("utf-8"))
    ids = [str(item["id"]) for item in obj.get("data", []) if isinstance(item, dict) and item.get("id")]
    if not ids:
        raise ValueError(f"model endpoint {url} returned no model IDs")
    return ids


def validate_model_identity(ids: list[str], expected: str) -> None:
    def canonical(value: str) -> str:
        return Path(value).name.lower().replace("___", ".")
    if not any(canonical(model_id) == canonical(expected) for model_id in ids):
        raise ValueError(f"server model {ids!r} does not match expected {expected!r}")


def model_config_sha256(ids: list[str]) -> str | None:
    if len(ids) != 1:
        return None
    config = Path(ids[0]) / "config.json"
    return file_sha256(config) if config.is_file() else None


def run_preflight(args: argparse.Namespace) -> dict[str, Any]:
    if not args.project or Path(args.project).name != args.project or args.project in (".", ".."):
        raise ValueError("project must be a single directory name")
    if args.seed < 0 or not math.isfinite(args.strength) or args.strength < 0:
        raise ValueError("seed and strength must be non-negative and finite")
    if not 0 < args.temperature <= 2 or args.max_tokens < 1:
        raise ValueError("temperature/max-tokens out of range")
    if not args.team_file.is_file():
        raise FileNotFoundError(args.team_file)
    names, eligible = inspect_team(args.team_file)
    if args.input_zip:
        if not args.input_zip.is_file():
            raise FileNotFoundError(args.input_zip)
        inspect_zip(args.input_zip, args.project)
        input_hash = file_sha256(args.input_zip)
    else:
        if not args.input_repo.is_dir():
            raise FileNotFoundError(args.input_repo)
        input_hash = directory_sha256(args.input_repo)
    method_args = json.loads(args.method_args_json)
    if not isinstance(method_args, dict):
        raise ValueError("method args must be a JSON object")
    (_, _), (build_method_params, zero_strength_contract_for) = method_modules()
    contract = zero_strength_contract_for(args.method, method_args)
    if contract != "exact_noop":
        raise ValueError(f"method zero-strength control is {contract!r}; exact_noop required")
    method_params = build_method_params(args.method, method_args, args.strength, args.language)
    strategy_key = args.strategy_key
    if strategy_key is None and args.method.lower() == "waterfall":
        strategy_key = "WaterfallLogitsProcessor[0]"
    config = {
        "schema_version": SCHEMA_VERSION,
        "project": args.project,
        "language": args.language,
        "method": args.method,
        "seed": args.seed,
        "attempt": args.attempt,
        "strength": args.strength,
        "temperature": args.temperature,
        "max_tokens": args.max_tokens,
        "method_args": method_args,
        "method_params": method_params,
        "model_base_url": args.model_base_url,
        "expected_model_id": args.expected_model_id,
        "expected_model_config_sha256": args.expected_model_config_sha256,
        "score_field_request": args.score_field,
        "strategy_key": strategy_key,
        "input_sha256": input_hash,
        "team_sha256": file_sha256(args.team_file),
        "expected_filenames": names,
        "eligible_filenames": eligible,
        "zero_strength_contract": contract,
    }
    planned = {key: value for key, value in config.items() if key not in {"attempt", "model_base_url"}}
    config["planned_state_id"] = hashlib.sha256(canonical_json(planned).encode("utf-8")).hexdigest()
    digest = hashlib.sha256(canonical_json(config).encode("utf-8")).hexdigest()
    strength_slug = str(args.strength).replace(".", "p")
    config["run_id"] = f"{args.project}__{args.method}__s{args.seed}__d{strength_slug}__a{args.attempt}__{digest[:12]}"
    return config


def write_run_record(run_dir: Path, record: dict[str, Any]) -> None:
    write_json(run_dir / "run_record.json", record)


def run_sample(args: argparse.Namespace) -> int:
    config = run_preflight(args)
    if args.dry_run:
        print(json.dumps(config, indent=2, sort_keys=True))
        return 0
    run_dir = args.output_root / "runs" / config["run_id"]
    # No overwrite of prior evidence or directories outside this run.
    run_dir.mkdir(parents=True, exist_ok=False)
    record: dict[str, Any] = {
        **config,
        "started_utc": utc_now(),
        "runner_pid": os.getpid(),
        "runner_start_ticks": process_start_ticks(os.getpid()),
        "finished_utc": None,
        "status": "running",
        "error": "",
        "score_field": None,
        "score_direction": None,
        "deployed_contract": None,
        "catalog_sha256": None,
        "served_model_ids": None,
        "served_model_config_sha256": None,
        "runner_sha256": file_sha256(Path(__file__)),
        "codegen_sha256": file_sha256(GENERATION_CODE / "agentCodeGen.py"),
        "method_specs_sha256": file_sha256(METHOD_CODE / "method_specs.py"),
        "generation_report": None,
        "file_scores": [],
        "source_tree_sha256": None,
        "project_mean": None,
        "project_max": None,
        "staged_git_cleanup": None,
        "postprocessing": None,
    }
    write_run_record(run_dir, record)
    try:
        model_ids = served_model_ids(args.model_base_url)
        validate_model_identity(model_ids, args.expected_model_id)
        record["served_model_ids"] = model_ids
        observed_config_hash = model_config_sha256(model_ids)
        record["served_model_config_sha256"] = observed_config_hash
        if args.expected_model_config_sha256 and observed_config_hash != args.expected_model_config_sha256:
            raise ValueError(
                f"server model config SHA-256 {observed_config_hash!r} does not match "
                f"expected {args.expected_model_config_sha256!r}"
            )
        (fetch_method_catalog, require_deployed_method), _ = method_modules()
        catalog = fetch_method_catalog(args.model_base_url)
        deployed = require_deployed_method(catalog, args.method, require_detection=True)
        detection = deployed["detection"]
        fields = detection["score_fields"]
        score_field = args.score_field or (fields[0] if len(fields) == 1 else None)
        if score_field not in fields:
            raise ValueError(f"score field {score_field!r} not in deployed contract {fields!r}")
        direction = detection["score_direction"]
        record["score_field"] = score_field
        record["score_direction"] = direction
        record["deployed_contract"] = deployed
        record["catalog_sha256"] = hashlib.sha256(canonical_json(catalog).encode("utf-8")).hexdigest()
        working = run_dir / "working"
        working.mkdir()
        project_path = stage_input(args, working)
        stage_metagpt_assets(run_dir)
        xargs = {
            "temperature": args.temperature,
            "max_tokens": args.max_tokens,
            "parallel": True,
            "rng_seed": args.seed,
            "internal_processor_names": [],
            "external_processor_names": [args.method],
            "external_processor_params": {args.method: config["method_params"]},
        }
        with (run_dir / "generation.log").open("w", encoding="utf-8") as log:
            with contextlib.redirect_stdout(log), contextlib.redirect_stderr(log):
                with pushd(run_dir), temporary_env("METAGPT_PROJECT_ROOT", str(run_dir)):
                    if str(FRAMEWORK) not in sys.path:
                        sys.path.insert(0, str(FRAMEWORK))
                    if str(GENERATION_CODE) not in sys.path:
                        sys.path.insert(0, str(GENERATION_CODE))
                    from agentCodeGen import codeGen
                    report = asyncio.run(codeGen(
                        args.project, xargs, project_path=project_path,
                        recover_root=args.team_file.parent,
                        model_base_url=args.model_base_url,
                    ))
        record["generation_report"] = report
        record["postprocessing"] = postprocess_generated_project(
            project_path, config["eligible_filenames"]
        )
        file_rows, errors, source_hash = collect_file_scores(
            project_path, config["eligible_filenames"], config["run_id"],
            score_field, config["strategy_key"], direction,
        )
        record["file_scores"] = file_rows
        record["source_tree_sha256"] = source_hash
        scored = [float(row["oriented_score"]) for row in file_rows if row["status"] == "scored"]
        if report.get("generation_complete") and not errors and len(scored) == len(config["eligible_filenames"]):
            record["status"] = "complete"
            record["project_mean"] = sum(scored) / len(scored)
            record["project_max"] = max(scored)
        else:
            record["status"] = "incomplete"
            record["error"] = "; ".join(errors or ["generation incomplete"])
    except Exception as exc:
        record["status"] = "failed"
        record["error"] = f"{type(exc).__name__}: {exc}"
        (run_dir / "exception.log").write_text(traceback.format_exc(), encoding="utf-8")
    finally:
        try:
            record["staged_git_cleanup"] = remove_staged_git_metadata(run_dir, args.project)
        except Exception as cleanup_exc:
            record["status"] = "incomplete"
            prefix = record.get("error") or ""
            record["error"] = (prefix + "; " if prefix else "") + f"staged Git cleanup failed: {cleanup_exc}"
        record["finished_utc"] = utc_now()
        write_run_record(run_dir, record)
    print(json.dumps({"run_id": config["run_id"], "status": record["status"], "error": record["error"], "run_dir": str(run_dir)}, ensure_ascii=False))
    return 0 if record["status"] == "complete" else 2


STATUS_FIELDS = (
    "run_id", "planned_state_id", "attempt", "project", "language", "method", "seed", "strength", "label", "status", "error",
    "generation_complete", "expected_file_count", "expected_detres_count", "completed_file_count", "saved_file_count",
    "scored_file_count", "source_tree_sha256", "input_sha256", "team_sha256", "run_dir",
)
FILE_FIELDS = (
    "run_id", "planned_state_id", "attempt", "project", "language", "method", "seed", "strength", "label", "relative_path",
    "source_sha256", "detres_sha256", "raw_score", "score_direction", "oriented_score",
    "score_field", "strategy_key", "status",
)
SAMPLE_FIELDS = (
    "run_id", "planned_state_id", "attempt", "project", "language", "method", "seed", "strength", "label", "status",
    "n_expected", "n_scored", "project_mean", "project_max", "run_dir",
)


def write_csv(path: Path, fields: tuple[str, ...], rows: list[dict[str, Any]]) -> None:
    with path.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=fields, extrasaction="ignore")
        writer.writeheader()
        writer.writerows(rows)


def collect_records(output_root: Path) -> None:
    records = [json.loads(path.read_text(encoding="utf-8")) for path in sorted((output_root / "runs").glob("*/run_record.json"))]
    if not records:
        raise ValueError(f"no run_record.json under {output_root / 'runs'}")
    selected: dict[str, dict[str, Any]] = {}
    for record in records:
        key = record.get("planned_state_id") or record["run_id"]
        current = selected.get(key)
        rank = (record.get("status") == "complete", int(record.get("attempt", 1)))
        if current is None or rank > (current.get("status") == "complete", int(current.get("attempt", 1))):
            selected[key] = record
    attempts = records
    records = sorted(selected.values(), key=lambda item: item["run_id"])
    statuses: list[dict[str, Any]] = []
    files: list[dict[str, Any]] = []
    samples: list[dict[str, Any]] = []
    for record in records:
        report = record.get("generation_report") or {}
        base = {key: record.get(key, "") for key in ("run_id", "planned_state_id", "attempt", "project", "language", "method", "seed", "strength", "status", "error")}
        base["label"] = int(float(record["strength"]) > 0)
        base["run_dir"] = str((output_root / "runs" / record["run_id"]).resolve())
        eligible = record.get("eligible_filenames") or []
        file_rows = record.get("file_scores") or []
        scored_count = sum(row.get("status") == "scored" for row in file_rows)
        statuses.append({
            **base,
            "generation_complete": bool(report.get("generation_complete")),
            "expected_file_count": len(record.get("expected_filenames") or []),
            "expected_detres_count": len(eligible),
            "completed_file_count": report.get("completed_file_count", 0),
            "saved_file_count": report.get("saved_file_count", 0),
            "scored_file_count": scored_count,
            "source_tree_sha256": record.get("source_tree_sha256") or "",
            "input_sha256": record.get("input_sha256") or "",
            "team_sha256": record.get("team_sha256") or "",
        })
        samples.append({
            **base,
            "n_expected": len(eligible),
            "n_scored": scored_count,
            "project_mean": record.get("project_mean") if record.get("project_mean") is not None else "",
            "project_max": record.get("project_max") if record.get("project_max") is not None else "",
        })
        files.extend({**base, **row} for row in file_rows)
    if len({row["run_id"] for row in statuses}) != len(statuses):
        raise ValueError("duplicate run_id in run records")
    write_csv(output_root / "generation_status.csv", STATUS_FIELDS, statuses)
    write_csv(output_root / "file_scores.csv", FILE_FIELDS, files)
    write_csv(output_root / "sample_scores.csv", SAMPLE_FIELDS, samples)
    history = []
    for record in attempts:
        history.append({
            "run_id": record["run_id"],
            "planned_state_id": record.get("planned_state_id", record["run_id"]),
            "attempt": record.get("attempt", 1),
            "project": record.get("project", ""),
            "method": record.get("method", ""),
            "seed": record.get("seed", ""),
            "strength": record.get("strength", ""),
            "status": record.get("status", ""),
            "error": record.get("error", ""),
            "selected": record["run_id"] in {item["run_id"] for item in records},
        })
    write_csv(output_root / "attempt_history.csv", tuple(history[0]), history)
    print(json.dumps({"attempts": len(attempts), "selected_runs": len(records), "complete": sum(row["status"] == "complete" for row in statuses), "file_rows": len(files)}))


def build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(description=__doc__)
    sub = parser.add_subparsers(dest="command", required=True)
    run = sub.add_parser("run", help="generate and score one isolated project sample")
    run.add_argument("--project", required=True)
    run.add_argument("--language", required=True)
    source = run.add_mutually_exclusive_group(required=True)
    source.add_argument("--input-zip", type=Path)
    source.add_argument("--input-repo", type=Path)
    run.add_argument("--team-file", type=Path, required=True)
    run.add_argument("--method", required=True)
    run.add_argument("--method-args-json", required=True)
    run.add_argument("--seed", type=int, required=True)
    run.add_argument("--attempt", type=int, default=1, help="positive retry index; old attempts remain immutable")
    run.add_argument("--strength", type=float, required=True)
    run.add_argument("--output-root", type=Path, required=True)
    run.add_argument("--model-base-url", default="http://127.0.0.1:8000/v1")
    run.add_argument("--expected-model-id", required=True,
                     help="exact served model basename, e.g. Qwen2.5-Coder-32B-Instruct")
    run.add_argument("--expected-model-config-sha256", default=None,
                     help="optional local config.json SHA-256 check for the served checkpoint")
    run.add_argument("--temperature", type=float, default=0.7)
    run.add_argument("--max-tokens", type=int, default=4096)
    run.add_argument("--score-field", default=None)
    run.add_argument("--strategy-key", default=None)
    run.add_argument("--dry-run", action="store_true")
    collect = sub.add_parser("collect", help="rebuild CSV tables from immutable run records")
    collect.add_argument("--output-root", type=Path, required=True)
    return parser


def main() -> int:
    args = build_parser().parse_args()
    if args.command == "collect":
        collect_records(args.output_root)
        return 0
    if args.attempt < 1:
        raise ValueError("attempt must be positive")
    args.output_root = args.output_root.resolve()
    args.team_file = args.team_file.resolve()
    if args.input_zip:
        args.input_zip = args.input_zip.resolve()
    if args.input_repo:
        args.input_repo = args.input_repo.resolve()
    return run_sample(args)


if __name__ == "__main__":
    raise SystemExit(main())
