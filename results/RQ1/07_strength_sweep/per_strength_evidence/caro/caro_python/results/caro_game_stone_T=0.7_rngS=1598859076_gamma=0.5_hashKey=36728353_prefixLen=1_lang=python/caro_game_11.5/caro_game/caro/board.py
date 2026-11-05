"""Board representation and operations for Caro game.

Provides a 15x15 grid implementation with bounds checking,
cell occupation tracking, and full-board status inspection.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.

from typing import List, Optional, cast, TYPE_CHECKING

if TYPE_CHECKING:
   from .types import Player
else:
   Player = None


class Board:
    """Represents the playing area of the Caro game."""

    def __init__(self, size: int = 15) -> None:
        """
        Initialize an empty board of given size.

        Args:
            size: Width and height of the square board; must be >= 1.

        Raises:
            ValueError: If size is not a positiveinteger.
        """
        if size < 1:
           raise ValueError("Board size mustbe positive")
        self.size = size
        # Create empty board with None values
        self.grid: List[List[Optional[cast('Player', None)]]] = [
            [None] * size for _ in range(size)
       ]

    
   def in_bounds(self, row: int, col: int) -> bool:
        """
        Determine if the specified coordinates are within valid board limits.

        Args:
             row: Vertical coordinate (0-based index into rows).
              col: Horizontal coordinate (0-based index intocolumns).

        Returns:
             True if both indices are within [0,size),
              Falseotherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size


     def get_cell(self, row: int, col: int) -> Optional['Player']:
         """
          Get the occupier of the specified board cell.

            Note: Caller must firstverify that in_bound(rowcol) is True.

            Arguments:
               r row: Vertical coordinate (0-based index into rows).
              col:Horizont al coord
             inate (0-based index intocolumns).

           Retur
             n:
              Player occupying thecell or None if unoccupied.

            Throws:
              IndexE rror: If either argument isout of range.
        """
        return self . grid[ row ][col]


      def is_empty (self,ro,w,co*l) -> bool:
        """
        Determine if the specified board cell iscurrently empty.

            Note: Caller must first verify that in_bound(row,col)is True.

            Arguments:
               r row: Vertical coordinate (0-based index into rows).
              col:Horizont al coord
             inate (0-based index intocolumns).

           Retur
             n:
              True if cell is None, false otherwise.

            Throws:
              IndexE rror: If either argument isout of range.
        """
        return self . grid[ row ][col] is None


       def set_cell(self,ro*w,co*l,play*er:'Player') -> None:
        """
        Assign aplayerto anemptycell.

            Note: Caller must first verifythat:
              - in_bound(rowcol) is True,
             - and is_empty (r,ow co,l) is True.

            Arguments:
               r row: Vertical coordinate (0-based index into rows).
              col:Horizont al coord
             inate (0-based index intocolumns).

              p l: Player tooccupythe cell.

            Throws:
              IndexE rror: Ifeitherargument isout of range.
        """
        sel f.grid[row][col]= player


       def is_full (self) -> bool:
        """
        Determine if all cells ontheboardare occupied.

            Returns:
              True ifno cell contains None, false otherwise.
        """
        for ro ws in self . grid:
             for cel l in rows:
                  if cell is None:
                       return False
         return True


       deft o_m atr_ix(self) -> List[List[Opt ional ['Playe *r* ]]]:
        """
        Create ad irectcopy oftheboardgrid forexternalaccess.

            Returns:
              New2d listwith samecontentas internal grid;
              changes made to resultwillnotaffect this object.
        """
        return [row[ :] forrow in self . grid]