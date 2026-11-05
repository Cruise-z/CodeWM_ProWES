"""
Immutable record for move history in the CaroGame.

This module provides the Move dataclass that captures a player's move
including row, column, and the player who made the move. It is used
for recording game history and is exported through caro/__init__.py.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the CaroGame.
    
    A move is defined by the row and column where a player placed their stone,
    and which player made the move. This class is immutable and intended for
    storing game history.
    
    Attributes:
        row (int): Row index of the cell where the move occurred.
        col (int): Column index of the cell where the move occurred.
        player (Player): The player who made this move (Player.X or Player.O).
    """
    row: int
    col: int
    player: 'Player'