"""
Move representation for the Caro game.
This module defines the Move class, which captures a player's action on the board.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position on the board."""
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
            raise ValueError("Player must be an instance of Player enum")