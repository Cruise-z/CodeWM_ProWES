"""
Immutable record representing a move in the Caro game.

This module provides the Move dataclass that captures the essential information
about a player's move: the row and column coordinates on the board, and the player
who made the move. Moves are immutable and intended to be stored in the game's
history log.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.

    A Move object is immutable and contains all the information about where
    a player placed their stone on the board.
    """

    row: int
    """
    The row index of the board where the move was made.
    Zero-indexed, with the topmost row being 0.
    """

    col: int
    """
    The column index of the board where the move was made.
    Zero-indexed, with the leftmost column being 0.
    """

    player: 'Player'
    """
    The player who made this move.
    Either Player.X or Player.O.
    """