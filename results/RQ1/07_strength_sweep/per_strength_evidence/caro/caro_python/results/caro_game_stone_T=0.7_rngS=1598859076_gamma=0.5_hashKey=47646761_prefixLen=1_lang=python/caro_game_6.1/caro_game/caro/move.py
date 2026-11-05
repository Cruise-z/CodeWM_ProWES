"""
Immutable record representing a move in the Caro game.

This module provides the Move dataclass which encapsulates information
about a player's move, including the row, column, and player who made
the move. It is used to record and track game history.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.
    
    A Move is an immutable record that captures the essential information
    about where and by whom a move was made. It is used to populate the
    game history and can be referenced for game analysis or replay.
    
    Attributes:
        row (int): The zero-based row index of the cell where the move occurred.
        col (int): The zero-based column index of the cell where the move occurred.
        player (Player): The player who made this move (Player.X or Player.O).
    """
    row: int
    col: int
    player: 'Player'