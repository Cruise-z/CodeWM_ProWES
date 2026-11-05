"""Immutable record for capturing move history in Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in Caro game.

    Stores the position where a player made their move and who made it.
    This information is recorded in history for replay and analysis.
    """

    row: Final[int]
    """Row index (0-based) where the move was played."""

    col: Final[int]
    """Column index (0-based) where the move was played."""

    player: Final[Player]
    """Player who executed this move."""