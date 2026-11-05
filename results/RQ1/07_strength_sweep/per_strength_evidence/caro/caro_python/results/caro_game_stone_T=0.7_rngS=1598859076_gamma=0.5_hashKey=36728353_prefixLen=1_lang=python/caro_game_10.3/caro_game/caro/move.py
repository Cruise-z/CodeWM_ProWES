"""Record class for capturing move history in Caro game.

Each move is immutable and contains row, column, and playing player.
Used for game replay, analysis, and state reconstruction.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single caro move.

    Stores the position where a player took a turn.
    """

    row: int
    """Row index (0-based) on the board grid."""

    col: int
    """Column index (0-based) on the board grid."""

    player: Player
    """Player who executed this move."""