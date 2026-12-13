#!/usr/bin/env python3
"""Plot appendix-ready AUROC score distributions from the released score archive."""

from __future__ import annotations

import argparse
import csv
import io
import os
import tempfile
from collections import defaultdict
from datetime import datetime, timezone
from pathlib import Path
from zipfile import ZipFile

os.environ.setdefault("MPLCONFIGDIR", str(Path(tempfile.gettempdir()) / "codewm_auroc_mpl"))
import matplotlib

matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib import font_manager
from matplotlib.backends.backend_pdf import PdfPages
from matplotlib.lines import Line2D
from matplotlib.ticker import FixedLocator, MaxNLocator
import numpy as np


ROOT = Path(__file__).resolve().parents[1]
DEFAULT_ARCHIVE = ROOT / "results/RQ1/08_detectability/auroc_three_file.zip"
DEFAULT_OUTPUT = ROOT / "paper_reproduction/figures/RQ1/detectability/auroc_score_distributions.pdf"
DEFAULT_FONT = Path.home() / ".local/share/fonts/CodeWM/Timesbd.TTF"
PREFIX = "auroc_three_file/derived_matched_intensity/"
METHODS = ("wllm", "sweet", "ewd", "stone", "waterfall")
STRENGTHS = ("0.5", "1", "2", "3")
PROJECTS = {
    "p01_snake_game_java": "Snake",
    "p02_flappy_bird_game_java": "Flappy Bird",
    "p05_brick_breaker_game_java": "Brick Breaker",
    "p07_calculator_java": "Calculator",
}
NEGATIVE_COLOR = "#3569a4"
POSITIVE_COLOR = "#c35b31"
THRESHOLD_COLOR = "#555555"
PDF_TIME = datetime(2026, 12, 13, tzinfo=timezone.utc)


def configure_font(path: Path) -> None:
    """Require an actual, complete Times New Roman Bold face for every label."""
    from fontTools.ttLib import TTFont

    if not path.is_file():
        raise FileNotFoundError(f"Times New Roman Bold font missing: {path}; use --font-file")
    font = TTFont(path)
    family = font["name"].getDebugName(1) or ""
    if "TimesNewRoman" not in family.replace(" ", ""):
        raise ValueError(f"Font is not Times New Roman: {family}")
    if font["OS/2"].usWeightClass < 600:
        raise ValueError(f"Font is not Times New Roman Bold: {path}")
    needed = set("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789δ%+-=.")
    cmap = font.getBestCmap() or {}
    missing = [char for char in sorted(needed) if ord(char) not in cmap]
    if missing:
        raise ValueError(f"Font lacks required glyphs: {''.join(missing)}")
    font_manager.fontManager.addfont(str(path))
    plt.rcParams.update({
        "font.family": family,
        "font.weight": "bold",
        "axes.titleweight": "bold",
        "axes.labelweight": "bold",
        "pdf.fonttype": 42,
        "axes.unicode_minus": False,
    })


def read_csv(archive: ZipFile, name: str) -> list[dict[str, str]]:
    with archive.open(PREFIX + name) as stream:
        return list(csv.DictReader(io.TextIOWrapper(stream, encoding="utf-8")))


def ecdf(ax: plt.Axes, values: list[float], *, color: str) -> None:
    data = np.sort(np.asarray(values, dtype=float))
    if not len(data):
        return
    ax.step(data, np.arange(1, len(data) + 1) / len(data), where="post",
            color=color, linewidth=1.15)


def figure_for_method(
    method: str,
    projects: list[str],
    groups: dict[tuple[str, str, str, str], list[float]],
    thresholds: dict[tuple[str, str, str], float],
) -> plt.Figure:
    # 7.25 inches fits the full text width of a two-column appendix page.
    fig, axes = plt.subplots(len(projects), len(STRENGTHS),
                             figsize=(7.25, 9.3), squeeze=False)
    fig.subplots_adjust(left=0.135, right=0.985, bottom=0.095, top=0.872,
                        wspace=0.20, hspace=0.31)
    fig.suptitle(f"{method.upper()}  |  Repository-mean detector scores",
                 fontsize=12, y=0.985)
    legend = (
        Line2D([0], [0], color=NEGATIVE_COLOR, lw=1.4, label="Unwatermarked"),
        Line2D([0], [0], color=POSITIVE_COLOR, lw=1.4, label="Watermarked"),
        Line2D([0], [0], color=THRESHOLD_COLOR, lw=1.0, ls="--",
               label="5% FPR threshold"),
    )
    fig.legend(handles=legend, loc="upper center", bbox_to_anchor=(0.5, 0.951),
               ncol=3, frameon=False, fontsize=8.2, handlelength=2.0,
               columnspacing=1.2)

    for i, project in enumerate(projects):
        first = axes[i, 0].get_position()
        fig.text(0.035, 0.5 * (first.y0 + first.y1), PROJECTS[project],
                 rotation=90, ha="center", va="center", fontsize=8.4)
        for j, strength in enumerate(STRENGTHS):
            ax = axes[i, j]
            neg = groups[(method, project, strength, "negative")]
            pos = groups[(method, project, strength, "positive")]
            if len(neg) != 20 or not pos:
                raise ValueError(f"Incomplete score cell: {method}/{project}/{strength}")
            ecdf(ax, neg, color=NEGATIVE_COLOR)
            ecdf(ax, pos, color=POSITIVE_COLOR)
            ax.axvline(thresholds[(method, project, strength)],
                       color=THRESHOLD_COLOR, linestyle="--", linewidth=0.9)
            ax.set_ylim(0, 1.025)
            ax.yaxis.set_major_locator(FixedLocator((0.0, 0.5, 1.0)))
            ax.xaxis.set_major_locator(MaxNLocator(nbins=3, min_n_ticks=2))
            ax.tick_params(axis="both", labelsize=7.0, pad=1.5, length=2.5)
            if j:
                ax.tick_params(labelleft=False)
            ax.grid(alpha=0.22, linewidth=0.45)
            ax.set_axisbelow(True)
            if i == 0:
                ax.set_title(f"δ = {strength}", fontsize=9, pad=6)
            ax.text(0.98, 0.035, f"n+={len(pos)}", transform=ax.transAxes,
                    ha="right", va="bottom", fontsize=6.5,
                    bbox={"facecolor": "white", "alpha": 0.8, "edgecolor": "none", "pad": 0.5})

    fig.text(0.56, 0.065, "Detector score", ha="center", fontsize=8.6)
    fig.text(0.56, 0.035, "Empirical CDF; each cell has 20 controls, and n+ is shown in the panel.",
             ha="center", fontsize=7.0)
    if method == "ewd":
        fig.text(0.56, 0.019, "EWD controls use the matching detector strength.",
                 ha="center", fontsize=7.0)
    return fig


def plot(archive_path: Path, output: Path, single_page_dir: Path, font_file: Path) -> None:
    configure_font(font_file)
    with ZipFile(archive_path) as archive:
        scores = read_csv(archive, "cohort_scores.csv")
        metrics = read_csv(archive, "project_intensity_metrics.csv")

    projects = sorted({row["project"] for row in scores})
    if projects != list(PROJECTS):
        raise ValueError(f"Unexpected AUROC projects: {projects}")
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
        raise ValueError("Project-strength threshold coverage is incomplete")

    output.parent.mkdir(parents=True, exist_ok=True)
    single_page_dir.mkdir(parents=True, exist_ok=True)
    metadata = {"Title": "RQ1 AUROC score distributions",
                "Creator": "CodeWM_ProWES",
                "CreationDate": PDF_TIME, "ModDate": PDF_TIME}
    with PdfPages(output, metadata=metadata) as pdf:
        for method in METHODS:
            fig = figure_for_method(method, projects, groups, thresholds)
            pdf.savefig(fig)
            single_page = single_page_dir / f"auroc_score_distributions_{method}.pdf"
            fig.savefig(single_page, metadata={**metadata, "Title": f"{method.upper()} AUROC score distributions"})
            plt.close(fig)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--archive", type=Path, default=DEFAULT_ARCHIVE)
    parser.add_argument("--output", type=Path, default=DEFAULT_OUTPUT)
    parser.add_argument("--single-page-dir", type=Path)
    parser.add_argument("--font-file", type=Path, default=DEFAULT_FONT)
    args = parser.parse_args()
    plot(args.archive, args.output, args.single_page_dir or args.output.parent, args.font_file)
    print(args.output)


if __name__ == "__main__":
    main()
