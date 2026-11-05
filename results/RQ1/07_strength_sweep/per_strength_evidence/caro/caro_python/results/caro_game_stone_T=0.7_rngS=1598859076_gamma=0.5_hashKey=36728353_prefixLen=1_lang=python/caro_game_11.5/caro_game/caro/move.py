"""Record class for capturing move history in Caro game.

Each move is recorded as an immutable tuple containing:
- the row coordinate,
- the column coordinate,
- the player whomade themove.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a singlemove inCaro game."""
    row: int
    col: int
    player: Player