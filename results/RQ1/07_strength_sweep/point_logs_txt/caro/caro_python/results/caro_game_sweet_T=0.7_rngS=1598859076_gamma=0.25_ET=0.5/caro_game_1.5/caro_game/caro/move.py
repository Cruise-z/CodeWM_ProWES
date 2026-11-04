"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This is an immutable record intended for history tracking.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate that row and col are non-negative."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Row and column must be non-negative integers.")