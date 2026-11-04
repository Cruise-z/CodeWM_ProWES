#!/usr/bin/env python3
"""Plot the attempted-strength outcome partition from the derived band CSV."""

from __future__ import annotations

import argparse
import csv
from pathlib import Path

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib.ticker import PercentFormatter


PACKAGE = Path(__file__).resolve().parents[1]
SEGMENTS = (
    ("Pass", "Protocol Pass", "#009E73"),
    ("TE", "Test Error", "#E69F00"),
    ("BE_docker_build_or_configuration", "Build/Configuration BE", "#D55E00"),
    ("BE_generation_incomplete", "Generation Incomplete BE", "#526A7A"),
    ("Unchanged", "Unchanged", "#BDBDBD"),
)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--input", type=Path, default=PACKAGE / "audit/caro_python_strength_band_summary.csv")
    parser.add_argument("--output", type=Path, default=PACKAGE / "audit/caro_python_attempt_outcomes.pdf")
    args = parser.parse_args()

    with args.input.open(newline="", encoding="utf-8") as handle:
        rows = [row for row in csv.DictReader(handle) if row["method"] == "All"]
    if len(rows) != 5:
        raise ValueError(f"Expected five aggregate strength bands, found {len(rows)}")
    labels = [row["strength_band"] for row in rows]
    if len(set(labels)) != 5:
        raise ValueError("Strength-band labels are duplicated")
    totals = [int(row["total_attempts"]) for row in rows]
    if sum(totals) != 3000 or any(total != 600 for total in totals):
        raise ValueError(f"Unexpected strength-band coverage: {totals}")
    if any(int(row["RE"]) for row in rows):
        raise ValueError("RE is nonzero; update this figure's segment specification")
    for row, total in zip(rows, totals, strict=True):
        if sum(int(row[key]) for key, _, _ in SEGMENTS) != total:
            raise ValueError(f"Outcome categories do not partition {row['strength_band']}")

    plt.rcParams.update({
        "font.family": "DejaVu Sans", "font.size": 10,
        "axes.spines.top": False, "axes.spines.right": False,
        "pdf.fonttype": 42,
    })
    fig, ax = plt.subplots(figsize=(8.4, 4.6))
    fig.patch.set_facecolor("white")
    x = list(range(len(rows)))
    bottom = [0.0] * len(rows)
    for key, name, color in SEGMENTS:
        heights = [int(row[key]) / total for row, total in zip(rows, totals, strict=True)]
        bars = ax.bar(x, heights, width=0.72, bottom=bottom, color=color,
                      edgecolor="white", linewidth=0.55, label=name)
        for i, (bar, height) in enumerate(zip(bars, heights, strict=True)):
            if height >= 0.07:
                ax.text(bar.get_x() + bar.get_width() / 2, bottom[i] + height / 2,
                        f"{height:.0%}", ha="center", va="center", fontsize=9,
                        color="white" if key in {"BE_docker_build_or_configuration", "BE_generation_incomplete"} else "#172029")
        bottom = [base + height for base, height in zip(bottom, heights, strict=True)]

    ax.set_xticks(x, labels)
    ax.set_xlabel("Watermark strength band")
    ax.set_ylabel("Share of attempted positive strengths")
    ax.yaxis.set_major_formatter(PercentFormatter(1.0))
    ax.set_ylim(0, 1.03)
    ax.grid(axis="y", color="#D9DEE2", linewidth=0.6, alpha=0.75)
    ax.set_axisbelow(True)
    ax.set_title("Caro/Python generation and validation outcomes", loc="left", pad=12, weight="bold")
    ax.legend(loc="upper center", bbox_to_anchor=(0.5, -0.19), ncol=3,
              frameon=False, fontsize=9, columnspacing=1.2, handlelength=1.6)
    fig.tight_layout()
    args.output.parent.mkdir(parents=True, exist_ok=True)
    fig.savefig(args.output, bbox_inches="tight", metadata={"CreationDate": None, "ModDate": None})
    plt.close(fig)
    print(f"Wrote {args.output} from {sum(totals)} attempted positive strengths")


if __name__ == "__main__":
    main()
