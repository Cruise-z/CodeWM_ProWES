"""Immutablemove record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a completed move.

    Attributes:
        row: The row index of the move.
        col: The column index of the move.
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
            raise TypeError("Player must be a Player enum constant.") 

    def __copy__(self) -> Self:
        """Create a new instance with the same values."""
        return Self(self.row, self.col, self.player)

    def __deepcopy__(self, memo) -> Self:
        """Create a new instance with the same values."""
        return Self(self.row, self.col, self.player)