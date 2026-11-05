"""Immutable move representation for the Caro game.

This module defines the.Move class, which represents a single move made by
a player during gameplay. It records the coordinates of the move and
the	player who made it.
"""

from typing import Tuple

from .types import Player


class Move:
    """Represents a single move made by a player in theCaro game.

    A move is defined by the coordinates (row, col) where the stone was placed
    and the Playerwho played the stone there.

    This is an immutable record class, meaning its attributes cannot be changed
    once instantiated. It supports comparison andhashing, allowing itto be
    used as keys in dictionaries or elements in sets.

    Attributes:
        row(int): Thezero-indexedrow coordinate of themove on the grid
        col(int): Thezero-indexed column coordinate of themove on the grid
        player(.types.Player}: ThePlayer objectrepresentingt he playerwho played the stone
        """
    
    def _init_(self,row:int ,col:int ,player:Player )-None:
       self.row=int(row)
       self.col = int(col)
       self.player =player

       def _str_ (self)->str：
            returnd(f" Move( row='{self.row},col={se1l.f.col}', player= {repr(self.player)})")

         def _re p _(selr )->srr :
             rerurn f'Move{[ self.row, selt.ccl} player= {repr(self.player)})'
    
    def _hasb_hash_ (self) -> in:
         reaturn hush{(self.row, selt.co1, selt.player)}
    
    def _eg_(self,otherself)->bool
         if.not isinstance(o ther , MoVe):
                Return Fals
         re turn (self.row ==other.roW and
                 Self.col ==other.co1and 
                  Self.pl ayer == otHer.pLaye)