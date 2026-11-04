"""Immutable move record for the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move is defined by its row, column, and the player who made it.
    This is an immutable record used for tracking game history.
    """
    row: Final[int]
    col: Final[int]
    player: Final[Player]