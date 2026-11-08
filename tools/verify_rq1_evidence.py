#!/usr/bin/env python3
"""Verify the released RQ1 baseline, applicability, and detectability evidence."""

from __future__ import annotations

import ast
import csv
import hashlib
import json
import math
import subprocess
import sys
from collections import Counter
from decimal import Decimal, ROUND_HALF_UP
from pathlib import Path

from build_rq1_baseline_ledgers import build_ledgers


ROOT = Path(__file__).resolve().parents[1]
RQ1_RESULTS = ROOT / "results" / "RQ1"
BASELINE = RQ1_RESULTS / "05_baseline_qualification"
PROMPTS = ROOT / "RQ1" / "02_prompts"
IGNORED_TREE_PARTS = {
    ".git",
    # Local repository metadata is excluded from the canonical source-tree hash.
    ".git-local-metadata",
    "DTResults",
    "__pycache__",
    ".pytest_cache",
    "build",
    "target",
}


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(4 * 1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def tree_hash(root: Path) -> str:
    """Reproduce the campaign's canonical repository-tree hash."""
    entries = []
    for path in sorted(
        candidate for candidate in root.rglob("*") if candidate.is_file()
    ):
        relative = path.relative_to(root)
        if any(part in IGNORED_TREE_PARTS for part in relative.parts):
            continue
        entries.append(
            {
                "path": relative.as_posix(),
                "size": path.stat().st_size,
                "sha256": sha256(path),
            }
        )
    encoded = json.dumps(
        entries, ensure_ascii=False, sort_keys=True, separators=(",", ":")
    ).encode("utf-8")
    return hashlib.sha256(encoded).hexdigest()


def csv_rows(path: Path) -> list[dict[str, str]]:
    with path.open(encoding="utf-8", newline="") as handle:
        return list(csv.DictReader(handle))


def verify_prompts() -> dict[str, object]:
    summary = json.loads((PROMPTS / "bundle_summary.json").read_text(encoding="utf-8"))
    stage0 = csv_rows(PROMPTS / "stage0" / "prompt_manifest.csv")
    stage1 = csv_rows(PROMPTS / "stage1" / "prompt_manifest.csv")
    stage0_json = json.loads(
        (PROMPTS / "stage0" / "prompt_manifest.json").read_text(encoding="utf-8")
    )["rows"]
    stage1_json = json.loads(
        (PROMPTS / "stage1" / "prompt_manifest.json").read_text(encoding="utf-8")
    )["rows"]

    assert len(stage0) == len(stage0_json) == summary["stage0_prompt_count"] == 42
    assert len(stage1) == len(stage1_json) == summary["stage1_prompt_count"] == 480
    assert Counter(row["language"] for row in stage0) == {
        "cpp": 14,
        "java": 14,
        "python": 14,
    }
    assert Counter(row["language"] for row in stage1) == {
        "cpp": 181,
        "java": 156,
        "python": 143,
    }
    assert summary["stage1_source_restoration_counts"] == {
        "accepted_repository_content": 316,
        "restored_leading_h2": 164,
    }

    checked_stage0 = 0
    for row in stage0:
        prompt = ROOT / row["prompt_path"]
        source = ROOT / row["source_prompt_path"]
        checkpoint = ROOT / row["checkpoint_path"]
        assert sha256(prompt) == sha256(source) == row["prompt_sha256"]
        assert sha256(checkpoint) == row["checkpoint_sha256"]
        checked_stage0 += 1

    system_prompt = PROMPTS / "stage1" / "system_prompt.txt"
    system_prompt_sha256 = sha256(system_prompt)
    checked_stage1 = 0
    stage1_keys: set[tuple[str, str]] = set()
    for row in stage1:
        key = (row["unit_id"], row["action_index"])
        assert key not in stage1_keys
        stage1_keys.add(key)
        user_prompt = ROOT / row["user_prompt_path"]
        input_context = ROOT / row["input_context_path"]
        request_metadata = ROOT / row["request_metadata_path"]
        assert sha256(user_prompt) == row["user_prompt_sha256"]
        assert sha256(input_context) == row["input_context_sha256"]
        assert row["system_prompt_sha256"] == system_prompt_sha256
        metadata = json.loads(request_metadata.read_text(encoding="utf-8"))
        assert metadata["status"] == "exact_reconstruction_from_immutable_run_state"
        assert metadata["unit_id"] == row["unit_id"]
        assert str(metadata["action_index"]) == row["action_index"]
        assert metadata["filename"] == row["filename"]
        assert metadata["user_prompt_sha256"] == row["user_prompt_sha256"]
        assert metadata["input_context_sha256"] == row["input_context_sha256"]
        assert metadata["checkpoint_sha256"] == row["checkpoint_sha256"]
        assert str(metadata["rng_seed"]) == row["rng_seed"]
        assert metadata["generated_code_sha256"] == row["generated_code_sha256"]
        checked_stage1 += 1

    for source_key in ("write_code_source", "role_source", "engineer_source", "task_manifest"):
        assert sha256(ROOT / summary[source_key]) == summary[f"{source_key}_sha256"]

    return {
        "stage0_prompts": checked_stage0,
        "stage1_prompts": checked_stage1,
        "stage0_language_matrix": "14 x 3",
        "stage1_source_hash_restoration": summary["stage1_source_restoration_counts"],
        "status": "PASS",
    }


def verify_baseline() -> dict[str, object]:
    provenance = json.loads(
        (BASELINE / "PROVENANCE.json").read_text(encoding="utf-8")
    )
    audit = json.loads((BASELINE / "ledger" / "audit.json").read_text(encoding="utf-8"))
    state = json.loads(
        (BASELINE / "ledger" / "campaign_state.json").read_text(encoding="utf-8")
    )
    results = csv_rows(BASELINE / "ledger" / "results.csv")
    results_json = json.loads(
        (BASELINE / "ledger" / "results.json").read_text(encoding="utf-8")
    )

    assert provenance["source_commit"] == "9c647f9a8d4e9bd519aefac7c0a8b6dc501cafaa"
    assert audit["complete"] is True
    assert audit["issues"] == []
    assert audit["expected_units"] == audit["accepted_count"] == 42
    assert audit["verified_replay_count"] == 42
    assert state["unit_count"] == state["accepted_count"] == 42
    assert state["attempt_count"] == 88
    assert state["replay_verified_count"] == 42
    assert len(results) == len(results_json["rows"]) == 42
    assert Counter(row["language"] for row in results) == {
        "cpp": 14,
        "java": 14,
        "python": 14,
    }
    assert sum(int(row["attempt_count"]) for row in results) == 88
    assert sum(int(row["verified_replay_count"]) for row in results) == 42

    original_reports = provenance["original_report_sha256"]
    for source_path, expected in original_reports.items():
        assert sha256(BASELINE / "ledger" / Path(source_path).name) == expected
    worker_logs = provenance["worker_log_sha256"]
    for source_path, expected in worker_logs.items():
        assert sha256(BASELINE / "logs" / Path(source_path).name) == expected

    manifest = BASELINE / "ledger" / "manifest.json"
    preflight = ROOT / "00_common" / "environment" / "preflight.json"
    model_weights = json.loads(
        (BASELINE / "evidence" / "model_weights.json").read_text(encoding="utf-8")
    )
    assert sha256(manifest) == audit["manifest_sha256"]
    assert audit["preflight_sha256"] == (
        "ef1ea4c8aa2276b4fb8c0f9a7b83673610a06153a8039f71858e05f25df68d0d"
    )
    assert sha256(preflight) == (
        "ce4c501c6c823d6a382603fe9cfaa4fa00cb30638b66f43d664ace33370ff5ec"
    )
    preflight_data = json.loads(preflight.read_text(encoding="utf-8"))
    codeip_contract = preflight_data["model_service"]["/v1/_processors"][
        "method_contracts"
    ]["codeip"]
    assert codeip_contract["detection"]["score_fields"] == ["bit_accuracy"]
    assert [item["variant"] for item in codeip_contract["variants"]] == ["random"]
    assert model_weights["manifest_sha256"] == audit["model_weight_manifest_sha256"]
    assert (
        provenance["implementation_traceability"][
            "campaign_runner_sha256_recorded_by_audit"
        ]
        == audit["campaign_runner_sha256"]
    )
    assert (
        sha256(ROOT / "RQ1" / "source" / "reproduct" / "campaign.py")
        == provenance["implementation_traceability"][
            "reviewer_facing_english_campaign_sha256"
        ]
    )

    all_attempts = list(BASELINE.glob("units/*/*/attempts/*/evidence.json"))
    all_accepted = list(BASELINE.glob("units/*/*/accepted/evidence.json"))
    all_replays = list(BASELINE.glob("units/*/*/replays/*/evidence.json"))
    assert len(all_attempts) == 88
    assert len(all_accepted) == len(all_replays) == 42

    passed_attempts = 0
    failed_attempts = 0
    checked_logs = 0
    checked_repository_hashes = 0
    checked_architecture_links = 0
    unit_ids: set[str] = set()
    for row in results:
        unit_id = row["unit_id"]
        assert unit_id not in unit_ids
        unit_ids.add(unit_id)

        accepted_path = BASELINE / row["accepted_evidence"]
        assert accepted_path.is_file()
        unit_root = accepted_path.parents[1]
        checkpoint_root = (
            ROOT
            / "RQ1"
            / "03_architecture_checkpoints"
            / unit_root.parent.name
            / unit_root.name
        )
        architecture = json.loads(
            (checkpoint_root / "architecture" / "evidence.json").read_text(
                encoding="utf-8"
            )
        )
        assert architecture["valid"] is True
        assert architecture["unit_id"] == unit_id
        assert architecture["team_json_sha256"] == row["architecture_team_sha256"]
        assert (
            sha256(checkpoint_root / "architecture" / "team" / "team.json")
            == row["architecture_team_sha256"]
        )
        assert (
            sha256(checkpoint_root / "architecture" / "prompt.txt")
            == architecture["prompt_sha256"]
        )
        assert (
            architecture["initial_repository_tree_sha256"]
            == row["initial_repository_tree_sha256"]
        )
        assert (
            tree_hash(checkpoint_root / "initial_repository" / unit_id)
            == row["initial_repository_tree_sha256"]
        )
        checked_architecture_links += 1

        attempt_paths = sorted((unit_root / "attempts").glob("*/evidence.json"))
        replay_paths = sorted((unit_root / "replays").glob("*/evidence.json"))
        assert len(attempt_paths) == int(row["attempt_count"])
        assert len(replay_paths) == int(row["verified_replay_count"]) == 1

        attempt_evidence = []
        for attempt_path in attempt_paths:
            evidence = json.loads(attempt_path.read_text(encoding="utf-8"))
            attempt_evidence.append(evidence)
            assert evidence["unit_id"] == unit_id
            assert evidence["architecture_team_sha256"] == row[
                "architecture_team_sha256"
            ]
            assert evidence["initial_repository_tree_sha256"] == row[
                "initial_repository_tree_sha256"
            ]
            assert evidence["generation_complete"] is True
            assert evidence["truncated_files"] == []
            assert evidence["generation_args"]["rng_seed"] == evidence["rng_seed"]
            assert sha256(attempt_path.with_name("generation_report.json")) == evidence[
                "generation_report_sha256"
            ]
            assert sha256(attempt_path.with_name("evaluator.log")) == evidence[
                "evaluator_log_sha256"
            ]
            checked_logs += 1
            generated_repository = (
                attempt_path.parent / evidence["unit_id"] / evidence["unit_id"]
            )
            assert generated_repository.is_dir()
            assert tree_hash(generated_repository) == evidence[
                "generated_repository_tree_sha256"
            ]
            checked_repository_hashes += 1
            if evidence["passed"]:
                passed_attempts += 1
                assert evidence["evaluator_return_code"] == 0
            else:
                failed_attempts += 1
                assert evidence["evaluator_return_code"] != 0

        assert [item["attempt"] for item in attempt_evidence] == list(
            range(1, len(attempt_evidence) + 1)
        )
        selected = attempt_evidence[-1]
        assert selected["attempt"] == int(row["selected_attempt"])
        assert selected["rng_seed"] == int(row["rng_seed"])
        assert selected["passed"] is True

        accepted = json.loads(accepted_path.read_text(encoding="utf-8"))
        seed = json.loads(
            (accepted_path.parent / "seed.json").read_text(encoding="utf-8")
        )
        assert accepted["unit_id"] == seed["unit_id"] == unit_id
        assert accepted["attempt"] == seed["attempt"] == selected["attempt"]
        assert accepted["rng_seed"] == seed["rng_seed"] == selected["rng_seed"]
        assert accepted["architecture_team_sha256"] == row[
            "architecture_team_sha256"
        ]
        assert accepted["initial_repository_tree_sha256"] == row[
            "initial_repository_tree_sha256"
        ]
        assert accepted["passed"] is True
        assert accepted["evaluator_return_code"] == 0
        assert (
            BASELINE / accepted["attempt_evidence"]
        ).resolve() == attempt_paths[-1].resolve()
        assert sha256(BASELINE / accepted["attempt_generation_report"]) == accepted[
            "generation_report_sha256"
        ]
        assert sha256(BASELINE / accepted["attempt_evaluator_log"]) == accepted[
            "evaluator_log_sha256"
        ]
        accepted_hash = tree_hash(accepted_path.parent / "repository")
        assert accepted_hash == accepted["accepted_repository_tree_sha256"]
        assert accepted_hash == row["accepted_repository_tree_sha256"]
        checked_repository_hashes += 1

        replay_path = replay_paths[0]
        replay = json.loads(replay_path.read_text(encoding="utf-8"))
        assert replay["unit_id"] == unit_id
        assert replay["rng_seed"] == accepted["rng_seed"]
        assert replay["architecture_team_sha256"] == row[
            "architecture_team_sha256"
        ]
        assert replay["initial_repository_tree_sha256"] == row[
            "initial_repository_tree_sha256"
        ]
        assert replay["passed"] is True
        assert replay["generation_complete"] is True
        assert replay["evaluator_return_code"] == 0
        assert replay["content_identical_to_accepted"] is True
        assert replay["accepted_repository_tree_sha256"] == accepted_hash
        assert replay["replay_repository_tree_sha256"] == accepted_hash
        assert sha256(replay_path.with_name("generation_report.json")) == replay[
            "generation_report_sha256"
        ]
        assert sha256(replay_path.with_name("evaluator.log")) == replay[
            "evaluator_log_sha256"
        ]
        assert tree_hash(replay_path.parent / "repository") == accepted_hash
        checked_logs += 1
        checked_repository_hashes += 1

    assert passed_attempts == 42
    assert failed_attempts == 46
    assert audit["accepted_repository_hashes"] == {
        row["unit_id"]: row["accepted_repository_tree_sha256"] for row in results
    }
    assert audit["accepted_seeds"] == {
        row["unit_id"]: int(row["rng_seed"]) for row in results
    }

    generated_ledgers = build_ledgers(BASELINE)
    for name, expected_rows in generated_ledgers.items():
        observed = csv_rows(BASELINE / "indexes" / name)
        normalized = [
            {key: str(value) for key, value in row.items()} for row in expected_rows
        ]
        assert observed == normalized

    return {
        "campaign_complete": audit["complete"],
        "units": len(results),
        "attempts": len(all_attempts),
        "passed_attempts": passed_attempts,
        "failed_attempts": failed_attempts,
        "accepted_repositories": len(all_accepted),
        "verified_replays": len(all_replays),
        "checked_architecture_links": checked_architecture_links,
        "checked_generation_and_evaluator_logs": checked_logs,
        "checked_repository_tree_hashes": checked_repository_hashes,
        "derived_indexes": "PASS",
    }


def verify_ledger(root: Path, ledger_name: str) -> int:
    checked = 0
    for line_number, line in enumerate(
        (root / ledger_name).read_text(encoding="utf-8").splitlines(), 1
    ):
        expected, separator, relative = line.partition("  ")
        if not separator:
            raise AssertionError(f"{ledger_name}:{line_number}: malformed line")
        target = root / relative.removeprefix("./")
        if not target.is_file():
            raise AssertionError(f"{ledger_name}: missing {relative}")
        actual = sha256(target)
        if actual != expected:
            raise AssertionError(f"{ledger_name}: checksum mismatch for {relative}")
        checked += 1
    return checked


def verify_applicability() -> dict[str, object]:
    package = RQ1_RESULTS / "07_strength_sweep"
    metadata = json.loads((package / "metadata.json").read_text(encoding="utf-8"))
    with (package / "data" / "watermark_points.csv").open(
        encoding="utf-8", newline=""
    ) as handle:
        rows = list(csv.DictReader(handle))

    categories = Counter(row["category"] for row in rows)
    runs = {
        (
            row["watermark_method"],
            row["project"],
            row["language"],
            row["seed_group"],
            row["method_config"],
        )
        for row in rows
    }
    assert len(rows) == metadata["row_count"]
    assert categories == Counter(metadata["category_counts"])
    assert len(runs) == metadata["parameter_run_count"] == 302
    assert categories["Excluded"] == 0
    assert metadata["evaluated_row_count"] == len(rows)
    assert metadata["excluded_row_count"] == 0
    assert metadata["classification_source_counts"] == {"direct_log": len(rows)}
    assert all(
        row["category"] == row["log_category"]
        and row["classification_source"] == "direct_log"
        for row in rows
    )
    assert all(
        Decimal("0") < Decimal(row["strength"]) <= Decimal("15.0")
        for row in rows
        if row["project"] == "caro" and row["language"] == "python"
    )
    batch_summaries = list((package / "data").rglob("*batch_summary*.json"))
    assert len(batch_summaries) == 302
    grouped = {}
    for row in rows:
        key = (row["project"], row["language"], row["method_config"])
        grouped.setdefault(key, Counter())[row["category"]] += 1
    assert len(grouped) == 302
    assert metadata["positive_strengths_per_parameter_run"] == 150
    assert metadata["planned_positive_strength_states"] == 150 * len(grouped) == 45300
    assert metadata["recorded_effective_response_points"] == len(rows) == 9777
    assert metadata["no_recorded_effective_response_points"] == 45300 - len(rows) == 35523
    for key in grouped:
        group_rows = [row for row in rows if (row["project"], row["language"], row["method_config"]) == key]
        strengths = [Decimal(row["strength"]) for row in group_rows]
        assert len(strengths) <= 150
        assert len(strengths) == len(set(strengths))
        assert all(Decimal("0.1") <= strength <= Decimal("15.0") and strength * 10 == int(strength * 10)
                   for strength in strengths)
    state_ledger = package / "audit" / "caro_python_strength_states.csv"
    states = csv_rows(state_ledger)
    state_meta = metadata["caro_python_strength_states"]
    assert state_meta["strength_grid"]["baseline"] == 0.0
    assert state_meta["strength_grid"]["positive_max"] == 15.0
    assert state_meta["strength_grid"]["step"] == 0.1
    assert state_meta["strength_grid"]["positive_points_per_configuration"] == 150
    assert state_meta["planned_positive_strength_states"] == 3000
    assert state_meta["effective_response_points"] == 1331
    assert state_meta["no_effective_response_points"] == 1669
    assert len(states) == state_meta["all_strength_states"] == 1534
    positive_states = [state for state in states if state["positive"] == "True"]
    assert len(positive_states) == state_meta["positive_strength_states"] == 1514
    expected_strengths = {Decimal(index) / 10 for index in range(151)}
    state_grids: dict[str, set[Decimal]] = {}
    for state in states:
        assert state["generation_complete"] == "True"
        state_grids.setdefault(state["method_config"], set()).add(Decimal(state["strength"]))
    assert len(state_grids) == 20
    assert all(Decimal(0) in strengths and strengths <= expected_strengths for strengths in state_grids.values())
    assert sum(len(strengths) for strengths in state_grids.values()) == len(states)
    states_by_config: dict[str, list[dict[str, str]]] = {}
    for state in states:
        states_by_config.setdefault(state["method_config"], []).append(state)
    for group in states_by_config.values():
        group.sort(key=lambda state: Decimal(state["strength"]))
    attempt_groups: dict[str, Counter[str]] = {}
    be_subtype_groups: dict[str, Counter[str]] = {}
    tested_counts: Counter[str] = Counter()
    for state in states:
        if state["positive"] != "True":
            assert state["strength"] == "0.0"
            assert state["category"] == "NotEvaluated"
            continue
        config = state["method_config"]
        category = state["category"]
        counts = attempt_groups.setdefault(config, Counter())
        subtype_counts = be_subtype_groups.setdefault(config, Counter())
        if state["tested"] == "True":
            assert state["generation_complete"] == "True"
            assert category in {"BE", "TE", "RE", "Pass"}
            tested_counts[category] += 1
            if category == "BE":
                assert state["be_subtype"] == "docker_build_or_configuration"
                subtype_counts["docker_build_or_configuration"] += 1
            else:
                assert not state["be_subtype"]
        else:
            assert state["skipped"] == "True"
            assert category == "NotEvaluated"
            assert not state["be_subtype"]
            earlier = [candidate for candidate in states_by_config[config]
                       if Decimal(candidate["strength"]) < Decimal(state["strength"])]
            previous = earlier[-1] if earlier else None
            assert previous is not None
            assert state["source_snapshot_hash"]
            assert state["source_snapshot_hash"] == previous["source_snapshot_hash"]
        counts[category] += 1
    assert len(attempt_groups) == 20
    assert sum(sum(counts.values()) for counts in attempt_groups.values()) == len(positive_states)
    caro_rows = [row for row in rows if row["project"] == "caro" and row["language"] == "python"]
    assert tested_counts == Counter(row["category"] for row in caro_rows)
    assert sum(tested_counts.values()) == state_meta["docker_tested_positive_points"]
    assert sum(group["docker_build_or_configuration"] for group in be_subtype_groups.values()) == tested_counts["BE"]
    assert sum(group["NotEvaluated"] for group in attempt_groups.values()) == state_meta["positive_skipped_or_unchanged_points"]
    assert Counter({category: sum(group[category] for group in attempt_groups.values())
                    for category in ("Pass", "BE", "TE", "RE", "NotEvaluated")}) == Counter(state_meta["attempt_category_counts"])
    assert Counter({subtype: sum(group[subtype] for group in be_subtype_groups.values())
                    for subtype in ("docker_build_or_configuration",)}) == Counter(state_meta["be_subtype_counts"])
    state_ledger_hash = sha256(state_ledger)
    attempt_batches = 0
    for path in batch_summaries:
        relative = path.relative_to(package / "data").parts
        assert len(relative) == 4
        key = tuple(relative[:3])
        summary = json.loads(path.read_text(encoding="utf-8"))
        assert summary["source"] == "all_classifiable_docker_logs_paper_outcome_rules"
        assert summary["master_table_sha256"] == metadata["master_table_sha256"]
        expected = grouped[key]
        assert summary["counts"] == {
            "[Build Error]": expected["BE"],
            "[Test Error]": expected["TE"],
            "[Runtime Error]": expected["RE"],
            "[Pass]": expected["Pass"],
        }
        assert summary["strength_grid_size"] == 150
        assert summary["strength_grid_counts"] == {
            "[Build Error]": expected["BE"],
            "[Test Error]": expected["TE"],
            "[Runtime Error]": expected["RE"],
            "[Pass]": expected["Pass"],
            "[NoEffectiveResponse]": 150 - sum(expected.values()),
        }
        assert summary["strength_grid_source"] == "fixed_0p1_to_15p0_protocol_and_docker_point_table"
        if key[:2] == ("caro", "python"):
            config = key[2]
            attempt = attempt_groups[config]
            subtypes = be_subtype_groups[config]
            assert summary["be_subtype_counts"] == {
                "docker_build_or_configuration": subtypes["docker_build_or_configuration"],
            }
            assert summary["strength_grid_ledger_sha256"] == state_ledger_hash
            assert attempt["BE"] == subtypes["docker_build_or_configuration"]
            assert attempt["TE"] == expected["TE"]
            assert attempt["RE"] == expected["RE"]
            assert attempt["Pass"] == expected["Pass"]
            assert subtypes["docker_build_or_configuration"] == expected["BE"]
            attempt_batches += 1
        else:
            assert not any(
                field in summary for field in (
                    "be_subtype_counts", "strength_grid_ledger_sha256",
                )
            )
    assert attempt_batches == 20

    completed = subprocess.run(
        [sys.executable, str(package / "scripts" / "validate_dataset.py")],
        cwd=package,
        check=True,
        capture_output=True,
        text=True,
    )
    return {
        "rows": len(rows),
        "evaluated_rows": len(rows) - categories["Excluded"],
        "excluded_rows": categories["Excluded"],
        "parameter_runs": len(runs),
        "batch_summaries": len(batch_summaries),
        "strength_zero_repositories": metadata["baseline_snapshots"]["parameter_run_count"],
        "strength_zero_repository_files": metadata["baseline_snapshots"]["repository_file_count"],
        "complete_positive_states": len(positive_states),
        "attempt_batches": attempt_batches,
        "checksums": verify_ledger(package, "SHA256SUMS"),
        "validator": completed.stdout.strip(),
    }


def verify_snake_wllm_scores(package: Path) -> dict[str, object]:
    """Check Snake/WLLM scores against saved sources and the released table."""
    bundle = package
    analysis_dir = package / "derived"
    manifest = json.loads((analysis_dir / "analysis_manifest.json").read_text(encoding="utf-8"))
    assert manifest["status"] == "verified_score_analysis"
    assert manifest["score_rows"] == 100
    assert manifest["attempt_history_rows"] == 102
    assert manifest["archive_groups_verified"] == 19
    assert manifest["archive_auc_cells_verified"] == 95
    assert manifest["archive_pooled_fnr5_cells_verified"] == 19
    assert manifest["source"]["complete_generations"] == 99
    assert manifest["source"]["scored_truncated_generations"] == 1
    runtime_provenance = json.loads((ROOT / "RQ1/08_detectability/historical_runtime"
                                   / "SOURCE_PROVENANCE.json").read_text(encoding="utf-8"))
    assert manifest["source_code_sha256"]["this_script"] == runtime_provenance[
        "historical_analysis_script_sha256"]
    assert sha256(package / "scripts/recompute_historical_auroc.py") == runtime_provenance[
        "released_analysis_script_sha256"]
    assert sha256(package / "original_auroc/source/AUROC.zip") == manifest["archive_sha256"]
    for name, expected_hash in manifest["output_sha256"].items():
        assert sha256(analysis_dir / name) == expected_hash, name

    score_rows = csv_rows(analysis_dir / "snake_wllm_scores.csv")
    history_rows = csv_rows(analysis_dir / "attempt_history.csv")
    metric_rows = csv_rows(analysis_dir / "snake_wllm_metrics.csv")
    macro_rows = csv_rows(analysis_dir / "wllm_four_project_macro.csv")
    assert len(score_rows) == 100
    assert len(history_rows) == 102
    assert len(metric_rows) == len(macro_rows) == 5
    assert len({row["run_id"] for row in history_rows}) == 102
    assert sum(row["selected_for_score_analysis"] == "True" for row in history_rows) == 100
    for row in history_rows:
        run_record = bundle / row["run_record_path"]
        assert run_record.resolve().is_relative_to(bundle.resolve()) and run_record.is_file()
        record = json.loads(run_record.read_text(encoding="utf-8"))
        assert record["run_id"] == row["run_id"]
        assert record["status"] == row["record_status"]
        assert int(record["seed"]) == int(row["seed"])
        assert math.isclose(float(record["strength"]), float(row["strength"]), abs_tol=1e-12)
        assert int(record["attempt"]) == int(row["attempt"])

    strengths = (0.0, 0.5, 1.0, 2.0, 3.0)
    scores_by_strength: dict[float, list[float]] = {strength: [] for strength in strengths}
    observed_states: set[tuple[int, float]] = set()
    incomplete_states: list[tuple[int, float]] = []
    selected_ids = {row["run_id"] for row in history_rows if row["selected_for_score_analysis"] == "True"}
    for row in score_rows:
        seed, strength = int(row["seed"]), float(row["strength"])
        state = seed, strength
        assert 100 <= seed < 120 and strength in strengths and state not in observed_states
        observed_states.add(state)
        assert row["project"] == "tiny_snake_game" and row["method"] == "wllm"
        assert int(row["label"]) == int(strength > 0)
        assert row["run_id"] in selected_ids
        run_record = bundle / row["run_record_path"]
        source = bundle / row["source_path"]
        detector = bundle / row["detres_path"]
        for path in (run_record, source, detector):
            assert path.resolve().is_relative_to(bundle.resolve()) and path.is_file(), path
        assert sha256(source) == row["source_sha256"]
        assert sha256(detector) == row["detres_sha256"]
        record = json.loads(run_record.read_text(encoding="utf-8"))
        file_scores = record["file_scores"]
        assert len(file_scores) == 1 and file_scores[0]["relative_path"] == "SnakeGame.java"
        assert record["run_id"] == row["run_id"]
        assert record["expected_filenames"] == ["pom.xml", "SnakeGame.java"]
        assert record["eligible_filenames"] == ["SnakeGame.java"]
        assert record["score_field"] == "z_score" and record["score_direction"] == "higher"
        assert file_scores[0]["source_sha256"] == row["source_sha256"]
        assert file_scores[0]["detres_sha256"] == row["detres_sha256"]
        score = float(row["score"])
        assert math.isfinite(score)
        assert math.isclose(float(file_scores[0]["raw_score"]), score, abs_tol=1e-12)
        assert math.isclose(float(file_scores[0]["oriented_score"]), score, abs_tol=1e-12)
        payload = ast.literal_eval(detector.read_text(encoding="utf-8"))
        assert len(payload) == 1
        assert math.isclose(float(next(iter(payload.values()))["z_score"]), score, abs_tol=1e-12)
        generation = record["generation_report"]
        java_file = next(item for item in generation["files"] if item["filename"] == "SnakeGame.java")
        complete = generation["generation_complete"]
        assert str(complete) == row["generation_complete"]
        assert str(java_file["truncated"]) == row["source_truncated"]
        assert java_file["finish_reason"] == row["source_finish_reason"]
        assert record["status"] == row["record_status"]
        if not complete:
            incomplete_states.append(state)
        scores_by_strength[strength].append(score)
    assert observed_states == {(seed, strength) for seed in range(100, 120) for strength in strengths}
    assert incomplete_states == [(115, 3.0)]
    assert all(len(scores) == 20 for scores in scores_by_strength.values())

    def auc(negative: list[float], positive: list[float]) -> float:
        return sum((p > n) + 0.5 * (p == n) for p in positive for n in negative) / (len(positive) * len(negative))

    def historical_fnr5(negative: list[float], positive: list[float]) -> tuple[float, float, float]:
        candidates = sorted(set(negative + positive))
        candidates.append(candidates[-1] + 1e-12)
        best_tpr, best_threshold, best_fpr = -1.0, math.nan, math.nan
        for threshold in candidates:
            fpr = sum(score >= threshold for score in negative) / len(negative)
            tpr = sum(score >= threshold for score in positive) / len(positive)
            if fpr <= 0.05 and tpr > best_tpr:
                best_tpr, best_threshold, best_fpr = tpr, threshold, fpr
        assert best_tpr >= 0
        return 1.0 - best_tpr, best_threshold, best_fpr

    table = csv_rows(package / "derived/detectability_values.csv")
    snake_rows = [row for row in table if row["Repository"] == "Snake Game" and row["Method"] == "WLLM"]
    assert len(snake_rows) == 1
    snake_table = snake_rows[0]
    metrics_by_scope = {row["scope"]: row for row in metric_rows}
    assert set(metrics_by_scope) == {"0.5", "1.0", "2.0", "3.0", "pooled"}
    for strength in (*strengths[1:], "pooled"):
        scope = str(strength)
        row = metrics_by_scope[scope]
        positive = (sum((scores_by_strength[s] for s in strengths[1:]), [])
                    if strength == "pooled" else scores_by_strength[strength])
        negative = scores_by_strength[0.0]
        actual_auc = auc(negative, positive)
        actual_fnr, threshold, fpr = historical_fnr5(negative, positive)
        assert row["project"] == "tiny_snake_game" and row["method"] == "wllm"
        assert int(row["n_negative"]) == 20 and int(row["n_positive"]) == len(positive)
        for field, expected in (
            ("auroc", actual_auc), ("historical_fnr5", actual_fnr),
            ("historical_threshold", threshold), ("historical_empirical_fpr", fpr),
        ):
            assert math.isclose(float(row[field]), expected, abs_tol=1e-12), (scope, field)
        table_column = "Pool" if strength == "pooled" else f"AUROC_{scope}"
        display = (Decimal(str(actual_auc)) * 100).quantize(Decimal("0.01"), rounding=ROUND_HALF_UP)
        assert Decimal(snake_table[table_column]) == display
        if strength == "pooled":
            fnr_display = (Decimal(str(actual_fnr)) * 100).quantize(Decimal("0.01"), rounding=ROUND_HALF_UP)
            assert Decimal(snake_table["FNR5"]) == fnr_display

    archive_metrics = csv_rows(package / "original_auroc/analysis/metrics_with_uncertainty.csv")
    for macro in macro_rows:
        scope = macro["scope"]
        archive_rows = [row for row in archive_metrics if row["method"] == "wllm"
                    and row["scope"] == scope and row["status"] == "complete_original_csv"]
        assert len(archive_rows) == 3 and int(macro["projects"]) == 4
        source_auc = [float(row["auroc"]) for row in archive_rows] + [float(metrics_by_scope[scope]["auroc"])]
        source_fnr = [float(row["historical_fnr5"]) for row in archive_rows] + [float(metrics_by_scope[scope]["historical_fnr5"])]
        assert math.isclose(float(macro["macro_auroc"]), sum(source_auc) / 4, abs_tol=1e-12)
        assert math.isclose(float(macro["macro_historical_fnr5"]), sum(source_fnr) / 4, abs_tol=1e-12)
    return {
        "scored_states": len(score_rows),
        "attempts": len(history_rows),
        "complete_generations": len(score_rows) - len(incomplete_states),
        "scored_truncated_generations": len(incomplete_states),
        "pooled_auroc": float(metrics_by_scope["pooled"]["auroc"]),
        "pooled_fnr5": float(metrics_by_scope["pooled"]["historical_fnr5"]),
        "output_hashes_checked": len(manifest["output_sha256"]),
    }


def verify_detectability_table(package: Path) -> dict[str, object]:
    """Check all 120 released cells against the available score groups."""
    project_names = {
        "brick_breaker_game": "Brick Breaker",
        "tiny_calculator": "Calculator",
        "tiny_snake_game": "Snake Game",
        "flappy_bird_java": "Flappy Bird",
    }
    method_names = {
        "wllm": "WLLM", "ewd": "EWD", "sweet": "SWEET",
        "stone": "STONE", "waterfall": "Waterfall",
    }
    strength_columns = {
        "0.5": "AUROC_0.5", "1.0": "AUROC_1.0",
        "2.0": "AUROC_2.0", "3.0": "AUROC_3.0", "pooled": "Pool",
    }
    archive_metrics = csv_rows(package / "original_auroc/analysis/metrics_with_uncertainty.csv")
    snake_metrics = csv_rows(package / "derived/snake_wllm_metrics.csv")
    archive_groups = {(row["project"], row["method"])
                  for row in archive_metrics if row["status"] == "complete_original_csv"}
    assert len(archive_groups) == 19
    assert ("tiny_snake_game", "wllm") not in archive_groups
    assert {(row["project"], row["method"]) for row in snake_metrics} == {
        ("tiny_snake_game", "wllm")}
    expected: dict[tuple[str, str, str], Decimal] = {}
    for row in (*archive_metrics, *snake_metrics):
        if row["status"] == "missing_original_csv":
            continue
        project, method, scope = row["project"], row["method"], row["scope"]
        key = (project_names[project], method_names[method], strength_columns[scope])
        expected[key] = (Decimal(row["auroc"]) * 100).quantize(
            Decimal("0.01"), rounding=ROUND_HALF_UP)
        if scope == "pooled":
            fnr_key = (project_names[project], method_names[method], "FNR5")
            expected[fnr_key] = (Decimal(row["historical_fnr5"]) * 100).quantize(
                Decimal("0.01"), rounding=ROUND_HALF_UP)
    assert len(expected) == 120
    table_rows = csv_rows(package / "derived/detectability_values.csv")
    assert len(table_rows) == 20
    seen: set[tuple[str, str]] = set()
    mismatches: list[dict[str, str]] = []
    for row in table_rows:
        group = row["Repository"], row["Method"]
        assert group not in seen
        seen.add(group)
        for column in (*strength_columns.values(), "FNR5"):
            key = (*group, column)
            assert key in expected
            actual = Decimal(row[column])
            if actual != expected[key]:
                mismatches.append({"repository": group[0], "method": group[1],
                                   "column": column, "expected": str(expected[key]),
                                   "actual": str(actual)})
    assert len(seen) == 20 and not mismatches, mismatches
    snake_row = next(row for row in table_rows if
                     (row["Repository"], row["Method"]) == ("Snake Game", "WLLM"))
    assert snake_row["SourceLog"] == "derived/snake_wllm_metrics.csv"
    assert snake_row["SavedCSV"] == "derived/snake_wllm_scores.csv"
    assert snake_row["SavedSummaryJSON"] == "derived/analysis_manifest.json"
    return {
        "status": "PASS",
        "checked_rows": len(table_rows),
        "checked_numeric_cells": len(expected),
        "archive_score_groups": len(archive_groups),
        "snake_wllm_score_groups": 1,
        "mismatches": [],
    }


def verify_detectability() -> dict[str, object]:
    package = RQ1_RESULTS / "08_detectability"
    unified_scores = csv_rows(package / "derived/per_sample_scores.csv")
    unified_metrics = csv_rows(package / "derived/metrics_with_uncertainty.csv")
    snapshot_manifest = csv_rows(package / "auroc/strength_snapshots_manifest.csv")
    assert len(unified_scores) == 2000
    assert len(unified_metrics) == 100
    assert len(snapshot_manifest) == 11869
    assert len({(r["project"], r["method"], r["seed"], r["strength"])
                for r in unified_scores}) == 2000
    assert {r["source_kind"] for r in unified_scores} == {"archive", "run_record"}
    assert sum(r["source_kind"] == "run_record" for r in unified_scores) == 100
    summary = json.loads(
        (package / "derived" / "audit_summary.json").read_text(encoding="utf-8")
    )
    table_check_saved = json.loads(
        (package / "audit" / "table_verification.json").read_text(encoding="utf-8")
    )
    assert summary["status"] == "PASS"
    assert summary["n_runs"] == 20
    assert len(summary["repositories"]) == 4
    assert len(summary["methods"]) == 5
    assert summary["strengths"] == [0.5, 1.0, 2.0, 3.0]
    table_check = verify_detectability_table(package)
    assert table_check_saved == table_check
    assert len(list((package / "raw_logs").glob("*.txt"))) == 4
    archive = package / "original_auroc" / "source" / "AUROC.zip"
    imported = subprocess.run(
        [
            sys.executable,
            str(package / "scripts" / "import_original_auroc.py"),
            "--source",
            str(archive),
            "--verify",
        ],
        cwd=ROOT,
        check=True,
        capture_output=True,
        text=True,
    )
    recovered = json.loads(imported.stdout)
    assert recovered["verified"] is True
    assert recovered["complete_groups"] == 19
    assert recovered["complete_rows"] == 1900
    assert recovered["partial_snake_wllm_rows"] == 70
    analysis = json.loads(
        (package / "original_auroc" / "analysis" / "analysis_report.json").read_text(
            encoding="utf-8"
        )
    )
    assert analysis["groups_complete"] == 19
    assert analysis["sample_scores"] == 1900
    assert analysis["scored_java_files_per_complete_sample"] == 1
    assert analysis["artifact_auroc_cells_reconciled"] == 95
    assert analysis["artifact_pooled_fnr5_cells_reconciled"] == 19
    assert analysis["missing_groups"] == [
        {
            "project": "tiny_snake_game",
            "method": "wllm",
            "reason": "CSV and summary JSON unavailable; 70 source sidecars are present",
        }
    ]
    return {
        "runs": summary["n_runs"],
        "repositories": len(summary["repositories"]),
        "methods": len(summary["methods"]),
        "checked_table_cells": table_check["checked_numeric_cells"],
        "unified_score_rows": len(unified_scores),
        "unified_metric_rows": len(unified_metrics),
        "extracted_snapshot_files": len(snapshot_manifest),
        "raw_score_groups": recovered["complete_groups"],
        "raw_score_rows": recovered["complete_rows"],
        "raw_score_auroc_cells_reconciled": analysis["artifact_auroc_cells_reconciled"],
        "raw_score_pooled_fnr5_cells_reconciled": analysis["artifact_pooled_fnr5_cells_reconciled"],
        "archive_partial_snake_wllm_rows": recovered["partial_snake_wllm_rows"],
        "snake_wllm": verify_snake_wllm_scores(package),
        "checksums": verify_ledger(package, "SHA256SUMS.txt"),
    }


def main() -> None:
    report = {
        "status": "PASS",
        "prompts": verify_prompts(),
        "baseline_qualification": verify_baseline(),
        "applicability": verify_applicability(),
        "detectability": verify_detectability(),
    }
    print(json.dumps(report, indent=2))


if __name__ == "__main__":
    main()
