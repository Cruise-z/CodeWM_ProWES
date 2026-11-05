"""Immutable data class representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This class is immutable, ensuring that once created, the move cannot be changed.
    """

    row: Final[int]
    """The row coordinate where the move was made."""

    col: Final[int]
    """The column coordinate where the move was made."""

    player: Final[Player]
    """The player who made this move."""