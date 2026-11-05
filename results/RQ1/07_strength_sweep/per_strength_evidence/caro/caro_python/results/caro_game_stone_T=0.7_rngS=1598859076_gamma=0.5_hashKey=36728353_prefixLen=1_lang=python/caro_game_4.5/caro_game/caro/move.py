"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a player's move.

    A move is characterized by the row and column of the cell where a
    stone was placed, and the player who placed it.

    Attributes:
        row: The zero-based row index of the move.
        col: The zero-based column index of the move.
        player: The player who made the move.
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]