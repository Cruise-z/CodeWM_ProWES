"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells. Each cell can either be empty (None) or occupied
by a player (Player.X or Player.O).
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of configurable size (default 15x15).
    Each cell can be empty (None) or occupied by a player (Player.X or Player.O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The size of the square board (default 15).
                  Must be a positive integer.

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize with None values for empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        This method assumes the coordinates are within bounds.
        If they are not, behavior is undefined.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        This method assumes the coordinates are within bounds.
        If they are not, behavior is undefined.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        This method assumes the coordinates are within bounds and the cell is empty.
        If these assumptions are not met, behavior is undefined.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.
            player: The player to set in the cell (Player.X or Player.O).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with pieces.

        Returns:
            True if the board has no empty cells, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This provides a snapshot of the board state suitable for external viewing
        without exposing direct access to internal mutable data.

        Returns:
            A new list of lists representing the board grid.
        """
        # Create a deep copy of the grid
        return [row.copy() for row in self.grid]