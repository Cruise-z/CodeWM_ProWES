"""Immutable record for capturing move history in Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in Caro game.

    Stores the position where a player made their move and who made it.
    """

    row: Final[int]
    """Row index (0-based) of the played position."""
    
    col: Final[int]
    """Column index (0-based) of the played position."""
    
    player: Final[Player]
    """Player who performed this move."""