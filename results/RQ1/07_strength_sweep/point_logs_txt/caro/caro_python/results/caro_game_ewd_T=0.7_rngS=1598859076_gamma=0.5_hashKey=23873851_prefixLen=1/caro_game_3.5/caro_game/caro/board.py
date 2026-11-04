"""Board representation and operations for the Caro game.

This module provides the Board class to manage the game grid, including
cell state management, bounds checking, and full detection.
"""

from typing import List, Optional, cast
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default 15x15) where
    each cell can contain a player's mark (X or O) or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                  Must be at least 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific cell.

        Args:
            row: The row index (0-based).
            col: The column index (0-based).

        Returns:
            The player occupying the cell, or None if empty.

        Note:
            Caller must ensure that row and col are within bounds.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to a player's mark.

        Args:
            row: The row index (0-based).
            col: The column index (0-based).
            player: The player whose mark will occupy the cell.

        Note:
            Caller must ensure that row and col are within bounds
            and that the cell is currently empty.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: The row index (0-based).
            col: The column index (0-based).

        Returns:
            True if both indices are within valid range, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently unoccupied.

        Args:
            row: The row index (0-based).
            col: The column index (0-based).

        Returns:
            True if the cell is None, False otherwise.

        Note:
            Caller must ensure that row and col are within bounds.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        # Check each row and column for None
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new 2D list with the same contents as the board grid.
        """
        # Create a deep copy of the grid
        matrix: List[List[Optional[Player]]] = []
        for row in self.grid:
            new_row: List[Optional[Player]] = []
            for cell in row:
                new_row.append(cell)
            matrix.append(new_row)
        return matrix