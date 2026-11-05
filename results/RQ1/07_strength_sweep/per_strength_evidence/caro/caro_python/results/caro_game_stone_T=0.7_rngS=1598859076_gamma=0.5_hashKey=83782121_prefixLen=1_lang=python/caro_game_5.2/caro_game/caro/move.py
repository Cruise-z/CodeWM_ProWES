"""
Data structure for storing move history in the Caro game.

This module defines the Move data class, which captures the essential
information about each move made during a Caro game session.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    Each move is characterized by its row and column coordinates,
    and the player who made the move. The move is immutable after
    creation to ensure historical integrity.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate that the move attributes are of correct types."""
        if not isinstance(self.row, int):
            raise TypeError("Move row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("Move col must be an integer")
        if not isinstance(self.player, Player):
            raise TypeError("Move player must be a Player instance")