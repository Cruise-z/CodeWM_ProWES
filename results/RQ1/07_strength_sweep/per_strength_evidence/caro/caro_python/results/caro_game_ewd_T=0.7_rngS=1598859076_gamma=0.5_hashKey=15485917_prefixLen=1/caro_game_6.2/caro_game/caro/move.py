"""Immutable move record for tracking game moves."""

from dataclasses import dataclass
from typing import Literal

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates where the stone was placed
    and which player placed it.

    Attributes:
        row: The row index of the move (0-based).
        col: The column index of the move (0-based).
        player: The player who made the move (Player.X or Player.O).
    """

    row: int
    col: int
    player: Player