"""
Immutable record representing a move in the Caro game.

This module provides the Move data class which is used to record
each move made during gameplay. Each move consists of a player,
and the row and column coordinates where the player placed their stone.

Classes:
    Move: An immutable record holding the player and position of a move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.
    
    A move is defined by the player who made it, and the row and column 
    coordinates where the player placed their stone on the board.
    
    This class is intended to be immutable, so its attributes should not be modified
    after creation. It is used to record and track the history of the game.
    
    Attributes:
        row (int): The zero-based row index of the board where the move occurred.
        col (int): The zero-based column index of the board where the move occurred.
        player (Player): The player who made this move.
    """
    row: int
    col: int
    player: 'Player'