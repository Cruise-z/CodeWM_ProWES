"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid structure
and all operations related to cell access, bounds checking, and occupancy.
"""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of specified size (default 15x15) where each
    cell can either be empty (None) or contain a player's stone (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new game board.

        Args:
            size: The size of the square board (default 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional['Player']]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying a cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if empty.

        Note:
            This method assumes the cell is within bounds; callers must ensure
            bounds checking via in_bounds() first.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on the cell.

        Note:
            This method assumes the cell is within bounds and empty;
            callers must ensure validations via in_bounds() and is_empty() first.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a cell coordinate is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the cell coordinates are valid, False otherwise.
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
            This method assumes the cell is within bounds; callers must ensure
            bounds checking via in_bounds() first.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]