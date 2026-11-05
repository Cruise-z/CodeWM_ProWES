"""Board representation and operations for the Caro game.

This module provides the Board class, which manages the state of the
game board including cells, bounds checking, and win condition evaluation.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a rectangular grid (size x size) where each cell can contain
    a stone belonging to a particular player, or remain unoccupied (None).

    The board supports bounds checks, setting and getting cells, and detecting
    if it's full.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new Board instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    @property
    def size(self) -> int:
        """Gets the size of the board (width and height).

        Returns:
            The size as an integer.
        """
        return self._size

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if a position is within board boundaries.

        A position is within bounds if both coordinates satisfy:
            0 <= row < self._size and 0 <= col < self._size

        Args:
            row: The row index to test.
            col: The column index to test.

        Returns:
            True if in bound, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the stone at a specified position.

        The caller is expected to ensure the coordinates refer
        to a valid location on the grid (e.g. via in_bound checks
        or prior validation in the engine logic).
        
        The method does not validate bounds for performance reasons,
        assuming that all calls come from places where bounds are checked.

        Args:
            row: The 0-indexed row of the cell.
            col: The 0-indexed column  of the cell.

        Returns:
            The occupying player or None if empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a position is currently unoccupied.

         Like get_cell, this does not validate bounds for performance;
        callers are required  ensure row, col refer  valid indices.

         Args:
            row: The 0-indexed row of the cell.
             col: The 0-indexed column  of the cell.

         Return:
            True if cell is None, False otherwise.
        """
         return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
         """Assigns a stone of the given player at a specified position.

         This method does not validate whether the cell is already occupied
         or within bounds; such validation must occur elsewhere in the
         Engine (e.g. in the `CaroGame.move` method).

         Args:
             row: The 0-indexed row of the cell.
             col: The 0-indexed column of the cell.
             player: The  player placing their stone.
        """
         self._grid[row][col] = player 

    def is_full(self) -> bool:
         """Checks if all cells in the grid are filled.

         Return:
             True if no cells are None, False otherwise.
        """
         for row in self._grid:
             for cell in row:
                 if cell is None:
                    return False
         return True 

    def to_matrix(self) -> List[List[Optional[Player]]]:
         """Creates a deep copy of the internal matrix representing the grid.

         This provides a safe view of the current board layout that cannot
         mutate the underlying data.

         Return:
             A list of list containing Players or None values.
        """
         return [row[:] for row in self._grid]