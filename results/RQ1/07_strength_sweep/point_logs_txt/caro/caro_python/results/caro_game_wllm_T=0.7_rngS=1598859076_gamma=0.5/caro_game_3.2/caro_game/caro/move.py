"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position on the board.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that the move attributes are within expected ranges."""
        # Since this is a frozen dataclass, we need to use object.__setattr__
        # to modify attributes after initialization
        if not isinstance(self.row, int):
            raise TypeError("row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("col must be an integer")
        if not isinstance(self.player, Player):
            raise TypeError("player must be a Player enum value")

    @classmethod
    def from_tuple(cls, move_tuple: tuple[int, int, Player]) -> Self:
        """Create a Move instance from a tuple of (row, col, player).

        Args:
            move_tuple: A tuple containing (row, col, player).

        Returns:
            A new Move instance.
        """
        return cls(move_tuple[0], move_tuple[1], move_tuple[2])