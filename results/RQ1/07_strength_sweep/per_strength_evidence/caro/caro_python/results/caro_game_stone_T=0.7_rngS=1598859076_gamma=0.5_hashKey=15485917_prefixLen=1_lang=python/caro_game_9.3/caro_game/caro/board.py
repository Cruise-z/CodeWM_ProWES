"""Board representation and operations for the Caro game.

This module provides the Board class, which represents the game board
and contains all operations for managing stone placements and checking
board states.
"""

from typing import List, Optional
from caro.types import Player


class Board:
    """Represents the_game board for the Caro game.

    The board is a rectangular grid (size x size) where each cell can contain
    a stone belonging to a specific player or remain unoccupied (None).

    The board supports bounds checking,cell queries, and board-wide status
    information.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize an empty board of the specified size.

        The board is initialized with all cells set to None, indicating
        they are unoccupied.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)]
            for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Determine if coordinates (row, col) are valid for this board.

        Valid coordinates satisfy 0 <= row < size and 0 <= col < size.

        Args:
            row: The row coordinate to test.
            col: The column coordinate to test.

        Returns:
            True if coordinates fall inside board boundaries, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def _validate_coordinates(self, row: int, col: int) -> None:
        """
        Helper method that asserts coordinates (row, col) are valid.

         Raises ValueError if coordinates fall outside board boundaries.

         Args:
             row: The row coordinate to validate.
             col: The column coordinate to validate.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Coordinate out-of-bound: row={row}, col={col}. "
                             f"Must be between 0 and {self._size - 1}")

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
         Get player at a specific location on the board.

         This method does not validate whether the coordinates
         provided correspond to a valid cell; callers must ensure
         coordinates pass in_bound checks.

         Args:
             row: The cell's_row.
             col: The cell's column.

         Return:
             The occupying player or None if cell is vacant.
        """
        	self._validate_coordinates(row, col)
        	return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        	"""
        Determine if a specific board cell is currently unoccupied.

         This method does not validate whether the coordinates
         provided correspond to a valid cell; callers must ensure
         coordinates pass in_bound checks.

         Args:
             row: The cell's_row.
            	col: The cell's column.

         Return:
             True if cell is None, False otherwise.
        """
        	self._validate_coordinates(row, col)
        	return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        	"""
        Place a stone of the specified player at a specific board cell.

         This method does not validate whether the coordinates are valid
         or the cell is currently empty; callers must ensure these conditions.

         Args:
             row: The cell's_row.
            	col: The cell's column.
            	player: The_who is to place the stone.
        """
        	self._validate_coordinates(row, col)
        	if not self.is_empty(row, col):
       	         raise ValueError(f"Cell at ({row}, {col}) is already occupied.")
        	self._grid[row][col] = player

    def is_full(self) -> bool:
        	"""
        Determine if this board has no remaining free cells.

         Return:
             True if _no empty_cells_remain, False otherwise.
        """
        	for i in range(self._size):
       	     for j in range(self._size):
       	          if self._grid[i][j] is None:
                	return False
       	return True

   def to_matrix(self) -> List[List[Optional[Player]]]:
        	"""
        Create  a_deepcopy of the internal board representation.

         Return:
             A newly created nested list representing the current board _status.
        """
        	return [row[:] for row in self._grid]