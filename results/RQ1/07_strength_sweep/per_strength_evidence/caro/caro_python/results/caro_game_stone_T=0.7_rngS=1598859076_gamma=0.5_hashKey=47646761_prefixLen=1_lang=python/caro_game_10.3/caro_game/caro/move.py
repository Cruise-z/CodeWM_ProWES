"""
Immutable record for move history in the CaroGame.

This module provides the Move dataclass that captures a player's move
including row, column, and the player identifier. It is used to record
each move in the CaroGame's history.
"""

from dataclasses import dataclass
from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the CaroGame.
    
    A move is defined by the row and column where a player placed their 
    stone, along with the player who made the move.
    
    This class is intended to be immutable and is used for recording 
    game history.
    
    Examples:
        >>> move = Move(row=7, col=8, player=Player.X)
        >>> move.row
        7
        >>> move.player
        <Player.X: 'X'>
    """
    row: int
    col: int
    player: Player