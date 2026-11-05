"""
Data structure for representing a move in the Caro game.
This module defines the Move record which captures game history.
"""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move consisting of row, column, and player."""
    
    row: int
    """The row index of the move."""
    
    col: int
    """The column index of the move."""
    
    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate that the player is not None."""
        if self.player is None:
            raise ValueError("Player cannot be None in a Move")