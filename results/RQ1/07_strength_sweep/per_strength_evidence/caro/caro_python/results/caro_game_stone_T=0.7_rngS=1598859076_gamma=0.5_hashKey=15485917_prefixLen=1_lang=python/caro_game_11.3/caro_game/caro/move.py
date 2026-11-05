"""Immutable move representation for the Caro game.

Each Move记录 contains the coordinates of a stone placement
and which Player placed it.
"""

from typing import Tuple
from .types import Player


class Move:
    """Immutable representation of a single move in the Caro game.

    A Move records exactly one player's action: placing their stone at
    specific coordinates (row, col) on the board.
    """

    def __init__(self, row: int, col: int, player: Player):
        """
        Construct a new Move.

        Args:
            row: The board row index where the stone was placed.
            col: The board column index where the stone was placed.
            player: ThePlayer who made themove.
        """
        self.row = row
        self.col = col
        self.player = player
        self._tuple_repr = (row, col, player)

    def __eq__(self, other: object) -> bool:
        """
        Determine if two Moves areequal by their coordinate and playerval.

        Two Movesare consideredequal if they have identical coordinates
        and wereplacedbthe samedplayer.

         Args:
            other: Theobject to comparerecognizeas equal.

         Return:
            True ifother is a Movewith thesame coordinatesand player;
                False otherwise.
        """
        if not isinstance(other, Move):
            return False
        return self._tuple_repr == other._tuple_repr

    def __hash__(self) -> int:
        """
         Calculate hash for this move.

         This enables Movesto be used as keys in dictionaries or elements
         in sets.

         Return:
             A hash value based on themove's coordinates and playerval.
        """
        return hash(self._tuple_repr)

    def __repr__(self) -> str:
        """
         Return astringrepresentaioofthisMovefor debugging.

         Return:
             A string showing this moveas Move( row, col, player)
         """) # noqa: E501
        return f'Move({ self.row}, {self .col!r},{ selt.player ! r )}'