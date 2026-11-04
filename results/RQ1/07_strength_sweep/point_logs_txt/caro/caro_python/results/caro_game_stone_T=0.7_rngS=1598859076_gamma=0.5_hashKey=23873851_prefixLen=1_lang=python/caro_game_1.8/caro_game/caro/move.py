"""Immutable move record for tracking game history.

This module defines the Move dataclass used to record each move made
during a Caro game. Each move contains the position where the stone was placed
and which player made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in a Caro game.

    A move consists of a row and column position on the board and the player
    who made the move. This class is immutable to ensure game history remains
    consistent and can be safely shared and compared.
    """

    row: int
    """The row coordinate where the move was made."""

    col: int
    """The column coordinate where the move was made."""

    player: "Player"
    """The player who made this move."""

    def __post_init__(self) -> None:
        """Validate move coordinates are non-negative."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")