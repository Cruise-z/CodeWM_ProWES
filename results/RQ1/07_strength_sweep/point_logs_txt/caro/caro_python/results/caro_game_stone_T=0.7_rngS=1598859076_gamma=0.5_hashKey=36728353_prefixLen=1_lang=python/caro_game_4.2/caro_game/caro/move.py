"""Immutable record for tracking game moves."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the row and column where a player placed their stone,
    along with the player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate the move parameters.

        Ensures the row and column are non-negative integers.
        """
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Row must be a non-negative integer")
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Column must be a non-negative integer")
        if not isinstance(self.player, Player):
            raise ValueError("Player must be a valid Player enum value")

    def __eq__(self, other: Any) -> bool:
        """Check equality between moves.

        Two moves are equal if they have the same row, column, and player.
        """
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )

    def __repr__(self) -> str:
        """Return a string representation of the move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player.name})"