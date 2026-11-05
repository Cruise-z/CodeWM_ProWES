"""
Immutable record for move history in the CaroGame.

Each Move object represents a single stone placement
during gameplay, storing the player and position.
"""

from dataclasses import dataclass
from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Record of a single stone placement in the CaroGame.
    
    This immutable class stores all relevant information about
    a completed move, including the player who played and the
    position where the stone was placed.
    
    Attributes:
        row (int): The zero-based row index of the board position.
        col (int): The zero-based column index of the board position.
        player (Player): The player who played the move (Player.X or Player.O).
    """
    row: int
    col: int
    player: Player