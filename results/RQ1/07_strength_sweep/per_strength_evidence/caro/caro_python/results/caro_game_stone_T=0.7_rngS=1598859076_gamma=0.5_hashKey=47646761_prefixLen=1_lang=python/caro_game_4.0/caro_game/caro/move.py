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
        """Validate the move after construction.

        Ensure that the row and column are non-negative integers.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")

    @classmethod
    def create(cls, row: int, col: int, player: Player) -> Self:
        """Create a new Move instance.

        This classmethod provides a convenient way to construct moves
        with explicit type checking.

        Args:
            row: The row index of the move.
            col: The column index of the move.
            player: The player who made the move.

        Returns:
            A new Move instance.
        """
        return cls(row=row, col=col, player=player)