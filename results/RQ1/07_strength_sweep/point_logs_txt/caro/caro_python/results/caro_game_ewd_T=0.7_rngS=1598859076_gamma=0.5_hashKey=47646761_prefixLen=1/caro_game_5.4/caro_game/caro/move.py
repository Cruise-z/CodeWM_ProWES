"""
Immutable record representing a move in a Caro game.

This module defines the Move dataclass that captures the essential information
about a player's move including the row, column, and player who made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.

    A move is defined by the row and column where a player placed their stone,
    and the player who made the move. This record is immutable to ensure
    consistency in the game history.
    """

    row: int
    """
    The row index where the move was made (0-based).
    """

    col: int
    """
    The column index where the move was made (0-based).
    """

    player: "Player"
    """
    The player who made this move (either Player.X or Player.O).
    """