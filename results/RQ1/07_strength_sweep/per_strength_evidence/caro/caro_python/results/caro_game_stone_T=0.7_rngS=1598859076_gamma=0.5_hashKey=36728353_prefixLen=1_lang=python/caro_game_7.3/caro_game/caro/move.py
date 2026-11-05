"""Move record for the Caro game.

This module defines the Move data structure that captures a single move
consisting of coordinates and the player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single caro move.

    A move is characterized by the row and column where it was played,
    and the player who executed it.
    """

    row: int
    col: int
    player: Player