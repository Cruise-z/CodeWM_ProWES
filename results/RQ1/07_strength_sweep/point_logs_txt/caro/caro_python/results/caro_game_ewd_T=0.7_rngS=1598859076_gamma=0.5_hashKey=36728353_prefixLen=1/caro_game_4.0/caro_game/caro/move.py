"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a player's move.

    Attributes:
        row: The row coordinate of the move.
        col: The column coordinate of the move.
        player: The player who made the move.
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]