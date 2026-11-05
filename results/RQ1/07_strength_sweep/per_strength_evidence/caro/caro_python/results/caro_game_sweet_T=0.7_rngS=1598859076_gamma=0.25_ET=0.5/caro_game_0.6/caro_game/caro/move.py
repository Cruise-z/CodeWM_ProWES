"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This is an immutable data class used to track game history.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate the move coordinates are non-negative."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")