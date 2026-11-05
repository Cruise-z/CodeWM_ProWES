"""Immutable move representation for the Caro game.

Each move records the coordinates where a player placed their stone.
"""

from typing import Tuple
from .types import Player


class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates (row, col) where a player placed
    their stone, along with which player made the move.
    """

    def __init__(self, row: int, col: int, player: Player):
        """Initialize a new Move.

        Args:
            row: The row coordinate where the stone was placed.
            col: The column coordinate where the stone was placed.
            player: The player (Player.X or Player.O) who made the move.
        """
        self.row = row
        self.col = col
        self.player = player

    def __eq__(self, other) -> bool:
        """Check equality with another move."""
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )

    def __repr__(self) -> str:
        """Return a string representation of the move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __hash__(self) -> int:
        """Return a hash value for the move."""
        return hash((self.row, self.col, self.player))