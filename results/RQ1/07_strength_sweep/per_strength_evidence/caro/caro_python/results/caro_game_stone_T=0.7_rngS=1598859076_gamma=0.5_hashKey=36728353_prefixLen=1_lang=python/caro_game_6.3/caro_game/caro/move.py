"""Immutable record for capturing move history in Caro game.

This module defines the Move data structure that is used to track each
player's action during gameplay. Each Move instance is immutable,
ensuring that historical data remains unchanged once recorded.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A Move captures the essential information of a player's action:
    - The coordinates (row, col) where the player placed their piece
    - The player who made the move

    This record is designed to be immutable, ensuring that historical
    data stays consistent throughout the lifespan of the game.
    """

    row: int
    """int: The row coordinate of the move."""
    
    col: int
    """int: The column coordinate of the move."""
    
    player: Player
    """Player: The player who executed this move."""
    
    def __post_init__(self) -> None:
        """Validate the integrity of the Move instance after creation.

        Ensures the row and column values are non-negative integers.
        """
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Move row must be a non-negative integer.")
        
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Move column must be a non-negative integer.")
        
        if not isinstance(self.player, Player):
            raise ValueError("Move player must be a Player enumeration value.")
            
    def __repr__(self) -> str:
        """Provide a detailed string representation for debugging."""
        return f"Move(row={self.row!r}, col={self.col!r}, player={self.player!r})"

    def __str__(self) -> str:
        """Provide a concise string representation."""
        return f"[{self.row},{self.col}] {self.player.value}"