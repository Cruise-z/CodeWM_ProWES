"""
Immutable record for move history in the CaroGame.

This module provides the Move dataclass that captures a player's move
including row, column, and the player who made the move. It is used
for recording game history and must be immutable to prevent accidental
mutation.
"""

from dataclasses import dataclass
from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the CaroGame.
    
    A move consists of the row and column where a player placed their stone,
    and the player who made the move. This class is intended to be immutable
    to preserve the history of the game.
    
    Attributes:
        row (int): The zero-based row index of the cell where the move occurred.
        col (int): The zero-based column index of the cell where the move occurred.
        player (Player): The player who performed this move (Player.X or Player.O).
    """
    row: int
    col: int
    player: Player