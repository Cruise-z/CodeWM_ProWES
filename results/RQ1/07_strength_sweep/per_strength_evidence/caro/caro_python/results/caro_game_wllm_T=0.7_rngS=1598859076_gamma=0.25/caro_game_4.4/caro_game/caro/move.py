"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move made in the game.

    A move consists of a row index, column index, and the player who made it.
    This data structure is used to track the history of moves in a game.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate that the player is not None."""
        if self.player is None:
            raise ValueError("Player cannot be None")