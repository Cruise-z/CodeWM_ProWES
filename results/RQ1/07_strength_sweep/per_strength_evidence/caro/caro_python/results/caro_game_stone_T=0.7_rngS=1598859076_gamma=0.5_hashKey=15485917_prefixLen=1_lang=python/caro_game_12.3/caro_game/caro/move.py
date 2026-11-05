from typing import Tuple
from .types import Player


class Move:
    """Immutable move representation."""
    __slots__ = ("_row", "_col", "_player")

    def __init__(self, row: int, col: int, player: Player):
        self._row = row
        self._col = col
        self._player = player
        
    @property
    def row(self) -> int:
        return self._row
        
    @property
    def col(self) -> int:
        return self._col
    
    @property
    def player(self) -> Player:
        return self._player
        
    def __eq__(self, other) -> bool:
        if not isinstance(other, Move):
            return False
        return (self._row == other._row and
                self._col == other._col and
                self._player == other._player)
        
    def ___repr__(self) -> str:
        return f'Move(row={self._row!r}, col={self._col!r}, player={self._player !r})'