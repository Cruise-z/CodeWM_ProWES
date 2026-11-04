"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the row and column coordinates where
    the player placed their stone, along with the player who made the move.
    """

    row: Final[int]
    """The row index where the move was made."""

    col: Final[int]
    """The column index where the move was made."""

    player: Final[Player]
    """The player who made this move."""