"""Immutable move record for tracking game moves.

This module defines the Move dataclass which represents a single move
in the Caro game, storing the coordinates and the player who made it.
"""

from typing import Final
from dataclasses import dataclass
from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the row and column coordinates where the
    player placed their stone, along with which player made the move.
    """

    row: Final[int]
    """The row coordinate where the stone was placed."""

    col: Final[int]
    """The column coordinate where the stone was placed."""

    player: Final[Player]
    """The player who made this move."""