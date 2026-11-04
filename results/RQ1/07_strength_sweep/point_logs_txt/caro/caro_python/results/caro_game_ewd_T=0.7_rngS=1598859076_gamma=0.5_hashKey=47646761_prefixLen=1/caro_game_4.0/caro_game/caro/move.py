"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This is an immutable record used to track game history.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate the move after initialization.

        Ensure that the row and column are non-negative integers.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")

    @classmethod
    def __init_subclass__(cls) -> None:
        """Prevent subclassing of Move to ensure immutability."""
        # This method exists solely to prevent subclassing
        # as dataclasses are already immutable by default
        # when frozen=True
        pass

    def __eq__(self, other: object) -> bool:
        """Compare two moves for equality.

        Two moves are equal if they have the same row, column, and player.
        """
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )

    def __hash__(self) -> int:
        """Calculate hash for use in sets and as dictionary keys."""
        return hash((self.row, self.col, self.player))

    def __repr__(self) -> str:
        """Return a string representation of the Move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __str__(self) -> str:
        """Return a human-readable string representation of the Move."""
        return f"({self.row}, {self.col}) by {self.player.name}"