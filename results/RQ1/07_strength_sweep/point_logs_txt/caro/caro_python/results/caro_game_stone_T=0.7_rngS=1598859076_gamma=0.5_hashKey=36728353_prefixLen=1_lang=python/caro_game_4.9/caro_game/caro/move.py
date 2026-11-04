"""Immutable record for tracking moves in the Caro game.

This module defines the Move data structure that captures a single move
consisting of row, column, and the player who made it.
"""

from dataclasses import dataclass
from typing import Literal

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A move is characterized by the row and column where it was played,
    and the player who made the move.

    Attributes:
        row: The row coordinate of the move (0-based index).
        col: The column coordinate of the move (0-based index).
        player: The player who made the move (Player.X or Player.O).
    """

    row: int
    col: int
    player: Player