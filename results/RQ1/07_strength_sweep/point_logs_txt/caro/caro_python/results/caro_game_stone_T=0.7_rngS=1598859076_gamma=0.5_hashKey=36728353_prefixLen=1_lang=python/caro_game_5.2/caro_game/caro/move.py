"""Immutable record for tracking moves in the Caro game.

This module defines the Move dataclass which records each move made in a game,
including the row, column, and player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A move is characterized by the row and column where it was played,
    and the player who played it. This class is immutable and suitable
    for use in game history tracking.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made the move."""