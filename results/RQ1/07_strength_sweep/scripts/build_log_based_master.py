#!/usr/bin/env python3
"""Build the final point table from selected-log labels and exclusion keys.

Selected point logs determine their four-class outcome. The separate key list
marks 73 observations outside the formal denominator.
"""

from __future__ import annotations

import argparse
import csv
import hashlib
from collections import Counter
from pathlib import Path


PACKAGE = Path(__file__).resolve().parents[1]
KEY = ("watermark_method", "project", "language", "seed_group", "method_config", "strength")
OUTCOMES = {"Pass", "BE", "TE", "RE"}
EXCLUSION_SOURCES = {"excluded_by_batch_summary", "no_batch_summary"}


def read_table(path: Path) -> tuple[list[str], list[dict[str, str]]]:
    with path.open(newline="", encoding="utf-8") as stream:
        reader = csv.DictReader(stream)
        return list(reader.fieldnames or []), list(reader)


def key(row: dict[str, str]) -> tuple[str, ...]:
    return tuple(row[column] for column in KEY)


def digest(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--direct-table", type=Path, default=PACKAGE / "audit/direct_log_points.csv",
                        help="CSV with directly parsed categories from selected logs")
    parser.add_argument("--excluded-keys", type=Path,
                        default=PACKAGE / "audit/excluded_point_keys.csv")
    parser.add_argument("--output", type=Path, default=PACKAGE / "data/watermark_points.csv")
    args = parser.parse_args()

    columns, direct = read_table(args.direct_table)
    exclusion_columns, exclusion_rows = read_table(args.excluded_keys)
    if exclusion_columns != [*KEY, "classification_source"]:
        raise ValueError("Exclusion key schema differs")
    direct_keys = [key(row) for row in direct]
    if len(direct_keys) != len(set(direct_keys)):
        raise ValueError("Duplicate direct-log point key")
    exclusions = {
        key(row): row["classification_source"] for row in exclusion_rows
    }
    if len(exclusions) != len(exclusion_rows) or len(exclusions) != 73:
        raise ValueError("Exclusion keys are duplicated or incomplete")
    if not set(exclusions) <= set(direct_keys):
        raise ValueError("Some excluded points have no selected direct log")
    if any(source not in EXCLUSION_SOURCES for source in exclusions.values()):
        raise ValueError("Unexpected exclusion source")

    for row in direct:
        if row["log_category"] not in OUTCOMES:
            raise ValueError(f"Invalid direct log category: {key(row)}")
        if row["category"] != row["log_category"]:
            raise ValueError(f"Direct input has an adjusted category: {key(row)}")
        if row["embedded"] != "yes":
            raise ValueError(f"Direct input has non-embedded point: {key(row)}")
        if key(row) in exclusions:
            row["category"] = "Excluded"
            row["classification_source"] = exclusions[key(row)]
        else:
            row["category"] = row["log_category"]
            row["classification_source"] = "direct_log"

    args.output.parent.mkdir(parents=True, exist_ok=True)
    temporary = args.output.with_suffix(".csv.tmp")
    with temporary.open("w", newline="", encoding="utf-8") as stream:
        writer = csv.DictWriter(stream, fieldnames=columns)
        writer.writeheader()
        writer.writerows(direct)
    temporary.replace(args.output)

    counts = Counter(row["category"] for row in direct)
    sources = Counter(row["classification_source"] for row in direct)
    print(f"Wrote {len(direct)} point rows to {args.output}")
    print(f"Categories: {dict(sorted(counts.items()))}")
    print(f"Sources: {dict(sorted(sources.items()))}")
    print(f"SHA-256: {digest(args.output)}")


if __name__ == "__main__":
    main()
