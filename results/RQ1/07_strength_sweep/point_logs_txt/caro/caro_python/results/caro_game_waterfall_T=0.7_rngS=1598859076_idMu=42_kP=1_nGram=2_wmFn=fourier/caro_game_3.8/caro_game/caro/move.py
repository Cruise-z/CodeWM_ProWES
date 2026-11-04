"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player on the Caro board.

    This immutable data structure stores the position where a stone was placed
    and which player made the move. It's used to track the history of the game.
    """

    row: Final[int]
    """The row index where the move was made."""

    col: Final[int]
    """The column index where the move was made."""

    player: Final[Player]
    """The player who made the move."""