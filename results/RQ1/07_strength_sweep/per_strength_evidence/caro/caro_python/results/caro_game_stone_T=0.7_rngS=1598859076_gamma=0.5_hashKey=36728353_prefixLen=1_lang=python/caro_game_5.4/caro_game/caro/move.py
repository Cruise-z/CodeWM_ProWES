"""Immutable record for tracking game moves.

This module defines the Move dataclass which records each move's coordinates
and player for history tracking purposes.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    Each move is characterized by its coordinates (row, col) and the player
    who made it. This class is designed to be immutable and can be safely
    stored in lists or used as dictionary keys.
    """

    row: int
    """The row coordinate of the move."""
    
    col: int
    """The column coordinate of the move."""
    
    player: Player
    """The player who made this move."""
    
    def __post_init__(self) -> None:
        """Validate that row and col are non-negative integers."""
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Row must be a non-negative integer.")
        
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Column must be a non-negative integer.")
        
        if not isinstance(self.player, Player):
            raise ValueError("Player must be an instance of the Player enumeration.")

    def __repr__(self) -> str:
        """Provide a detailed string representation for debugging."""
        return f"Move(row={self.row}, col={self.col}, player={self.player.name})"

    def __str__(self) -> str:
        """Provide a concise string representation."""
        return f"[{self.row},{self.col}] {self.player.name}"