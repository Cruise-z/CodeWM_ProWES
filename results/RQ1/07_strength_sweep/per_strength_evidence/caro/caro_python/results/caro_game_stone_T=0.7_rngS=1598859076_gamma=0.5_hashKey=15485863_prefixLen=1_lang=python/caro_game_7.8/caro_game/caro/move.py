"""Immutable data class representing a move in the Caro game.

Each move records the position where a player placed their stone,
along with which player made the move.
"""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by:
    - Row coordinate
    - Column coordinate
    - Player who made the move
    """
    row: Final[int]
    col: Final[int]
    player: Final[Player]