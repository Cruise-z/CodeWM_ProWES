"""Immutable Move record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move consists of a row, column, and the player who made it.
    This class is immutable, ensuring that move records cannot be altered
    after creation, which is important for maintaining the integrity of
    game history.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate that the row and column are non-negative."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")