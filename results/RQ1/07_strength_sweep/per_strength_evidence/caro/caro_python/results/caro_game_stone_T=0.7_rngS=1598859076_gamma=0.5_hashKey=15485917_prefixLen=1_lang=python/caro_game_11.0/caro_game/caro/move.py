"""Immutable move representation for the Caro game.

Each move records the coordinates where a stone was placed and
the player who made the move.
"""

from typing import Tuple
from .types import Player


class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the coordinates (row, col) where a stone
    was placed and the Player who made the move. It is an immutable record.
    """

    def __init__(self, row: int, col: int, player: Player):
        self.row = row
        self.col = col
        self.player = player
        self._tuple_repr = (row, col, player)

    def __eq__(self, other) -> bool:
        if not isinstance(other, Move):
            return False
        return self._tuple_repr == other._tuple_repr

    def __hash__(self) -> int:
        return hash(self._tuple_repr)

    def __repr__(self) -> str:
        return f"Move(row={self.row}, col={self.col}, player={self.player})"