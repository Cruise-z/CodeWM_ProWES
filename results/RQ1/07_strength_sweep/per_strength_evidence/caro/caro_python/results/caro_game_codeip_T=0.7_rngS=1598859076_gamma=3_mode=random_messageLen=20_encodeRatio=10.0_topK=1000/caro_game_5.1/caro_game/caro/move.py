"""Immutable move record for the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a move in the Caro game.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """
    row: Final[int]
    col: Final[int]
    player: Final[Player]