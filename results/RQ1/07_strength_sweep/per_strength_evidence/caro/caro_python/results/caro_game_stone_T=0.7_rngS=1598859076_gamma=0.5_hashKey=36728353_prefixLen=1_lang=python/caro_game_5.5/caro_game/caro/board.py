"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state queries.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size where each cell can be
    None (empty), Player.X, or Player.O. The grid is initialized with
    None values for all cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new square board of the specified size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid bounds [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently occupying a cell.

        This method requires that the position is in bounds.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player who owns the cell, or None if the cell is empty.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        This method requires that the position is in bounds.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell contains None, False otherwise.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in a given cell.

        This method requires that the position is in bounds and empty.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player to place in the cell.

        Raises:
            IndexError: If the position is not in bounds.
            ValueError: If the position is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell that is not empty")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        This is typically used for inspecting or serializing the board state.

        Returns:
            A new 2D list with the current board content.
        """
        return [row[:] for row in self.grid]