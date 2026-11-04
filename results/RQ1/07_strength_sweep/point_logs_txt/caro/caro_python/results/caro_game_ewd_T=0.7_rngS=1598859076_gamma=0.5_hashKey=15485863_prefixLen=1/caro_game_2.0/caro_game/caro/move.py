"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by its row, column, and the player who made it.
    This class is immutable to ensure history integrity.
    """
    row: Final[int]
    col: Final[int]
    player: Final[Player]