"""Data structure for representing a move in Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in Caro game.

    This immutable dataclass stores the position and player information
    for a single move in the game.
    """

    row: Final[int]
    """The row index of the move."""

    col: Final[int]
    """The column index of the move."""

    player: Final[Player]
    """The player who made the move."""