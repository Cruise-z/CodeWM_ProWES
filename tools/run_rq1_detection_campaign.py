#!/usr/bin/env python3
"""Plan and resume the small-project RQ1 detector-score campaign.

Generation is delegated to run_rq1_detection_evidence.py.  This scheduler
does not import MetaGPT, change a shared workspace, or start a model server.
Use one sequential worker per model-server GPU.  Every planned state remains
visible, including missing, incomplete, and failed attempts.
"""

from __future__ import annotations

import argparse
from collections import Counter, defaultdict
import csv
from decimal import Decimal
import fcntl
import hashlib
import itertools
import json
import math
import os
from pathlib import Path, PurePosixPath
import shutil
import subprocess
import sys
from datetime import datetime, timezone
from urllib.parse import urlsplit, urlunsplit
from urllib.request import ProxyHandler, Request, build_opener


ARTIFACT = Path(__file__).resolve().parents[1]
DESIGN = ARTIFACT / "RQ1/08_detectability/campaign_design.json"
INPUT_MANIFEST = ARTIFACT / "RQ1/08_detectability/inputs/INPUT_MANIFEST.csv"
RUNNER = ARTIFACT / "tools/run_rq1_detection_evidence.py"
HISTORICAL_RUNTIME = ARTIFACT / "RQ1/08_detectability/historical_runtime"
RUNTIME_PROVENANCE = HISTORICAL_RUNTIME / "SOURCE_PROVENANCE.json"
SERVER_LAUNCHER = HISTORICAL_RUNTIME / "run_model_server.sh"
DEFAULT_OUTPUT = ARTIFACT.parent / "rq1_detection_campaign_20261104"
PROTOCOLS = ("auroc", "rdsc")
PLAN_VERSION = 1


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def _runtime_sha256(*, include_codeip: bool) -> str:
    """Hash Python and shell runtime sources in stable relative-path order."""
    files = sorted(path for path in HISTORICAL_RUNTIME.rglob("*")
                   if path.is_file() and path.suffix in {".py", ".sh"}
                   and (include_codeip or not path.relative_to(HISTORICAL_RUNTIME)
                        .as_posix().startswith("modelDeployer/libWM/codeip/")))
    if not files or not SERVER_LAUNCHER.is_file():
        raise FileNotFoundError("isolated historical detector runtime is missing")
    digest = hashlib.sha256()
    for path in files:
        digest.update(path.relative_to(HISTORICAL_RUNTIME).as_posix().encode("utf-8"))
        digest.update(b"\0")
        digest.update(bytes.fromhex(sha256(path)))
        digest.update(b"\0")
    return digest.hexdigest()


def historical_runtime_sha256() -> str:
    """Fingerprint every source file in the currently released runtime."""
    return _runtime_sha256(include_codeip=True)


def tested_method_runtime_sha256() -> str:
    """Fingerprint the server and methods used by the WLLM/EWD/SWEET/STONE/Waterfall campaign."""
    return _runtime_sha256(include_codeip=False)


def runtime_matches_plan(plan: dict) -> bool:
    """Validate either a current plan or an immutable pre-release run plan.

    The latter records a full historical-runtime digest. Its published score
    methods use the unchanged subset of the released runtime, so compare that
    subset against the independent release provenance. Do not reinterpret the
    historical full-tree digest as a digest of the currently released tree.
    """
    expected = plan.get("historical_runtime_sha256")
    if expected == historical_runtime_sha256():
        return True
    provenance = json.loads(RUNTIME_PROVENANCE.read_text(encoding="utf-8"))
    return (expected == provenance.get("historical_full_runtime_sha256")
            and tested_method_runtime_sha256()
            == provenance.get("tested_method_runtime_sha256"))


def canonical(value: object) -> bytes:
    return (json.dumps(value, sort_keys=True, ensure_ascii=False,
                       separators=(",", ":")) + "\n").encode("utf-8")


def strength_text(value: object) -> str:
    number = Decimal(str(value))
    if not number.is_finite() or number < 0:
        raise ValueError(f"invalid strength: {value!r}")
    text = format(number.normalize(), "f")
    return "0" if text == "-0" else text


def state_key(project: str, method: str, seed: object, strength: object) -> str:
    return "|".join((str(project), str(method), str(int(seed)), strength_text(strength)))


def state_id(key: str) -> str:
    return hashlib.sha256(key.encode("utf-8")).hexdigest()[:20]


def load_design() -> dict:
    obj = json.loads(DESIGN.read_text(encoding="utf-8"))
    if obj.get("schema_version") != 1:
        raise ValueError("unsupported campaign design version")
    projects = obj["projects"]
    methods = obj["methods"]
    seeds = obj["auroc"]["seeds"]
    strengths = obj["auroc"]["strengths"]
    if (len(projects), len(methods), len(seeds), len(strengths)) != (4, 5, 20, 5):
        raise ValueError("AUROC design must be 4 projects x 5 methods x 20 seeds x 5 strengths")
    if len(set(projects)) != 4 or len({item["name"] for item in methods}) != 5:
        raise ValueError("duplicate project or method")
    if len(set(seeds)) != 20 or list(map(strength_text, strengths)) != ["0", "0.5", "1", "2", "3"]:
        raise ValueError("AUROC seeds/strengths differ from the fixed design")
    rdsc = obj["rdsc"]
    if rdsc["project"] != "flappy_bird_java" or int(rdsc["seed"]) != 3514086530:
        raise ValueError("RDSC project or seed differs from the manuscript")
    if tuple(map(strength_text, (rdsc["strength_start"], rdsc["strength_stop"], rdsc["strength_step"]))) != ("0", "15", "0.1"):
        raise ValueError("RDSC grid must be 0 through 15 in steps of 0.1")
    if obj["language"] != "java" or obj["model_id"] != "Qwen2.5-Coder-32B-Instruct":
        raise ValueError("small-project language or model identity differs")
    return obj


def input_evidence(design: dict) -> dict[str, dict[str, str]]:
    with INPUT_MANIFEST.open(newline="", encoding="utf-8") as handle:
        entries = list(csv.DictReader(handle))
    seen: dict[tuple[str, str], dict] = {}
    for entry in entries:
        key = (entry["project"], entry["role"])
        if key in seen:
            raise ValueError(f"duplicate input manifest key: {key}")
        seen[key] = entry
    result: dict[str, dict[str, str]] = {}
    for project in design["projects"]:
        result[project] = {}
        for role, short in (("initial_repository_zip", "zip"), ("architecture_team", "team")):
            entry = seen.get((project, role))
            if entry is None:
                raise ValueError(f"missing input manifest entry: {project}/{role}")
            path = (ARTIFACT / entry["artifact_path"]).resolve()
            if not path.is_file() or not path.is_relative_to(ARTIFACT):
                raise ValueError(f"missing or unsafe input path: {path}")
            actual = sha256(path)
            if actual != entry["sha256"] or path.stat().st_size != int(entry["bytes"]):
                raise ValueError(f"input hash or size mismatch: {path}")
            result[project][short + "_path"] = str(path)
            result[project][short + "_sha256"] = actual
    return result


def build_states(design: dict, protocol: str) -> list[dict[str, str | int]]:
    methods = [item["name"] for item in design["methods"]]
    if protocol == "auroc":
        combinations = itertools.product(
            design["projects"], methods, design["auroc"]["seeds"],
            design["auroc"]["strengths"])
    elif protocol == "rdsc":
        rdsc = design["rdsc"]
        step = Decimal(str(rdsc["strength_step"]))
        start = Decimal(str(rdsc["strength_start"]))
        stop = Decimal(str(rdsc["strength_stop"]))
        count = int((stop - start) / step) + 1
        strengths = [strength_text(start + i * step) for i in range(count)]
        if len(strengths) != 151 or strengths[-1] != "15":
            raise ValueError("invalid RDSC strength grid")
        combinations = itertools.product(
            [rdsc["project"]], methods, [rdsc["seed"]], strengths)
    else:
        raise ValueError(f"unknown protocol {protocol!r}")
    rows = []
    for project, method, seed, strength in combinations:
        key = state_key(project, method, seed, strength)
        rows.append({
            "state_id": state_id(key), "key": key,
            "project": project, "method": method,
            "seed": int(seed), "strength": strength_text(strength),
        })
    if len(rows) != (2000 if protocol == "auroc" else 755):
        raise ValueError("planned state count differs from fixed protocol")
    if len({row["state_id"] for row in rows}) != len(rows):
        raise ValueError("planned state ID collision")
    return rows


def write_once(path: Path, content: bytes) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    if path.exists():
        if path.read_bytes() != content:
            raise ValueError(f"frozen plan differs: {path}")
        return
    temporary = path.with_name(f"{path.name}.tmp.{os.getpid()}")
    temporary.write_bytes(content)
    try:
        try:
            os.link(temporary, path)
        except FileExistsError:
            if path.read_bytes() != content:
                raise ValueError(f"concurrent frozen plan differs: {path}")
    finally:
        temporary.unlink(missing_ok=True)


def make_plan(output: Path) -> dict:
    design = load_design()
    inputs = input_evidence(design)
    plan = {
        "plan_version": PLAN_VERSION,
        "design_sha256": sha256(DESIGN),
        "input_manifest_sha256": sha256(INPUT_MANIFEST),
        "runner_sha256": sha256(RUNNER),
        "historical_runtime_sha256": historical_runtime_sha256(),
        "model_id": design["model_id"],
        "model_config_sha256": design["model_config_sha256"],
        "inputs": inputs,
        "protocols": {name: build_states(design, name) for name in PROTOCOLS},
    }
    output = output.resolve()
    write_once(output / "campaign_plan.json", canonical(plan))
    for name in PROTOCOLS:
        protocol_dir = output / name
        if name == "auroc":
            simple_design = {
                "projects": design["projects"],
                "methods": [item["name"] for item in design["methods"]],
                "seeds": design["auroc"]["seeds"],
                "strengths": design["auroc"]["strengths"],
            }
        else:
            simple_design = {
                "projects": [design["rdsc"]["project"]],
                "methods": [item["name"] for item in design["methods"]],
                "seeds": [design["rdsc"]["seed"]],
                "strengths": [row["strength"] for row in plan["protocols"][name]
                              if row["method"] == design["methods"][0]["name"]],
            }
        write_once(protocol_dir / "design.json", canonical(simple_design))
        csv_path = protocol_dir / "planned_states.csv"
        lines = ["state_id,project,method,seed,strength"]
        lines.extend(",".join(str(row[field]) for field in
                              ("state_id", "project", "method", "seed", "strength"))
                     for row in plan["protocols"][name])
        write_once(csv_path, ("\n".join(lines) + "\n").encode("utf-8"))
    return plan


def read_plan(output: Path) -> tuple[dict, dict]:
    plan = json.loads((output / "campaign_plan.json").read_text(encoding="utf-8"))
    design = load_design()
    if (plan["design_sha256"] != sha256(DESIGN)
            or plan["input_manifest_sha256"] != sha256(INPUT_MANIFEST)
            or plan["runner_sha256"] != sha256(RUNNER)
            or not runtime_matches_plan(plan)):
        raise ValueError("design, input manifest, sample runner, or historical detector server changed since plan creation")
    if plan["inputs"] != input_evidence(design):
        raise ValueError("input files changed since plan creation")
    for name in PROTOCOLS:
        if plan["protocols"][name] != build_states(design, name):
            raise ValueError(f"{name} planned states changed")
    return plan, design


def key_of_record(record: dict) -> str:
    return state_key(record["project"], record["method"], record["seed"], record["strength"])


def read_records(output: Path, protocol: str, states: list[dict], plan: dict,
                 design: dict) -> dict[str, list[dict]]:
    state_ids = {row["key"]: row["state_id"] for row in states}
    methods = {item["name"]: item for item in design["methods"]}
    records: dict[str, list[dict]] = defaultdict(list)
    attempt_keys: set[tuple[str, int]] = set()
    planned_ids: dict[str, str] = {}
    for path in sorted((output / protocol / "runs").glob("*/run_record.json")):
        record = json.loads(path.read_text(encoding="utf-8"))
        key = key_of_record(record)
        if key not in state_ids:
            raise ValueError(f"run outside {protocol} design: {path}")
        method = methods[record["method"]]
        expected_input = plan["inputs"][record["project"]]
        checks = {
            "language": design["language"],
            "input_sha256": expected_input["zip_sha256"],
            "team_sha256": expected_input["team_sha256"],
            "expected_model_id": design["model_id"],
            "expected_model_config_sha256": design["model_config_sha256"],
            "score_field_request": method["score_field"],
            "strategy_key": method.get("strategy_key"),
            "method_args": method["args"],
            "temperature": design["temperature"],
            "max_tokens": design["max_tokens"],
            "runner_sha256": plan["runner_sha256"],
        }
        if any(record.get(field) != expected for field, expected in checks.items()):
            bad = [field for field, expected in checks.items()
                   if record.get(field) != expected]
            raise ValueError(f"run configuration differs from plan ({bad}): {path}")
        attempt = int(record["attempt"])
        if attempt < 1 or (key, attempt) in attempt_keys:
            raise ValueError(f"duplicate or invalid attempt: {path}")
        attempt_keys.add((key, attempt))
        if record.get("run_id") != path.parent.name:
            raise ValueError(f"run ID differs from directory: {path}")
        planned_id = record.get("planned_state_id")
        if key in planned_ids and planned_ids[key] != planned_id:
            raise ValueError(f"planned_state_id varies among retries: {key}")
        planned_ids[key] = planned_id
        records[key].append(record)
    for values in records.values():
        values.sort(key=lambda record: int(record["attempt"]))
    return records


def valid_complete(record: dict) -> bool:
    if record.get("status") != "complete":
        return False
    report = record.get("generation_report") or {}
    files = record.get("file_scores") or []
    eligible = record.get("eligible_filenames") or []
    if (report.get("generation_complete") is not True or not eligible
            or len(files) != len(eligible) or not record.get("source_tree_sha256")):
        return False
    if {row.get("relative_path") for row in files} != set(eligible):
        return False
    for row in files:
        if (row.get("status") != "scored" or not row.get("source_sha256")
                or not row.get("detres_sha256")):
            return False
        try:
            raw = float(row["raw_score"])
            oriented = float(row["oriented_score"])
            direction = row.get("score_direction")
            if (not math.isfinite(raw) or not math.isfinite(oriented)
                    or direction not in {"higher", "lower"}
                    or not math.isclose(oriented, raw if direction == "higher" else -raw,
                                        rel_tol=1e-10, abs_tol=1e-10)):
                return False
        except (KeyError, TypeError, ValueError):
            return False
    try:
        oriented_values = [float(row["oriented_score"]) for row in files]
        return (
            record.get("served_model_config_sha256") == record.get("expected_model_config_sha256")
            and math.isclose(float(record["project_mean"]), sum(oriented_values) / len(oriented_values),
                             rel_tol=1e-10, abs_tol=1e-10)
            and math.isclose(float(record["project_max"]), max(oriented_values),
                             rel_tol=1e-10, abs_tol=1e-10)
        )
    except (KeyError, TypeError, ValueError):
        return False


def selected_status(attempts: list[dict]) -> str:
    if not attempts:
        return "missing"
    if any(valid_complete(record) for record in attempts):
        return "complete"
    if any(record.get("status") == "complete" for record in attempts):
        return "invalid_complete"
    latest = attempts[-1]
    if latest.get("status") == "running" and not running_record_active(latest):
        return "interrupted"
    return latest.get("status", "unknown")


def running_record_active(record: dict) -> bool:
    """Treat an unidentifiable old run as active; retry only a proven dead one."""
    if record.get("status") != "running":
        return False
    pid = record.get("runner_pid")
    start_ticks = record.get("runner_start_ticks")
    if pid is None or start_ticks is None:
        return True
    try:
        pid = int(pid)
        if pid <= 0:
            return True
        raw = Path(f"/proc/{pid}/stat").read_text(encoding="utf-8")
        fields = raw.split(") ", 1)[1].split()
        if fields[0] == "Z" or int(fields[19]) != int(start_ticks):
            return False
        command = Path(f"/proc/{pid}/cmdline").read_bytes()
        return RUNNER.name.encode("utf-8") in command
    except FileNotFoundError:
        return False
    except (OSError, ValueError, IndexError):
        return True


def unresolved_running(attempts: list[dict]) -> bool:
    return any(running_record_active(record) for record in attempts
               if record.get("status") == "running")


def protocol_status(output: Path, protocol: str, plan: dict, design: dict) -> dict:
    states = plan["protocols"][protocol]
    records = read_records(output, protocol, states, plan, design)
    counts = Counter(selected_status(records.get(row["key"], [])) for row in states)
    return {
        "protocol": protocol,
        "planned_states": len(states),
        "attempts_recorded": sum(len(group) for group in records.values()),
        "complete_states": counts["complete"],
        "missing_states": counts["missing"],
        "incomplete_states": counts["incomplete"],
        "failed_states": counts["failed"],
        "running_states": counts["running"],
        "other_states": {key: value for key, value in counts.items()
                         if key not in {"complete", "missing", "incomplete", "failed", "running"}},
        "status": "complete" if counts["complete"] == len(states) else "incomplete",
    }


def health_check(base_url: str, expected_model: str) -> str:
    parsed = urlsplit(base_url)
    if parsed.scheme != "http" or parsed.hostname not in {"127.0.0.1", "localhost", "::1"}:
        raise ValueError("worker requires a local HTTP model server")
    url = urlunsplit((parsed.scheme, parsed.netloc, "/healthz", "", ""))
    opener = build_opener(ProxyHandler({}))
    with opener.open(Request(url), timeout=15) as response:
        body = json.loads(response.read().decode("utf-8"))
    if body.get("status") != "ok":
        raise ValueError(f"model health is not ok: {body}")
    served = str(body.get("model", ""))
    if Path(served).name.lower().replace("___", ".") != expected_model.lower():
        raise ValueError(f"served model {served!r} differs from {expected_model!r}")
    return served


def log_event(path: Path, event: dict) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("a", encoding="utf-8") as stream:
        stream.write(json.dumps(event, sort_keys=True, ensure_ascii=False) + "\n")
        stream.flush()
        os.fsync(stream.fileno())


def run_worker(args: argparse.Namespace, plan: dict, design: dict) -> int:
    if not 0 <= args.worker_index < args.worker_count or args.worker_count < 1:
        raise ValueError("worker index must be within worker count")
    if (args.min_free_gib < 0 or args.max_attempts < 1 or args.max_new < 0
            or args.sample_timeout_seconds < 60):
        raise ValueError("invalid disk, retry, or max-new limit")
    protocol = args.protocol
    protocol_dir = args.output_root / protocol
    locks = protocol_dir / "locks"
    locks.mkdir(parents=True, exist_ok=True)
    write_once(protocol_dir / "worker_layout.json", canonical({"worker_count": args.worker_count}))
    lock_path = locks / f"worker_{args.worker_index}.lock"
    with lock_path.open("w", encoding="utf-8") as lock:
        try:
            fcntl.flock(lock, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError as exc:
            raise RuntimeError(f"worker shard already active: {lock_path}") from exc
        states = [row for row in plan["protocols"][protocol]
                  if int(row["state_id"], 16) % args.worker_count == args.worker_index]
        records = read_records(args.output_root, protocol, plan["protocols"][protocol], plan, design)
        methods = {item["name"]: item for item in design["methods"]}
        event_path = protocol_dir / "worker_logs" / f"worker_{args.worker_index}.jsonl"
        new_attempts = 0
        for state in states:
            key = state["key"]
            attempts = records.get(key, [])
            if selected_status(attempts) == "complete":
                continue
            if unresolved_running(attempts):
                continue
            if len(attempts) >= args.max_attempts:
                continue
            if args.max_new and new_attempts >= args.max_new:
                break
            free_before = shutil.disk_usage(args.output_root).free
            if free_before < args.min_free_gib * 1024**3:
                event = {"time_utc": datetime.now(timezone.utc).isoformat(),
                         "event": "disk_floor_reached", "free_bytes": free_before,
                         "state_id": state["state_id"]}
                log_event(event_path, event)
                print(json.dumps(event), flush=True)
                return 4
            try:
                served = health_check(args.server_url, design["model_id"])
            except Exception as exc:
                event = {"time_utc": datetime.now(timezone.utc).isoformat(),
                         "event": "model_server_unavailable", "error": str(exc),
                         "state_id": state["state_id"]}
                log_event(event_path, event)
                print(json.dumps(event), flush=True)
                return 3
            attempt = max((int(record["attempt"]) for record in attempts), default=0) + 1
            method = methods[state["method"]]
            input_files = plan["inputs"][state["project"]]
            command = [
                str(args.sample_python), str(RUNNER), "run",
                "--project", str(state["project"]), "--language", design["language"],
                "--input-zip", input_files["zip_path"],
                "--team-file", input_files["team_path"],
                "--method", state["method"],
                "--method-args-json", json.dumps(method["args"], separators=(",", ":")),
                "--score-field", method["score_field"],
                "--seed", str(state["seed"]), "--strength", state["strength"],
                "--attempt", str(attempt),
                "--temperature", str(design["temperature"]),
                "--max-tokens", str(design["max_tokens"]),
                "--expected-model-id", design["model_id"],
                "--expected-model-config-sha256", design["model_config_sha256"],
                "--model-base-url", args.server_url,
                "--output-root", str(protocol_dir),
            ]
            if method.get("strategy_key"):
                command.extend(("--strategy-key", method["strategy_key"]))
            sample_log = protocol_dir / "worker_logs" / f"worker_{args.worker_index}" / f"{state['state_id']}__a{attempt}.log"
            sample_log.parent.mkdir(parents=True, exist_ok=True)
            started = datetime.now(timezone.utc).isoformat()
            environment = os.environ.copy()
            environment["NO_PROXY"] = "127.0.0.1,localhost,::1"
            environment["no_proxy"] = environment["NO_PROXY"]
            with sample_log.open("w", encoding="utf-8") as stream:
                try:
                    result = subprocess.run(command, cwd=ARTIFACT, env=environment,
                                            stdout=stream, stderr=subprocess.STDOUT,
                                            check=False, timeout=args.sample_timeout_seconds)
                except subprocess.TimeoutExpired:
                    # subprocess.run kills and reaps the direct sample runner.
                    # Its initial `running` record remains unchanged as
                    # evidence; the next worker round sees it as interrupted.
                    fresh = read_records(args.output_root, protocol,
                                         plan["protocols"][protocol], plan, design)
                    matches = [row for row in fresh.get(key, [])
                               if int(row["attempt"]) == attempt]
                    event = {
                        "time_utc": datetime.now(timezone.utc).isoformat(),
                        "event": "sample_timed_out", "protocol": protocol,
                        "worker_index": args.worker_index,
                        "state_id": state["state_id"], "attempt": attempt,
                        "timeout_seconds": args.sample_timeout_seconds,
                        "sample_log": str(sample_log),
                        "run_id": matches[0]["run_id"] if matches else "",
                        "record_status": matches[0]["status"] if matches else "missing",
                    }
                    log_event(event_path, event)
                    print(json.dumps(event), flush=True)
                    return 6 if matches else 5
            lines = sample_log.read_text(encoding="utf-8", errors="replace").splitlines()
            try:
                outcome = json.loads(lines[-1])
                run_dir = Path(outcome["run_dir"])
                record = json.loads((run_dir / "run_record.json").read_text(encoding="utf-8"))
            except (IndexError, json.JSONDecodeError, KeyError, OSError) as exc:
                event = {"time_utc": datetime.now(timezone.utc).isoformat(),
                         "event": "sample_runner_crashed", "state_id": state["state_id"],
                         "return_code": result.returncode, "error": str(exc),
                         "sample_log": str(sample_log)}
                log_event(event_path, event)
                print(json.dumps(event), flush=True)
                return 5
            if key_of_record(record) != key or int(record["attempt"]) != attempt:
                raise ValueError(f"sample output does not match planned state: {sample_log}")
            if (result.returncode == 0) != (record["status"] == "complete"):
                raise ValueError(f"sample return code/status mismatch: {sample_log}")
            if record["status"] == "complete" and not valid_complete(record):
                raise ValueError(f"sample has an invalid complete record: {sample_log}")
            records.setdefault(key, []).append(record)
            event = {
                "time_utc": datetime.now(timezone.utc).isoformat(),
                "event": "sample_finished", "protocol": protocol,
                "worker_index": args.worker_index, "state_id": state["state_id"],
                "project": state["project"], "method": state["method"],
                "seed": state["seed"], "strength": state["strength"],
                "attempt": attempt, "status": record["status"],
                "error": record.get("error", ""), "return_code": result.returncode,
                "run_id": record["run_id"], "sample_log": str(sample_log),
                "served_model": served, "started_utc": started,
                "free_bytes_before": free_before,
                "free_bytes_after": shutil.disk_usage(args.output_root).free,
            }
            log_event(event_path, event)
            print(json.dumps({field: event[field] for field in (
                "event", "protocol", "worker_index", "state_id", "status", "run_id")}),
                flush=True)
            new_attempts += 1
        summary = protocol_status(args.output_root, protocol, plan, design)
        shard_complete = sum(selected_status(records.get(row["key"], [])) == "complete"
                             for row in states)
        print(json.dumps({"worker_index": args.worker_index, "new_attempts": new_attempts,
                          "shard_complete": shard_complete,
                          "shard_planned": len(states),
                          "protocol_status": summary}, sort_keys=True), flush=True)
        return 0 if shard_complete == len(states) else 1


def verify_payloads(output: Path, plan: dict, design: dict) -> dict:
    """Verify saved source/detector bytes and scores without model inference."""
    from run_rq1_detection_evidence import parse_detres, tree_sha256

    audit_rows = []
    counts = Counter()
    for protocol in PROTOCOLS:
        states = plan["protocols"][protocol]
        records = read_records(output, protocol, states, plan, design)
        for state in states:
            attempts = records.get(state["key"], [])
            complete = [record for record in attempts if valid_complete(record)]
            if not complete:
                audit_rows.append({
                    "protocol": protocol, "state_id": state["state_id"],
                    "project": state["project"], "method": state["method"],
                    "seed": state["seed"], "strength": state["strength"],
                    "run_id": "", "verified_files": 0,
                    "status": "missing_complete_record", "error": selected_status(attempts),
                })
                counts["missing_complete_record"] += 1
                continue
            record = max(complete, key=lambda item: int(item["attempt"]))
            run_dir = output / protocol / "runs" / record["run_id"]
            base = run_dir / "working" / record["project"] / record["project"]
            source_files: dict[str, Path] = {}
            errors = []
            for file_row in record["file_scores"]:
                rel = PurePosixPath(file_row["relative_path"])
                if rel.is_absolute() or ".." in rel.parts or not rel.parts:
                    errors.append(f"unsafe source path {rel}")
                    continue
                source = base.joinpath(*rel.parts)
                detector = base / f"{rel.stem}_wm_detRes.txt"
                if not source.is_file() or not detector.is_file():
                    errors.append(f"missing source or detector file for {rel}")
                    continue
                source_files[str(rel)] = source
                if sha256(source) != file_row["source_sha256"]:
                    errors.append(f"source SHA-256 mismatch for {rel}")
                if sha256(detector) != file_row["detres_sha256"]:
                    errors.append(f"detector SHA-256 mismatch for {rel}")
                try:
                    raw = parse_detres(detector, record["score_field"],
                                       record.get("strategy_key"))
                    if not math.isclose(raw, float(file_row["raw_score"]),
                                        rel_tol=1e-10, abs_tol=1e-10):
                        errors.append(f"detector score mismatch for {rel}")
                except (ValueError, TypeError, KeyError) as exc:
                    errors.append(f"cannot parse detector score for {rel}: {exc}")
            if len(source_files) != len(record["eligible_filenames"]):
                errors.append("source file coverage mismatch")
            elif tree_sha256(source_files) != record["source_tree_sha256"]:
                errors.append("source-tree SHA-256 mismatch")
            status = "verified" if not errors else "mismatch"
            audit_rows.append({
                "protocol": protocol, "state_id": state["state_id"],
                "project": state["project"], "method": state["method"],
                "seed": state["seed"], "strength": state["strength"],
                "run_id": record["run_id"], "verified_files": len(source_files),
                "status": status, "error": "; ".join(errors),
            })
            counts[status] += 1
    target = output / "payload_audit.csv"
    fields = ("protocol", "state_id", "project", "method", "seed", "strength",
              "run_id", "verified_files", "status", "error")
    with target.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=fields)
        writer.writeheader()
        writer.writerows(audit_rows)
    summary = {"planned_states": sum(len(plan["protocols"][name]) for name in PROTOCOLS),
               "verified_states": counts["verified"],
               "missing_complete_records": counts["missing_complete_record"],
               "mismatched_records": counts["mismatch"],
               "audit_csv_sha256": sha256(target)}
    (output / "payload_audit.json").write_bytes(canonical(summary))
    return summary


def finalize(output: Path, plan: dict, design: dict, analysis_python: Path,
             bootstrap: int) -> dict:
    if bootstrap < 1 or not analysis_python.is_file():
        raise ValueError("final analysis requires positive bootstrap count and a Python executable")
    before = {name: protocol_status(output, name, plan, design) for name in PROTOCOLS}
    if any(item["status"] != "complete" for item in before.values()):
        raise ValueError(f"cannot finalize incomplete campaign: {before}")
    payload_audit = verify_payloads(output, plan, design)
    if payload_audit["verified_states"] != payload_audit["planned_states"]:
        raise ValueError(f"saved source/detector payload audit failed: {payload_audit}")
    commands: list[list[str]] = []
    for name in PROTOCOLS:
        commands.append([str(analysis_python), str(RUNNER), "collect",
                         "--output-root", str(output / name)])
    commands.extend((
        [str(analysis_python), str(ARTIFACT / "tools/analyze_rq1_detection.py"),
         "--status", str(output / "auroc/generation_status.csv"),
         "--files", str(output / "auroc/file_scores.csv"),
         "--design", str(output / "auroc/design.json"),
         "--out", str(output / "auroc/analysis"),
         "--bootstrap", str(bootstrap)],
        [str(analysis_python), str(ARTIFACT / "results/RQ1/08_detectability/scripts/analyze_rdsc.py"),
         "--generation-status", str(output / "rdsc/generation_status.csv"),
         "--sample-scores", str(output / "rdsc/sample_scores.csv"),
         "--output-dir", str(output / "rdsc/analysis")],
    ))
    steps = []
    environment = os.environ.copy()
    mpl_cache = output / "analysis_runtime/matplotlib"
    xdg_cache = output / "analysis_runtime/cache"
    mpl_cache.mkdir(parents=True, exist_ok=True)
    xdg_cache.mkdir(parents=True, exist_ok=True)
    environment["MPLCONFIGDIR"] = str(mpl_cache)
    environment["XDG_CACHE_HOME"] = str(xdg_cache)
    for index, command in enumerate(commands, 1):
        result = subprocess.run(command, cwd=ARTIFACT, check=False,
                                capture_output=True, text=True, env=environment)
        step = {"step": index, "command": command,
                "return_code": result.returncode,
                "stdout": result.stdout, "stderr": result.stderr}
        steps.append(step)
        if result.returncode != 0:
            report = {"status": "failed", "planned": before, "steps": steps}
            (output / "finalization_report.json").write_bytes(canonical(report))
            raise RuntimeError(f"final analysis step {index} failed: {result.stderr[-1000:]}")
    after = {name: protocol_status(output, name, plan, design) for name in PROTOCOLS}
    output_paths = [
        output / "auroc/generation_status.csv", output / "auroc/file_scores.csv",
        output / "auroc/analysis/analysis_manifest.json",
        output / "rdsc/generation_status.csv", output / "rdsc/file_scores.csv",
        output / "rdsc/analysis/rdsc_protocol.json",
    ]
    report = {
        "status": "complete", "finished_utc": datetime.now(timezone.utc).isoformat(),
        "protocol_status": after,
        "bootstrap_replicates": bootstrap,
        "payload_audit": payload_audit,
        "output_sha256": {str(path.relative_to(output)): sha256(path) for path in output_paths},
        "steps": steps,
    }
    (output / "finalization_report.json").write_bytes(canonical(report))
    return report


def parser() -> argparse.ArgumentParser:
    argp = argparse.ArgumentParser(description=__doc__)
    argp.add_argument("--output-root", type=Path, default=DEFAULT_OUTPUT,
                      help="campaign staging root; defaults outside the artifact repository")
    sub = argp.add_subparsers(dest="command", required=True)
    sub.add_parser("plan", help="write immutable design and all planned states")
    status = sub.add_parser("status", help="report planned/recorded/completed states")
    status.add_argument("--require-complete", action="store_true")
    final = sub.add_parser("finalize", help="collect and analyze only a fully complete campaign")
    final.add_argument("--analysis-python", type=Path, default=Path(sys.executable))
    final.add_argument("--bootstrap", type=int, default=10000)
    sub.add_parser("verify-payloads", help="hash saved source/detector bytes against run records")
    worker = sub.add_parser("worker", help="run one sequential server/GPU shard")
    worker.add_argument("--protocol", choices=PROTOCOLS, required=True)
    worker.add_argument("--worker-index", type=int, required=True)
    worker.add_argument("--worker-count", type=int, default=2)
    worker.add_argument("--server-url", required=True,
                        help="local server OpenAI base URL ending in /v1")
    worker.add_argument("--sample-python", type=Path, default=Path(sys.executable))
    worker.add_argument("--min-free-gib", type=float, default=5.0)
    worker.add_argument("--max-attempts", type=int, default=1)
    worker.add_argument("--sample-timeout-seconds", type=int, default=3600)
    worker.add_argument("--max-new", type=int, default=0,
                        help="zero means no per-invocation limit")
    return argp


def main() -> int:
    args = parser().parse_args()
    args.output_root = args.output_root.resolve()
    if args.command == "plan":
        plan = make_plan(args.output_root)
        print(json.dumps({"output_root": str(args.output_root),
                          "auroc_states": len(plan["protocols"]["auroc"]),
                          "rdsc_states": len(plan["protocols"]["rdsc"]),
                          "design_sha256": plan["design_sha256"]}, sort_keys=True))
        return 0
    plan, design = read_plan(args.output_root)
    if args.command == "status":
        summaries = {name: protocol_status(args.output_root, name, plan, design)
                     for name in PROTOCOLS}
        print(json.dumps(summaries, indent=2, sort_keys=True))
        return 1 if args.require_complete and any(
            item["status"] != "complete" for item in summaries.values()) else 0
    if args.command == "finalize":
        report = finalize(args.output_root, plan, design,
                          args.analysis_python.resolve(), args.bootstrap)
        print(json.dumps({"status": report["status"],
                          "output_sha256": report["output_sha256"]}, sort_keys=True))
        return 0
    if args.command == "verify-payloads":
        audit = verify_payloads(args.output_root, plan, design)
        print(json.dumps(audit, sort_keys=True))
        return 0 if audit["verified_states"] == audit["planned_states"] else 1
    if not args.sample_python.is_file():
        raise FileNotFoundError(args.sample_python)
    return run_worker(args, plan, design)


if __name__ == "__main__":
    raise SystemExit(main())
