#!/usr/bin/env python3
"""Verify the final reviewer-facing Artifact layout."""

from __future__ import annotations

from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
RQS = ("RQ1", "RQ2", "RQ3")

REQUIRED = (
    "paper_reproduction/tables/RQ1",
    "paper_reproduction/tables/RQ2",
    "paper_reproduction/tables/RQ3",
    "paper_reproduction/figures/RQ1",
    "paper_reproduction/figures/RQ2",
    "paper_reproduction/figures/RQ3",
    "results/RQ1/05_baseline_qualification",
    "results/RQ1/07_strength_sweep",
    "results/RQ1/07_strength_sweep/per_strength_evidence/snapshot_archive_index.csv",
    "results/RQ1/08_detectability",
    "results/RQ1/08_detectability/auroc_three_file.zip",
    "results/RQ1/08_detectability/verify_auroc_three_file.py",
    "paper_reproduction/tables/RQ1/detectability/method_summary.csv",
    "paper_reproduction/tables/RQ1/detectability/project_intensity_metrics.csv",
    "paper_reproduction/tables/RQ1/detectability/score_distributions.csv",
    "paper_reproduction/tables/RQ1/detectability/paired_auc_differences.csv",
    "paper_reproduction/tables/RQ1/detectability/auc_rank_probabilities.csv",
    "paper_reproduction/tables/RQ1/applicability/bootstrap_ci.csv",
    "paper_reproduction/reproduce_rq1_medium_bootstrap.py",
    "paper_reproduction/plot_rq1_auroc_distributions.py",
    "paper_reproduction/figures/RQ1/detectability/auroc_score_distributions.pdf",
    "paper_reproduction/figures/RQ1/detectability/auroc_score_distributions_wllm.pdf",
    "paper_reproduction/figures/RQ1/detectability/auroc_score_distributions_sweet.pdf",
    "paper_reproduction/figures/RQ1/detectability/auroc_score_distributions_ewd.pdf",
    "paper_reproduction/figures/RQ1/detectability/auroc_score_distributions_stone.pdf",
    "paper_reproduction/figures/RQ1/detectability/auroc_score_distributions_waterfall.pdf",
    "paper_reproduction/figures/RQ1/radar.pdf",
    "paper_reproduction/tables/RQ1/radar_data.csv",
    "paper_reproduction/plot_rq1_radar.py",
    "results/RQ1/09_small_java_strength_sweep",
    "results/RQ1/09_small_java_strength_sweep/per_strength_evidence/MANIFEST.json",
    "results/RQ1/09_small_java_strength_sweep/per_strength_evidence/ARCHIVES.json",
    "results/RQ1/09_small_java_strength_sweep/derived/summary_by_batch.csv",
    "results/RQ1/09_small_java_strength_sweep/derived/summary_by_method.csv",
    "results/RQ1/09_small_java_strength_sweep/final_architectures/INDEX.json",
    "results/RQ1/09_small_java_strength_sweep/final_architectures/verify.py",
    "paper_reproduction/tables/RQ1/small_java/summary_by_batch.csv",
    "paper_reproduction/tables/RQ1/small_java/summary_by_method.csv",
    "results/RQ2/01_datasets",
    "results/RQ2/02_training",
    "results/RQ2/03_rule_attacks",
    "results/RQ2/04_mbxp_validation",
    "results/RQ2/05_llm_rag",
    "results/RQ2/06_llm_rag_mbxp_pilot",
    "results/RQ2/07_predictions",
    "results/RQ2/08_statistics",
    "RQ2/source/pipeline",
)

def main() -> None:
    missing = [relative for relative in REQUIRED if not (ROOT / relative).exists()]

    misplaced: list[str] = []
    for category in ("tables", "figures"):
        base = ROOT / "paper_reproduction" / category
        children = {path.name for path in base.iterdir() if path.is_dir()}
        if children != set(RQS):
            misplaced.append(
                f"paper_reproduction/{category} has directories {sorted(children)}"
            )
        misplaced.extend(
            str(path.relative_to(ROOT))
            for path in base.iterdir()
            if path.is_file()
        )

    if missing or misplaced:
        details = []
        if missing:
            details.append("missing: " + ", ".join(missing))
        if misplaced:
            details.append("misplaced: " + ", ".join(misplaced))
        raise SystemExit("release layout verification failed\n" + "\n".join(details))

    counts = {
        category: {
            rq: sum(path.is_file() for path in (ROOT / "paper_reproduction" / category / rq).rglob("*"))
            for rq in RQS
        }
        for category in ("tables", "figures")
    }
    print(f"PASS: final release layout verified; output counts={counts}")


if __name__ == "__main__":
    main()
