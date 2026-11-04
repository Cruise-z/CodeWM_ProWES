"""
Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell operations, boundary checks, and
detection of full boards.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .types import Player


class Board:
    """
    Represents the game board for a Caro game.

    The board is a square grid of configurable size (default 15x15) where
    each cell can either be empty (None) or occupied by a Player.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize the board with the specified size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Create an empty grid of the specified size
        self.grid: List[List["Player | None"]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid bounds [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Get the player occupying a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The Player occupying the cell, or None if empty.

        Raises:
            IndexError: If coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (None), False otherwise.

        Raises:
            IndexError: If coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
        Place a player's stone on a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player placing their stone.

        Raises:
            IndexError: If coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if the board has no empty cells left.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List["Player | None"]]:
        """
        Return a deep copy of the board's grid.

        This provides a snapshot of the board's current state without
        exposing the internal mutable grid structure.

        Returns:
            A new 2D list containing copies of the board's contents.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]