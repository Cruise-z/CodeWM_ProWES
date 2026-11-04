"""Board representation and operations for the Caro game.

This module provides the Board class which manages the game grid, including
cell state management, bounds checking, and full-board detection.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size where each cell can contain
    a player's stone or be empty. The default size is 15x15.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new game board.

        Args:
            size: The size of the square board (default 15)

        Raises:
            ValueError: If size is less than 1
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check
            col: The column coordinate to check

        Returns:
            True if coordinates are within valid range, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row coordinate
            col: The column coordinate

        Returns:
            The Player who occupies the cell, or None if empty

        Note:
            Caller must ensure coordinates are within bounds
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row coordinate
            col: The column coordinate

        Returns:
            True if cell is empty (contains None), False otherwise

        Note:
            Caller must ensure coordinates are within bounds
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to contain the given player's stone.

        Args:
            row: The row coordinate
            col: The column coordinate
            player: The player whose stone to place

        Note:
            Caller must ensure coordinates are within bounds and cell is empty
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells are occupied, False otherwise
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board grid.

        Returns:
            A new 2D list representing the current board state
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]