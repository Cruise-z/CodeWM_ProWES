"""Immutable move records for tracking game history in the Caro game.

Each Move represents a single placement made by a player during gameplay.
"""

from typing import Tuple
from .types import Player


class Move:
    """Immutable representation of a single move in the Caro game.

    A move is defined by the coordinates where a stone was placed and
    the player who made the move. It is primarily used for recording
    game history.
    """

    __slots__ = ("_row", "_col", "_player")

    def __init__(self, row: int, col: int, player: Player):
        """Initializes a new Move instance.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.
            player: The player who made the move.
        """
        self._row = row
        self._col = col
        self._player = player

    @property
    def row(self) -> int:
        """Gets the row coordinate of this move."""
        return self._row

    @property
    def col(self) -> int:
        """Gets the column coordinate of this move."""
        return self._col

    @property
    def player(self) -> Player:
        """Gets the player associated with this move."""
        return self._player

    def __eq__(self, other: object) -> bool:
        """Checks equality with another object.

        Two Moves are equal if they have identical coordinates and
        were made by the same player.

        Args:
            other: The object to compare with.

        Returns:
            True if this move is equal to the other move, False otherwise.
        """
        if not isinstance(other, Move):
            return False
        return (
            self._row == other.row and
            self._col == other.col and
            self._player == other.player
        )

    def __repr__(self) -> str:
        """Returns an official string representation of this move.

        The representation shows the coordinates and who made the move.

        Returns:
            String representation of the move in the form
            "Move(row=<value>, col=<value>, player=<value>)"
        """
        return f"Move(row={self._row!r}, col={self._col!r}, player={self._player!r})"