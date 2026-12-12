#!/usr/bin/env python3
"""Draw the TSE four-panel RQ1 radar figure from the latest artifact tables."""

from __future__ import annotations

import argparse
import csv
import math
import os
import tempfile
from pathlib import Path

os.environ.setdefault("MPLCONFIGDIR", str(Path(tempfile.gettempdir()) / "codewm_radar_mpl"))
import matplotlib

matplotlib.use("Agg")
import matplotlib.pyplot as plt
import numpy as np
from matplotlib import font_manager


SCRIPT_DIR = Path(__file__).resolve().parent
ROOT = SCRIPT_DIR / "CodeWM_ProWES" if (SCRIPT_DIR / "CodeWM_ProWES").is_dir() else SCRIPT_DIR.parent
TABLE_VI = ROOT / "paper_reproduction/tables/RQ1/small_java/table_vi_with_rdsc.csv"
AUROC_TABLE = ROOT / "paper_reproduction/tables/RQ1/detectability/method_summary.csv"
DEFAULT_OUTPUT = (SCRIPT_DIR / "radar_1x4.pdf" if SCRIPT_DIR != ROOT / "paper_reproduction"
                  else ROOT / "paper_reproduction/figures/RQ1/radar.pdf")
METHODS = ("WLLM", "EWD", "SWEET", "STONE", "CodeIP", "Waterfall")
METRICS = ("S_delta", "EEI_span", "EAR", "RDSC", "AUROC")  # Counterclockwise.
LABELS = {
    "S_delta": r"$\overline{S_{\delta}}$",
    "EEI_span": r"$\overline{EEI}_{Span}$",
    "EAR": r"$\overline{EAR}$",
    "RDSC": r"$\overline{RDSC}$",
    "AUROC": r"$\overline{AUROC}$",
}
GROUPS = (
    (("WLLM", "SWEET"), "WLLM vs SWEET"),
    (("EWD", "STONE"), "EWD vs STONE"),
    (("CodeIP",), "CodeIP"),
    (("Waterfall",), "Waterfall"),
)
COLORS = {
    "WLLM": "#1f77b4", "SWEET": "#ff7f0e",
    "EWD": "#1f77b4", "STONE": "#ff7f0e",
    "CodeIP": "#1f77b4", "Waterfall": "#1f77b4",
}

# Linear normalization bounds used for this figure.
BOUNDS = {
    "S_delta": (0.0, 30.0),
    "EEI_span": (0.0, 10.0),
    "EAR": (0.0, 30.0),
    "RDSC": (0.0, 1500.0),
    "AUROC": (50.0, 100.0),
}


def read_csv(path: Path) -> list[dict[str, str]]:
    with path.open(newline="", encoding="utf-8-sig") as stream:
        return list(csv.DictReader(stream))


def load_artifact_data() -> dict[str, dict[str, float]]:
    """Join the 14-project Table VI data to four-project repository AUROC."""
    rows: dict[str, dict[str, float]] = {}
    for row in read_csv(TABLE_VI):
        method = row["method"].lower()
        if method in rows:
            raise ValueError(f"Duplicate Table VI method: {method}")
        lower, upper = float(row["EEI_lower"]), float(row["EEI_upper"])
        if upper < lower:
            raise ValueError(f"Invalid EEI interval for {method}")
        rows[method] = {
            "S_delta": float(row["S_delta_pct"]),
            "EEI_span": upper - lower,
            "EAR": float(row["EAR_pct"]),
            "RDSC": float(row["RDSC_stable_q25_pct"]) if row["RDSC_stable_q25_pct"] else math.nan,
            "AUROC": math.nan,
        }

    scored = set()
    for row in read_csv(AUROC_TABLE):
        if row["aggregation"] != "repository_mean":
            continue
        method = row["method"].lower()
        if method not in rows or method in scored:
            raise ValueError(f"Unexpected or duplicate AUROC method: {method}")
        rows[method]["AUROC"] = 100.0 * float(row["auroc"])
        scored.add(method)

    expected = {method.lower() for method in METHODS}
    if set(rows) != expected or scored != expected - {"codeip"}:
        raise ValueError(f"Unexpected methods: Table VI={set(rows)}; AUROC={scored}")
    for method, row in rows.items():
        for metric, value in row.items():
            if method == "codeip" and metric in {"RDSC", "AUROC"}:
                continue
            if not math.isfinite(value):
                raise ValueError(f"Missing or nonfinite {method} {metric}")
    return {method: rows[method.lower()] for method in METHODS}


REQUIRED_LATIN = {char for title in (text for _, text in GROUPS)
                  for char in title if char.isascii() and char.isalpha()}
REQUIRED_LATIN |= set("EEISpanEARRDSCAUROC")


def checked_font(path: Path, temporary: Path) -> tuple[Path, str]:
    """Check both the font family and the outlines needed by this figure."""
    from fontTools.ttLib import TTCollection, TTFont

    if path.suffix.lower() == ".ttc":
        collection = TTCollection(path)
        choices = [font for font in collection.fonts if
                   "TimesNewRoman" in (font["name"].getDebugName(1) or "").replace(" ", "")
                   and font["OS/2"].usWeightClass >= 600]
        if not choices:
            raise RuntimeError(f"No Times New Roman Bold face in {path}")
        path = temporary / "times_new_roman_bold.ttf"
        choices[0].save(path)

    font = TTFont(path)
    family = font["name"].getDebugName(1) or ""
    if "TimesNewRoman" not in family.replace(" ", ""):
        raise RuntimeError(f"Selected font is not Times New Roman: {family}")
    if font["OS/2"].usWeightClass < 600:
        raise RuntimeError(f"Selected font is not Times New Roman Bold: {path}")
    cmap = font.getBestCmap() or {}
    missing = set()
    for char in REQUIRED_LATIN:
        glyph = cmap.get(ord(char))
        if glyph is None or ("glyf" in font and font["glyf"][glyph].numberOfContours == 0):
            missing.add(char)
    if missing:
        raise RuntimeError(f"Times New Roman font lacks glyph outlines: {''.join(sorted(missing))}")
    return path, "Times New Roman"


def configure_font(font_file: Path | None, preview_tinos: bool, temporary: Path) -> None:
    """Use actual Times New Roman, except when a Tinos preview is explicit."""
    if font_file is not None:
        path, family = checked_font(font_file, temporary)
        font_manager.fontManager.addfont(str(path))
    elif (user_font := Path.home() / ".local/share/fonts/CodeWM/Timesbd.TTF").is_file():
        path, family = checked_font(user_font, temporary)
        font_manager.fontManager.addfont(str(path))
    else:
        try:
            path = Path(font_manager.findfont(
                font_manager.FontProperties(family="Times New Roman", weight="bold"),
                fallback_to_default=False,
            ))
            path, family = checked_font(path, temporary)
        except (ValueError, RuntimeError) as exc:
            if not preview_tinos:
                raise RuntimeError(
                    "A complete Times New Roman Bold TTF/TTC is required. "
                    "Supply --font-file PATH, or use --preview-tinos for a labeled preview."
                ) from exc
            family = "Tinos"
            path = Path(font_manager.findfont(
                font_manager.FontProperties(family=family, weight="bold"),
                fallback_to_default=False,
            ))

    plt.rcParams.update({
        "font.family": family,
        "font.weight": "bold",
        "mathtext.fontset": "custom",
        "mathtext.rm": f"{family}:weight=bold",
        "mathtext.it": f"{family}:weight=bold",
        "mathtext.bf": f"{family}:weight=bold",
        "mathtext.bfit": f"{family}:weight=bold",
        "mathtext.cal": f"{family}:weight=bold",
        "mathtext.sf": f"{family}:weight=bold",
        "mathtext.tt": f"{family}:weight=bold",
        "mathtext.fallback": "stix",
        "pdf.fonttype": 42,
    })


def normalized(metric: str, value: float) -> float:
    if not math.isfinite(value):
        return math.nan
    lower, upper = BOUNDS[metric]
    if not lower <= value <= upper:
        raise ValueError(f"{metric}={value} is outside [{lower}, {upper}]")
    return (value - lower) / (upper - lower)


def write_plot_data(data: dict[str, dict[str, float]], output: Path) -> None:
    """Export the exact plotted values for checks that need no local font."""
    output.parent.mkdir(parents=True, exist_ok=True)
    fields = ["method", *(f"{metric}_raw" for metric in METRICS),
              *(f"{metric}_normalized" for metric in METRICS)]
    with output.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=fields, lineterminator="\n")
        writer.writeheader()
        for method in METHODS:
            row: dict[str, str] = {"method": method}
            for metric in METRICS:
                value = data[method][metric]
                row[f"{metric}_raw"] = f"{value:.9f}" if math.isfinite(value) else ""
                fraction = normalized(metric, value)
                row[f"{metric}_normalized"] = (f"{fraction:.12f}"
                                                  if math.isfinite(fraction) else "")
            writer.writerow(row)


def plot_panel(ax, data: dict[str, dict[str, float]], methods: tuple[str, ...]) -> None:
    angles = np.linspace(0, 2 * np.pi, len(METRICS), endpoint=False)
    closed_angles = np.r_[angles, angles[0]]
    ax.set_theta_offset(np.pi / 2)
    ax.set_theta_direction(1)
    ax.set_xticks(angles)
    ax.set_xticklabels([LABELS[metric] for metric in METRICS],
                       fontsize=12, fontweight="bold")
    ax.tick_params(axis="x", pad=16)
    for label in ax.get_xticklabels():
        label.set_clip_on(False)

    ax.set_ylim(0, 1)
    ax.set_yticks((0.25, 0.50, 0.75, 1.00))
    ax.set_yticklabels(())
    ax.grid(color="#b0b0b0", linewidth=0.8)
    ax.spines["polar"].set_edgecolor("black")
    ax.spines["polar"].set_linewidth(1.0)

    for method in methods:
        radial = np.array([normalized(metric, data[method][metric])
                           for metric in METRICS], dtype=float)
        closed = np.ma.masked_invalid(np.r_[radial, radial[0]])
        ax.plot(closed_angles, closed, color=COLORS[method],
                linewidth=2.0, label=method)
        ax.fill(closed_angles, closed, color=COLORS[method], alpha=0.12)

    ax.legend(loc="upper right", bbox_to_anchor=(1.15, 1.11),
              frameon=False, prop={"weight": "bold", "size": 12},
              handlelength=2.0)


def draw(data: dict[str, dict[str, float]], output: Path) -> None:
    fig = plt.figure(figsize=(20.0, 5.8))
    grid = fig.add_gridspec(1, 5, width_ratios=[1, 1, 1, 1, 0], wspace=0.35)
    axes = [fig.add_subplot(grid[0, index], polar=True) for index in range(4)]
    fig.subplots_adjust(left=0.05, right=1.0, top=0.83, bottom=0.23)
    for ax, (methods, title) in zip(axes, GROUPS):
        plot_panel(ax, data, methods)
        box = ax.get_position()
        fig.text(box.x0 + box.width / 2, 0.940, title,
                 ha="center", va="center", fontsize=16, fontweight="bold")
    fig.savefig(output, format="pdf", bbox_inches="tight", pad_inches=0.16)
    plt.close(fig)


def print_notes(data: dict[str, dict[str, float]]) -> None:
    print("Artifact values: S_delta %, EEI span, EAR %, RDSC %, AUROC %")
    for method in METHODS:
        print(method, *(f"{data[method][metric]:.3f}"
                        if math.isfinite(data[method][metric]) else "NA"
                        for metric in METRICS))
    print("\nManuscript figure notes:")
    print("Each metric is linearly mapped to [0,1] with (x-L)/(U-L).")
    print("Bounds: S_delta [0,30]%; EEI_span [0,10]; EAR [0,30]%; "
          "RDSC [0,1500]%; AUROC [50,100]%.")
    print("RDSC uses the method-q25 denominator-stability estimate from Table VI.")
    print("EEI_span = EEI_upper - EEI_lower. CodeIP has no continuous-score RDSC/AUROC.")
    print("The first four axes use the 14-project small-Java cohort; "
          "AUROC uses the independent four-project repository-mean detection cohort.")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--output", type=Path, default=DEFAULT_OUTPUT)
    parser.add_argument("--data-output", type=Path,
                        help="Write the raw and normalized plot values as CSV")
    parser.add_argument("--data-only", action="store_true",
                        help="Check and export the plot values without requiring a font")
    parser.add_argument("--font-file", type=Path,
                        help="Complete Times New Roman Bold TTF or TTC file")
    parser.add_argument("--preview-tinos", action="store_true",
                        help="Allow an explicitly labeled Tinos preview")
    args = parser.parse_args()
    data = load_artifact_data()
    if args.data_only and args.data_output is None:
        parser.error("--data-only requires --data-output")
    if args.data_output is not None:
        write_plot_data(data, args.data_output)
        print(f"Saved {args.data_output}")
    if args.data_only:
        print_notes(data)
        return
    args.output.parent.mkdir(parents=True, exist_ok=True)
    with tempfile.TemporaryDirectory(prefix="radar_font_") as temporary:
        configure_font(args.font_file, args.preview_tinos, Path(temporary))
        draw(data, args.output)
    print_notes(data)
    print(f"\nSaved {args.output}")


if __name__ == "__main__":
    main()
