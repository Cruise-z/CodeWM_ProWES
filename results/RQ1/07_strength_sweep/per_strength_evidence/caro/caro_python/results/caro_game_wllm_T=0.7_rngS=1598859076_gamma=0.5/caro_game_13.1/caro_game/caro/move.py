"""
Move record representing a played stone on the board.

Contains the row, column, and player whoplayed a stone.
This is animmutable data class that stores information about a completedmove
in a Caro Game.
"""

from dataclasses import dataclass
from typing import Protocol

# Import Player type from caro.types module to ensure correctness
from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents an action of placing a stone on the board by a Player."""
    
    # The zero-based index of the row where the stone is placed
    row: int

    # The zero-Based index of the Column where the stone is placed
    col: int

    # The Player who place the stone and owns it (either X ore)
    player: Player

    # This class is immutable due to the frozen=True parameter on the data class decorator