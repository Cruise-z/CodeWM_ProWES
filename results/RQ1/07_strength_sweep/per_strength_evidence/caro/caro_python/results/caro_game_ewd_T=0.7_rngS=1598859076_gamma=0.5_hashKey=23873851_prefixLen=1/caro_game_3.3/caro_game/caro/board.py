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

    The board is a square grid of configurable size (default 15x15) where
    each cell can either be empty (None) or contain a player's mark (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (number of rows/columns).
                  Must be at least 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional['Player']]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying a cell at the specified coordinates.

        This method assumes the coordinates are valid (in bounds).
        Call `in_bounds()` first if uncertain about coordinates.

        Args:
            row: The row index (zero-based).
            col: The column index (zero-based).

        Returns:
            The Player who occupies the cell or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set a cell to be occupied by a player.

        This method assumes the cell is valid and empty (checked externally).
        Call `in_bounds()` and `is_empty()` before calling this.

        Args:
            row: The row index (zero-based).
            col: The column index (zero-based).
            player: The player whose mark will occupy the cell.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within the board boundaries.

        Args:
            row: The row index (zero-based).
            col: The column index (zero-based).

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is currently unoccupied.

        This method assumes the coordinates are valid (in bounds).
        Call `in_bounds()` first if uncertain about coordinates.

        Args:
            row: The row index (zero-based).
            col: The column index (zero-based).

        Returns:
            True if the cell contains None, indicating it is empty; False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if no cell contains None, meaning all cells are occupied;
            False if any cell is empty.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Get a deep copy of the board as a nested list.

        Returns:
            A new nested list with the same structure and contents
            as the internal grid representation.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]