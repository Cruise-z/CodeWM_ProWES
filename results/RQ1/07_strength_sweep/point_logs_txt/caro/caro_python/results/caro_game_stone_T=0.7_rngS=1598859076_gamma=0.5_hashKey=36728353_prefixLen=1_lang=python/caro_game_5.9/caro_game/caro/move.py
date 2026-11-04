"""Immutable record for tracking game moves.

This module defines the Move data structure which records each action
taken during a Caro game. Each move captures the position where a player
placed their stone along with the player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in a Caro game.

    A move is characterized by the row and column where a player
    placed their stone, along with the player who placed it.
    """

    row: int
    """Row index where the move was made."""

    col: int
    """Column index where the move was made."""

    player: Player
    """Player who made the move."""

    def __post_init__(self) -> None:
        """Validate that row and col are non-negative integers."""
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Row must be a non-negative integer.")
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Column must be a non-negative integer.")
        if not isinstance(self.player, Player):
            raise ValueError("Player must be an instance of Player enumeration.")

    def __repr__(self) -> str:
        """Provide a detailed string representation for debugging."""
        return f"Move(row={self.row}, col={self.col}, player={self.player.name})"

    def __eq__(self, other: Any) -> bool:
        """Check if another move is equal to this one."""
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )