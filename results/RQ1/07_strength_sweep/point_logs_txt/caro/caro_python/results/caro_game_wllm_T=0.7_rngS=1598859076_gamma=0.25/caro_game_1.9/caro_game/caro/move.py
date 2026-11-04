"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This is an immutable record used to track game history.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate that the move has sensible coordinates."""
        if not isinstance(self.row, int) or not isinstance(self.col, int):
            raise TypeError("Row and column must be integers")
        if not isinstance(self.player, Player):
            raise TypeError("Player must be a Player enum member")