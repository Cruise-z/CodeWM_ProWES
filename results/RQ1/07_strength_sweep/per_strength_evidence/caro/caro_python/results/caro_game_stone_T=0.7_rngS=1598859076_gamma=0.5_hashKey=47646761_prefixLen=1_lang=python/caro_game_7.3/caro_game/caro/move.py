"""
Immutable record representing a completed move in the Caro game.

A Move captures the row, column, andplayer who made the move.
This record is used to track game history.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a completed move in the Caro game.

    This is an immutable record storing the row, column, and
    player associated with a played stone.
    """

    row: int
    """
    The zero-based row index of the move.
    """

    col: int
    """
    The zero-based column index of the move.
    """

    player: "Player"
    """
    The player who made this move.
    """