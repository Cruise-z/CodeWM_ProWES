"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Literal

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates where a stone was placed and
    which player placed it.

    Attributes:
        row: The row index of the move.
        col: The column index of the move.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player