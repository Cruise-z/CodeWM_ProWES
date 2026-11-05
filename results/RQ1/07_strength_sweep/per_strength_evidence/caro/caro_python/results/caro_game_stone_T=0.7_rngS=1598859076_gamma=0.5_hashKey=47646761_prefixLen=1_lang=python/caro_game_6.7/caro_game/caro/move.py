"""
Immutable record representing a player's move in the Caro game.

A Move captures the essential information about where and by whom
a move was made, enabling history tracking and replay capabilities.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move made by a player on the board.

    This is an immutable record storing the row, column, and player
    responsible for a particular move. It is used to construct the
    game history and can be utilized for replaying or analyzing games.
    """

    row: int
    """
    The zero-based row index of the board where this move occurred.
    """

    col: int
    """
    The zero-based column index of the board where this move occurred.
    """

    player: "Player"
    """
    The player who made this move.
    """