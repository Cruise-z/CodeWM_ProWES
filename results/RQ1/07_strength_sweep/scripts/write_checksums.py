#!/usr/bin/env python3
"""Rebuild the SHA-256 ledger for this RQ1 applicability package."""

from __future__ import annotations

import hashlib
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
LEDGER = ROOT / "SHA256SUMS"


def digest(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(4 * 1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def main() -> None:
    paths = sorted(
        path for path in ROOT.rglob("*")
        if path.is_file() and path != LEDGER
        and "__pycache__" not in path.parts and path.suffix != ".pyc"
    )
    lines = [f"{digest(path)}  ./{path.relative_to(ROOT).as_posix()}" for path in paths]
    temp = LEDGER.with_suffix(".tmp")
    temp.write_text("\n".join(lines) + "\n", encoding="utf-8")
    temp.replace(LEDGER)
    print(f"Wrote {len(lines)} checksums to {LEDGER}")


if __name__ == "__main__":
    main()
