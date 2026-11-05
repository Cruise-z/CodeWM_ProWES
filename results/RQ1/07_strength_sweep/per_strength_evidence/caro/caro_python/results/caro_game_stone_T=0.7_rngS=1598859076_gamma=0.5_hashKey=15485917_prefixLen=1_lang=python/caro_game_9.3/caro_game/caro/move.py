"""Immutable move representation for the Caro game.

Each move records the coordinates where a player placed their stone.
"""

from typing import Tuple
from caro.types import Player


class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates (row, col) where a player placed
    their stone, along with which player made the move.
    """

    def __init__(self, row: int, col: int, player: Player):
        """
        Initialize a.Move.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.
            player: The player who made the move.
        """
        self.row = row
        self.col = col
        self.player = player

    def __eq__(self, other) -> bool:
        """
        Determine if two Moves are equal.

        Two Moves are considered equal if they have the same row, col, and player.

        Args:
            other: The other move to compare with.

        Returns:
            True if moves are equal, False otherwise.
        """
        if not isinstance(other, Move):
            return False
        return (self.row == other.row and
                self.col == other.col and
                self.player == other.player)

    def __repr__(self) -> str:
        """
        Return a string representation of the move.

        Returns:
            String representation of the move.
        """
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __hash__(self) -> int:
        """
        Return a hash value for the move.

        Allows Move objects to be used as keys in dictionaries or elements in sets.

        Returns:
            Hash value based on the move attributes.
        """
        return hash((self.row, self.col, self.player))