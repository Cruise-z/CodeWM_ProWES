"""Board representation and operations for the Caro game.

This module provides the Board class which represents the game board,
managing the grid state, bounds checking, cell occupancy, and full detection.
"""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size, initially filled with None
    values indicating empty cells. Players can place stones on empty cells,
    and the board tracks these placements.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The size of the square board (default is 15).
                  Must be a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional["Player"]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional["Player"]:
        """Get the player occupying the specified cell.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The Player who occupies the cell, or None if the cell is empty.
            Requires that (row, col) are in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
            Requires that (row, col) are in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row coordinate of the cell to set.
            col: The column coordinate of the cell to set.
            player: The player who will occupy the cell.

        Raises:
            ValueError: If the cell is not within bounds or is already occupied.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Coordinates ({row}, {col}) are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional["Player"]]]:
        """Get a deep copy of the board's grid.

        Returns:
            A new list of lists containing the same player references as the internal grid.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]