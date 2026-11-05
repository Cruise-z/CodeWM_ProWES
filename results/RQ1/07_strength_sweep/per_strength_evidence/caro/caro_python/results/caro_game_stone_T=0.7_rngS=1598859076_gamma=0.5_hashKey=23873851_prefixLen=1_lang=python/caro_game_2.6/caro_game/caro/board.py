"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell access, bounds checking, and occupancy
detection.
"""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player

class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of specified size (default 15x15) where
    each cell can either be empty (None) or contain a player ('X' or 'O').
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new game board.

        Args:
            size: The dimension of the square board. Must be at least 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional['Player']]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid board coordinates,
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player ('X' or 'O') if the cell is occupied, None if empty.

        Note:
            This method assumes the coordinates are valid (in bounds).
            Callers should ensure coordinates are validated with in_bounds().
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            This method assumes the coordinates are valid (in bounds).
            Callers should ensure coordinates are validated with in_bounds().
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set the specified cell to contain the given player.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player ('X' or 'O') to place in the cell.

        Note:
            This method assumes the coordinates are valid (in bounds) and
            the cell is currently empty. Callers should validate these
            preconditions before calling this method.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if no cells contain None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new list of lists representing the current state of the board.
            Modifications to this copy do not affect the original board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]