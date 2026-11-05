"""Immutable record for tracking game moves."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the row and column where a player
    placed their stone, along with the player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate the move's attributes after instantiation."""
        if not isinstance(self.row, int):
            raise TypeError("row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("col must be an integer")
        if not isinstance(self.player, Player):
            raise TypeError("player must be a Player enum value")

    def __repr__(self) -> str:
        """Return a detailed string representation of the move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player.name})"

    def __eq__(self, other: Any) -> bool:
        """Check if two moves are equal based on their attributes."""
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )