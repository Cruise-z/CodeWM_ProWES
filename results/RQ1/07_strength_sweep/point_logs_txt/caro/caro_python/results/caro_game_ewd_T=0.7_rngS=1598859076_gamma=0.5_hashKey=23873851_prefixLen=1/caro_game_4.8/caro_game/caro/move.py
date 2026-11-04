"""Immutable record representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position."""

    row: int
    """The row index where the move was made."""
    
    col: int
    """The column index where the move was made."""
    
    player: Player
    """The player who made this move."""