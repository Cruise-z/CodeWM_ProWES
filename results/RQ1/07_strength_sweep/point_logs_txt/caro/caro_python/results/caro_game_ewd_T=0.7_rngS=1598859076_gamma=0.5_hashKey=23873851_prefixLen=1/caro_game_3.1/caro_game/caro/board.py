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
            The player who occupies the cell, or None if empty.

        Note:
            This method assumes that (row, col) is within bounds.
            Callers are responsible for ensuring bounds validation.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player whose stone will occupy the cell.

        Note:
            This method assumes that (row, col) is within bounds and empty.
            Callers are responsible for ensuring validations.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a cell position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within the board dimensions, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently unoccupied.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            This method assumes that (row, col) is within bounds.
            Callers are responsible for ensuring bounds validation.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Get a deep copy of the board's grid as a matrix.

        Returns:
            A new nested list structure containing the same player references
            as the original grid, preserving immutability of internal state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]