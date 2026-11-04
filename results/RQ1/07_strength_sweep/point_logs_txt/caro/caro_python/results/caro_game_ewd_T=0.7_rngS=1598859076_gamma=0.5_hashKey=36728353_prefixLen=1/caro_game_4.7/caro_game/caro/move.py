"""Immutable record class for tracking game moves.

This module defines the Move data class which records each move made in a
Caro game. Each move captures the row, column, and player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in a Caro game.

    A move is characterized by the player who made it and the position (row, col)
    where the player placed their piece. This class is designed to be immutable
    so that historical move sequences cannot be accidentally modified.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate the move parameters after instantiation.

        This ensures the row and column values are non-negative integers.
        """
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Row coordinate must be a non-negative integer.")
        
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Column coordinate must be a non-negative integer.")
        
        if not isinstance(self.player, Player):
            raise ValueError("Player must be an instance of the Player enumeration.")

    def __repr__(self) -> str:
        """Return a detailed string representation for debugging."""
        return f"Move(row={self.row!r}, col={self.col!r}, player={self.player!r})"

    def __str__(self) -> str:
        """Return a concise string representation."""
        return f"[{self.row},{self.col}]({self.player.value})"