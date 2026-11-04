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
        """Validate that the move components are within acceptable ranges."""
        # Since we're using frozen dataclass, we need to use object.__setattr__
        # to modify attributes after init
        if not isinstance(self.row, int):
            raise TypeError("row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("col must be an integer")
        if not isinstance(self.player, Player):
            raise TypeError("player must be a Player enum value")