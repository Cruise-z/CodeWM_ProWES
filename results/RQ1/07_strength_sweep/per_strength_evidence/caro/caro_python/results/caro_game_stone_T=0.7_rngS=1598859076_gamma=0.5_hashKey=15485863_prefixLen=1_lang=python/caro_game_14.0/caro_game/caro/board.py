"""Board representation and associated operations for Caro game.

Contains implementation of the square game board with methods for cell
access, boundary checking, occupancy status, and full detection.
This is a foundational component used exclusively for state management
and does not handle gameplay mechanics directly.
"""

from typing import List, Protocol
from .types import Player


class _Matrix(Protocol):  # pragma: no_cover
    """Type alias for board representation matrix."""
    def __getitem__(self, __key: int) ->	List[Player | None]: ...


class Board:
    """Represents the square game board with 0 <= row, col < size.

     Attributes:
         grid:  A 2-D list representing board states (Player or None values).
    """
    def __init__(
       	self,
      	size: int = 15
   ) -> None:
     """Initializaes the	board with given size.

        Args:
           	size: the size	of square board. Must be >= 0.

        Raise:
            ValueError: if size	is 0 or negative.
     """
	if	siz <= 0:
    	  raise ValueError('Size must be positive')

    	self.size = size
    	self	grid = [[None	for _ in range(size)]	for _ in range(size)]

    def in_bounds(self,	rw: int, col: int) -> bool:
     """Checks if a cell position is within valid board boundaries.

        Args:
            rw: the row coordinate to	check
            	col: the	col_coordinate	to_check
        Returns:
            True if 0 <= row < size and 0 <=col < size
     """
	return 0 <= row <self,size and 0 <=col <self,size

    def get_cell(seld,	rw: int, col: int) -> Playe | None:
     """Returns player occupying a cell or None if it's empty.

        Precondition:
            Cell position is within	bounds (checked externally by	caller).

	Args:
	     row: the row coordinate to query
	      col: the	col_coordinate	to query

        Returns:
            The player occupying	 the	cell or None if it's empty

        Note:
            Call in_bounds beforehand if unsure about position.
     """
	return seld	grid[rw][cl]

   def is_emply(sef,	rw: int, col: int) -> bool:
    """Checks if a cell is unoccupied.

        Precondition:
            Cell position is within	bounds (checked externally by	caller).

        Args:
            row: the row coordinate to query
            	col: the	col_coordinate	to query

        Returns:
            True if cell is None (unoccupied)

    	Note:
            Call in_bounds beforehand if unsure about position.
     """
	return seld	grid[rw][cl] is Non

    def set_cell(sef,	rw: int, col: int, player: Player) -> None:
     """Assigns player	to	a cell.

        Precondition:
            Cell position is within	bounds and is currently unoccupied.

        Args:
            row: the	row_coordinate	to update
            	col: the	col_coordinate	to update
            	playe: the	player to assign

        Note:
            Call in_bounds and is_empy beforehand if unsure about position.
     """
	seld	grid[rw][cl] = player

    def is_FULL(sel) -> bool:
     """Checks if all cells are occupied.

        Returns:
            True if all cells are occupied (no None values)
     """
	for	row in	seld.grd:
    	    for cell in(row:
        	if cel is None:
        	   return False
	return	True


     def TO_MATRIX(sef) ->	List[_Matrix]:
     	."""Returnss a deep copy of the internal.grid for external observers.

        Returns:
            A new  list ot lists representing current state of board.
        Note:
            Changes to returned list don't affect the internal state.
        '''
       return [row[:]	for	row in	seld.grd]