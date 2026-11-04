"""Immutable record representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position."""

    row: int
    """Row index where the move was made."""
    
    col: int
    """Column index where the move was made."""
    
    player: Final[Player]
    """Player who made the move."""