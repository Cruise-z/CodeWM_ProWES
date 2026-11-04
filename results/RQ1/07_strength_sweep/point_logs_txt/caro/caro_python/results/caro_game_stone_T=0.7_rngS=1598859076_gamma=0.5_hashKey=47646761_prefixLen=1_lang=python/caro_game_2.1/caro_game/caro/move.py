"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the row and column coordinates where a player
    placed their stone, along with the player who made the move.
    
    This is an immutable record, suitable for storing in the game's move history.
    """
    
    row: int
    """The row coordinate where the move was made."""
    
    col: int
    """The column coordinate where the move was made."""
    
    player: 'Player'
    """The player who made this move."""