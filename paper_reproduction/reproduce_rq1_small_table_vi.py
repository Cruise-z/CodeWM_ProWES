#!/usr/bin/env python3
"""Combine small-Java Table VI applicability with separately named RDSC estimators.

The non-detection columns come from `reproduce_rq1_small_java.py`; original
RDSC comes from `09_small_java_strength_sweep/scripts/recompute_rdsc.py`, and
the baseline-scale and strict |s0|-floor q25 sensitivity results come from
that package's `scripts/recompute_rdsc_stability.py`. The AUROC cohort has
separate four-project tables under `tables/RQ1/detectability/`, so AUROC is
left empty in this 14-project table. The sensitivity columns retain their
own names and do not replace the original Table VI definition.
"""

from __future__ import annotations

import argparse
import csv
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
NON_DETECTION = ROOT / "paper_reproduction/tables/RQ1/small_java/table_vi_non_detection.csv"
ORIGINAL = ROOT / "results/RQ1/09_small_java_strength_sweep/derived/rdsc_by_method.csv"
STABLE = ROOT / "results/RQ1/09_small_java_strength_sweep/derived/rdsc_stable_q25_by_method.csv"
STRICT = ROOT / "results/RQ1/09_small_java_strength_sweep/derived/rdsc_abs_s0_floor_q25_by_method.csv"
DEFAULT_OUTPUT = ROOT / "paper_reproduction/tables/RQ1/small_java/table_vi_with_rdsc.csv"
METHODS = ("wllm", "ewd", "sweet", "stone", "codeip", "waterfall")
FIELDS = ("method", "S_delta_pct", "WIPR_pct", "EEI_lower", "EEI_upper", "EAR_pct",
          "RDSC_original_ratio", "RDSC_original_pct", "RDSC_stable_q25_ratio",
          "RDSC_stable_q25_pct", "RDSC_stable_q25_ci_low_pct",
          "RDSC_stable_q25_ci_high_pct", "RDSC_abs_s0_floor_q25_ratio",
          "RDSC_abs_s0_floor_q25_pct", "RDSC_abs_s0_floor_q25_ci_low_pct",
          "RDSC_abs_s0_floor_q25_ci_high_pct", "RDSC_paired_batches", "RDSC_paired_points",
          "AUROC_pct")


def keyed(path: Path) -> dict[str, dict[str, str]]:
    with path.open(newline="", encoding="utf-8") as stream:
        rows = list(csv.DictReader(stream))
    values = {row["method"]: row for row in rows}
    if len(values) != len(rows):
        raise ValueError(f"Duplicate method in {path}")
    return values


def fmt(value: str, multiplier: float = 1.0) -> str:
    return f"{float(value) * multiplier:.6f}"


def compute(non_detection: Path, original: Path, stable: Path,
            strict: Path) -> list[dict[str, str]]:
    base, raw, q25, floor = keyed(non_detection), keyed(original), keyed(stable), keyed(strict)
    if (set(base) != set(METHODS) or set(raw) != set(METHODS) - {"codeip"}
            or set(q25) != set(raw) or set(floor) != set(raw)):
        raise ValueError("Missing or extra Table VI method")
    output = []
    for method in METHODS:
        row = base[method]
        record: dict[str, str] = {field: row[field] for field in
                                  ("method", "S_delta_pct", "WIPR_pct", "EEI_lower",
                                   "EEI_upper", "EAR_pct")}
        record.update({field: "" for field in FIELDS if field not in record})
        if method != "codeip":
            if q25[method]["variant"] != "a0_floor_q25" or q25[method]["baseline_quantile"] != "0.25":
                raise ValueError(f"Unexpected stable RDSC specification for {method}")
            if (floor[method]["variant"] != "abs_s0_floor_q25"
                    or floor[method]["baseline_quantile"] != "0.25"):
                raise ValueError(f"Unexpected strict-floor RDSC specification for {method}")
            if (int(raw[method]["scored_batches"]) != int(q25[method]["paired_batches"])
                    or int(raw[method]["paired_score_points"]) != int(q25[method]["paired_points"])
                    or int(raw[method]["scored_batches"]) != int(floor[method]["paired_batches"])
                    or int(raw[method]["paired_score_points"]) != int(floor[method]["paired_points"])):
                raise ValueError(f"RDSC cohorts differ for {method}")
            original_ratio = raw[method]["RDSC_project_macro"]
            stable_ratio = q25[method]["RDSC_project_macro"]
            strict_ratio = floor[method]["RDSC_project_macro"]
            record.update({
                "RDSC_original_ratio": fmt(original_ratio),
                "RDSC_original_pct": fmt(original_ratio, 100),
                "RDSC_stable_q25_ratio": fmt(stable_ratio),
                "RDSC_stable_q25_pct": fmt(stable_ratio, 100),
                "RDSC_stable_q25_ci_low_pct": fmt(q25[method]["RDSC_project_macro_CI_low"], 100),
                "RDSC_stable_q25_ci_high_pct": fmt(q25[method]["RDSC_project_macro_CI_high"], 100),
                "RDSC_abs_s0_floor_q25_ratio": fmt(strict_ratio),
                "RDSC_abs_s0_floor_q25_pct": fmt(strict_ratio, 100),
                "RDSC_abs_s0_floor_q25_ci_low_pct": fmt(floor[method]["RDSC_project_macro_CI_low"], 100),
                "RDSC_abs_s0_floor_q25_ci_high_pct": fmt(floor[method]["RDSC_project_macro_CI_high"], 100),
                "RDSC_paired_batches": raw[method]["scored_batches"],
                "RDSC_paired_points": raw[method]["paired_score_points"],
            })
        output.append(record)
    return output


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--non-detection", type=Path, default=NON_DETECTION)
    parser.add_argument("--original", type=Path, default=ORIGINAL)
    parser.add_argument("--stable", type=Path, default=STABLE)
    parser.add_argument("--strict", type=Path, default=STRICT)
    parser.add_argument("--output", type=Path, default=DEFAULT_OUTPUT)
    args = parser.parse_args()
    rows = compute(args.non_detection, args.original, args.stable, args.strict)
    args.output.parent.mkdir(parents=True, exist_ok=True)
    with args.output.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=FIELDS, lineterminator="\n")
        writer.writeheader()
        writer.writerows(rows)
    print(f"Combined Table VI inputs for {len(rows)} methods; AUROC reported separately")


if __name__ == "__main__":
    main()
