"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This class is immutable, ensuring that once created, its attributes
    cannot be changed.
    """

    row: Final[int]
    """The row index where the move was made."""

    col: Final[int]
    """The column index where the move was made."""

    player: Final[Player]
    """The player who made the move."""