"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a move made in the game.

    Attributes:
        row: The zero-based row index of the move.
        col: The zero-based column index of the move.
        player: The player who made the move.
    """
    row: int
    col: int
    player: Final[Player]