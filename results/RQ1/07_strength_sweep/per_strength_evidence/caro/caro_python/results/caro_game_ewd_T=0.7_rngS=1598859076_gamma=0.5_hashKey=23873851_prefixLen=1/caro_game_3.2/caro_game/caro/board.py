"""Board representation and operations for the Caro game.

This module provides the Board class which represents the game board,
managing its size, cell states, and related operations such as
bounds checking, occupancy testing, and full board detection.
"""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default 15x15) where
    each cell can either be empty (None) or contain a player's stone.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (must be >= 1).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional['Player']]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying a cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if empty.

        Requires:
            Cell coordinates must be within bounds (checked by in_bounds).
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player whose stone will occupy the cell.

        Requires:
            Cell coordinates must be within bounds and empty (checked by game engine).
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if a cell is currently unoccupied.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is None, indicating it's empty.

        Requires:
            Cell coordinates must be within bounds (checked by in_bounds).
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Determine if all cells in the board are occupied.

        Returns:
            True if no cells contain None, meaning the board is full.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Provide a deep copy of the internal grid representation.

        Returns:
            A new 2D list with the same contents as the internal grid.
        """
        # Create a deep copy of the grid
        matrix: List[List[Optional['Player']]] = []
        for row in self.grid:
            matrix.append(row[:])  # Shallow copy of each row
        return matrix