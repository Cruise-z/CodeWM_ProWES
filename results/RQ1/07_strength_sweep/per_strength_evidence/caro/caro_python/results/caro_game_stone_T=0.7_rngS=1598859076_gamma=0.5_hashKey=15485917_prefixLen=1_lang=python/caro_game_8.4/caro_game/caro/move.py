"""Immutable move representation for the Caro game.

Each move records the coordinates where a player placed their stone.
"""

from typing import Tuple
from dataclasses import dataclass

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the row and column coordinates where a stone was placed,
    along with which player placed it.
    """

    row: int
    col: int
    player: Player