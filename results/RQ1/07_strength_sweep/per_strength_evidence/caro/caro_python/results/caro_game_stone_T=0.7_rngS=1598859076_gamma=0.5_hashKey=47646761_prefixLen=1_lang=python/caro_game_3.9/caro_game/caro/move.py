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
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate the move after initialization.

        Ensure that the row and column are non-negative integers.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")

    @classmethod
    def from_tuple(cls, coords: tuple[int, int, Player]) -> Self:
        """Create a Move instance from a tuple.

        Args:
            coords: A tuple of (row, col, player).

        Returns:
            A new Move instance.
        """
        return cls(coords[0], coords[1], coords[2])