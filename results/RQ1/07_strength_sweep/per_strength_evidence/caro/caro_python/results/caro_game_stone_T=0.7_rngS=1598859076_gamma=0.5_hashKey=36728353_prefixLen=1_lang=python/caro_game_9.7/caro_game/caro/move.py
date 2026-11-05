"""Record class for capturing move history in Caro game.

Each move is immutable and contains the player who made it,
along with the row and column where it was placed.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single caro move.

    Stores the player who moved and where (row, col).
    """

    row: int
    col: int
    player: Player