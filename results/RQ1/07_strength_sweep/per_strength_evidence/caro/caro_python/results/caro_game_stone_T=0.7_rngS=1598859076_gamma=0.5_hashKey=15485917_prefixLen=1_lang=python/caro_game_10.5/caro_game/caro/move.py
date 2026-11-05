"""Immutable move representation for the Caro game.

Each move records the coordinates where a stone was placed and
the player who made the move.
"""

from dataclasses import dataclass
from typing import Protocol

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates (row, col) where a stone
    was placed and the Playerwho played the stone.
    """

    row: int
    col: int
    player: Player