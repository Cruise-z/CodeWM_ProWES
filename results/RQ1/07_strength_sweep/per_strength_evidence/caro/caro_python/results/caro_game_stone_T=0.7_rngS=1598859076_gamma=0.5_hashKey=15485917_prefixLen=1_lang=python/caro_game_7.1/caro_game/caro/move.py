"""Immutable move record for tracking game moves in the Caro game.

This module defines the Move data structure used to capture the essential
information of each move made during gameplay, including the coordinates
and player who made the move.
"""

from typing import Final
from dataclasses import dataclass

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    Each instance represents a complete action taken during gameplay,
    capturing which player played at which position on the board.
    """

    row: Final[int]
    """The row index where the move was placed (0-based)."""

    col: Final[int]
    """The column index where the move was placed (0-based)."""

    player: Final[Player]
    """The player who made the move (Player.X or Player.O)."""