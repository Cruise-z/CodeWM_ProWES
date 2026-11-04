"""Behavioral checks for strict detector evidence collection."""

from __future__ import annotations

import importlib.util
import json
import tempfile
import unittest
import zipfile
from pathlib import Path


SCRIPT = Path(__file__).resolve().parents[1] / "run_rq1_detection_evidence.py"
SPEC = importlib.util.spec_from_file_location("run_rq1_detection_evidence", SCRIPT)
assert SPEC and SPEC.loader
runner = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(runner)


class DetectionEvidenceTests(unittest.TestCase):
    def test_lower_direction_orients_before_aggregation_and_requires_every_file(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            project = Path(directory) / "project"
            source_root = project / "project"
            source_root.mkdir(parents=True)
            for name, score in (("A.java", 2.0), ("B.java", -3.0)):
                (source_root / name).write_text("class X {}\n")
                (source_root / (Path(name).stem + "_wm_detRes.txt")).write_text(repr({"score": score}))
            rows, errors, source_hash = runner.collect_file_scores(
                project, ["A.java", "B.java"], "test", "score", None, "lower"
            )
            self.assertEqual(errors, [])
            self.assertTrue(source_hash)
            self.assertEqual([row["oriented_score"] for row in rows], [-2.0, 3.0])
            (source_root / "B_wm_detRes.txt").unlink()
            rows, errors, source_hash = runner.collect_file_scores(
                project, ["A.java", "B.java"], "test", "score", None, "lower"
            )
            self.assertEqual(len(errors), 1)
            self.assertEqual(rows[1]["status"], "invalid")
            self.assertTrue(source_hash)

    def test_zip_traversal_and_model_mismatch_are_rejected(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            archive = Path(directory) / "bad.zip"
            with zipfile.ZipFile(archive, "w") as stream:
                stream.writestr("../escape.txt", "bad")
            with self.assertRaises(ValueError):
                runner.inspect_zip(archive, "project")
            with self.assertRaises(ValueError):
                runner.validate_model_identity(
                    ["/models/Qwen3-Coder-30B-A3B-Instruct"],
                    "Qwen2.5-Coder-32B-Instruct",
                )
            runner.validate_model_identity(
                ["/models/Qwen2___5-Coder-32B-Instruct"],
                "Qwen2.5-Coder-32B-Instruct",
            )

    def test_collect_keeps_failed_planned_sample_in_status(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            run_dir = root / "runs" / "sample"
            run_dir.mkdir(parents=True)
            record = {
                "run_id": "sample", "project": "p", "language": "java", "method": "wllm",
                "seed": 100, "strength": 1.0, "status": "failed", "error": "server unavailable",
                "expected_filenames": ["pom.xml", "A.java"], "eligible_filenames": ["A.java"],
                "generation_report": None, "file_scores": [], "source_tree_sha256": None,
            }
            (run_dir / "run_record.json").write_text(json.dumps(record))
            runner.collect_records(root)
            status = (root / "generation_status.csv").read_text()
            self.assertIn("server unavailable", status)
            self.assertIn("expected_detres_count", status)
            self.assertIn("source_tree_sha256", status)

    def test_retry_selects_complete_attempt_and_retains_history(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            base = {
                "planned_state_id": "state", "project": "p", "language": "java", "method": "wllm",
                "seed": 100, "strength": 1.0, "expected_filenames": ["A.java"],
                "eligible_filenames": ["A.java"], "source_tree_sha256": "hash",
            }
            for number, status in ((1, "failed"), (2, "complete")):
                run_dir = root / "runs" / f"attempt{number}"
                run_dir.mkdir(parents=True)
                record = {
                    **base, "run_id": run_dir.name, "attempt": number,
                    "status": status, "error": "" if number == 2 else "failed once",
                    "generation_report": {"generation_complete": number == 2},
                    "file_scores": [] if number == 1 else [{
                        "run_id": run_dir.name, "relative_path": "A.java", "raw_score": 1.0,
                        "score_direction": "higher", "oriented_score": 1.0, "status": "scored",
                    }],
                }
                (run_dir / "run_record.json").write_text(json.dumps(record))
            runner.collect_records(root)
            status = (root / "generation_status.csv").read_text()
            self.assertIn("attempt2", status)
            self.assertNotIn("attempt1", status)
            history = (root / "attempt_history.csv").read_text()
            self.assertIn("attempt1", history)
            self.assertIn("attempt2", history)

    def test_staged_git_cleanup_preserves_source_and_detector_payload(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            run_dir = Path(directory) / "run"
            project = run_dir / "working" / "project"
            (project / ".git").mkdir(parents=True)
            (project / ".git" / "HEAD").write_text("ref: refs/heads/main\n")
            generated = project / "project"
            generated.mkdir()
            source = generated / "A.java"
            detector = generated / "A_wm_detRes.txt"
            source.write_text("class A {}\n")
            detector.write_text("{'score': 2.0}\n")
            source_hash = runner.file_sha256(source)
            detector_hash = runner.file_sha256(detector)
            cleanup = runner.remove_staged_git_metadata(run_dir, "project")
            self.assertTrue(cleanup["removed"])
            self.assertFalse((project / ".git").exists())
            self.assertEqual(runner.file_sha256(source), source_hash)
            self.assertEqual(runner.file_sha256(detector), detector_hash)

    def test_h2_cleanup_is_inner_scoped_and_records_before_after_hashes(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            project = Path(directory) / "project"
            inner = project / "project"
            inner.mkdir(parents=True)
            outer_source = project / "A.java"
            outer_source.write_text("## outer\nclass Wrong {}\n")
            source = inner / "A.java"
            source.write_text("## generated header\r\nclass A {}\n")
            detector = inner / "A_wm_detRes.txt"
            detector.write_text("{'score': 1.0}\n")
            doc = inner / "README.txt"
            doc.write_text("## heading\ncontent\n")
            outer_hash = runner.file_sha256(outer_source)
            detector_hash = runner.file_sha256(detector)
            result = runner.postprocess_generated_project(project, ["A.java"])
            self.assertEqual(source.read_text(), "class A {}\n")
            self.assertEqual(doc.read_text(), "content\n")
            self.assertEqual(runner.file_sha256(outer_source), outer_hash)
            self.assertEqual(runner.file_sha256(detector), detector_hash)
            self.assertEqual(result["detres_sha256_before"], result["detres_sha256_after"])
            self.assertNotEqual(result["source_tree_sha256_before"], result["source_tree_sha256_after"])
            self.assertEqual(result["source_tree_sha256_after"], runner.tree_sha256({"A.java": source}))
            self.assertEqual({item["relative_path"] for item in result["modified_files"]}, {"A.java", "README.txt"})


if __name__ == "__main__":
    unittest.main()
