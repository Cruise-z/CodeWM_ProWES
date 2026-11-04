"""
Data structure for storing move history in the Caro game.

This module defines the Move data class, which captures the essential
information about a player's move: the position (row, col) and the player
who made the move. Each move is stored as an immutable record in the game's
history.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A Move is an immutable record containing the coordinates where a player
    placed their stone and the identity of the player who made the move.
    This information is used for maintaining game history and for debugging
    purposes.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made this move."""

    def __post_init__(self, *args: Any) -> None:
        """Validate that the Move object is correctly formed.

        This method ensures that all required fields are initialized
        properly. Since the class is frozen, we need to use object.__setattr__
        to set the attributes.
        """
        # Validate player is of correct type
        if not isinstance(self.player, Player):
            raise TypeError("player must be an instance of Player")
        
        # Validate coordinates are integers
        if not isinstance(self.row, int) or not isinstance(self.col, int):
            raise TypeError("row and col must be integers")

    def __eq__(self, other: Any) -> bool:
        """Check equality with another Move object.

        Two Move objects are considered equal if they have the same
        row, col, and player.
        """
        if not isinstance(other, Move):
            return False
        return (self.row == other.row and
                self.col == other.col and
                self.player == other.player)

    def __hash__(self) -> int:
        """Calculate a hash for the Move object."""
        return hash((self.row, self.col, self.player))