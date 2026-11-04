"""Immutable move record for tracking game history.

This module defines the Move dataclass used to record each move made
during a Caro game, including the position and player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in a Caro game.

    A move is characterized by its position on the board (row, col)
    and the player who made the move. This is an immutable record
    intended for use in game history tracking.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate the move attributes after initialization.

        Ensures that the row and column coordinates are non-negative,
        which is a reasonable constraint for a board game.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")