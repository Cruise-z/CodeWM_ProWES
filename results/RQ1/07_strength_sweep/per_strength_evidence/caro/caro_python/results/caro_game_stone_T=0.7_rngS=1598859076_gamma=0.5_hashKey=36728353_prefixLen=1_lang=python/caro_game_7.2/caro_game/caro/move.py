"""Move record for the Caro game.

This module defines the Move data structure that captures a single move
consisting of coordinates and the player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A move is characterized by the row and column of the board cell
    where a player placed their piece, along with the player who made
    that move.

    This class is immutable (frozen) to guarantee that historical move
    data remains unchanged once captured.
    """

    row: int
    """Row index (0-based) on the board where the move was played."""

    col: int
    """Column index (0-based) on the board where the move was played."""

    player: Player
    """Player who made the move (either X or O)."""