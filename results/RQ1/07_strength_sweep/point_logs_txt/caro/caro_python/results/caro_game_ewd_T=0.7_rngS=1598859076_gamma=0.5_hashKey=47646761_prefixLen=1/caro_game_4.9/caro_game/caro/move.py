"""
Immutable record representing a move in the Caro game.

This module defines the Move dataclass which captures the essential information
about a player's move: the row and column coordinates on the board and the player
who made the move. Moves are immutable records stored in the game history.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.
    
    A Move is an immutable record containing the row and column coordinates
    where a player placed their stone, along with the player who made the move.
    
    This record is used to track game history and can be accessed via the
    CaroGame.history() method. The frozen=True parameter ensures that
    instances of Move cannot be modified after creation.
    """
    row: int
    """The zero-based row index of the cell where the move was made."""
    
    col: int
    """The zero-based column index of the cell where the move was made."""
    
    player: 'Player'
    """The Player who made this move."""