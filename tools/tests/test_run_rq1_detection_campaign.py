"""Evidence accounting checks for the RQ1 campaign scheduler."""

from __future__ import annotations

import json
from pathlib import Path
import sys
from tempfile import TemporaryDirectory
import unittest
from unittest.mock import Mock, patch


sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import run_rq1_detection_campaign as campaign  # noqa: E402
import supervise_rq1_detection_campaign as supervisor  # noqa: E402
from run_rq1_detection_evidence import tree_sha256  # noqa: E402


class CampaignTests(unittest.TestCase):
    def test_interrupted_running_attempt_is_retryable_without_rewriting_evidence(self) -> None:
        stale = {"status": "running", "runner_pid": 999999999,
                 "runner_start_ticks": 1}
        self.assertFalse(campaign.running_record_active(stale))
        self.assertFalse(campaign.unresolved_running([stale]))
        self.assertEqual(campaign.selected_status([stale]), "interrupted")
        self.assertTrue(campaign.unresolved_running([{"status": "running"}]))

    def test_supervisor_rejects_unowned_healthy_model_service(self) -> None:
        with TemporaryDirectory() as directory:
            args = type("Args", (), {"output_root": Path(directory),
                                       "model_dir": Path(directory)})()
            with patch.object(supervisor, "healthy", return_value=(True, "Qwen2.5-Coder-32B-Instruct")):
                with self.assertRaisesRegex(RuntimeError, "unverified"):
                    supervisor.ensure_server(args, campaign.load_design(), 2, 8001)

    def test_busy_owned_service_does_not_require_health_response(self) -> None:
        worker = Mock()
        worker.poll.return_value = None
        args = Mock()
        with (patch.object(supervisor, "owned_service_active", return_value=True),
              patch.object(supervisor, "endpoint_occupied", return_value=True),
              patch.object(supervisor, "healthy", side_effect=AssertionError("busy health probe"))):
            self.assertTrue(supervisor.busy_owned_service(args, worker, 2, 8001))
        worker.poll.return_value = 0
        with patch.object(supervisor, "owned_service_active", return_value=True):
            self.assertFalse(supervisor.busy_owned_service(args, worker, 2, 8001))

    def test_fixed_plan_and_disjoint_two_worker_shards(self) -> None:
        with TemporaryDirectory() as directory:
            output = Path(directory)
            plan = campaign.make_plan(output)
            self.assertEqual(len(plan["protocols"]["auroc"]), 2000)
            self.assertEqual(len(plan["protocols"]["rdsc"]), 755)
            campaign.read_plan(output)
            self.assertEqual(
                set(json.loads((output / "auroc/design.json").read_text())["strengths"]),
                {0, 0.5, 1, 2, 3},
            )
            for protocol, states in plan["protocols"].items():
                assigned = [{row["state_id"] for row in states
                             if int(row["state_id"], 16) % 2 == worker}
                            for worker in range(2)]
                self.assertFalse(assigned[0] & assigned[1], protocol)
                self.assertEqual(len(assigned[0] | assigned[1]), len(states), protocol)

    def test_invalid_complete_is_never_counted(self) -> None:
        with TemporaryDirectory() as directory:
            output = Path(directory)
            plan = campaign.make_plan(output)
            design = campaign.load_design()
            state = plan["protocols"]["auroc"][0]
            record = {
                "run_id": "synthetic_attempt_1", "planned_state_id": "synthetic_state",
                "attempt": 1, "project": state["project"], "method": state["method"],
                "seed": state["seed"], "strength": float(state["strength"]),
                "language": design["language"],
                "input_sha256": plan["inputs"][state["project"]]["zip_sha256"],
                "team_sha256": plan["inputs"][state["project"]]["team_sha256"],
                "expected_model_id": design["model_id"],
                "expected_model_config_sha256": design["model_config_sha256"],
                "served_model_config_sha256": design["model_config_sha256"],
                "score_field_request": design["methods"][0]["score_field"],
                "strategy_key": design["methods"][0].get("strategy_key"),
                "method_args": dict(design["methods"][0]["args"]),
                "temperature": design["temperature"],
                "max_tokens": design["max_tokens"],
                "runner_sha256": plan["runner_sha256"],
                "status": "complete", "generation_report": {"generation_complete": True},
                "eligible_filenames": ["Example.java"],
                "source_tree_sha256": "source_hash",
                "file_scores": [{
                    "relative_path": "Example.java", "status": "scored",
                    "source_sha256": "source_hash", "detres_sha256": "detector_hash",
                    "raw_score": 1.25, "oriented_score": 1.25,
                    "score_direction": "higher",
                }],
                "project_mean": 1.25, "project_max": 1.25,
            }
            path = output / "auroc/runs" / record["run_id"] / "run_record.json"
            path.parent.mkdir(parents=True)
            path.write_text(json.dumps(record), encoding="utf-8")
            self.assertEqual(campaign.protocol_status(output, "auroc", plan, design)["complete_states"], 1)
            record["file_scores"][0]["raw_score"] = 99
            path.write_text(json.dumps(record), encoding="utf-8")
            summary = campaign.protocol_status(output, "auroc", plan, design)
            self.assertEqual(summary["complete_states"], 0)
            self.assertEqual(summary["other_states"], {"invalid_complete": 1})
            record["method_args"]["gamma"] = 0.1
            path.write_text(json.dumps(record), encoding="utf-8")
            with self.assertRaisesRegex(ValueError, "configuration differs"):
                campaign.protocol_status(output, "auroc", plan, design)

    def test_payload_audit_detects_changed_detector_bytes(self) -> None:
        with TemporaryDirectory() as directory:
            output = Path(directory)
            plan = campaign.make_plan(output)
            design = campaign.load_design()
            state = plan["protocols"]["auroc"][0]
            run_id = "payload_test_attempt_1"
            base = output / "auroc/runs" / run_id / "working" / state["project"] / state["project"]
            base.mkdir(parents=True)
            source = base / "Example.java"
            detector = base / "Example_wm_detRes.txt"
            source.write_text("class Example {}\n", encoding="utf-8")
            detector.write_text("{'z_score': 1.25}\n", encoding="utf-8")
            record = {
                "run_id": run_id, "planned_state_id": "payload_test_state",
                "attempt": 1, "project": state["project"], "method": state["method"],
                "seed": state["seed"], "strength": float(state["strength"]),
                "language": "java", "status": "complete",
                "input_sha256": plan["inputs"][state["project"]]["zip_sha256"],
                "team_sha256": plan["inputs"][state["project"]]["team_sha256"],
                "expected_model_id": design["model_id"],
                "expected_model_config_sha256": design["model_config_sha256"],
                "served_model_config_sha256": design["model_config_sha256"],
                "score_field_request": "z_score", "score_field": "z_score",
                "strategy_key": None,
                "method_args": dict(design["methods"][0]["args"]),
                "temperature": 0.7, "max_tokens": 4096,
                "runner_sha256": plan["runner_sha256"],
                "generation_report": {"generation_complete": True},
                "eligible_filenames": ["Example.java"],
                "source_tree_sha256": tree_sha256({"Example.java": source}),
                "file_scores": [{
                    "relative_path": "Example.java", "status": "scored",
                    "source_sha256": campaign.sha256(source),
                    "detres_sha256": campaign.sha256(detector),
                    "raw_score": 1.25, "oriented_score": 1.25,
                    "score_direction": "higher",
                }],
                "project_mean": 1.25, "project_max": 1.25,
            }
            (base.parents[2] / "run_record.json").write_text(json.dumps(record), encoding="utf-8")
            checked = campaign.verify_payloads(output, plan, design)
            self.assertEqual(checked["verified_states"], 1)
            self.assertEqual(checked["mismatched_records"], 0)
            detector.write_text("{'z_score': 7.0}\n", encoding="utf-8")
            changed = campaign.verify_payloads(output, plan, design)
            self.assertEqual(changed["verified_states"], 0)
            self.assertEqual(changed["mismatched_records"], 1)


if __name__ == "__main__":
    unittest.main()
