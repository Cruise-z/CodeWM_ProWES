"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell access, bounds checking, and occupancy
detection.
"""

from typing import List, Optional, cast
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of configurable size (default 15x15) where
    each cell can either be empty (None) or contain a player's mark (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new game board.

        Args:
            size: The number of rows and columns in the square board.
                  Must be positive.
        """
        if size < 1:
            raise ValueError("Board size must be positive")

        self.size = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Requires that the cell coordinates are within bounds.
        This method does not perform bounds checking itself.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Requires that the cell coordinates are within bounds.
        This method does not perform bounds checking itself.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to contain the given player.

        Requires that the cell coordinates are within bounds and the cell is empty.
        This method does not perform bounds or emptiness checking.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player whose marker should be placed in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the entire board is full.

        Returns:
            True if no cells contain None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid.

        Returns:
            A new list of lists representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]