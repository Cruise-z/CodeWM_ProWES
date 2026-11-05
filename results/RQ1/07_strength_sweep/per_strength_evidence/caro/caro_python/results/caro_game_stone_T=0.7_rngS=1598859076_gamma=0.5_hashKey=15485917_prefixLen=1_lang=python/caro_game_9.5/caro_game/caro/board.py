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
            The size as an int.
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
        to a valid cell on the grid.

        Args:
            row: The row index to retrieve from.
            col: The column index to retrieve from.

        Return:
            The Stone occupying the cell, or None if empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks whether a position is currently unoccupied.

        The caller is expected to ensure the coordinates refer
        to a valid cell on the grid.

        Args:
            row: The row index to test.
            col: The column index to test.

        Return:
            True if cell is None, False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a position on the grid, placing the given player's stone.

        The caller is expected to ensure the coordinates refer
        to a valid and currently empty cell. Violation of these
        conditions leads to unspecified behavior.

        The method does not validate anything internally.

        Args:
            row: The destination row index.
            col: The destination column index.
            player: The Stone to place at this cell.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if any cell remains empty.

        Return:
            True if all cells are filled, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Creates a deep copy of the internal board representation.

        Return:
            An independent 2D list representing the current board
        """
        # Using list comprehensions for a shallow copy of the outer list
        return [list(row) for row in self._grid]