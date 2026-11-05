"""
Move record representing a played stone on the board.

Contains the row, column, and player who made the move.
This is animmutable data class that stores game history
and is used exclusively for reporting move sequences.
"""

from dataclasses import dataclass
from typing import Protocol

# Import Player type from caro.types module to ensure compatibility
from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents an action of placing a stone on the board by a Player."""
    
    # The zero-based index of the row where the stone is placed
    row: int

    # The zero-Based index of the Column where the stone is placed
    col: int

    # The Player who performed the Move
    player: Player

    # Optional: Define __slots__ to reduce memory overhead if many moves objects will exists