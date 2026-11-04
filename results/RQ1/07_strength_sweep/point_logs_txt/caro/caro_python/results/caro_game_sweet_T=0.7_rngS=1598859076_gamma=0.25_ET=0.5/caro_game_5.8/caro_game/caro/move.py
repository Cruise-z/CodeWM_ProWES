"""Immutable move record for tracking game history."""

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
        """Validate that the move parameters are within reasonable bounds."""
        # This dataclass is frozen, so we need to use object.__setattr__
        # to modify attributes after initialization if needed for validation.
        # However, since there's no validation needed for row/col integers,
        # we simply pass this method for future extension possibilities.
        pass

    @classmethod
    def create(cls, row: int, col: int, player: Player) -> Self:
        """Factory method to create a new Move instance.

        Args:
            row: The row index where the move was made.
            col: The column index where the move was made.
            player: The player who made the move.

        Returns:
            A new Move instance.
        """
        return cls(row=row, col=col, player=player)