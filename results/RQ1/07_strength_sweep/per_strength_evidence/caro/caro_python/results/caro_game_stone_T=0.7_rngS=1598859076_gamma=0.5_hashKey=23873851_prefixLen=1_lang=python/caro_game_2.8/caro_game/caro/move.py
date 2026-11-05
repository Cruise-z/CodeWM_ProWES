"""Immutable move record for tracking game actions.

This module defines the Move dataclass which represents a single move
in the Caro game, storing the player who made the move along with the
coordinates of the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move consists of a player and the coordinates (row, col) where
    that player placed their stone. This is an immutable record used
    to track game history.
    """

    row: int
    """The row coordinate where the move was made."""

    col: int
    """The column coordinate where the move was made."""

    player: Player
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate the move parameters after initialization.

        Ensures that the row and column coordinates are non-negative,
        which is a requirement for valid board positions.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Coordinates must be non-negative")