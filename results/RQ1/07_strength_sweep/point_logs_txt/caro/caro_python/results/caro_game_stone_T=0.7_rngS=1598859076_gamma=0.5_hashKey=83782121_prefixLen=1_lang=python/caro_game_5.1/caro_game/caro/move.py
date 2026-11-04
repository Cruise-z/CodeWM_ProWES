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
    placed their stone and the identity of that player. This data structure
    is used to track the sequence of gameplay in the MoveHistory.
    """

    row: int
    """The row coordinate where the move was made."""

    col: int
    """The column coordinate where the move was made."""

    player: Player
    """The player who made this move."""

    def __post_init__(self, *args: Any) -> None:
        """Validate that row and col are non-negative integers."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative integers.")