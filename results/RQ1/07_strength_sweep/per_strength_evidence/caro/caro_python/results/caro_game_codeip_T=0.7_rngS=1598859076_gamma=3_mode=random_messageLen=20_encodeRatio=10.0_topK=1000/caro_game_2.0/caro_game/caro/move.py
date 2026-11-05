"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a move made in the Caro game.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]