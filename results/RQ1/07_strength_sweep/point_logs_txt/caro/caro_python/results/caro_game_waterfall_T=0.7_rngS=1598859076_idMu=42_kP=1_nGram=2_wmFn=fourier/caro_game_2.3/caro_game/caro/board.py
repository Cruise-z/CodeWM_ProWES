"""Board representation and operations for the Caro game."""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initialized with empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The number of rows/columns in the square board (default: 15).
                  Must be a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: Final[int] = size
        # Initialize the grid with None values representing empty cells
        self.grid: List[List[Player | None]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid (within the board), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
            Precondition: The row and col indices must be in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
            Precondition: The row and col indices must be in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player who occupies the cell.

        Precondition: The row and col indices must be in bounds and the cell must be empty.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Get a deep copy of the board's grid for external observation.

        Returns:
            A new list of lists representing the current state of the board.
        """
        # Return a deep copy to prevent external mutation of the internal grid
        return [row[:] for row in self.grid]