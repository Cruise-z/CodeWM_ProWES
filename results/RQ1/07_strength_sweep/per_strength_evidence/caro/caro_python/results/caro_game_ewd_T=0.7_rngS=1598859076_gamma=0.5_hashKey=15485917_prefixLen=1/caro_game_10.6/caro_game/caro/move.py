"""Immutable move representation for the Caro game.

Each move records the coordinates where a player placed their stone
and which player placed it.
"""

from typing import Tuple
from caro.types import Player


class Move:
    """Immutable representation of a single move in the Caro game.

    A move is defined by the coordinates (row, col) where a stone was placed
    and the Player who made the move.

    This is an immutable class, meaning its attributes cannot be changed
    once instantiated. It implements proper comparison methods for use
    in collections like lists and sets.

    Example usage::

       >>> player = Player.X
        >>> move = Move(7, 8, player)
        >>> move.row, move.col, move.player
        (7, 8,<Player.X: 'X'>)
    """

    def __init__(self, row: int, col: int, player: Player):
        """
        Constructs a new Move instance with provided coordinates and player.

        :param row: The row index where the stone was placed (integer).
        :param col: The column index where the stone was placed (integer).
        :param player: The Player ('X' or 'O') who made the move (Player enum).
        """
        self.row: int = row
        self.col: int = col
        self.player: Player = player

    def __eq__(self, other: object) -> bool:
        """
        Determines if two Moves are equal based on position (row, col) and player.

        :param other: The other move instance being compared.
        :returns: True if this move has identical coordinates and same player; otherwise false.
        """
        return (
            isinstance(other, Move) \
            and other.row == self.row \
            and other.col == self.col \
            and other.player is self.player
        )

    def __hash__(self) -> int:
        """
        Computes a hash value based on the coordinates and player.

         :returns: Hash of the combination row, col, and.player.
        """
        return hash((self.row, self.col, self.player))

    def __repr__(self) -> str:
        """
         :returns:a string representation of the.Move object for debugging purposes.
        """
        return f'Move(row={self.row}, col={self.col}, player={self.player})'