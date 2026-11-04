"""
Data structure for storing move history in the Caro game.

This module defines the Move class, which is used to记录 game moves
and track the sequence of play during a Caro game.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    Each move is stored as a record containing the coordinates where the
    move was played and the player who made the move. The record is immutable
    to ensure the integrity of the game's move history.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate move coordinates.

        Ensure that both row and column coordinates are non-negative integers.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative.")