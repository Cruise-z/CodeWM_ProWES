#!/usr/bin/env python3
"""Network-free checks for optional Docker-log assistance."""

from __future__ import annotations

from contextlib import redirect_stdout
import io
import json
import subprocess
import sys
import tempfile
import types
import unittest
import zipfile
from pathlib import Path
from unittest.mock import patch

import recompute
from ai_log_assist import (analyze_point, call_ai, check_consistency, excerpt_logs, load_evidence,
                           parse_suggestion)
from recompute import run_ai_assistance, sha256


class AILogAssistTest(unittest.TestCase):
    def test_exact_citations_are_required(self) -> None:
        lines = [{"file": "stage_logs/test.log", "line_number": 7,
                  "text": "[ERROR] Tests run: 2, Failures: 1"}]
        valid = {"suggested_outcome": "TE", "terminal_stage": "test",
                 "reason": "A required test failed.", "log_lines": [lines[0]]}
        self.assertEqual(parse_suggestion(json.dumps(valid), lines), valid)
        forged = dict(valid, log_lines=[dict(lines[0], text="Tests run: 2, Failures: 1")])
        with self.assertRaisesRegex(ValueError, "altered log line"):
            parse_suggestion(json.dumps(forged), lines)
        with self.assertRaisesRegex(ValueError, "requires an exact log citation"):
            parse_suggestion(json.dumps(dict(valid, log_lines=[])), lines)

    def test_excerpt_is_bounded_and_keeps_original_numbers(self) -> None:
        logs = {"evaluation.log": "header\n" + "x" * 900 + "\nfinish",
                "stage_logs/test.log": "first\n[ERROR] assertion failed\nlast"}
        excerpt = excerpt_logs(logs, "test")
        self.assertIn({"file": "stage_logs/test.log", "line_number": 2,
                       "text": "[ERROR] assertion failed"}, excerpt)
        self.assertNotIn("x" * 900, [row["text"] for row in excerpt])
        self.assertLessEqual(sum(len(row["text"]) for row in excerpt), 12000)

    def test_historical_aiapi_call_shape_with_fake_module(self) -> None:
        called = []

        def fake_client(path: str, tier: str) -> tuple[str, str]:
            called.append(("client", tier))
            return path, tier

        def fake_chat(client: tuple[str, str], model: str,
                      messages: list[str], *, StreamMode: bool) -> str:
            called.append(("chat", model, messages, StreamMode))
            print("wheel printed model response")
            return '{"suggested_outcome":"unclassified","terminal_stage":"unknown","reason":"No evidence.","log_lines":[]}'

        fake = types.SimpleNamespace(Client=fake_client,
                                     Model=types.SimpleNamespace(gpt4o_240513="gpt4o"),
                                     common_chat=fake_chat)
        with tempfile.TemporaryDirectory() as temporary:
            config = Path(temporary) / "aiapi.ini"
            config.write_text("[unused test fixture]\n", encoding="utf-8")
            with patch.dict(sys.modules, {"aiAPI": fake}):
                printed = io.StringIO()
                with redirect_stdout(printed):
                    answer = call_ai("bounded prompt", config)
        self.assertIn('"unclassified"', answer)
        self.assertEqual(printed.getvalue(), "")
        self.assertEqual(called, [("client", "paid"),
                                  ("chat", "gpt4o", ["bounded prompt"], False)])

    def test_real_archive_dry_run_and_phase_check_without_aiapi(self) -> None:
        package = Path(__file__).resolve().parents[1]
        archive = (package / "per_strength_evidence" / "archives" /
                   "flappy_bird" / "flappy_bird_java" / "results" /
                   "flappy_bird_game_wllm_T=0.7_rngS=103510818_gamma=0.25.zip")
        with tempfile.TemporaryDirectory(prefix="rq1-ai-assist-test-") as temporary:
            with zipfile.ZipFile(archive) as source:
                point_name = next(name.rsplit("/", 1)[0] for name in source.namelist()
                                  if name.endswith("/phase_status.json"))
                for name in source.namelist():
                    if name.startswith(point_name + "/"):
                        source.extract(name, temporary)
            point = Path(temporary) / point_name
            evidence = load_evidence(point)
            self.assertEqual(evidence["published_outcome"], "Pass")
            suggestion = {"suggested_outcome": "TE", "terminal_stage": "runtime",
                          "reason": "A wrong suggestion.",
                          "log_lines": [{"file": "stage_logs/runtime.log",
                                         "line_number": 1, "text": "example"}]}
            checked = check_consistency(suggestion, evidence)
            self.assertEqual(checked["status"], "review_required")
            self.assertIn("phase_classification_mismatch", checked["issues"])
            completed = subprocess.run(
                [sys.executable, str(Path(__file__).with_name("ai_log_assist.py")),
                 "--point", str(point)], capture_output=True, text=True, check=True)
            self.assertFalse(json.loads(completed.stdout)["network_request"])

    def test_recompute_entrypoint_keeps_verified_formal_outcome(self) -> None:
        package = Path(__file__).resolve().parents[1]
        archive = (package / "per_strength_evidence" / "archives" /
                   "flappy_bird" / "flappy_bird_java" / "results" /
                   "flappy_bird_game_wllm_T=0.7_rngS=103510818_gamma=0.25.zip")
        with tempfile.TemporaryDirectory(prefix="rq1-ai-integrated-test-") as temporary:
            root = Path(temporary)
            with zipfile.ZipFile(archive) as source:
                point_name = next(name.rsplit("/", 1)[0] for name in source.namelist()
                                  if name.endswith("/phase_status.json"))
                for name in source.namelist():
                    if name.startswith(point_name + "/"):
                        source.extract(name, root)
            point = root / point_name
            evidence = load_evidence(point)
            self.assertEqual(evidence["published_outcome"], "Pass")
            classification_sha = sha256(point / "classification.json")
            rows = [{"point_path": point_name, "outcome": "Pass"}]
            ai_answer = json.dumps({"suggested_outcome": "Pass",
                                    "terminal_stage": evidence["phase"]["terminal_stage"],
                                    "reason": "All required Docker stages succeeded.",
                                    "log_lines": []})
            output = root / "advice.json"
            with patch("ai_log_assist.call_ai", return_value=ai_answer) as caller:
                record = run_ai_assistance(root, rows, point_path=point_name,
                                           config=root / "fake.ini", output=output)
            caller.assert_called_once()
            self.assertEqual(record["published_outcome"], "Pass")
            self.assertEqual(record["consistency"]["status"], "consistent")
            self.assertRegex(record["prompt_sha256"], r"^[0-9a-f]{64}$")
            self.assertRegex(record["model_output_sha256"], r"^[0-9a-f]{64}$")
            self.assertEqual(json.loads(output.read_text())["suggestion"]["suggested_outcome"], "Pass")
            self.assertEqual(rows, [{"point_path": point_name, "outcome": "Pass"}])
            self.assertEqual(sha256(point / "classification.json"), classification_sha)
            with self.assertRaisesRegex(ValueError, "exactly one verified"):
                run_ai_assistance(root, rows, point_path="another/point",
                                  config=root / "fake.ini", output=root / "unused.json")
            with patch("ai_log_assist.call_ai") as caller:
                with self.assertRaisesRegex(ValueError, "differs from the recomputed outcome"):
                    run_ai_assistance(root, [{"point_path": point_name, "outcome": "TE"}],
                                      point_path=point_name, config=root / "fake.ini",
                                      output=root / "unused.json")
                caller.assert_not_called()
            with self.assertRaisesRegex(ValueError, "outside the evidence batch and artifact package"):
                analyze_point(point, root / "fake.ini", package / "derived" / "ai-advice.json")

            # Exercise the actual recompute entrypoint without extracting all
            # published archives or making a paid request. The verified-point
            # row is supplied by the fixture and formal CSV writers are mocked.
            args = ["recompute.py", "--package", str(package),
                    "--input-root", str(root), "--output", str(root / "derived"),
                    "--verify", "--call-ai", "--ai-point", point_name,
                    "--ai-output", str(root / "from-recompute.json")]
            printed = io.StringIO()
            with (patch.object(sys, "argv", args),
                  patch("recompute.point_rows", return_value=(rows, [{"project": "flappy_bird"}])) as point_rows,
                  patch("recompute.summarize", return_value=[]),
                  patch("recompute.write_csv"),
                  patch("ai_log_assist.call_ai", return_value=ai_answer) as caller,
                  redirect_stdout(printed)):
                recompute.main()
            self.assertTrue(point_rows.call_args.kwargs["verify"])
            caller.assert_called_once()
            summary = json.loads(printed.getvalue())
            self.assertEqual(summary["outcomes"], {"Pass": 1})
            self.assertEqual(summary["ai_advice_status"], "consistent")
            self.assertEqual(sha256(point / "classification.json"), classification_sha)

            printed = io.StringIO()
            with (patch.object(sys, "argv", args[:8]),
                  patch("recompute.point_rows", return_value=(rows, [{"project": "flappy_bird"}])),
                  patch("recompute.summarize", return_value=[]),
                  patch("recompute.write_csv"),
                  patch("ai_log_assist.call_ai") as caller,
                  redirect_stdout(printed)):
                recompute.main()
            caller.assert_not_called()
            self.assertNotIn("ai_advice_output", json.loads(printed.getvalue()))

    def test_recompute_cli_requires_single_point_and_explicit_verification(self) -> None:
        script = Path(__file__).with_name("recompute.py")
        result = subprocess.run([sys.executable, str(script), "--call-ai"],
                                capture_output=True, text=True)
        self.assertNotEqual(result.returncode, 0)
        self.assertIn("requires --verify, --ai-point and --ai-output", result.stderr)
        package = script.resolve().parents[1]
        result = subprocess.run(
            [sys.executable, str(script), "--verify", "--call-ai",
             "--ai-point", "a/point", "--ai-output", str(package / "derived" / "advice.json")],
            capture_output=True, text=True)
        self.assertNotEqual(result.returncode, 0)
        self.assertIn("outside the artifact package", result.stderr)


if __name__ == "__main__":
    unittest.main()
