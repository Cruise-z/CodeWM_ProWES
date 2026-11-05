"""
Immutable record representing a move in the Caro game.

This module provides the Move dataclass that captures the essential information
about a player's move: the row and column coordinates on the board, and the player
who made the move. Moves are immutable and intended to be stored in the game's
history log.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.
    
    A move consists of the row and column coordinates where a player placed their marker,
    and the player who made the move. This class is immutable, ensuring that once a move
    is recorded, it cannot be modified.
    
    Attributes:
        row (int): The zero-based row index of the board position where the move was made.
        col (int): The zero-based column index of the board position where the move was made.
        player (Player): The player who made this move.
    """
    row: int
    col: int
    player: 'Player'