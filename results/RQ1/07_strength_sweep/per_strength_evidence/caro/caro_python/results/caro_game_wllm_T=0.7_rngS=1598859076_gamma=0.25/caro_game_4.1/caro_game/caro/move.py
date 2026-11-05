"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a move made in the game.

    Contains the row, column, and player who made the move.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate that the player is not None."""
        if self.player is None:
            raise ValueError("Player cannot be None")