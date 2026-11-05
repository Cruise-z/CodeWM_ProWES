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
    
    This frozen dataclass stores all immutable information about 
    a single played stone: its position (row, col) and the player.
    
    This class does not perform any validation and
    is intended to record successful moves only.
    """
    row: int
    col: int
    player: Player