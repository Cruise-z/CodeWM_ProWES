#!/usr/bin/env python3
"""Detached two-GPU supervisor for the staged RQ1 detector-score campaign.

The supervisor owns any model servers it starts, records their PIDs and logs,
resumes workers after a transient service failure, and finalizes results only
when every planned AUROC and RDSC state has a valid complete record.
"""

from __future__ import annotations

import argparse
import fcntl
import json
import os
from pathlib import Path
import signal
import socket
import subprocess
import sys
import time
from datetime import datetime, timezone


sys.path.insert(0, str(Path(__file__).resolve().parent))
import run_rq1_detection_campaign as campaign  # noqa: E402


SCRIPT = Path(__file__).resolve()
SERVER_SCRIPT = campaign.SERVER_LAUNCHER
MODEL_DIR = Path("/home/zhaorz/.cache/modelscope/hub/models/Qwen/Qwen2___5-Coder-32B-Instruct")
SAMPLE_PYTHON = Path("/home/zhaorz/software/anaconda3/envs/myMetagpt/bin/python")
ANALYSIS_PYTHON = Path("/home/zhaorz/software/anaconda3/bin/python3")
ENDPOINTS = ((0, 2, 8001), (1, 3, 8002))


def now() -> str:
    return datetime.now(timezone.utc).isoformat(timespec="seconds")


def write_json(path: Path, value: dict) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    temporary = path.with_name(f"{path.name}.tmp.{os.getpid()}")
    temporary.write_bytes(campaign.canonical(value))
    temporary.replace(path)


def pid_alive(pid: int) -> bool:
    try:
        os.kill(pid, 0)
    except ProcessLookupError:
        return False
    except PermissionError:
        return True
    try:
        state = Path(f"/proc/{pid}/stat").read_text(encoding="utf-8").split(") ", 1)[1][0]
        return state != "Z"
    except (OSError, IndexError):
        return True


def script_pid_alive(pid: int) -> bool:
    if not pid_alive(pid):
        return False
    command_line = Path(f"/proc/{pid}/cmdline")
    try:
        return SCRIPT.name.encode("utf-8") in command_line.read_bytes()
    except OSError:
        return False


def owned_server_pid_alive(pid: int, model_dir: Path, gpu: int, port: int) -> bool:
    if not pid_alive(pid):
        return False
    try:
        command = Path(f"/proc/{pid}/cmdline").read_bytes()
        environment = Path(f"/proc/{pid}/environ").read_bytes()
        working_dir = Path(f"/proc/{pid}/cwd").resolve()
    except OSError:
        return False
    return (b"uvicorn" in command and b"server:app" in command
            and working_dir == (campaign.HISTORICAL_RUNTIME / "modelDeployer").resolve()
            and f"CODEWM_MODEL_ID={model_dir}".encode() in environment
            and f"CUDA_VISIBLE_DEVICES={gpu}".encode() in environment
            and f"CODEWM_MODEL_PORT={port}".encode() in environment)


def stop_owned_servers(args: argparse.Namespace) -> None:
    for _, gpu, port in ENDPOINTS:
        metadata = args.output_root / "services" / f"gpu{gpu}_port{port}.json"
        if not metadata.is_file():
            continue
        saved = json.loads(metadata.read_text(encoding="utf-8"))
        pid = int(saved["pid"])
        if owned_server_pid_alive(pid, args.model_dir, gpu, port):
            os.kill(pid, signal.SIGTERM)
            print(json.dumps({"event": "owned_server_stopped", "gpu": gpu,
                              "port": port, "pid": pid}), flush=True)


def endpoint_url(port: int) -> str:
    return f"http://127.0.0.1:{port}/v1"


def endpoint_occupied(port: int) -> bool:
    try:
        with socket.create_connection(("127.0.0.1", port), timeout=2):
            return True
    except OSError:
        return False


def healthy(port: int, model_id: str) -> tuple[bool, str]:
    try:
        served = campaign.health_check(endpoint_url(port), model_id)
        return True, served
    except Exception as exc:
        return False, str(exc)


def owned_service_active(args: argparse.Namespace, gpu: int, port: int) -> bool:
    metadata = args.output_root / "services" / f"gpu{gpu}_port{port}.json"
    if not metadata.is_file():
        return False
    try:
        owner = json.loads(metadata.read_text(encoding="utf-8"))
        return (owner.get("historical_runtime_sha256") == campaign.historical_runtime_sha256()
                and owned_server_pid_alive(int(owner["pid"]), args.model_dir, gpu, port))
    except (OSError, ValueError, KeyError, TypeError):
        return False


def busy_owned_service(args: argparse.Namespace, worker: subprocess.Popen,
                       gpu: int, port: int) -> bool:
    return (worker.poll() is None and owned_service_active(args, gpu, port)
            and endpoint_occupied(port))


def restart_owned_server(args: argparse.Namespace, design: dict, gpu: int, port: int) -> None:
    """Release a timed-out sample's busy server before retrying its shard."""
    metadata = args.output_root / "services" / f"gpu{gpu}_port{port}.json"
    if not owned_service_active(args, gpu, port):
        raise RuntimeError(f"cannot restart GPU {gpu}: historical server ownership is unverified")
    pid = int(json.loads(metadata.read_text(encoding="utf-8"))["pid"])
    os.kill(pid, signal.SIGTERM)
    deadline = time.monotonic() + 30
    while time.monotonic() < deadline and pid_alive(pid):
        time.sleep(1)
    if pid_alive(pid) and owned_server_pid_alive(pid, args.model_dir, gpu, port):
        os.kill(pid, signal.SIGKILL)
    deadline = time.monotonic() + 30
    while time.monotonic() < deadline and (pid_alive(pid) or endpoint_occupied(port)):
        time.sleep(1)
    if pid_alive(pid) or endpoint_occupied(port):
        raise RuntimeError(f"GPU {gpu} timed-out server did not release port {port}")
    print(json.dumps({"event": "timed_out_server_restarted", "gpu": gpu,
                      "port": port, "old_pid": pid}), flush=True)
    ensure_server(args, design, gpu, port)


def ensure_server(args: argparse.Namespace, design: dict, gpu: int, port: int) -> dict:
    healthy_now, detail = healthy(port, design["model_id"])
    metadata = args.output_root / "services" / f"gpu{gpu}_port{port}.json"
    logfile = args.output_root / "services" / f"gpu{gpu}_port{port}.log"
    if healthy_now:
        if not metadata.is_file():
            raise RuntimeError(f"port {port} serves the expected model but its detector runtime is unverified")
        owner = json.loads(metadata.read_text(encoding="utf-8"))
        if (owner.get("historical_runtime_sha256") != campaign.historical_runtime_sha256()
                or not owned_server_pid_alive(int(owner["pid"]), args.model_dir, gpu, port)):
            raise RuntimeError(f"port {port} is not the owned frozen historical detector runtime")
        return {"gpu": gpu, "port": port, "status": "healthy",
                "served_model": detail, "pid": owner["pid"], "log": str(logfile)}
    if endpoint_occupied(port):
        raise RuntimeError(f"port {port} is occupied but not a healthy {design['model_id']} server: {detail}")
    if metadata.is_file():
        old = json.loads(metadata.read_text(encoding="utf-8"))
        if pid_alive(int(old["pid"])):
            raise RuntimeError(f"managed server PID {old['pid']} is alive but port {port} is unavailable")
    if campaign.sha256(args.model_dir / "config.json") != design["model_config_sha256"]:
        raise ValueError("Qwen2.5 model config hash differs from campaign design")
    logfile.parent.mkdir(parents=True, exist_ok=True)
    environment = os.environ.copy()
    environment.update({
        "CODEWM_MODEL_ID": str(args.model_dir),
        "CUDA_VISIBLE_DEVICES": str(gpu),
        "CODEWM_MODEL_PORT": str(port),
        "NO_PROXY": "127.0.0.1,localhost,::1",
        "no_proxy": "127.0.0.1,localhost,::1",
    })
    with logfile.open("a", encoding="utf-8") as stream:
        process = subprocess.Popen([str(SERVER_SCRIPT)], cwd=campaign.ARTIFACT,
                                   env=environment, stdout=stream,
                                   stderr=subprocess.STDOUT, stdin=subprocess.DEVNULL,
                                   start_new_session=True)
    write_json(metadata, {"pid": process.pid, "gpu": gpu, "port": port,
                          "model_dir": str(args.model_dir), "started_utc": now(),
                          "historical_runtime_sha256": campaign.historical_runtime_sha256(),
                          "log": str(logfile)})
    deadline = time.monotonic() + args.server_ready_seconds
    while time.monotonic() < deadline:
        ready, served = healthy(port, design["model_id"])
        if ready:
            print(json.dumps({"event": "server_ready", "gpu": gpu,
                              "port": port, "pid": process.pid,
                              "model": served}), flush=True)
            return {"gpu": gpu, "port": port, "status": "healthy",
                    "served_model": served, "pid": process.pid, "log": str(logfile)}
        if process.poll() is not None:
            raise RuntimeError(f"GPU {gpu} server exited {process.returncode}; see {logfile}")
        time.sleep(5)
    raise TimeoutError(f"GPU {gpu} server did not become ready; see {logfile}")


def launch_worker(args: argparse.Namespace, protocol: str, index: int, port: int) -> subprocess.Popen:
    command = [
        str(args.sample_python), str(campaign.ARTIFACT / "tools/run_rq1_detection_campaign.py"),
        "--output-root", str(args.output_root), "worker",
        "--protocol", protocol, "--worker-index", str(index),
        "--worker-count", "2", "--server-url", endpoint_url(port),
        "--sample-python", str(args.sample_python),
        "--min-free-gib", str(args.min_free_gib),
        "--max-attempts", str(args.max_attempts),
        "--sample-timeout-seconds", str(args.sample_timeout_seconds),
    ]
    log = args.output_root / "supervisor" / f"{protocol}_worker{index}.log"
    log.parent.mkdir(parents=True, exist_ok=True)
    with log.open("a", encoding="utf-8") as stream:
        process = subprocess.Popen(command, cwd=campaign.ARTIFACT,
                                   stdout=stream, stderr=subprocess.STDOUT,
                                   stdin=subprocess.DEVNULL, start_new_session=True)
    write_json(args.output_root / "supervisor" / f"{protocol}_worker{index}.json",
               {"pid": process.pid, "protocol": protocol, "worker_index": index,
                "port": port, "started_utc": now(), "log": str(log)})
    print(json.dumps({"event": "worker_started", "protocol": protocol,
                      "worker_index": index, "pid": process.pid,
                      "log": str(log)}), flush=True)
    return process


def retryable_count(output: Path, protocol: str, plan: dict, design: dict,
                    max_attempts: int) -> int:
    states = plan["protocols"][protocol]
    records = campaign.read_records(output, protocol, states, plan, design)
    return sum(
        campaign.selected_status(records.get(state["key"], [])) != "complete"
        and not campaign.unresolved_running(records.get(state["key"], []))
        and len(records.get(state["key"], [])) < max_attempts
        for state in states
    )


def run_phase(args: argparse.Namespace, protocol: str, plan: dict, design: dict) -> dict:
    stagnant_rounds = 0
    while True:
        summary = campaign.protocol_status(args.output_root, protocol, plan, design)
        if summary["status"] == "complete":
            return summary
        remaining = retryable_count(args.output_root, protocol, plan, design,
                                    args.max_attempts)
        if remaining == 0:
            raise RuntimeError(f"{protocol} has unresolved states without safe automatic retry: {summary}")
        for _, gpu, port in ENDPOINTS:
            ensure_server(args, design, gpu, port)
        attempts_before = summary["attempts_recorded"]
        workers = [launch_worker(args, protocol, index, port)
                   for index, _, port in ENDPOINTS]
        try:
            while any(process.poll() is None for process in workers):
                time.sleep(args.poll_seconds)
                # The historical server can block /healthz while generating.
                # Its owned PID and bound port are sufficient while the
                # corresponding worker is still processing a sample.
                for (_, gpu, port), worker in zip(ENDPOINTS, workers):
                    if worker.poll() == 6:
                        # The timeout path will restart this owned server
                        # after the other shard's worker has also exited.
                        continue
                    if busy_owned_service(args, worker, gpu, port):
                        continue
                    if not healthy(port, design["model_id"])[0]:
                        ensure_server(args, design, gpu, port)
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
        summary = campaign.protocol_status(args.output_root, protocol, plan, design)
        print(json.dumps({"event": "phase_round_finished", "protocol": protocol,
                          "worker_return_codes": codes, "status": summary}), flush=True)
        if summary["status"] == "complete":
            return summary
        for (_, gpu, port), code in zip(ENDPOINTS, codes):
            if code == 6:
                restart_owned_server(args, design, gpu, port)
        if 4 in codes or 5 in codes:
            raise RuntimeError(f"{protocol} worker stopped for disk floor or runner crash: {codes}")
        stagnant_rounds = stagnant_rounds + 1 if summary["attempts_recorded"] == attempts_before else 0
        if stagnant_rounds >= 2:
            raise RuntimeError(f"{protocol} made no recorded progress in two worker rounds: {summary}")
        if retryable_count(args.output_root, protocol, plan, design, args.max_attempts) == 0:
            raise RuntimeError(f"{protocol} still incomplete after allowed attempts: {summary}")


def foreground(args: argparse.Namespace) -> int:
    plan, design = campaign.read_plan(args.output_root)
    if not args.sample_python.is_file() or not args.analysis_python.is_file() or not SERVER_SCRIPT.is_file():
        raise FileNotFoundError("sample Python, analysis Python, or model server launcher is missing")
    if not args.model_dir.is_dir():
        raise FileNotFoundError(args.model_dir)
    lock_path = args.output_root / "supervisor/supervisor.lock"
    lock_path.parent.mkdir(parents=True, exist_ok=True)
    with lock_path.open("w", encoding="utf-8") as lock:
        try:
            fcntl.flock(lock, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError as exc:
            raise RuntimeError("another campaign supervisor is active") from exc
        write_json(args.output_root / "supervisor/supervisor.json",
                   {"pid": os.getpid(), "started_utc": now(),
                    "log": str(args.output_root / "supervisor/supervisor.log")})
        def terminate(signum: int, _frame: object) -> None:
            raise RuntimeError(f"supervisor received signal {signum}")

        signal.signal(signal.SIGTERM, terminate)
        signal.signal(signal.SIGINT, terminate)
        try:
            phases = {protocol: run_phase(args, protocol, plan, design)
                      for protocol in campaign.PROTOCOLS}
            report = campaign.finalize(args.output_root, plan, design,
                                       args.analysis_python, args.bootstrap)
            print(json.dumps({"event": "campaign_complete", "phases": phases,
                              "finalization": report["status"]}), flush=True)
            return 0
        except Exception as exc:
            failure = {"event": "campaign_incomplete", "time_utc": now(),
                       "error": f"{type(exc).__name__}: {exc}"}
            write_json(args.output_root / "supervisor/last_failure.json", failure)
            print(json.dumps(failure), flush=True)
            return 1
        finally:
            stop_owned_servers(args)


def detach(args: argparse.Namespace) -> int:
    campaign.make_plan(args.output_root)
    status_file = args.output_root / "supervisor/supervisor.json"
    if status_file.is_file():
        prior = json.loads(status_file.read_text(encoding="utf-8"))
        if script_pid_alive(int(prior["pid"])):
            print(json.dumps({"event": "already_running", **prior}), flush=True)
            return 0
    log = args.output_root / "supervisor/supervisor.log"
    log.parent.mkdir(parents=True, exist_ok=True)
    command = [str(sys.executable), str(SCRIPT),
               "--output-root", str(args.output_root),
               "--sample-python", str(args.sample_python),
               "--analysis-python", str(args.analysis_python),
               "--model-dir", str(args.model_dir),
               "--server-ready-seconds", str(args.server_ready_seconds),
               "--poll-seconds", str(args.poll_seconds),
               "--min-free-gib", str(args.min_free_gib),
               "--sample-timeout-seconds", str(args.sample_timeout_seconds),
               "--max-attempts", str(args.max_attempts),
               "--bootstrap", str(args.bootstrap), "foreground"]
    with log.open("a", encoding="utf-8") as stream:
        process = subprocess.Popen(command, cwd=campaign.ARTIFACT,
                                   stdout=stream, stderr=subprocess.STDOUT,
                                   stdin=subprocess.DEVNULL, start_new_session=True)
    write_json(status_file, {"pid": process.pid, "started_utc": now(),
                             "log": str(log)})
    print(json.dumps({"event": "supervisor_started", "pid": process.pid,
                      "log": str(log), "output_root": str(args.output_root)}), flush=True)
    return 0


def inspect(args: argparse.Namespace) -> int:
    status_file = args.output_root / "supervisor/supervisor.json"
    supervisor = json.loads(status_file.read_text(encoding="utf-8")) if status_file.is_file() else {}
    services = []
    for _, gpu, port in ENDPOINTS:
        metadata = args.output_root / "services" / f"gpu{gpu}_port{port}.json"
        item = json.loads(metadata.read_text(encoding="utf-8")) if metadata.is_file() else {}
        ok, detail = healthy(port, "Qwen2.5-Coder-32B-Instruct")
        services.append({"gpu": gpu, "port": port, "healthy": ok,
                         "detail": detail, "pid": item.get("pid"),
                         "process_alive": pid_alive(int(item["pid"])) if item.get("pid") else False,
                         "log": item.get("log")})
    result = {"supervisor": {**supervisor,
                              "alive": script_pid_alive(int(supervisor["pid"])) if supervisor.get("pid") else False},
              "services": services}
    if (args.output_root / "campaign_plan.json").is_file():
        plan, design = campaign.read_plan(args.output_root)
        result["campaign"] = {name: campaign.protocol_status(args.output_root, name, plan, design)
                              for name in campaign.PROTOCOLS}
    print(json.dumps(result, indent=2, sort_keys=True))
    return 0


def parser() -> argparse.ArgumentParser:
    argp = argparse.ArgumentParser(description=__doc__)
    argp.add_argument("--output-root", type=Path, default=campaign.DEFAULT_OUTPUT)
    argp.add_argument("--sample-python", type=Path, default=SAMPLE_PYTHON)
    argp.add_argument("--analysis-python", type=Path, default=ANALYSIS_PYTHON)
    argp.add_argument("--model-dir", type=Path, default=MODEL_DIR)
    argp.add_argument("--server-ready-seconds", type=int, default=300)
    argp.add_argument("--poll-seconds", type=int, default=20)
    argp.add_argument("--min-free-gib", type=float, default=5.0)
    argp.add_argument("--sample-timeout-seconds", type=int, default=3600)
    argp.add_argument("--max-attempts", type=int, default=2)
    argp.add_argument("--bootstrap", type=int, default=10000)
    argp.add_argument("command", choices=("start", "foreground", "inspect"))
    return argp


def main() -> int:
    args = parser().parse_args()
    args.output_root = args.output_root.resolve()
    args.sample_python = args.sample_python.resolve()
    args.analysis_python = args.analysis_python.resolve()
    args.model_dir = args.model_dir.resolve()
    if (args.poll_seconds < 5 or args.server_ready_seconds < 10
            or args.sample_timeout_seconds < 60 or args.max_attempts < 1):
        raise ValueError("invalid supervisor timing or retry limit")
    if args.command == "start":
        return detach(args)
    if args.command == "inspect":
        return inspect(args)
    return foreground(args)


if __name__ == "__main__":
    raise SystemExit(main())
