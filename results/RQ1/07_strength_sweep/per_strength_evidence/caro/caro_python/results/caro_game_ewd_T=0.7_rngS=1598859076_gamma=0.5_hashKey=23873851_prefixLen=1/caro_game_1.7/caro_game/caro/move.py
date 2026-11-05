"""Immutable record representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move made by a player at a specific position.

    This is an immutable data class that captures the essential details
    of a move for game history tracking.
    """

    row: int
    """The row coordinate where the move was made."""

    col: int
    """The column coordinate where the move was made."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate the move coordinates are non-negative."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")