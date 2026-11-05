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

    player: Final[Player]
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Ensure the player is a valid enum instance."""
        if not isinstance(self.player, Player):
            raise TypeError("player must be an instance of Player enum")