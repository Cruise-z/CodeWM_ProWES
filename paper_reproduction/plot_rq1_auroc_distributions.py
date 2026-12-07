#!/usr/bin/env python3
"""Plot the released three-file AUROC score distributions from its ZIP archive."""

from __future__ import annotations

import argparse
import csv
import io
from collections import defaultdict
from datetime import datetime, timezone
from pathlib import Path
from zipfile import ZipFile

import matplotlib

matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib.backends.backend_pdf import PdfPages
import numpy as np


ROOT = Path(__file__).resolve().parents[1]
DEFAULT_ARCHIVE = ROOT / "results/RQ1/08_detectability/auroc_three_file.zip"
DEFAULT_OUTPUT = ROOT / "paper_reproduction/figures/RQ1/detectability/auroc_score_distributions.pdf"
PREFIX = "auroc_three_file/derived_matched_intensity/"
METHODS = ("wllm", "sweet", "ewd", "stone", "waterfall")
STRENGTHS = ("0.5", "1", "2", "3")


def read_csv(archive: ZipFile, name: str) -> list[dict[str, str]]:
    with archive.open(PREFIX + name) as stream:
        return list(csv.DictReader(io.TextIOWrapper(stream, encoding="utf-8")))


def ecdf(ax: plt.Axes, values: list[float], *, color: str, label: str) -> None:
    data = np.sort(np.asarray(values, dtype=float))
    if not len(data):
        return
    ax.step(data, np.arange(1, len(data) + 1) / len(data), where="post",
            color=color, linewidth=1.4, label=f"{label} (n={len(data)})")


def plot(archive_path: Path, output: Path) -> None:
    with ZipFile(archive_path) as archive:
        scores = read_csv(archive, "cohort_scores.csv")
        metrics = read_csv(archive, "project_intensity_metrics.csv")

    projects = sorted({row["project"] for row in scores})
    if len(projects) != 4:
        raise ValueError(f"expected four projects, found {len(projects)}")
    groups: dict[tuple[str, str, str, str], list[float]] = defaultdict(list)
    for row in scores:
        if row["aggregation"] != "repository_mean" or not row["score"]:
            continue
        groups[(row["method"], row["project"], row["strength"], row["label"])].append(
            float(row["score"]))
    thresholds = {
        (row["method"], row["project"], row["strength"]): float(row["threshold"])
        for row in metrics if row["aggregation"] == "repository_mean"
    }
    if len(thresholds) != len(METHODS) * len(projects) * len(STRENGTHS):
        raise ValueError("project-strength threshold coverage is incomplete")

    output.parent.mkdir(parents=True, exist_ok=True)
    pdf_time = datetime(2026, 12, 7, tzinfo=timezone.utc)
    with PdfPages(output, metadata={"Title": "RQ1 AUROC score distributions",
                                    "Creator": "CodeWM_ProWES",
                                    "CreationDate": pdf_time,
                                    "ModDate": pdf_time}) as pdf:
        for method in METHODS:
            fig, axes = plt.subplots(len(projects), len(STRENGTHS),
                                     figsize=(16.5, 11.7), squeeze=False)
            for i, project in enumerate(projects):
                for j, strength in enumerate(STRENGTHS):
                    ax = axes[i, j]
                    neg = groups[(method, project, strength, "negative")]
                    pos = groups[(method, project, strength, "positive")]
                    if len(neg) != 20 or not pos:
                        raise ValueError(f"incomplete score cell: {method}/{project}/{strength}")
                    ecdf(ax, neg, color="#3569a4", label="Unwatermarked")
                    ecdf(ax, pos, color="#c35b31", label="Watermarked")
                    ax.axvline(thresholds[(method, project, strength)],
                               color="#555555", linestyle="--", linewidth=0.9)
                    ax.set_title(f"{project.removeprefix('p01_').removeprefix('p02_').removeprefix('p05_').removeprefix('p07_')} · δ={strength}",
                                 fontsize=9)
                    ax.set_ylim(0, 1.03)
                    ax.grid(alpha=0.2, linewidth=0.5)
                    ax.tick_params(labelsize=7)
                    if i == len(projects) - 1:
                        ax.set_xlabel("Detector score", fontsize=8)
                    if j == 0:
                        ax.set_ylabel("Empirical CDF", fontsize=8)
                    if i == 0 and j == 0:
                        ax.legend(fontsize=7, loc="best")
            fig.suptitle(f"{method.upper()}: repository-mean detector scores",
                         fontsize=15, y=0.99)
            fig.text(0.5, 0.008,
                     "Dashed line: threshold calibrated at 5% FPR from 20 unwatermarked controls per cell. "
                     "EWD controls use the matching detector strength.",
                     ha="center", fontsize=8)
            fig.tight_layout(rect=(0.02, 0.025, 0.98, 0.97))
            pdf.savefig(fig)
            plt.close(fig)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--archive", type=Path, default=DEFAULT_ARCHIVE)
    parser.add_argument("--output", type=Path, default=DEFAULT_OUTPUT)
    args = parser.parse_args()
    plot(args.archive, args.output)
    print(args.output)


if __name__ == "__main__":
    main()
