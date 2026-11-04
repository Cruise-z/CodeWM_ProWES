"""Immutable record for move history in the Caro game."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This is an immutable record intended for use in game history.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate move coordinates are non-negative."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")