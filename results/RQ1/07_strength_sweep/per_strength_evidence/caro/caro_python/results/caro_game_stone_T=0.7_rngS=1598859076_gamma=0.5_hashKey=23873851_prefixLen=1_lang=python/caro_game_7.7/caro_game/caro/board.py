"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially all cells are None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The size of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[str]]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the position (row, col) is within the bounds of the board.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within the bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[str]:
        """Get the content of the cell at (row, col).

        Requires that row and col are in-bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The content of the cell, which is either a Player.value or None.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at (row, col) is currently unoccupied.

        Requires that row and col are in-bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is unoccupied (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: str) -> None:
        """Set the cell at (row, col) to represent the player.

        Requires that row and col are in-bounds and the cell is currently empty.

        Args:
            row: The row index.
            col: The column index.
            player: The Player.value to set in this cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the board is full (no empty cells remaining).

        Returns:
            True if the board is full, False if there's at least one empty cell.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[str]]]:
        """Provide a deep copy of the current grid state.

        Returns:
            A new 2D list mirroring the current state of board.
        """
        # Creating a deep copy of the grid
        return [row[:] for row in self.grid]