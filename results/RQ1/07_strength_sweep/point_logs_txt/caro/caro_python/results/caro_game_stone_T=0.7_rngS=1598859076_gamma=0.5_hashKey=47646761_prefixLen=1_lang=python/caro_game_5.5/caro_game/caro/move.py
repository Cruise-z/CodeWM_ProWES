"""
Immutable record representing a move in the Caro game.

This module provides the Move dataclass that captures the essential
information of a player's move: the row and column coordinates on the board,
and the player who made the move. This information is used for recording
game history and for validating moves.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.
    
    A move is defined by the row and column coordinates where a player places
    their marker, and the player who made the move. This class is immutable,
    which ensures that once a move is recorded in the game history, it cannot
    be modified.
    
    Attributes:
        row (int): The zero-based row index of the move on the board.
        col (int): The zero-based column index of the move on the board.
        player (Player): The player who made this move.
    """
    row: int
    col: int
    player: 'Player'