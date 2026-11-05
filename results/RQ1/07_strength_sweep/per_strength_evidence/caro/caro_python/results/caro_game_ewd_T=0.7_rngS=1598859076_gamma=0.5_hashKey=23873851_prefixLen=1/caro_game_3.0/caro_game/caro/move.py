"""Immutable move record for tracking game history.

This module defines the Move dataclass used to record each move made in a Caro game,
capturing the row, column, and player who made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Represents a single move in a Caro game.

    Each move records the position where a player placed their stone,
    along with which player made the move. This is an immutable record
    designed for safe use in game history tracking.
    """
    
    row: int
    """The row index where the move was made."""
    
    col: int
    """The column index where the move was made."""
    
    player: 'Player'
    """The player who made this move."""