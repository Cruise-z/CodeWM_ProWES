#!/usr/bin/env python3
"""Read-only audit of selected RQ1 logs against the paper's outcome rules.

This command never changes the master table or logs. It reports outcomes
supported by explicit terminal-stage evidence. Pytest collection errors occur
before a test case can run and therefore fall under BE's configuration stage.
Test-process timeout or termination after test execution starts is treated as
a TE-stage failure; the package documentation states this operational rule.
"""

from __future__ import annotations

import argparse
from collections import Counter
import csv
import hashlib
import io
import json
from pathlib import Path, PurePosixPath
import re
import sys

from snapshot_archives import SnapshotStore


SWEEP = Path(__file__).resolve().parents[1]
MASTER = SWEEP / "data/watermark_points.csv"
LOGS = SWEEP / "per_strength_evidence"
MANIFEST = LOGS / "manifest.csv"

COLLECTION_HEADER = re.compile(rb"^\s*_{3,}\s*ERROR collecting\b", re.I)
COLLECTION_ABORT = re.compile(
    rb"^\s*!{3,}\s*Interrupted:\s*[1-9]\d*\s+errors?\s+during collection", re.I
)
PASSED_SUMMARY = re.compile(rb"^\s*[1-9]\d*\s+passed\s+in\b", re.I)
FAILED_SUMMARY = re.compile(rb"\b[1-9]\d*\s+failed\b", re.I)
NO_TESTS = re.compile(rb"^\s*no tests ran in\b", re.I)
PYTEST = re.compile(rb"^>>> Running pytest\s*$", re.I)
TIMEOUT_POLICY = re.compile(
    rb"Reached TIMEOUT.*Treating as SUCCESS by policy", re.I
)
FINAL_SUCCESS = re.compile(
    rb"Evaluation, packaging, and smoke run-check finished successfully", re.I
)
SMOKE_SUCCESS = re.compile(
    rb"Packaged artifact (?:exited successfully|ran for .*Treating as successful startup)", re.I
)
ERROR_DETAIL = re.compile(
    rb"^\s*E\s+(?:ImportError|ModuleNotFoundError|SyntaxError|"
    rb"IndentationError|TabError|NameError):", re.I
)


def selected_log_path(root: Path, evaluation_log: str) -> Path:
    relative = PurePosixPath(evaluation_log)
    if relative.is_absolute() or ".." in relative.parts or relative.name != "evaluation.log":
        raise ValueError(f"Unsafe selected log path: {evaluation_log}")
    return root.joinpath(*relative.with_name("evaluation.txt").parts)


def load_csv(path: Path) -> list[dict[str, str]]:
    with path.open(newline="", encoding="utf-8") as source:
        return list(csv.DictReader(source))


def scan(data: bytes) -> dict[str, object]:
    markers: dict[str, list[tuple[int, str]]] = {
        "pytest": [], "collection_header": [], "collection_abort": [],
        "error_detail": [], "passed": [], "failed": [], "no_tests": [],
        "timeout_policy": [], "smoke_success": [], "final_success": [],
    }
    patterns = {
        "pytest": PYTEST, "collection_header": COLLECTION_HEADER,
        "collection_abort": COLLECTION_ABORT, "error_detail": ERROR_DETAIL,
        "passed": PASSED_SUMMARY, "failed": FAILED_SUMMARY,
        "no_tests": NO_TESTS, "timeout_policy": TIMEOUT_POLICY,
        "smoke_success": SMOKE_SUCCESS, "final_success": FINAL_SUCCESS,
    }
    for number, line in enumerate(io.BytesIO(data), 1):
        prefix = line[:4096]
        for name, pattern in patterns.items():
            if pattern.search(prefix) and len(markers[name]) < 3:
                excerpt = prefix.decode("utf-8", "replace").strip()[:240]
                markers[name].append((number, excerpt))
    return {"sha256": hashlib.sha256(data).hexdigest(), "markers": markers}


def report_item(
    row: dict[str, str], audit: dict[str, str] | None, scan_result: dict[str, object],
    *, proposed: str, rule: str, decision: str,
) -> dict[str, object]:
    markers = scan_result["markers"]
    excerpt_keys = (
        "pytest", "collection_header", "error_detail", "collection_abort",
        "passed", "failed", "no_tests", "timeout_policy",
        "smoke_success", "final_success",
    )
    excerpts = [
        {"line": number, "text": line, "marker": key}
        for key in excerpt_keys for number, line in markers[key]
    ]
    excerpts.sort(key=lambda item: (item["line"], item["marker"]))
    return {
        "project": row["project"],
        "language": row["language"],
        "method_config": row["method_config"],
        "strength": row["strength"],
        "evaluation_log": row["evaluation_log"],
        "current_category": row["category"],
        "current_log_category": row["log_category"],
        "proposed_category": proposed,
        "decision": decision,
        "rule": rule,
        "log_sha256": scan_result["sha256"],
        "audit_classifier_reasons": audit["classifier_reasons"] if audit else "",
        "excerpts": excerpts,
    }


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--dry-run", action="store_true", required=True)
    parser.add_argument("--master", type=Path, default=MASTER)
    parser.add_argument("--manifest", type=Path, default=MANIFEST)
    parser.add_argument("--audit", type=Path, help="Optional classifier-evidence cross-check")
    parser.add_argument("--logs-root", type=Path, default=LOGS)
    parser.add_argument("--output", type=Path, help="Optional JSON report path; stdout otherwise")
    args = parser.parse_args()

    rows = load_csv(args.master)
    manifest_rows = load_csv(args.manifest)
    manifest = {row["output_txt"]: row for row in manifest_rows}
    if len(manifest) != len(manifest_rows):
        raise ValueError("Duplicate output paths in point-log manifest")
    if args.audit:
        audit_rows = load_csv(args.audit)
        audits = {row["evaluation_log"]: row for row in audit_rows}
        if len(audits) != len(audit_rows):
            raise ValueError("Duplicate selected-log paths in classification audit")
    else:
        audits = {}

    changes: list[dict[str, object]] = []
    review: list[dict[str, object]] = []
    retained: list[dict[str, object]] = []
    examined = 0
    with SnapshotStore(args.logs_root) as store:
        for row in rows:
            if row["language"] != "python" or row["log_category"] != "TE":
                continue
            examined += 1
            selected = row["evaluation_log"]
            path = selected_log_path(args.logs_root, selected)
            relative_txt = path.relative_to(args.logs_root).as_posix()
            if relative_txt not in manifest:
                raise ValueError(f"Missing point-log manifest record: {selected}")
            audit = audits.get(selected)
            if args.audit and not audit:
                raise ValueError(f"Missing classifier audit record: {selected}")
            if audit and audit["category"] != row["log_category"]:
                raise ValueError(f"Audit/master direct-log category differs: {selected}")
            log = scan(store.read_log_bytes(relative_txt))
            if log["sha256"] != manifest[relative_txt]["sha256"]:
                raise ValueError(f"Selected log hash differs from point-log manifest: {selected}")
            if audit and log["sha256"] != json.loads(audit["evidence_json"])["log_sha256"]:
                raise ValueError(f"Selected log hash differs from classifier audit: {selected}")
            markers = log["markers"]
            has = lambda key: bool(markers[key])

            if (
                has("pytest") and has("collection_header") and has("collection_abort")
                and not has("passed") and not has("failed") and not has("final_success")
            ):
                changes.append(report_item(
                    row, audit, log, proposed="BE", rule="pytest_collection_aborted_before_tests",
                    decision="change",
                ))
            elif (
                has("pytest") and has("timeout_policy") and has("passed")
                and not has("failed") and not has("collection_header")
                and has("smoke_success") and has("final_success")
            ):
                changes.append(report_item(
                    row, audit, log, proposed="Pass", rule="tests_passed_and_smoke_succeeded",
                    decision="change",
                ))
            elif (
                has("pytest") and has("no_tests") and not has("collection_header")
                and not has("passed") and not has("failed") and not has("final_success")
            ):
                changes.append(report_item(
                    row, audit, log, proposed="BE", rule="no_required_tests_discovered",
                    decision="change",
                ))
            elif has("pytest") and has("timeout_policy") and not has("passed") and not has("failed"):
                retained.append(report_item(
                    row, audit, log, proposed="TE", rule="required_test_step_timed_out",
                    decision="retain",
                ))

    changes.sort(key=lambda item: item["evaluation_log"])
    review.sort(key=lambda item: item["evaluation_log"])
    retained.sort(key=lambda item: item["evaluation_log"])
    report = {
        "mode": "dry-run; no data modified",
        "paper_definition": {
            "BE": "build, configuration, dependency, or artifact construction fails before required tests complete",
            "TE": "the required test step starts and fails its cases or ends without successful completion",
            "Pass": "build and required tests pass, and the post-build startup check succeeds",
        },
        "summary": {
            "python_log_TE_rows_examined": examined,
            "proposed_changes": len(changes),
            "by_rule": dict(sorted(Counter(item["rule"] for item in changes).items())),
            "by_proposed_category": dict(sorted(Counter(item["proposed_category"] for item in changes).items())),
            "review_only": len(review),
            "review_by_rule": dict(sorted(Counter(item["rule"] for item in review).items())),
            "retained_by_rule": dict(sorted(Counter(item["rule"] for item in retained).items())),
        },
        "changes": changes,
        "review": review,
        "retained": retained,
    }
    if args.output:
        args.output.parent.mkdir(parents=True, exist_ok=True)
        args.output.write_text(json.dumps(report, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
        print(json.dumps({"report": str(args.output), "summary": report["summary"]}, ensure_ascii=False))
    else:
        json.dump(report, sys.stdout, ensure_ascii=False, indent=2)
        sys.stdout.write("\n")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
