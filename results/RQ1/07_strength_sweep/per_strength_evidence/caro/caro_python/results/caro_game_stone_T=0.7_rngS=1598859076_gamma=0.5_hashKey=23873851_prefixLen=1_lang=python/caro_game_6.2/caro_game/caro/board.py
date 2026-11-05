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
            True if both row and col are within valid range [0, size), False otherwise.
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
            IndexError: If the cell is out-of-bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out-of-bounds")

        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if the specified cell is currently unoccupied.

        Requires that the cell is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is unoccupied (None), False if occupied by a player.

        Raises:
            IndexError: If the cell is out-of-bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """Set the specified cell to be occupied by the given player.

        Requires that:
        - The cell is within bounds.
        - The cell is currently unoccupied.

        This function modifies the grid in place.

        Args:
            row: Row index of the cell to set.
            col: Column index of the cell to set.
            player: Player who occupies this cell.

        Raises:
            IndexError: If the cell is out-of-bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out-of-bounds")

        if not self.is_empty(row, col):
            raise ValueError(f"Cannot set cell ({row}, {col}) because it's occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine whether the board is completely filled with stones.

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
            A new 2-dimensional list with same structure and contents as
                internal grid, but independent reference.
        """
        # Perform a deep copy of the grid
        return [row[:] for row in self.grid]