"""Immutable record for tracking game moves.

This module defines the Move dataclass which records each move made in a Caro game,
including the row, column, and player who made the move.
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