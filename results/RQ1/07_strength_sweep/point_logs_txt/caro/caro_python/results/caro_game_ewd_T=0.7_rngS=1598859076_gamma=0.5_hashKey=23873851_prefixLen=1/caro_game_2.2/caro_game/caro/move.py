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

    This immutable dataclass stores the position where a player made their move
    along with the player who made it. It's used to build the game history.
    
    Attributes:
        row: The row coordinate where the move was made (0-based).
        col: The column coordinate where the move was made (0-based).
        player: The player who made this move (Player.X or Player.O).
    """
    
    row: int
    col: int
    player: 'Player'