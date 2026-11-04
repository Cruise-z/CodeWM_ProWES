"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player on the Caro board.

    This immutable dataclass stores the position where a stone was placed
    and which player made the move. It's used to track game history.

    Attributes:
        row: The row index of the move (0-based).
        col: The column index of the move (0-based).
        player: The player who made the move (Player.X or Player.O).
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]