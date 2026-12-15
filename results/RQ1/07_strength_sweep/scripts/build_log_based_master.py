#!/usr/bin/env python3
"""Validate and copy the released direct-log point table into the master table."""

from __future__ import annotations

import argparse
import csv
import hashlib
import json
from collections import Counter
from pathlib import Path

from ai_log_assist import DEFAULT_CONFIG, review_one


PACKAGE = Path(__file__).resolve().parents[1]
KEY = ("watermark_method", "project", "language", "seed_group", "method_config", "strength")
OUTCOMES = {"Pass", "BE", "TE", "RE"}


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
                        help="released CSV with Docker-log-supported point categories")
    parser.add_argument("--output", type=Path, default=PACKAGE / "data/watermark_points.csv")
    parser.add_argument("--ai-review-log", type=Path,
                        help="one verified evaluation.txt to review during this rebuild")
    parser.add_argument("--call-ai", action="store_true",
                        help="explicitly send that one log's bounded evidence to paid GPT-4o")
    parser.add_argument("--ai-output", type=Path,
                        help="new AI review JSON outside the strength-sweep package")
    parser.add_argument("--aiapi-config", type=Path, default=DEFAULT_CONFIG)
    args = parser.parse_args()
    if args.call_ai and (args.ai_review_log is None or args.ai_output is None):
        parser.error("--call-ai requires --ai-review-log and --ai-output")
    if args.ai_output is not None and not args.call_ai:
        parser.error("--ai-output requires --call-ai")

    columns, direct = read_table(args.direct_table)
    direct_keys = [key(row) for row in direct]
    if len(direct_keys) != len(set(direct_keys)):
        raise ValueError("Duplicate direct-log point key")

    for row in direct:
        if row["log_category"] not in OUTCOMES:
            raise ValueError(f"Invalid direct log category: {key(row)}")
        if row["category"] != row["log_category"]:
            raise ValueError(f"Direct input has an adjusted category: {key(row)}")
        if row["embedded"] != "yes":
            raise ValueError(f"Direct input has non-embedded point: {key(row)}")
        if row["classification_source"] != "direct_log":
            raise ValueError(f"Direct input has non-log provenance: {key(row)}")

    # The optional advice is checked against the same direct-log input used by
    # this rebuild. It cannot change a category, and a failed review leaves the
    # master table untouched. Only an explicitly selected point can reach aiAPI.
    if args.ai_review_log is not None:
        review = review_one(args.ai_review_log, output=args.ai_output,
                            call_model=args.call_ai, config=args.aiapi_config,
                            master_path=args.direct_table)
        print("AI log review: " + json.dumps(review, ensure_ascii=False))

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
