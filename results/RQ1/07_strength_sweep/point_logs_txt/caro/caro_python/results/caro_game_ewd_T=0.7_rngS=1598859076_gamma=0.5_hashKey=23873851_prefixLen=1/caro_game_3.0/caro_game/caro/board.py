"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell access, bounds checking, and occupancy
detection.
"""

from typing import List, Optional, cast
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size, initially filled with None
    values representing empty cells. Players can place stones on empty cells
    to form lines of five or more to win.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default is 15).
        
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
        """Get the player occupying a cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The Player who occupies the cell, or None if empty.

        Requires:
            Cell coordinates must be within bounds (checked by in_bounds).
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player who will occupy the cell.

        Requires:
            Cell coordinates must be within bounds (checked by in_bounds).
            Cell must be empty (checked by is_empty).
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a cell coordinate is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently unoccupied.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the cell is None, False otherwise.

        Requires:
            Cell coordinates must be within bounds (checked by in_bounds).
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cell contains None, False otherwise.
        """
        # Check all rows and columns
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new 2D list with the same structure and contents as the internal grid.
        """
        # Create a deep copy of the grid
        return cast(List[List[Optional[Player]]], 
                   [row[:] for row in self.grid])