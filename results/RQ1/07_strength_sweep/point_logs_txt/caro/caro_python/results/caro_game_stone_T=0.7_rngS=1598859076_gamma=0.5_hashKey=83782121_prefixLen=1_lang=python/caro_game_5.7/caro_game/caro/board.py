"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells, each containing either a player token or None.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a grid of cells, each of which can contain a player's token
    or be empty. The board has a fixed size and supports operations to check
    cell validity, query cell contents, and modify cell contents.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The number of rows and columns in the board. Defaults to 15.
                Must be a positive integer.

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        self.size: int = size
        # Initialize an empty grid of the specified size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are within the board's dimensions,
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific position on the board.

        This method assumes the coordinates are within bounds. Callers
        should verify coordinates with in_bounds() first if uncertainty exists.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player at that cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently empty.

        This method assumes the coordinates are within bounds. Callers
        should verify coordinates with in_bounds() first if uncertainty exists.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to contain the given player's marker.

        This method assumes the coordinates are within bounds and the cell
        is currently empty. Callers should verify preconditions with
        in_bounds() and is_empty() first.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player whose marker to set in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check whether all cells on the board have been filled.

        Returns:
            True if every cell contains a player's marker, False otherwise.
        """
        return all(all(cell is not None for cell in row) for row in self.grid)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board grid.

        This provides a snapshot of the board state suitable for external
        observation or serialization purposes.

        Returns:
            A new 2D list representing the board grid.
        """
        # Create and return a deep copy of the grid
        return [row.copy() for row in self.grid]