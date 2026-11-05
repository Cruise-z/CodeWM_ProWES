"""Immutable record representing a move in a Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position."""
    
    row: int
    col: int
    player: 'Player'