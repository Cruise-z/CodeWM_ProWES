"""
Data class representing a move in the Caro game.
Each move records the position played and the player who made it.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.
    
    Attributes:
        row: The row coordinate of the move (0-based).
        col: The column coordinate of the move (0-based).
        player: The player who made this move.
    """
    row: int
    col: int
    player: Player
    
    def __post_init__(self) -> None:
        # Validate that row and col are non-negative integers
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Row must be a non-negative integer")
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Column must be a non-negative integer")
        if not isinstance(self.player, Player):
            raise ValueError("Player must be a valid Player instance")
            
    def __eq__(self, other: Any) -> bool:
        if not isinstance(other, Move):
            return False
        return (self.row == other.row and 
                self.col == other.col and 
                self.player == other.player)
                
    def __hash__(self) -> int:
        return hash((self.row, self.col, self.player))