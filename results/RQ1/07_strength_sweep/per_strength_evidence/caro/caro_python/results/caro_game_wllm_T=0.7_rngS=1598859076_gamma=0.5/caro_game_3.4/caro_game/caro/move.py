"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that the row and column indices are non-negative."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")