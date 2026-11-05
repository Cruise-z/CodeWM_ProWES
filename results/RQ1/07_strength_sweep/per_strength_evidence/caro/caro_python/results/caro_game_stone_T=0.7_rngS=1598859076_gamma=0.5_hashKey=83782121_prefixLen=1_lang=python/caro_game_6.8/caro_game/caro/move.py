"""
Data structure representing a move in the Caro game.
This immutable class records the position and player making the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.
    
    This immutable data class records the position (row, col) and the 
    player who made the move. It is used for storing history and
    replaying game states.
    
    Attributes:
        row (int): The row coordinate of the move (0-based).
        col (int): The column coordinate of the move (0-based).
        player (Player): The player who made this move (Player.X or Player.O).
    """
    row: int
    col: int
    player: Player
    
    def __post_init__(self) -> None:
        # Validate inputs
        if not isinstance(self.row, int):
            raise TypeError("Row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("Column must be an integer")  
        if not isinstance(self.player, Player):
            raise TypeError("Player must be a Player enum value")
            
    def __eq__(self, other: Any) -> bool:
        if not isinstance(other, Move):
            return False
        return (self.row == other.row and 
                self.col == other.col and 
                self.player == other.player)
                
    def __hash__(self) -> int:
        return hash((self.row, self.col, self.player))