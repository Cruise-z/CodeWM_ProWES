"""Immutable record for tracking moves in a Caro game.

This module defines the Move dataclass which records each move made in a game,
including the row, column, and player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move in a Caro game.

    Each move is recorded with its coordinates (row, col) and the player who made it.
    This is used for game history tracking.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made the move."""