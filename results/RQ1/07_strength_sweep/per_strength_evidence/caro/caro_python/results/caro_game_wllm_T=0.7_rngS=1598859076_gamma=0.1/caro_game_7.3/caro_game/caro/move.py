"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import NoReturn

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move made in the Caro game.

    A move records the player who made it, and the coordinates (row, col) of the cell played.
    """

    row: int
    col: int
    player: Player