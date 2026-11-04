"""
Immutable record representing a move in the Caro game.

This module defines the Move dataclass which is used to record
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
    along with the player who made the move. This class is immutable,
    meaning its attributes cannot be changed once instantiated.
    
    Attributes:
        row (int): The row index of the move (0-based).
        col (int): The column index of the move (0-based).
        player (Player): The player who made this move.
    """
    row: int
    col: int
    player: 'Player'