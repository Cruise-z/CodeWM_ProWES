"""
Immutable record representing a move in the Caro game.
Each move records the player, row, and column position.
"""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a completed move in the game."""
    
    row: int
    """The row index where the move was made."""
    
    col: int
    """The column index where the move was made."""
    
    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate that the player is not None."""
        if self.player is None:
            raise ValueError("Player cannot be None in a valid move.")