"""Immutable move representation for the Caro game.

This module defines the Move data structure used to track moves made during gameplay.
Each Move encapsulates the coordinates where a stone was placed and which player placed it.
"""

from typing import Tuple
from .types import Player


class Move:
    """Represents a single move made by a player on the board.

    A Move is an immutable record that captures the essential information about
    a single placement: row, column, and the player who made the move.

    This is designed as an immutable record to prevent accidental mutation
    during game history recording, and supports equality comparison for
    testing consistency of game progression.

    Example usage:
        move = Move(7, 8, Player.X)
    """

    def __init__(self, row: int, col: int, player: Player):
        """Initializes a new Move instance with position and player.

        Args:
            row: The board row index where the stone was placed (integer).
            col: The board column index where the stone was placed (integer).
            player: The Player enum value representing which player placed the stone (Player.X or Player.O).
        """
        self.row: int = row
        self.col: int = col
        self.player: Player = player

    def __eq__(self, other: object) -> bool:
        """Checks equality with another object."""
        if not isinstance(other, Move):
            return NotImplemented
        return (
            self.row == other.row and
            self.col == other.col and
            self.player == other.player
        )

    def __repr__(self) -> str:
        """Returns an unambiguous representation of the Move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __hash__(self) -> int:
        """Returns hash value based on the components."""
        return hash((self.row, self.col, self.player))