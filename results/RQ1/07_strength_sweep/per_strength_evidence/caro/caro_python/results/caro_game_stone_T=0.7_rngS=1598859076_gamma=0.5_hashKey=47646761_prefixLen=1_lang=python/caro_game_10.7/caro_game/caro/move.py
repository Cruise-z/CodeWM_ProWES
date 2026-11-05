"""
Immutable record for move history tracking.

This module contains the Move dataclass that captures a player's move
including row, column, and Player identity. It is used to record
each move in the CaroGame history.
"""

from dataclasses import dataclass
from typing import Protocol

from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Record of a player's move in the CaroGame.
    
    This immutable class stores all relevant information about 
    a single played stone: its position (row, col) and the player.
    
    Attributes:
        row (int): Row index of the move (0-based from top).
        col (int): Column index of the move (0-based from left).
        player (Player): Either Player.X or Player.O who played the move.
    """
    row: int
    col: int
    player: Player