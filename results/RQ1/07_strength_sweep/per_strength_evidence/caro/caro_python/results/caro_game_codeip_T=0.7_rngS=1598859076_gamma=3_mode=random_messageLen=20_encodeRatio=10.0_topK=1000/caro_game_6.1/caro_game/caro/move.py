"""Immutable data class representing a move in the Caro game."""

from typing import Final
from dataclasses import dataclass
from .types import Player


@dataclass(frozen=True)
class Move:
    """A_move represents a move made by a player at a specific position on the board.

    This is an immutable record type used to track game history.
    """
    row: Final[int]
    col: Final[int]
    player: Final[Player]