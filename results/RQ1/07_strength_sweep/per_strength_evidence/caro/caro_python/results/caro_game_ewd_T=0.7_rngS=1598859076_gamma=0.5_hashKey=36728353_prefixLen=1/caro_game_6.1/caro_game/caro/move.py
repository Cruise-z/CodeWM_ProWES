"""Move record for the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move in the Caro game.
    
    Each move is characterized by the row, column, and player who made it.
    This class is immutable and suitable for use in game history.
    """
    
    row: Final[int]
    """The row coordinate of the move."""
    
    col: Final[int]
    """The column coordinate of the move."""
    
    player: Final[Player]
    """The player who made the move."""