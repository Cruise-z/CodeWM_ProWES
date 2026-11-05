"""
Data structure definition for a move in the Caro game.

This module defines the Move class, which represents a single move made by a player
during gameplay. Each move records the position (row, col) where the player placed
their stone and the player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.
    
    A Move object records the position (row, col) where a player placed their stone
    and the player who made the move. Moves are immutable and used for tracking
    game history.
    
    Attributes:
        row (int): The row coordinate of the move (0-based).
        col (int): The column coordinate of the move (0-based).
        player (Player): The player who made this move (Player.X or Player.O).
    """
    row: int
    col: int
    player: Player
    
    def __post_init__(self) -> None:
        """Validate that all attributes are of correct types."""
        if not isinstance(self.row, int):
            raise TypeError("row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("col must be an integer")  
        if not isinstance(self.player, Player):
            raise TypeError("player must be a Player enum value")
            
    def __eq__(self, other: Any) -> bool:
        """Check equality with another object.
        
        Two Move objects are equal if they have the same row, col, and player.
        """
        if not isinstance(other, Move):
            return False
        return (self.row == other.row and 
                self.col == other.col and 
                self.player == other.player)
                
    def __hash__(self) -> int:
        """Generate a hash for the Move object based on its fields."""
        return hash((self.row, self.col, self.player))