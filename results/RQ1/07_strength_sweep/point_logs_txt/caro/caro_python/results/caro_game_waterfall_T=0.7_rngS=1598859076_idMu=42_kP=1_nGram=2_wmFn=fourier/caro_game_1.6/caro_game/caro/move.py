"""Data structure for recording game moves."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    Each move is recorded with its coordinates and the player who made it.
    This is an immutable data class, ensuring consistency in game history.
    """

    row: Final[int]
    """The row index of the move on the board."""

    col: Final[int]
    """The column index of the move on the board."""

    player: Final[Player]
    """The player who made this move."""