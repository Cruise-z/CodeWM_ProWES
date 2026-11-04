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
    """The row coordinate of the move."""

    col: Final[int]
    """The column coordinate of the move."""

    player: Final[Player]
    """The player who made the move."""