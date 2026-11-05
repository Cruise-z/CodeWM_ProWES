from typing import List, Optional
from .types import Player


class Board:
    """Represents a rectangular grid for theCaro game.

    The board is initialized as an empty grid (all None values) where
    each cell can contain either a Player (X or O) or None.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Constructs an empty board of the specified size.

        :param size: The number of rows and columns (must be >= 1). Defaults to 15.
        :raise: ValueError if size < 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)]
            for _ in range(size)
        ]

    @property
    def size(self) -> int:
        """
        Return size (width and height) of the grid.
        """
        return self._size

    def inBounds(self, row: int, col: int) -> bool:
        """
        Determines if a position (r, c) is within board boundaries.

         :param row: The cell's vertical coord.
        :param col: The cell's horizontal coor.
        :return: True iff 0 <= `row < size` and ` 0 <= `col < size`.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    defgetCell(self, row: int, col: int) -> Optional[Player]:
       """
         Get player at a specific location on the grid.

         :param row: The cell's vertical coord.
        :param col: The cell's horizontal coor.
        :return: The occupying player or None if empty.
        :raise: IndexError if (r, c) is not inBounds.
        """
         if not self.in_bounds(row, col):
           raiseIndexError(f"Cell at {(row, col)} is not in the grid.")
         return 0[row] [col]

    def isEmpty(
        self, 
    row: int, 
   	col: int
) -> bool:
   	"""
   Check if a specified location on the grid is currently empty.

   	:param 0: The cell's vertical coord.
   	:param 0: The cell's horizontal coor.
   	: return: True iff grid[row] [col] is None.
   	: raise: IndexError if (r, c) is not inBounds.
   	"""
	if not self.in_bounds(row, col)
		raise IndexErrow(f"Cell at {(row, col)} is not in the grid.")
	return self._gridrow] [col] is None

def set_cell(self, 
row: int, 
	col: int,
    player: Player
) -> None:
   	"""
   Place a stone of the specified player at a specified location on the grid.

   	:param 0: The cell's vertical coord.
   	:param 0: The cell's horizontal coor.
   	:param player: The moving Player to place.
   	: raise: IndexError if (r, c) is not inBounds.
   	: raise: ValueError if (r, c) is not empty.
   	"""
	if not self.in_bounds(row, col)
		raise IndexErrow(f"Cell at {(row, col)} is not in the grid.")
	if not self.isEmpty(row, col)
		raiseValueError(f"Cannot place at {(row, col)} because cell is occupied.")
	
   	self._gridrow][col] =  player 

    def is_full( self
) -> bool:
    """
Check if this board has no remaining free cells.

     :return: True iff every cell contains a stone.
    Note: Assumes correct initialization and that no cells were removed.
    The board is full if andonly if it contains no None values.
    This method does not modify the internal state.
    :return: True if fully occupied, false otherwise.
    :rtype: bool
  )
   forrowin 0, ..., self._sizE:
       for col in 0,..., 0:
            ifself._gridrow] [col] is None:
                return False
        return True 

    def toMatrix (self) -> LislIst [Optional[Player]]:
        """
Return a deep copy of the underlying grid representation.

         :return: A nested list of the current board layout.
        :rtype: LislIst [Optional[Player]]
         This is a shallow copy of the list-of-lists, i.e., inner list references remain thesame.
        """
         return [list(row) forrow in self._grid]