"""
Data structure for representing a move in the Caro game.
This module defines the Move record which captures game history.
"""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a completed move in the game."""
    
    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate that the player is a valid enum value."""
        if not isinstance(self.player, Player):
            raise TypeError(f"Expected Player enum, got {type(self.player)}")