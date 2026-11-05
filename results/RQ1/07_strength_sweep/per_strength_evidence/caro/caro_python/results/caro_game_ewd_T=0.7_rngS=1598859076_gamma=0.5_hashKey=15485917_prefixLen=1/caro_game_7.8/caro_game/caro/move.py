"""Immutable move record for tracking game moves.

This module defines the Move data structure used to记录(game) history.
Each Move encapsulates the coordinates and player who made the move.
"""

from dataclasses import dataclass
from typing import Optional

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the game.

    A Move represents a single placement made by a player at a specific
    coordinate on the board. It's used to build the history of the game.

    Attributes:
        row: The row index where the stone was placed (integer).
        col: The column index where the stone was placed (integer).
        player: The player ('X' or 'O') who made the move (Player enum).
    """

    row: int
    col: int
    player: Player