"""Immutable record class to represent a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A move is characterized by the row and column where it was played,
    and the player who made the move.
    """

    row: Final[int]
    """The row coordinate of the move."""

    col: Final[int]
    """The column coordinate of the move."""

    player: Final[Player]
    """The player who made the move."""