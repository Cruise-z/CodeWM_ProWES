"""
Immutable record representing a move in a Caro game.

This module defines the Move dataclass which is used to record
each move made during gameplay. Each move consists of a row,
column, and the player who made the move.

Moves are immutable records stored in the CaroGame's history
list to provide replayability and analysis capabilities.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """
    Record of a single move in the Caro game.
    
    A Move is an immutable record that captures the essential information
    about a single play: where it was made (row and column) and by which player.
    
    This record is used to populate the CaroGame's history and can be
    accessed by external code for analysis or replay purposes.
    """
    row: int
    """The zero-based row index of the cell where this move was made."""
    
    col: int
    """The zero-based column index of the cell where this move was made."""
    
    player: 'Player'
    """The Player who made this move."""