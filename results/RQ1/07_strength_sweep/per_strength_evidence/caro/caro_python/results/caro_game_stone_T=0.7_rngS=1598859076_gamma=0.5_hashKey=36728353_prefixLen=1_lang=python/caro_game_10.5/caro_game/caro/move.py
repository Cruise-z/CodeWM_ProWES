"""Record class for capturing move history in Caro game.

Each move is immutable and contains row, column, and playing player.
Used for game replay, analysis, and state reconstruction.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in Caro game.

    A move is characterized by the position (row, col) on board
    and the player who placed there.
    """

    row: int
    col: int
    player: Player