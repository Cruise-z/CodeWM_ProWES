#!/usr/bin/env python3
"""Recompute main-text Table V from the released medium-size applicability table.

The source is `results/RQ1/07_strength_sweep/data/watermark_points.csv` via
`scripts/compute_statistics.py`, whose `summary_method_project_language.csv`
is reproduced under `paper_reproduction/tables/RQ1/applicability/`. This
script pools the five project rows within each method and language, dividing
every outcome by the recorded fixed-grid positive-strength denominator.
"""

from __future__ import annotations

import argparse
import csv
from collections import defaultdict
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "paper_reproduction/tables/RQ1/applicability/summary_method_project_language.csv"
DEFAULT_OUTPUT = ROOT / "paper_reproduction/tables/RQ1/applicability"
METHODS = ("wllm", "ewd", "sweet", "stone", "codeip", "waterfall")
LANGUAGES = ("java", "python", "cpp")
METHOD_LABELS = {"wllm": "WLLM", "ewd": "EWD", "sweet": "SWEET",
                 "stone": "STONE", "codeip": "CodeIP", "waterfall": "Waterfall"}
FIELDS = ("language", "method", "projects", "parameter_runs", "grid_points",
          "effective_points", "no_effective_response", "Pass_count", "BE_count",
          "TE_count", "RE_count", "WIPR_pct", "Pass_pct", "BE_pct",
          "TE_pct", "RE_pct", "Err_pct")


def percent(numerator: int, denominator: int) -> str:
    if denominator <= 0:
        raise ValueError("Table V denominator must be positive")
    return f"{100 * numerator / denominator:.6f}"


def compute(source: Path) -> list[dict[str, object]]:
    with source.open(newline="", encoding="utf-8") as stream:
        input_rows = list(csv.DictReader(stream))
    grouped: dict[tuple[str, str], list[dict[str, str]]] = defaultdict(list)
    for row in input_rows:
        key = row["language"], row["watermark_method"]
        if key[0] not in LANGUAGES or key[1] not in METHODS:
            raise ValueError(f"Unexpected Table V method/language: {key}")
        grouped[key].append(row)
    if len(grouped) != len(LANGUAGES) * len(METHODS) or len(input_rows) != 90:
        raise ValueError("Expected six methods × three languages × five projects")
    output = []
    for language in LANGUAGES:
        for method in METHODS:
            rows = grouped[(language, method)]
            if len(rows) != 5 or len({row["project"] for row in rows}) != 5:
                raise ValueError(f"Missing or duplicate project in {language}/{method}")
            count = lambda field: sum(int(row[field]) for row in rows)
            batches = count("parameter_runs")
            grid = count("planned_strength_points")
            effective = count("effective_response_points")
            no_effective = count("NoEffectiveResponse")
            outcomes = {field: count(field) for field in ("Pass", "BE", "TE", "RE")}
            if (grid != 150 * batches or no_effective != grid - effective
                    or effective != sum(outcomes.values()) or count("Excluded") != 0
                    or count("docker_tested") != effective):
                raise ValueError(f"Table V counts do not close for {language}/{method}")
            output.append({
                "language": language, "method": method, "projects": len(rows),
                "parameter_runs": batches, "grid_points": grid,
                "effective_points": effective, "no_effective_response": no_effective,
                "Pass_count": outcomes["Pass"], "BE_count": outcomes["BE"],
                "TE_count": outcomes["TE"], "RE_count": outcomes["RE"],
                "WIPR_pct": percent(no_effective, grid),
                "Pass_pct": percent(outcomes["Pass"], grid),
                "BE_pct": percent(outcomes["BE"], grid),
                "TE_pct": percent(outcomes["TE"], grid),
                "RE_pct": percent(outcomes["RE"], grid),
                "Err_pct": percent(outcomes["BE"] + outcomes["TE"] + outcomes["RE"], grid),
            })
    if sum(int(row["grid_points"]) for row in output) != 45_300:
        raise ValueError("Table V grid total differs from the 302-batch inventory")
    return output


def write_csv(path: Path, rows: list[dict[str, object]]) -> None:
    with path.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=FIELDS, lineterminator="\n")
        writer.writeheader()
        writer.writerows(rows)


def write_tex(path: Path, rows: list[dict[str, object]]) -> None:
    lines = [
        r"\begin{table*}[t]", r"\centering", r"\small",
        r"\caption{Protocol-validation outcomes of medium-size code generation across three languages.}",
        r"\begin{tabular}{llrrrrrr}", r"\toprule",
        r"Language & Method & WIPR & Pass & BE & TE & RE & Err \\",
        r"\midrule",
    ]
    for row in rows:
        cells = [str(row["language"]).capitalize() if row["language"] != "cpp" else "C++",
                 METHOD_LABELS[str(row["method"])]]
        cells += [f"{float(row[field]):.2f}\\%" for field in
                  ("WIPR_pct", "Pass_pct", "BE_pct", "TE_pct", "RE_pct", "Err_pct")]
        lines.append(" & ".join(cells) + r" \\")
        if row["method"] == "waterfall" and row["language"] != "cpp":
            lines.append(r"\midrule")
    lines += [r"\bottomrule", r"\end{tabular}", r"\end{table*}", ""]
    path.write_text("\n".join(lines), encoding="utf-8")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--source", type=Path, default=SOURCE)
    parser.add_argument("--output-dir", type=Path, default=DEFAULT_OUTPUT)
    args = parser.parse_args()
    rows = compute(args.source)
    args.output_dir.mkdir(parents=True, exist_ok=True)
    write_csv(args.output_dir / "table_v.csv", rows)
    write_tex(args.output_dir / "table_v.tex", rows)
    print(f"Recomputed Table V: {len(rows)} method/language rows, 45,300 grid positions")


if __name__ == "__main__":
    main()
