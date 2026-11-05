"""Immutable record for storing move history in the Caro game."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by its row and column coordinates on the board
    and the player who made the move.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate that the move's player is a valid Player instance."""
        if not isinstance(self.player, Player):
            raise TypeError("player must be an instance of Player")