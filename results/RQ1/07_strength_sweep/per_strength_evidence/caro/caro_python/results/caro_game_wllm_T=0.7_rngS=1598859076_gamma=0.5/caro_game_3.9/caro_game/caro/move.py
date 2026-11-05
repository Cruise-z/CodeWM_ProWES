"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player on the Caro board.

    A move consists of a row index, column index, and the player who made
    the move. This class is immutable, ensuring that move records cannot be
    altered after creation, which is important for history tracking.
    """

    row: Final[int]
    """The row index where the move was made."""

    col: Final[int]
    """The column index where the move was made."""

    player: Final[Player]
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate that the row and column indices are non-negative.

        Raises:
            ValueError: If either row or column is negative.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")