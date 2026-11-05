"""Board representation and operations for the Caro game.

This module provides the Board class which manages the game grid,
provides methods for accessing and updating board cells, and
determines board boundaries and emptiness.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, typically 15x15.
    Each cell can contain either a Player's stone or remain empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the given size.

        Args:
            size: The dimension of the square board (default is 15)

        Raises:
            ValueError: If the size is less than 1
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column coordinates are within board boundaries.

        Args:
            row: The row index to check
            col: The column index to check

        Returns:
            True if both coordinates are valid (within 0 <= index < size), False otherwise
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the Player at the specified position on the board.

        Assumes the coordinates are valid (in bounds). Use in_bounds() to validate
        before calling this method.

        Args:
            row: The row index of the cell
            col: The column index of the cell

        Returns:
            The Player at that position, or None if empty
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific board cell is currently empty.

        Assumes the coordinates are valid (in bounds). Use in_bounds() to validate
        before calling this method.

        Args:
            row: The row index of the cell
            col: The column index of the cell

        Returns:
            True if cell is None (empty), False otherwise
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific board cell with the given player's stone.

        Assumes the coordinates are valid (in bounds) and that the cell is currently empty.
        These assumptions can be asserted using in_bounds() and is_empty() prior to this call.

        Args:
            row: The row index of the cell
            col: The column index of the cell
            player: The player placing their stone
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells of the board are filled.

        Returns:
            True if no cells are empty (None), False otherwise
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        Useful for examining or logging the state of the board outside the engine.

        Returns:
            A nested list representing the current board state
        """
        return [row[:] for row in self._grid]