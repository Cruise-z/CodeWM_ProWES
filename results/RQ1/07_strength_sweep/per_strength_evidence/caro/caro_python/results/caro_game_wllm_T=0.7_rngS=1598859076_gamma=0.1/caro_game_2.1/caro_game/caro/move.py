"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Record of a move made in the game.
    
    Attributes:
        row: The row coordinate of the move.
        col: The column coordinate of the move.
        player: The player who made the move.
    """
    row: int
    col: int
    player: 'Player'