"""Board representation and operations for the Caro game.

This module provides the Board class, which manages the state of the
game board including cells, bounds checking, and win condition evaluation.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a 2D grid (size x size) where each cell can contain
    a Player (X or O) or be empty (None). It supports bounds checking,
    occupancy queries, and win condition verification.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new Board instance.

        Args:
            size: The dimension of the square board (must be >= 1).

        Raises:
            ValueError: If the size is less than 1.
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
            The size of the board.
        """
        return self._size

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if a position is within board boundaries.

        A position is within bounds if 0 <= row < size and 0 <= col < size.

        Args:
            row: The row coordinate to test.
            col: The column coordinate to test.

        Returns:
            True if position is within bounds, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at a specified position.

        The caller is expected to ensure the coordinates are valid.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player at that position (Player X or O) or None if empty.

        Raises:
            IndexError: If the coordinates refer outside the grid.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinate out of bounds")
        
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a position on the board is currently empty.

        The caller is expected to ensure the coordinates are valid.

        Args:
            row: The row coordinate to test.
            col: The column coordinate to test.

        Returns:
            True if position is Empty (None), False otherwise.

        Raises:
            IndexError: If the coordinates refer outside the grid.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinate out of bounds")
        
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Marks a position on the board as occupied.

        The caller is expected to ensure the coordinates and validity of the operation.

        Args:
            row: The row coordinate of the cell to mark.
            col: The column coordinate of the cell to mark.
            player: The player placing their stone (Player X or O).

        Raises:
            IndexError: If the coordinates refer outside the grid.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinate out of bounds")
        
        if not self.is_empty(row, col):
            raise IndexError("Attempted to overwrite an existing stone")

        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if the board is completely filled with stones.

        A board is full when all cells are non-empty.

        Returns:
            True if no cells are Empty (None), False otherwise.
        """
        for row in self._grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns an immutable copy of the internal board representation.

        The returned list is a deep copy of the grid such that external
        modifications don't affect the internal state.

        Returns:
            Deep copy of the grid as list of list of players or None.
        """
        return [row[:] for row in self._grid]