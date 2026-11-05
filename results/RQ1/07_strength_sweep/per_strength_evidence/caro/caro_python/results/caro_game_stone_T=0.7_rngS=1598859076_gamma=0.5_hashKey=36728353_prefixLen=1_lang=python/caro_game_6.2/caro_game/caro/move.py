"""Immutable record representing a completed move in a Caro game.

This module defines the Move data structure that captures all relevant
information about a completed move, including the position and player who
executed the move. The Move class is designed to be immutable and
suitable for use in history tracking.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a completed move in the Caro game.

    A Move is characterized by the row and column where it was played,
    along with the player who executed it. This class serves as the
    primary mechanism for recording and replaying game actions.
    """

    row: int
    """The row coordinate of the move on the board."""
    
    col: int
    """The column coordinate of the move on the board."""
    
    player: Player
    """The player who executed this move."""
    
    def __post_init__(self) -> None:
        """Validate the integrity of the Move instance after creation.

        Ensures the row and column values are non-negative integers,
        enforcing constraints needed for board indices.
        """
        if not isinstance(self.row, int) or self.row < 0:
            raise ValueError("Move row must be a non-negative integer.")
        
        if not isinstance(self.col, int) or self.col < 0:
            raise ValueError("Move column must be a non-negative integer.")
        
        if not isinstance(self.player, Player):
            raise ValueError("Move player must be a Player enumeration value.")
            
    def __repr__(self) -> str:
        """Provide a detailed string representation for debugging."""
        return f"Move(row={self.row}, col={self.col}, player={self.player.name})"
        
    def __str__(self) -> str:
        """Provide a concise string representation for display purposes."""
        return f"[{self.row},{self.col}] {self.player.name}"