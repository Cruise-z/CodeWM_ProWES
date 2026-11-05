"""Data structure for representing a move in Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in Caro game.

    Attributes:
        row: The row index of the move.
        col: The column index of the move.
        player: The player who made the move.
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]