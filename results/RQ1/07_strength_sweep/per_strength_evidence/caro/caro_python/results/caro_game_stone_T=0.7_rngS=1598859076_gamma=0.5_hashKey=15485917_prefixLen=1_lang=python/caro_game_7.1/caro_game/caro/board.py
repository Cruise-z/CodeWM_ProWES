"""Board representation and operations for the Caro game.

This module provides the Board class, which manages the game grid,
provides utility methods for bounds checking, cell occupancy,
and determines if the board is full.
"""

from typing import List, Optional, final
from .types import Player


@final
class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, typically 15x15,
    with cells that can be empty or occupied by a Player.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the given size.

        Args:
            size: The dimension of the square board (default 15).

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within bounds, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific board location.

        Assumes the caller has ensured the position is within bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that cell, or None if empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a board cell is currently empty.

        Assumes the caller has ensured the position is within bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a board cell to a specific player.

        Assumes the caller has ensured the position is within bounds
        and that the cell is currently empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player placing their mark.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if all cells in the board are filled.

        Returns:
            True if no cells are None, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        Useful for observers or external inspection of the current board
        without direct access to the internal state.

        Returns:
            A nested list representing the current board layout.
        """
        return [row[:] for row in self._grid]