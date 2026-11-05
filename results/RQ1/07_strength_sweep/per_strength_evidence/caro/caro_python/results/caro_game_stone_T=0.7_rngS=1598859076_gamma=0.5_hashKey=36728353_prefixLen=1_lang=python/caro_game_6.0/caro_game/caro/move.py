"""Immutable record for capturing move history in Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in Caro game.

    Stores the position where a player made their move and which player it was.
    """

    row: Final[int]
    """Row index of the move (0-based)."""

    col: Final[int]
    """Column index of the move (0-based)."""

    player: Final[Player]
    """Player who made the move (Player.X or Player.O)."""