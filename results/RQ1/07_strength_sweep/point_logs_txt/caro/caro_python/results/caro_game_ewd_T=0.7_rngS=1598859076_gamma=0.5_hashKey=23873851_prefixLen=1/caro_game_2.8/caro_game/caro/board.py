"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid structure
and related operations such as cell access, bounds checking, and occupancy
detection.
"""

from typing import List, Optional


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of configurable size (default 15x15) where
    each cell can either contain a player's mark (X or O) or be empty (None).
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
        
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[str]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[str]:
        """Get the content of a cell at the specified position.

        Args:
            row: The row index (0-based)
            col: The column index (0-based)

        Returns:
            The player ('X' or 'O') if the cell is occupied, None if empty.

        Note:
            This method assumes the position is valid (in bounds).
            Callers are responsible for ensuring bounds checking.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: str) -> None:
        """Set a cell to contain the specified player's mark.

        Args:
            row: The row index (0-based)
            col: The column index (0-based)
            player: The player's mark ('X' or 'O')

        Note:
            This method assumes the position is valid (in bounds and empty).
            Callers are responsible for ensuring validations.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: The row index to check
            col: The column index to check

        Returns:
            True if the position is valid (within [0, size)), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified position is empty.

        Args:
            row: The row index (0-based)
            col: The column index (0-based)

        Returns:
            True if the cell is None, False if it contains a player mark.

        Note:
            This method assumes the position is valid (in bounds).
            Callers are responsible for ensuring bounds checking.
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

    def to_matrix(self) -> List[List[Optional[str]]]:
        """Create a deep copy of the board's grid as a list of lists.

        Returns:
            A new 2D list with the same contents as the internal grid.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]