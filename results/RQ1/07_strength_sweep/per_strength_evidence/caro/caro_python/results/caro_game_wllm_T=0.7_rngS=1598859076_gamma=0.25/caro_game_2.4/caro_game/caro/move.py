"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move consists of a row, column, and the player who made it.
    This is an immutable record intended for history tracking.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made this move."""

    def __eq__(self, other: object) -> bool:
        """Compare two moves for equality."""
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )

    def __hash__(self) -> int:
        """Calculate hash for the move."""
        return hash((self.row, self.col, self.player))

    def __repr__(self) -> str:
        """String representation of the move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player.name})"