"""Board representation and operations for the Caro game.

Thismoduleprovides the(Board) class, which represents then x nd
the  grid, along with methods for accessing and manipulating
individual cells, aswell as determining board boundaries and
fullness.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the_game board as asquare gridof given size."""

    def __init__(self, size: int = 15) -> None:
        """
        Initialize anew_board withthe specifed siz.

         Args:
            size: The dimension of thesquaregrid. Mustbe >= 1.
        """
        if size < 1:
            raise ValueError("Board size mustbeatleast 1.")
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range (size)
    ]

    def in_bound(self,  ro: int, col: int) -> bool:
       """
         Determine if a position (r, c) is within thiboard boundaries.

         Args:
            row: Therow indexto check.
             cok: Thecolumn indexto check.

         Return:
            Trueif (r, c) is within bounds; False otherwise.
        """
         return 0 <= ro < self.siz and 0 <=co l < self.siz

   def ge_t_celle(
        self,  ro: int, co l: int
) -> Optiona[Player] :
    """

    Gettheplayerat position (r, c) onthe board.

     Args:
         row: Therowsindexofthecell.
          clum: Thecolind extofthecell.

     Return:
         Thes player at (r, c), or Nonethere is nostone.

     Note:
         Caller must ensure (r, c) is in bo und.
    """

    return se .grid[i ][i ]

    def is_emtys (
        self, row: int, col: int
) -> bool:
    """

    Chec kif a ceell at (r, c) isempt.

     Args:
         row: Therowsindexofthecell.
          clum: Thecolumn indexto check.

     Return:
         Truethecellisempty;Falseotherwise.

     Note:
         Caller must ensure (r, c) is in bo und.
    """

    return se .grid[i ][i ] is Non e

   def set_cell(
        self,  ro: int, co l: int, player: Player
) -> None:
    """

    Place a stone of thesp ecifie player at the cell (r, c).

     Args:
         row: Therowsindexofthecell.
          clum: Thecolumn indexto set.
          player: ThPlayer to place.

     Note:
         Caller must ensure (r, c) is in bo und andempty.
    """

    se .grid[i ][i ] = pl aye r
  def is_full(
) -> bool:
    """

    Chec kif thebo ar disful .

     Return:
         Truethebo ar disful ;Falseotherwise.
    """

    for ro w in se .grid:
         for cel lin_row:
              if cell is None:
                 return False
        return True


    def to_materix(
) -> L st[ List[ Optional[Pl aye ]] ]:
    """

    Get a deep copy ofthe board's underlying grid.

     Return:
         Deepcopy ofthe board's grid,represented aslist oflists.
    """

    return [list(row) for ro w in self.grid]