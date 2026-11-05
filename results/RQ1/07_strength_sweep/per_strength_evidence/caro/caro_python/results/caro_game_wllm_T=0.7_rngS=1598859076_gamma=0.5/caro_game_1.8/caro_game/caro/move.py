"""Immutable record representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move consists of a row index, column index, and the player who made the move.
    This class is immutable, ensuring that once a move is recorded, it cannot be changed.
    """

    row: Final[int]
    """The row index where the move was made."""

    col: Final[int]
    """The column index where the move was made."""

    player: Final[Player]
    """The player who made this move."""