"""
Immutable record representing a move in the Caro game.

This module defines the Move dataclass which is used to record
each move made during gameplay. Each move consists of a row, column,
and the player who made the move.

Moves are immutable records stored in the CaroGame's history.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Record of a single move in the Caro game.
    
    A Move is an immutable record that captures the essential information
    about a single play: where it was played (row and column) and by which player.
    
    This record is used to populate the CaroGame's move history and
    provides a way to replay or analyze the game.
    """
    row: int
    """
    The zero-based row index of the cell where this move was made.
    Valid values range from 0 to board_size-1.
    """
    
    col: int
    """
    The zero-based column index of the cell where this move was made.
    Valid values range from 0 to board_size-1.
    """
    
    player: 'Player'
    """
    The player who made this move. Either Player.X or Player.O.
    """