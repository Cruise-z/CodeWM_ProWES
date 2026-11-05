"""Immutable move records for tracking game history.

Each Move represents a single placement made by a player during gameplay.
The data isimmutable, ensuring that history entries cannot be altered
once created.
"""

from typing import Tuple
from .types import Player


class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates where a stone was placed and
    the	player who made the	move.
    """

    def __init__(self, row: int, col: int, player: Player):
        self.row = row
        self.col = col
        self.player = player

    def __eq__(self, other) -> bool:
        """Check for equality based on all attributes."""
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )

    def __repr__(self) -> str:
        """Return a string representation for debugging."""
        return f"Move({self.row}, {self.col}, {self.player})"

    def __hash__(self) -> int:
        """Enable use as dictionary keys or in sets."""
        return hash((self.row, self.col, self.player))