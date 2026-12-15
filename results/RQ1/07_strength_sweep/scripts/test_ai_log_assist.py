#!/usr/bin/env python3
"""Network-free checks for medium-project Docker-log assistance."""

from __future__ import annotations

from contextlib import redirect_stderr, redirect_stdout
import csv
import io
import json
from pathlib import Path
import subprocess
import sys
import tempfile
import types
import unittest
from unittest.mock import patch

from ai_log_assist import (SWEEP, call_ai, check_consistency, excerpt_log,
                           load_evidence, parse_suggestion)
import build_log_based_master
from snapshot_archives import SnapshotStore


class MediumAILogAssistTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls) -> None:
        with (SWEEP / "per_strength_evidence" / "manifest.csv").open(
                newline="", encoding="utf-8") as stream:
            cls.first = next(csv.DictReader(stream))
        cls.log = SWEEP / "per_strength_evidence" / cls.first["output_txt"]

    def test_real_medium_log_is_bound_to_three_tables(self) -> None:
        evidence = load_evidence(self.log)
        self.assertEqual(evidence["master"]["category"], self.first["category"])
        self.assertEqual(evidence["audit_evidence"]["log_sha256"], self.first["sha256"])
        lines = excerpt_log(evidence["log_text"])
        self.assertTrue(lines)
        self.assertLessEqual(sum(len(item["text"]) for item in lines), 12000)
        completed = subprocess.run(
            [sys.executable, str(Path(__file__).with_name("ai_log_assist.py")),
             "--log", str(self.log)], check=True, capture_output=True, text=True)
        self.assertFalse(json.loads(completed.stdout)["network_request"])

    def test_changed_log_is_rejected_before_ai(self) -> None:
        original = SnapshotStore.read_log_bytes

        def changed(store: SnapshotStore, output_txt: str) -> bytes:
            data = original(store, output_txt)
            return data + b"\nforged"

        with patch.object(SnapshotStore, "read_log_bytes", changed):
            with self.assertRaisesRegex(ValueError, "hash or size"):
                load_evidence(self.log)

    def test_unlisted_log_path_is_rejected_before_ai(self) -> None:
        wrong = self.log.parent / ".." / "evaluation.txt"
        with self.assertRaisesRegex(ValueError, "logical evaluation.txt path"):
            load_evidence(wrong)

    def test_citation_and_category_conflict_are_checked(self) -> None:
        evidence = load_evidence(self.log)
        line = {"line_number": 4, "text": "CMake Error: build failed"}
        suggestion = {"suggested_outcome": "BE", "terminal_stage": "build",
                      "reason": "The build failed.", "log_lines": [line]}
        self.assertEqual(parse_suggestion(json.dumps(suggestion), [line]), suggestion)
        forged = dict(suggestion, log_lines=[dict(line, text="Build passed")])
        with self.assertRaisesRegex(ValueError, "altered log line"):
            parse_suggestion(json.dumps(forged), [line])
        with self.assertRaisesRegex(ValueError, "exact log citation"):
            parse_suggestion(json.dumps(dict(suggestion, log_lines=[])), [line])
        wrong = dict(suggestion, suggested_outcome="TE", terminal_stage="test")
        result = check_consistency(wrong, evidence)
        self.assertEqual(result["status"], "review_required")
        self.assertIn("frozen_category_mismatch", result["issues"])

    def test_aiapi_call_shape_without_network(self) -> None:
        called = []

        def fake_client(path: str, tier: str) -> tuple[str, str]:
            called.append(("client", tier))
            return path, tier

        def fake_chat(client: tuple[str, str], model: str,
                      prompts: list[str], *, StreamMode: bool) -> str:
            called.append(("chat", model, prompts, StreamMode))
            print("model output from wheel")
            return '{"suggested_outcome":"unclassified","terminal_stage":"unknown","reason":"Unknown.","log_lines":[]}'

        fake = types.SimpleNamespace(Client=fake_client,
                                     Model=types.SimpleNamespace(gpt4o_240513="gpt4o"),
                                     common_chat=fake_chat)
        with tempfile.TemporaryDirectory() as temporary:
            config = Path(temporary) / "aiapi.ini"
            config.write_text("[unused fixture]\n", encoding="utf-8")
            with patch.dict(sys.modules, {"aiAPI": fake}):
                printed = io.StringIO()
                with redirect_stdout(printed):
                    answer = call_ai("bounded prompt", config)
        self.assertIn('"unclassified"', answer)
        self.assertEqual(printed.getvalue(), "")
        self.assertEqual(called, [("client", "paid"),
                                  ("chat", "gpt4o", ["bounded prompt"], False)])

    def test_frozen_test_error_can_finish_at_done_after_earlier_failure(self) -> None:
        with (SWEEP / "audit" / "classification_audit.csv").open(
                newline="", encoding="utf-8") as stream:
            selected = next(row for row in csv.DictReader(stream)
                            if row["category"] == "TE"
                            and json.loads(row["evidence_json"])["terminal_stage"] == "done")
        relative = Path(selected["evaluation_log"]).with_name("evaluation.txt")
        evidence = load_evidence(SWEEP / "per_strength_evidence" / relative)
        self.assertTrue(evidence["audit_evidence"]["legacy_test_timeout_success_policy"])
        suggestion = {"suggested_outcome": "TE", "terminal_stage": "done",
                      "reason": "Required tests failed before the final runner marker.",
                      "log_lines": []}
        result = check_consistency(suggestion, evidence)
        self.assertEqual(result["status"], "consistent")

    def test_ai_review_is_wired_into_master_rebuild_without_relabeling(self) -> None:
        answer = json.dumps({"suggested_outcome": "unclassified",
                             "terminal_stage": "unknown", "reason": "Insufficient evidence.",
                             "log_lines": []})
        with tempfile.TemporaryDirectory() as temporary:
            out = Path(temporary)
            argv = ["build_log_based_master.py", "--output", str(out / "master.csv"),
                    "--ai-review-log", str(self.log), "--call-ai",
                    "--ai-output", str(out / "review.json")]
            printed = io.StringIO()
            with (patch.object(sys, "argv", argv),
                  patch("ai_log_assist.call_ai", return_value=answer) as ai_call):
                with redirect_stdout(printed):
                    build_log_based_master.main()
            self.assertEqual(ai_call.call_count, 1)
            self.assertEqual((out / "master.csv").read_bytes(),
                             (SWEEP / "data/watermark_points.csv").read_bytes())
            review = json.loads((out / "review.json").read_text(encoding="utf-8"))
            self.assertEqual(review["frozen_category"], self.first["category"])
            self.assertEqual(review["consistency"]["status"], "review_required")
            self.assertIn("AI log review:", printed.getvalue())

    def test_master_rebuild_needs_explicit_log_and_output_for_paid_ai(self) -> None:
        with tempfile.TemporaryDirectory() as temporary:
            out = Path(temporary)
            argv = ["build_log_based_master.py", "--output", str(out / "master.csv"),
                    "--call-ai"]
            with (patch.object(sys, "argv", argv),
                  patch("ai_log_assist.call_ai") as ai_call,
                  redirect_stderr(io.StringIO())):
                with self.assertRaises(SystemExit):
                    build_log_based_master.main()
            ai_call.assert_not_called()
            self.assertFalse((out / "master.csv").exists())


if __name__ == "__main__":
    unittest.main()
