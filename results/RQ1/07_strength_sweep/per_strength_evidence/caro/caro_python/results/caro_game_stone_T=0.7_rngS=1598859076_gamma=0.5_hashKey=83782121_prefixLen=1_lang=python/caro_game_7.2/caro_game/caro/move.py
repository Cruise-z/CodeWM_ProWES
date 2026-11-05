"""
Data class representing a move in the Caro game.
Each move records the position played and the player who made it.
This is used for maintaining game history.
"""

from dataclasses import dataclass
from .types import Player

@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.
    
    Attributes:
        row (int): The row coordinate of the move.
        col (int): The column coordinate of the move.
        player (Player): The player who made this move.
    """
    row: int
    col: int
    player: Player