"""Immutable move record for tracking game actions.

This module defines the Move dataclass used to record each move made
during a Caro game, including the position and player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in a Caro game.

    A move is characterized by its coordinates (row, col) and the player
    who made the move. This is an immutable record used to track game history.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate the move after initialization.

        Ensures that the move has valid integer coordinates.
        """
        # Validate that row and col are integers
        if not isinstance(self.row, int):
            raise TypeError("row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("col must be an integer")

    def __eq__(self, other: Any) -> bool:
        """Check equality between two moves.

        Two moves are equal if they have the same row, col, and player.
        """
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )

    def __hash__(self) -> int:
        """Compute hash for the move.

        This enables using Move instances as dictionary keys or in sets.
        """
        return hash((self.row, self.col, self.player))