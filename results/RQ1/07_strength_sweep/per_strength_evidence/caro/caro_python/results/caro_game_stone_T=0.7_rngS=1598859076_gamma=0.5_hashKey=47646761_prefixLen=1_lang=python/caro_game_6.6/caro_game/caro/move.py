"""
Immutable record representing a move in the Caro game.

This module provides the Move dataclass which encapsulates information about
a single move made during the game, including the player who made it and
the coordinates of the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.
    
    A move consists of the row and column coordinates where a player placed their stone,
    and the player who made the move.
    """
    row: int
    col: int
    player: 'Player'