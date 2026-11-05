"""Move record for the Caro game.

This module defines an immutable data class to record each move made in the
game, capturing row, column, and the player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A move is characterized by the row and column where a player placing
    their piece, along with the player who placed it.
    """

    row: int
    """Row index (0-based) where the move was played."""

    col: int
    """Column index (0-based) where the move was played."""

    player: Player
    """Player who executed this move."""