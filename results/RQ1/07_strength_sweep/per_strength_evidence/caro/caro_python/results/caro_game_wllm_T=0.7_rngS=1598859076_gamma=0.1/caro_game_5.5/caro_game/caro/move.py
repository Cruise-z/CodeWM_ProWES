"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import NoReturn

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move records the position (row, col) where a player placed their stone.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made the move."""