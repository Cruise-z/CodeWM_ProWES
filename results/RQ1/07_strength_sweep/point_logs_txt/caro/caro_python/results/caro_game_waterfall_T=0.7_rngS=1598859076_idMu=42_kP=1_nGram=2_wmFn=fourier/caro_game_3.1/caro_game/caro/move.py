"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by its row and column coordinates on the board,
    and the player who made the move.
    """

    row: Final[int]
    """The row index of the move on the board."""

    col: Final[int]
    """The column index of the move on the board."""

    player: Final[Player]
    """The player who made this move."""