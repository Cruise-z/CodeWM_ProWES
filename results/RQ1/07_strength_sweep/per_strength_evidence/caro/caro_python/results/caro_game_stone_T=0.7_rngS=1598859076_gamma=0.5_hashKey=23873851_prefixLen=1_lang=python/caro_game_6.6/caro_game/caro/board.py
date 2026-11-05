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
        # Initialize grid with None values
        self.grid: List[List[Optional["Player"]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and col coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid ranges [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional["Player"]:
        """Get the player occupying the specified cell.

        Requires that the cell is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            Player who occupies this cell, or None if empty.

        Raises:
            IndexError: If the cell coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")

        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether the specified cell is unoccupied.

        Requires that the cell is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is None, False if a player occupies it.

        Raises:
            IndexError: If the cell coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")

        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """Place a player's mark on the specified cell.

        Requires that:
        - The cell is within bounds.
        - The cell is currently unoccupied.

        This function modifies the grid in place.

        Args:
            row: Row index where the player wants to place a mark.
            col: Column index where the player wants to place a mark.
            player: Player who is placing their mark.

        Raises:
            IndexError: If the cell coordinates are out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")

        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is full (no empty cells remaining).

        Returns:
            True if the grid is full, False if any empty slots remain.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional["Player"]]]:
        """Provide a deep copy of the grid as a nested list.

        Returns:
            A new nested list with copies of all elements in self.grid.
        """
        # Perform a deep copy of the grid
        return [row[:] for row in self.grid]