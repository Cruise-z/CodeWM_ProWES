"""Immutable record for capturing move history in Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in Caro game.

    Stores the position where a player made their move along with which player
    made it. This is used to track game history.

    Attributes:
        row: Vertical coordinate of the move (0-based index).
        col: Horizontal coordinate of the move (0-based index).
        player: Player who made the move (Player.X or Player.O).
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]