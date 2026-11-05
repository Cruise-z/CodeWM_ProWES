"""
Immutable record representing a completed move in the Caro game.

A Move captures the row, column, and player associated with
a single successful action in the game.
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
    player associated with a single successful action.
    """

    row: int
    """
    The zero-based row index of the move on the board.
    """

    col: int
    """
    The zero-based column index of the move on the board.
    """

    player: 'Player'
    """
    The player who performed this move.
    """