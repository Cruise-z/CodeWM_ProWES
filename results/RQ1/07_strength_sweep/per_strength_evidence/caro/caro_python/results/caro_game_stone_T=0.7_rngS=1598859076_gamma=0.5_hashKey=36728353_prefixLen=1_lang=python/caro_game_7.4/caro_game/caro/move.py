"""Move record for the Caro game.

This module defines an immutable data class to record each move made in the game.
Each move captures the position where a player place their piece and who placed it.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A move is characterized by the row and column where a player placed their piece,
    as well as the player who made the move.
    """

    row: int
    """Row index where the move was played."""

    col: int
    """Column index where the move was played."""

    player: Player
    """Player who made the move."""