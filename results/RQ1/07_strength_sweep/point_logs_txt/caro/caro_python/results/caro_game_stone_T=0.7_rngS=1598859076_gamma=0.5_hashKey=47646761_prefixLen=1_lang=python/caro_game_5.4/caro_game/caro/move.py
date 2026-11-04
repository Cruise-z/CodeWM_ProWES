"""
Immutable record representing a move in the Caro game.

This module provides the Move dataclass which is used to record
each move made during gameplay. Each move consists of a row,
a column, and the player who made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.
    
    A move is defined by the row and column where a player placed their stone,
    and the player who made the move. This class is immutable, meaning once
    a Move object is created, its attributes cannot be changed.
    
    Attributes:
        row (int): The zero-based row index of the move.
        col (int): The zero-based column index of the move.
        player (Player): The player who made this move.
    """
    row: int
    col: int
    player: 'Player'