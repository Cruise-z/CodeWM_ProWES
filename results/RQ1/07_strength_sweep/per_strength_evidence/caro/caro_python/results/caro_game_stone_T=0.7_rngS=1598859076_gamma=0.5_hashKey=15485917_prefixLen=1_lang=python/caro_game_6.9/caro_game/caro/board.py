"""Board representation and operations for the Caro game.

This module provides the Board class, which represents the game board
and contains all operations for managing stone placements, bounds
checking, and detecting when the board is full.
"""

from typing import List, Optional, final
from .types import Player


@final
class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, typically 15x15,
    initialized with empty cells represented as None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the given size.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid (within 0 <= row < size and
            0 <= col < size), False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific board location.

        Assumes the coordinates have already been checked for bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at that position, or None if empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific board location is currently empty.

        Assumes the coordinates have already been checked for bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific board location to the given player.

        Assumes the coordinates have already been checked for bounds
        and that the cell is currently empty.

        Args:
            row: The row index.
            col: The column index.
            player: The player placing their stone.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no remaining empty spaces.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        Useful for displaying or inspecting the current board state
        without modifying the underlying data.

        Returns:
            A nested list representing the current board state.
        """
        return [row[:] for row in self._grid]