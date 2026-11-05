"""Immutable move representation for the Caro game.

This module defines the Move data structure used to track moves made
during gameplay. Each move records the coordinates where a stone was placed
and which player placed it.
"""

from typing import Tuple
from .types import Player


class Move:
    """Represents a single move made during gameplay.

    A move is defined by the coordinates (row, col) where a stone was placed
    and the Player who made the move.

    This is an immutable record class.
    """

    def __init__(self, row: int, col: int, player: Player):
        """Initialize a new Move instance.

        Args:
            row: The row coordinate where the stone was placed (0-indexed).
            col: The column coordinate where the stone was placed (0-indexed).
            player: The Player who made the move (Player.X or Player.O).
        """
        self.row: int = row
        self.col: int = col
        self.player: Player = player

    def __eq__(self, other: object) -> bool:
        """Check equality with another object."""
        if not isinstance(other, Move):
            return NotImplemented
        return (
            self.row == other.row and
            self.col == other.col and
            self.player == other.player
        )

    def __repr__(self) -> str:
        """Return a string representation of the Move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __hash__(self) -> int:
        """Return a hash value for the Move."""
        return hash((self.row, self.col, self.player))