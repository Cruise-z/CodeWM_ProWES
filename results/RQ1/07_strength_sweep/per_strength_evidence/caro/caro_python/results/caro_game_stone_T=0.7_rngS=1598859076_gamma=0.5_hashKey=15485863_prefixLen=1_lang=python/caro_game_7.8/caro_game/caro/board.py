"""Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board
and its operations, maintaining a grid of Player values or None.
"""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty
    with all cells set to None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: Final[int] = size
        # Create an initial empty grid
        self.grid: Final[List[List[Player | None]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a cell position is within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if (row, col) is within the valid board range, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the value of a cell at the specified coordinates.

        Args:
            row: The row coordinate to query.
            col: The column coordinate to query.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified coordinates is currently unoccupied.

        Args:
            row: The row coordinate to query.
            col: The column coordinate to query.

        Returns:
            True if cell is unoccupied (None), False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player stone in the specified cell.

        Args:
            row: The row coordinate to set.
            col: The column coordinate to set.
            player: The player whose stone will be placed.

        Precondition:
            Cell at (row, col) must be within the bounds and currently unoccupied.
        """
        # These preconditions should be validated in the calling logic
        # We don't validate them again to keep this function efficient
        # But we document assumptions for callers
        # (caller must guarantee in_bounds and is_empty)
        # The caller should validate these conditions before this call
        
        # Set cell
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells in the grid have been filled.

        Returns:
            True if every cell contains a player, False otherwise.
        """
        # Scan through all cells
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a deep copy of the internal state of the grid.

        Returns:
            A new matrix (list of lists) reflecting the state of the grid.
        """
        # Create new list structure to prevent mutation of the original
        return [row[:] for row in self.grid]