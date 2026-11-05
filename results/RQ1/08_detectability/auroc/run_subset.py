#!/usr/bin/env python3
"""Resume the isolated 100-state Snake Game/WLLM AUROC rerun.

This is a new two-file-input experiment. It never reads the 70 surviving
historical Snake snapshots and cannot silently schedule other RQ1 groups.
"""

from __future__ import annotations

import argparse
import fcntl
import json
import os
from pathlib import Path
import signal
import subprocess
import sys
import time
from datetime import datetime, timezone


ARTIFACT = Path(__file__).resolve().parent.parent / "CodeWM_ProWES"
sys.path.insert(0, str(ARTIFACT / "tools"))
import run_rq1_detection_campaign as campaign  # noqa: E402
import supervise_rq1_detection_campaign as supervisor  # noqa: E402
from run_rq1_detection_evidence import collect_records  # noqa: E402


ROOT = Path(__file__).resolve().parent
SCRIPT = Path(__file__).resolve()
PROTOCOL = "auroc"
PROJECT = "tiny_snake_game"
METHOD = "wllm"
ENDPOINTS = supervisor.ENDPOINTS


def now() -> str:
    return datetime.now(timezone.utc).isoformat(timespec="seconds")


def frozen_plan() -> tuple[dict, dict]:
    design = campaign.load_design()
    states = [row for row in campaign.build_states(design, PROTOCOL)
              if row["project"] == PROJECT and row["method"] == METHOD]
    if len(states) != 100 or {row["seed"] for row in states} != set(range(100, 120)):
        raise ValueError("Snake/WLLM design must contain exactly 100 states")
    if {row["strength"] for row in states} != {"0", "0.5", "1", "2", "3"}:
        raise ValueError("unexpected strength grid")
    plan = {
        "plan_version": 1,
        "subset": "tiny_snake_game/wllm/auroc/100_new_states",
        "design_sha256": campaign.sha256(campaign.DESIGN),
        "input_manifest_sha256": campaign.sha256(campaign.INPUT_MANIFEST),
        "runner_sha256": campaign.sha256(campaign.RUNNER),
        "historical_runtime_sha256": campaign.historical_runtime_sha256(),
        "subset_runner_sha256": campaign.sha256(SCRIPT),
        "model_id": design["model_id"],
        "model_config_sha256": design["model_config_sha256"],
        "inputs": campaign.input_evidence(design),
        "protocols": {PROTOCOL: states},
    }
    return plan, design


def prepare() -> tuple[dict, dict]:
    plan, design = frozen_plan()
    campaign.write_once(ROOT / "campaign_plan.json", campaign.canonical(plan))
    simple_design = {
        "projects": [PROJECT], "methods": [METHOD],
        "seeds": design[PROTOCOL]["seeds"],
        "strengths": design[PROTOCOL]["strengths"],
    }
    campaign.write_once(ROOT / PROTOCOL / "design.json", campaign.canonical(simple_design))
    fields = ("state_id", "project", "method", "seed", "strength")
    lines = [",".join(fields)] + [",".join(str(row[field]) for field in fields)
                                   for row in plan["protocols"][PROTOCOL]]
    campaign.write_once(ROOT / PROTOCOL / "planned_states.csv",
                        ("\n".join(lines) + "\n").encode("utf-8"))
    return plan, design


def load() -> tuple[dict, dict]:
    expected, design = frozen_plan()
    saved = json.loads((ROOT / "campaign_plan.json").read_text(encoding="utf-8"))
    if saved != expected:
        raise ValueError("frozen subset plan or source inputs have changed")
    return saved, design


def status() -> dict:
    plan, design = load()
    return campaign.protocol_status(ROOT, PROTOCOL, plan, design)


def worker(args: argparse.Namespace) -> int:
    plan, design = load()
    args.output_root = ROOT
    args.protocol = PROTOCOL
    args.worker_count = len(ENDPOINTS)
    args.server_url = f"http://127.0.0.1:{ENDPOINTS[args.worker_index][2]}/v1"
    return campaign.run_worker(args, plan, design)


def launch_worker(args: argparse.Namespace, index: int) -> subprocess.Popen:
    log = ROOT / "supervisor" / f"worker_{index}.log"
    log.parent.mkdir(parents=True, exist_ok=True)
    command = [str(sys.executable), str(SCRIPT), "worker",
               "--worker-index", str(index), "--sample-python", str(args.sample_python),
               "--min-free-gib", str(args.min_free_gib),
               "--max-attempts", str(args.max_attempts),
               "--sample-timeout-seconds", str(args.sample_timeout_seconds)]
    with log.open("a", encoding="utf-8") as stream:
        process = subprocess.Popen(command, cwd=ARTIFACT, stdout=stream,
                                   stderr=subprocess.STDOUT, stdin=subprocess.DEVNULL,
                                   start_new_session=True)
    supervisor.write_json(ROOT / "supervisor" / f"worker_{index}.json",
                          {"pid": process.pid, "gpu": ENDPOINTS[index][1],
                           "port": ENDPOINTS[index][2], "started_utc": now(),
                           "log": str(log)})
    print(json.dumps({"event": "worker_started", "index": index,
                      "pid": process.pid, "log": str(log)}), flush=True)
    return process


def remaining(plan: dict, design: dict, max_attempts: int) -> int:
    states = plan["protocols"][PROTOCOL]
    records = campaign.read_records(ROOT, PROTOCOL, states, plan, design)
    return sum(campaign.selected_status(records.get(row["key"], [])) != "complete"
               and not campaign.unresolved_running(records.get(row["key"], []))
               and len(records.get(row["key"], [])) < max_attempts for row in states)


def finalize(args: argparse.Namespace, plan: dict, design: dict) -> None:
    summary = campaign.protocol_status(ROOT, PROTOCOL, plan, design)
    if summary["complete_states"] != 100:
        raise ValueError(f"cannot finalize incomplete Snake/WLLM subset: {summary}")
    original_protocols = campaign.PROTOCOLS
    try:
        campaign.PROTOCOLS = (PROTOCOL,)
        audit = campaign.verify_payloads(ROOT, plan, design)
    finally:
        campaign.PROTOCOLS = original_protocols
    if audit["verified_states"] != 100 or audit["mismatched_records"] != 0:
        raise ValueError(f"source/detector payload audit failed: {audit}")
    collect_records(ROOT / PROTOCOL)
    analysis = ROOT / PROTOCOL / "analysis"
    analysis.mkdir(parents=True, exist_ok=True)
    env = os.environ.copy()
    env["MPLCONFIGDIR"] = str(ROOT / "analysis_runtime" / "matplotlib")
    env["XDG_CACHE_HOME"] = str(ROOT / "analysis_runtime" / "cache")
    Path(env["MPLCONFIGDIR"]).mkdir(parents=True, exist_ok=True)
    Path(env["XDG_CACHE_HOME"]).mkdir(parents=True, exist_ok=True)
    command = [str(args.analysis_python), str(ARTIFACT / "tools/analyze_rq1_detection.py"),
               "--status", str(ROOT / PROTOCOL / "generation_status.csv"),
               "--files", str(ROOT / PROTOCOL / "file_scores.csv"),
               "--design", str(ROOT / PROTOCOL / "design.json"),
               "--out", str(analysis), "--bootstrap", str(args.bootstrap)]
    result = subprocess.run(command, cwd=ARTIFACT, env=env, capture_output=True,
                            text=True, check=False)
    (ROOT / "supervisor" / "analysis.log").write_text(
        result.stdout + result.stderr, encoding="utf-8")
    if result.returncode:
        raise RuntimeError(f"analysis failed ({result.returncode}): {result.stderr[-1200:]}")
    report = {"status": "complete", "finished_utc": now(), "planned_states": 100,
              "complete_states": summary["complete_states"], "payload_audit": audit,
              "bootstrap_replicates": args.bootstrap,
              "analysis_manifest_sha256": campaign.sha256(analysis / "analysis_manifest.json"),
              "sample_scores_sha256": campaign.sha256(ROOT / PROTOCOL / "sample_scores.csv")}
    supervisor.write_json(ROOT / "finalization_report.json", report)
    print(json.dumps({"event": "subset_complete", **report}), flush=True)


def foreground(args: argparse.Namespace) -> int:
    args.output_root = ROOT
    plan, design = load()
    if not args.sample_python.is_file() or not args.analysis_python.is_file():
        raise FileNotFoundError("sample or analysis Python is missing")
    if not args.model_dir.is_dir():
        raise FileNotFoundError(args.model_dir)
    lock_path = ROOT / "supervisor" / "supervisor.lock"
    lock_path.parent.mkdir(parents=True, exist_ok=True)
    with lock_path.open("w", encoding="utf-8") as lock:
        fcntl.flock(lock, fcntl.LOCK_EX | fcntl.LOCK_NB)
        supervisor.write_json(ROOT / "supervisor" / "supervisor.json",
                              {"pid": os.getpid(), "started_utc": now(),
                               "log": str(ROOT / "supervisor" / "supervisor.log")})

        def terminate(signum: int, _frame: object) -> None:
            raise RuntimeError(f"supervisor received signal {signum}")

        signal.signal(signal.SIGTERM, terminate)
        signal.signal(signal.SIGINT, terminate)
        try:
            stagnant = 0
            while True:
                summary = campaign.protocol_status(ROOT, PROTOCOL, plan, design)
                if summary["status"] == "complete":
                    break
                if remaining(plan, design, args.max_attempts) == 0:
                    raise RuntimeError(f"no safely retryable states remain: {summary}")
                for _, gpu, port in ENDPOINTS:
                    supervisor.ensure_server(args, design, gpu, port)
                before = summary["attempts_recorded"]
                workers = [launch_worker(args, index) for index in range(len(ENDPOINTS))]
                try:
                    while any(process.poll() is None for process in workers):
                        time.sleep(args.poll_seconds)
                        for (_, gpu, port), process in zip(ENDPOINTS, workers):
                            if process.poll() == 6:
                                continue
                            if supervisor.busy_owned_service(args, process, gpu, port):
                                continue
                            if not supervisor.healthy(port, design["model_id"])[0]:
                                supervisor.ensure_server(args, design, gpu, port)
                except Exception:
                    for process in workers:
                        if process.poll() is None:
                            process.terminate()
                    for process in workers:
                        try:
                            process.wait(timeout=30)
                        except subprocess.TimeoutExpired:
                            process.kill()
                    raise
                codes = [process.returncode for process in workers]
                summary = campaign.protocol_status(ROOT, PROTOCOL, plan, design)
                print(json.dumps({"event": "worker_round_finished", "codes": codes,
                                  "status": summary}), flush=True)
                if summary["status"] == "complete":
                    break
                for (_, gpu, port), code in zip(ENDPOINTS, codes):
                    if code == 6:
                        supervisor.restart_owned_server(args, design, gpu, port)
                if 4 in codes or 5 in codes:
                    raise RuntimeError(f"worker stopped for disk floor or runner crash: {codes}")
                stagnant = stagnant + 1 if summary["attempts_recorded"] == before else 0
                if stagnant >= 2:
                    raise RuntimeError(f"no recorded progress in two worker rounds: {summary}")
            finalize(args, plan, design)
            return 0
        except Exception as exc:
            failure = {"event": "subset_incomplete", "time_utc": now(),
                       "error": f"{type(exc).__name__}: {exc}"}
            supervisor.write_json(ROOT / "supervisor" / "last_failure.json", failure)
            print(json.dumps(failure), flush=True)
            return 1
        finally:
            supervisor.stop_owned_servers(args)


def start(args: argparse.Namespace) -> int:
    prepare()
    status_file = ROOT / "supervisor" / "supervisor.json"
    if status_file.is_file():
        old = json.loads(status_file.read_text(encoding="utf-8"))
        if supervisor.pid_alive(int(old["pid"])):
            print(json.dumps({"event": "already_running", **old}), flush=True)
            return 0
    log = ROOT / "supervisor" / "supervisor.log"
    log.parent.mkdir(parents=True, exist_ok=True)
    command = [str(sys.executable), str(SCRIPT), "foreground",
               "--sample-python", str(args.sample_python),
               "--analysis-python", str(args.analysis_python),
               "--model-dir", str(args.model_dir),
               "--server-ready-seconds", str(args.server_ready_seconds),
               "--poll-seconds", str(args.poll_seconds),
               "--min-free-gib", str(args.min_free_gib),
               "--sample-timeout-seconds", str(args.sample_timeout_seconds),
               "--max-attempts", str(args.max_attempts),
               "--bootstrap", str(args.bootstrap)]
    with log.open("a", encoding="utf-8") as stream:
        process = subprocess.Popen(command, cwd=ARTIFACT, stdout=stream,
                                   stderr=subprocess.STDOUT, stdin=subprocess.DEVNULL,
                                   start_new_session=True)
    supervisor.write_json(status_file, {"pid": process.pid, "started_utc": now(),
                                       "log": str(log)})
    print(json.dumps({"event": "supervisor_started", "pid": process.pid,
                      "output_root": str(ROOT), "log": str(log)}), flush=True)
    return 0


def parser() -> argparse.ArgumentParser:
    argp = argparse.ArgumentParser(description=__doc__)
    argp.add_argument("command", choices=("plan", "status", "worker", "foreground", "start"))
    argp.add_argument("--worker-index", type=int, default=0)
    argp.add_argument("--sample-python", type=Path, default=supervisor.SAMPLE_PYTHON)
    argp.add_argument("--analysis-python", type=Path, default=supervisor.ANALYSIS_PYTHON)
    argp.add_argument("--model-dir", type=Path, default=supervisor.MODEL_DIR)
    argp.add_argument("--server-ready-seconds", type=int, default=300)
    argp.add_argument("--poll-seconds", type=int, default=20)
    argp.add_argument("--min-free-gib", type=float, default=5.0)
    argp.add_argument("--sample-timeout-seconds", type=int, default=3600)
    argp.add_argument("--max-attempts", type=int, default=2)
    argp.add_argument("--max-new", type=int, default=0)
    argp.add_argument("--bootstrap", type=int, default=10000)
    return argp


def main() -> int:
    args = parser().parse_args()
    args.sample_python = args.sample_python.resolve()
    args.analysis_python = args.analysis_python.resolve()
    args.model_dir = args.model_dir.resolve()
    if args.command == "plan":
        plan, _ = prepare()
        print(json.dumps({"output_root": str(ROOT), "states": len(plan["protocols"][PROTOCOL]),
                          "plan_sha256": campaign.sha256(ROOT / "campaign_plan.json")}))
        return 0
    if args.command == "status":
        print(json.dumps(status(), sort_keys=True, indent=2))
        return 0
    if args.command == "worker":
        return worker(args)
    if args.command == "start":
        return start(args)
    return foreground(args)


if __name__ == "__main__":
    raise SystemExit(main())
