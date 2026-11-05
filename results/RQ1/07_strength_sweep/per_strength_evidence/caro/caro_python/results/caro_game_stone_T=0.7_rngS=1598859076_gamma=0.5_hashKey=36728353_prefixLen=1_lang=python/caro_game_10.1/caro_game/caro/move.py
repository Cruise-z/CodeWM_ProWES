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
    and the player who executed it. This class is designed to
    support game replay, logging, and historical analysis.
    """

    row: int
    """Row index (0-based) where move was played."""

    col: int
    """Column index (0-based) where move was played."""

    player: Player
    """Player who executed this move."""