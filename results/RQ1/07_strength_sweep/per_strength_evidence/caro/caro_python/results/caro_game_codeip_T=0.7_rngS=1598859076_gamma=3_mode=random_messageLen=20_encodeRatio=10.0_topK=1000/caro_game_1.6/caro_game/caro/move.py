"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move consists of a row, column, and the player who made it.
    This is an immutable record used for game history tracking.
    """
    row: Final[int]
    col: Final[int]
    player: Final[Player]