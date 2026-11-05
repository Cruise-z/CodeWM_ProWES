"""Immutable data class representing a move in the Caro game.

This module defines the Move data class which records each move made in the game,
including the row, column, and player who made the move.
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

    This is an immutable data class used for recording and inspecting game history.
    """
    row: Final[int]
    col: Final[int]
    player: Final[Player]