"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a move made in the Caro game.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that the move components are within expected ranges."""
        if not isinstance(self.row, int) or not isinstance(self.col, int):
            raise TypeError("Row and column must be integers.")
        if not isinstance(self.player, Player):
            raise TypeError("Player must be an instance of Player enum.")

    @classmethod
    def create(cls, row: int, col: int, player: Player) -> Self:
        """Create a new Move instance.

        Args:
            row: The row index where the move was made.
            col: The column index where the move was made.
            player: The player who made the move.

        Returns:
            A new Move instance.
        """
        return cls(row=row, col=col, player=player)