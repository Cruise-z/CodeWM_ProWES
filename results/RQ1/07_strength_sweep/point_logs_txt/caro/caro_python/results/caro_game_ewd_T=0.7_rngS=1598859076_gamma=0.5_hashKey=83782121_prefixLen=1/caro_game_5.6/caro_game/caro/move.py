"""
Data structure definition for a move in the Caro game.

This module provides the Move class, which represents a single move
made during gameplay. Each move records the position (row, col) and
the player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.
    
    A Move object records the position (row, col) where a player made
    their move, along with the player who made the move.
    
    Attributes:
        row (int): The row coordinate of the move.
        col (int): The column coordinate of the move.
        player (Player): The player who made the move.
    """
    row: int
    col: int
    player: Player
    
    def __post_init__(self) -> None:
        """Validate that all fields are of correct types."""
        if not isinstance(self.row, int):
            raise TypeError("row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("col must be an integer")
        if not isinstance(self.player, Player):
            raise TypeError("player must be a Player instance")