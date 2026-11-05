"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially all cells
    are empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self.size = size
        # Initialize grid with None representing empty cells
        self.grid: List[List[Optional["Player"]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and col coordinates are within the board.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid ranges [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional["Player"]:
        """Get the player occupying the specified cell.

        Requires that row and col are in-bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            Player who occupies this cell, or None if empty.

        Raises:
            ValueError: If row or col are out-of-bounds.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Cell ({row}, {col}) is out-of-bounds")

        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether the specified cell is unoccupied.

        Requires that row and col are in-bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is None, False otherwise.

        Raises:
            ValueError: If row or col are out-of-bounds.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Cell ({row}, {col}) is out-of-bounds")

        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """Set the specified cell to contain the given player.

        Requires that row and col are in-bounds and the cell is currently empty.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: Player who occupies this cell after the operation.

        Raises:
            ValueError: If row or col are out-of-bounds or cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Cell ({row}, {col}) is out-of-bounds")

        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied by {self.grid[row][col]}")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is full.

        Returns:
             True if no cells in grid are None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional["Player"]]]:
        """Produce a deep copy of the current grid state.

        Returns:
            A new 2d list mirroring the current contents.
        """
        # Perform a deep copy of list-of-list
        return [row[:] for row in self.grid]