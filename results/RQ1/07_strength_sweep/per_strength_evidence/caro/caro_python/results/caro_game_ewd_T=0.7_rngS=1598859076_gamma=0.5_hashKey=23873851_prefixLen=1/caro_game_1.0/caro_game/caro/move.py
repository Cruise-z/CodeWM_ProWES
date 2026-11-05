"""Immutable record representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position on the board.

    This is an immutable data class that captures the row, column, and player
    associated with a move. It is used to track game history.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate the move parameters after initialization.

        Ensures that the row and column indices are non-negative.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative.")