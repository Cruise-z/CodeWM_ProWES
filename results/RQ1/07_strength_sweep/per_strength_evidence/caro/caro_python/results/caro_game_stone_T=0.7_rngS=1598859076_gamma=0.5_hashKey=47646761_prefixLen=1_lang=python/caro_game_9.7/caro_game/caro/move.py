"""
Immutable record for move history tracking.

This module contains the Move dataclass that captures a player's move
including row, column, and Player identity. It is used to record
each move in the CaroGame's history.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the CaroGame.
    
    A Move is an immutable record consisting of a player and a board position.
    Each successful move is stored in the CaroGame's history as a Move instance.
    
    Attributes:
        row (int): Row index of the board position where this move occurred.
        col (int): Column index of the board position where this move occurred.
        player (Player): The player who made this move.
    """
    row: int
    col: int
    player: 'Player'