#!/usr/bin/env python3
"""Recompute RQ2 Table VIII from released per-sample rule and MBXP records."""

from __future__ import annotations

import argparse
import csv
import json
from collections import defaultdict
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
METHODS = ("SrcMarker", "CodeMark")
CHANNELS = ("id", "expr", "block", "all")
DATASETS = ("github_c_funcs", "github_java_funcs", "csn_js", "csn_java")


def records(path: Path):
    with path.open(encoding="utf-8") as stream:
        for line in stream:
            if line.strip():
                yield json.loads(line)


def rule_counts(root: Path) -> dict[tuple[str, str], dict[str, int]]:
    base = root / "results/RQ2/03_rule_attacks/evaluated"
    counts = defaultdict(lambda: defaultdict(int))
    for method in METHODS:
        for channel in CHANNELS:
            for dataset in DATASETS:
                path = base / f"{method.lower()}_{dataset}_{channel}.jsonl"
                for row in records(path):
                    if row.get("attack_meta", {}).get("status") != "valid_attack":
                        continue
                    target, clean, attacked = (
                        row.get("watermark"), row.get("extract"), row.get("obfus_extract")
                    )
                    if not all(isinstance(bits, list) and len(bits) == 4
                               for bits in (target, clean, attacked)):
                        continue
                    cell = counts[(method, channel)]
                    cell["n"] += 1
                    cell["clean_bits"] += sum(left == right for left, right in zip(target, clean))
                    cell["attack_bits"] += sum(left == right for left, right in zip(target, attacked))
                    cell["clean_messages"] += clean == target
                    cell["attack_messages"] += attacked == target
    if len(counts) != len(METHODS) * len(CHANNELS) or any(not cell["n"] for cell in counts.values()):
        raise ValueError("incomplete paired rule-attack matrix")
    for method in METHODS:
        reference = counts[(method, "all")]
        for channel in CHANNELS:
            cell = counts[(method, channel)]
            if any(cell[field] != reference[field] for field in ("n", "clean_bits", "clean_messages")):
                raise ValueError(f"clean paired cohort differs across {method} channels")
    return counts


def epr_counts(root: Path) -> dict[str, dict[str, int]]:
    base = root / "results/RQ2/04_mbxp_validation"
    counts = defaultdict(lambda: defaultdict(int))
    for channel in CHANNELS:
        for dataset in ("mbcpp", "mbjp", "mbjsp"):
            for row in records(base / f"{dataset}_rule_{channel}.jsonl"):
                if row.get("changed") and row.get("syntax_valid"):
                    counts[channel]["valid"] += 1
                    counts[channel]["pass"] += bool(row.get("post_pass"))
        if not counts[channel]["valid"]:
            raise ValueError(f"no valid MBXP rows for {channel}")
    return counts


def row_for(channel: str, rule: dict, epr: dict) -> dict:
    output = {"channel": "Clean" if channel == "clean" else channel.capitalize()}
    if channel == "clean":
        output.update(epr_valid="", epr_pass="", epr="")
    else:
        cell = epr[channel]
        output.update(epr_valid=cell["valid"], epr_pass=cell["pass"],
                      epr=cell["pass"] / cell["valid"])
    for method in METHODS:
        prefix = method.lower()
        cell = rule[(method, "all" if channel == "clean" else channel)]
        n = cell["n"]
        output[f"{prefix}_n_paired"] = n
        output[f"{prefix}_bar"] = (
            cell["clean_bits"] if channel == "clean" else cell["attack_bits"]
        ) / (4 * n)
        output[f"{prefix}_delta_bar"] = (
            "" if channel == "clean" else
            (cell["clean_bits"] - cell["attack_bits"]) / (4 * n)
        )
        output[f"{prefix}_mar"] = (
            cell["clean_messages"] if channel == "clean" else cell["attack_messages"]
        ) / n
    return output


def latex(rows: list[dict]) -> str:
    lines = [
        r"\begin{table*}[t]",
        r"\centering",
        r"\small",
        r"\begin{tabular}{lrrrrrrr}",
        r"\toprule",
        r"Channel & EPR & \multicolumn{3}{c}{SrcMarker} & \multicolumn{3}{c}{CodeMark} \\",
        r" & & BAR & $\Delta$BAR & MAR & BAR & $\Delta$BAR & MAR \\",
        r"\midrule",
    ]
    for row in rows:
        values = [row["channel"]]
        for key in ("epr", "srcmarker_bar", "srcmarker_delta_bar", "srcmarker_mar",
                    "codemark_bar", "codemark_delta_bar", "codemark_mar"):
            value = row[key]
            values.append("--" if value == "" else f"{100 * value:.2f}\\%")
        lines.append(" & ".join(values) + r" \\")
    lines += [
        r"\bottomrule",
        r"\end{tabular}",
        r"\caption{Channel-wise robustness and execution preservation under rule-based transformations.}",
        r"\label{tab:rq2-rule-weighted}",
        r"\end{table*}",
        "",
    ]
    return "\n".join(lines)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--artifact-root", type=Path, default=ROOT)
    parser.add_argument("--output-dir", type=Path)
    args = parser.parse_args()
    root = args.artifact_root.resolve()
    output = args.output_dir or root / "paper_reproduction/tables/RQ2"
    output.mkdir(parents=True, exist_ok=True)
    rule = rule_counts(root)
    epr = epr_counts(root)
    rows = [row_for(channel, rule, epr) for channel in ("clean", *CHANNELS)]
    fields = ("channel", "epr_valid", "epr_pass", "epr", "srcmarker_n_paired",
              "srcmarker_bar", "srcmarker_delta_bar", "srcmarker_mar",
              "codemark_n_paired", "codemark_bar", "codemark_delta_bar", "codemark_mar")
    with (output / "rq2_table_viii.csv").open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=fields)
        writer.writeheader()
        writer.writerows(rows)
    (output / "rq2_table_viii.tex").write_text(latex(rows), encoding="utf-8")
    print(f"wrote {output / 'rq2_table_viii.csv'}")


if __name__ == "__main__":
    main()
