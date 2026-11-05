"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import Any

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
        """Validate that the move parameters are of correct types."""
        if not isinstance(self.row, int):
            raise TypeError("Row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("Column must be an integer")
        if not isinstance(self.player, Player):
            raise TypeError("Player must be a Player enum value")

    def __eq__(self, other: Any) -> bool:
        """Check equality with another object."""
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )

    def __hash__(self) -> int:
        """Compute hash for the move."""
        return hash((self.row, self.col, self.player))