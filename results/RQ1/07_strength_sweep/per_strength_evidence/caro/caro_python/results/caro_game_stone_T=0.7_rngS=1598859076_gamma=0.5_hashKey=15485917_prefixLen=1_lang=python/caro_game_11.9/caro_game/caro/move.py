from typing import Tuple
from .types import Player


class Move:
    """Immutable record of a caro move.

    A move consists of a position (row, col) on the board and
    the Player making the move.
    """

    def __init__(self, row: int, col: int, player: Player):
        self.row = row
        self.col = col
        self.player = player
        
    def __eq__(self, other) -> bool:
        if not isinstance(other, Move):
            return False
        return (self.row == other.row and
                self.col == other.col and
                self.player == other.player)
        
    def __repr__(self) -> str:
        return f'Move(row={self.row}, col={self.col}, player={self.player})'