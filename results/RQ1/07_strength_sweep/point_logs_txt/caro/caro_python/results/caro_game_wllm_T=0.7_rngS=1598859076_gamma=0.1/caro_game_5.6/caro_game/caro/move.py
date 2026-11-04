"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import NoReturn

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move records the position played and which player made the move.
    """

    row: int
    """The row index of the move."""

    col: int
    """The column index of the move."""

    player: Player
    """The player who made the move."""