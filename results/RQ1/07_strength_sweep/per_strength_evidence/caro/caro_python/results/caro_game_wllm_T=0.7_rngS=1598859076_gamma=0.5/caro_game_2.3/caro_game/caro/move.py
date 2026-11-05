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
        """Validate the move parameters after initialization."""
        if not isinstance(self.row, int):
            raise TypeError("Row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("Column must be an integer")
        if not isinstance(self.player, Player):
            raise TypeError("Player must be a Player enum value")