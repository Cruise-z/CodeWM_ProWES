"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Literal

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the coordinates where a stone was placed
    and which player placed it.
    """

    row: int
    """The row index where the stone was placed."""

    col: int
    """The column index where the stone was placed."""

    player: Player
    """The player who made the move."""