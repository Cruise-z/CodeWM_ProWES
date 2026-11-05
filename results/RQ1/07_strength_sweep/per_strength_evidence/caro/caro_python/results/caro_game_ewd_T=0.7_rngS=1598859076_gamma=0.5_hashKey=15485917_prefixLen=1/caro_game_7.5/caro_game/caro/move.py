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
            row: The row coordinate where the stone was placed (integer).
            col: The column coordinate where the stone was placed (integer).
            player: The player (Player.X or Player.O) that placed the stone (Player enum).
        """
        self.row: int = row
        self.col: int = col
        self.player: Player = player

    def __eq__(self, other: object) -> bool:
        """Checks equality with another object.

        Two Moves are equal if they have identical coordinates and same player.

        Args:
            other: The object to compare with this move.

        Returns:
            bool: True if `other` is a Move with matching row, col, and player; otherwise False.
        """
        if not isinstance(other, Move):
            return False
        return (self.row == other.row and
                self.col == other.col and
                self.player == other.player)

    def __repr__(self) -> str:
        """Returns an official string representation of the Move.

        Useful for debugging purposes to display the internal state clearly.

        Returns:
            str: A string describing this move, including row, col, and player details.
        """
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __hash__(self) -> int:
        """Returns hash value based on the coordinates and player.

        Required for Move to be used in sets or as keys in dicts (e.g. if needed elsewhere later).
        The hash is calculated only from immutable fields for proper behavior.

        Returns:
            int: Hash value derived from the combination of row, col, and player attributes.
        """
        return hash((self.row, self.col, self.player))