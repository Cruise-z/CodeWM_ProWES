"""
Immutable record representing a move in the Caro game.
Each move records the player, row, and column position.
"""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a completed move in the game.
    
    A move records the player who made it, along with the coordinates
    where the player placed their stone.
    """
    
    #: The row index where the move was made
    row: int
    
    #: The column index where the move was made
    col: int
    
    #: The player who made this move
    player: Player

    def __post_init__(self) -> None:
        """Validate that the player is not None."""
        if self.player is None:
            raise ValueError("Player cannot be None in a valid move")