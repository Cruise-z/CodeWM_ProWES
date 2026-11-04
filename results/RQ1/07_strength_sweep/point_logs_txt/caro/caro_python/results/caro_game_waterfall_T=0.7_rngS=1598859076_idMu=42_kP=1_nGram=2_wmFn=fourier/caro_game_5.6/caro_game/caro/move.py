"""Data structure for representing a move in Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in Caro game.

    Each move is immutable and contains the position where the move was made
    and which player made it.
    """

    row: Final[int]
    """The row index of the move."""

    col: Final[int]
    """The column index of the move."""

    player: Final[Player]
    """The player who made the move."""