"""Move record for Caro game history.

Each move is recorded as an immutable tuple containing the row, column,
and player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a caro move.

    Stores the position where a player made a move and who made it.
    This data structure is suitable for history logging and replay.
    """

    row: int
    """Row index (0-based) on the board where the move was played."""

    col: int
    """Column index (0-based) on the board where the move was played."""

    player: Player
    """The player who executed this move."""