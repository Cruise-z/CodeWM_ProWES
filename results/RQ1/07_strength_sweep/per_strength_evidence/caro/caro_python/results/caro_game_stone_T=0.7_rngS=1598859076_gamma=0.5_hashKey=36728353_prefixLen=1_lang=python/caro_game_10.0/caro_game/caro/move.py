"""Record class for capturing move history in Caro game.

Each move is immutable and contains row, column, and the player who made it.
Used for replaying game sequences and tracking game progression.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a singlemove in Caro game.

    Stores the position where a Player made their move.
    """

    row: int
    col: int
    player: Player