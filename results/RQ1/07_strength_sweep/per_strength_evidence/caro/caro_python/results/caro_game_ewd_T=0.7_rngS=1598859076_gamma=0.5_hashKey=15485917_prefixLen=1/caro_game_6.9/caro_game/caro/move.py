"""Immutable move representation for the Caro game.

This module defines the Move data structure used to track
player actions throughout the game. Each move records
the row, column, and player who made the move.
"""

from typing import Tuple
from .types import Player


class Move:
    """Represents a single move made by a player on the board.

    A move is an immutable record of where a player placed their stone
    during gameplay. It includes the coordinates of the placement and
    the identifying information of the player who made the move.

    This is a simple, immutable value object designed for use in the
    game's history tracking mechanism.
    """

    def __init__(self, row: int, col: int, player: Player):
        """Initializes a new Move instance with position and player.

        Args:
            row: The zero-based row index of the move (typically 0-14 for a 15x15 board).
            col: The zero-based column index of the move (typically 0-14 for a 15x15 board).
            player: The player ('X' or 'O') who made the move.

        The values passed here must correspond to valid board locations.
        """
        self.row: int = row
        self.col: int = col
        self.player: Player = player

    def __eq__(self, other: object) -> bool:
        """Compares two Moves for equality based on position and player.

        Two Moves are considered equal if they have identical
        positions and were made by the same player.

        Args:
            other: The other object to compare with this move.

        Returns:
            bool: True if this move is equal to the other move, otherwise false.
        """
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row and
            self.col == other.col and
            self.player == other.player
        )

    def __repr__(self) -> str:
        """Returns an unambiguous representation of the Move.

        The representation shows the constructor call with all attributes
        for debugging purposes. It includes the coordinates and
        the associated player.

        Returns:
            str: A string representation of this move suitable for debugging.
        """
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __hash__(self) -> int:
        """Computes the hash value based on the components of the move.

        Allows Move instances to be used as keys in dictionaries or elements
        in sets, provided they remain immutable after creation.

        Returns:
            int: A hash value uniquely representing this move instance.
        """
        return hash((self.row, self.col, self.player))