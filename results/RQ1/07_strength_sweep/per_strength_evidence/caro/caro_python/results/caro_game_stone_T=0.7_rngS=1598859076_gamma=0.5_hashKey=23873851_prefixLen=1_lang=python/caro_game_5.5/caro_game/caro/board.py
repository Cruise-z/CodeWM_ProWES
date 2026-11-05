"""Board representation and operations for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None
    values indicating empty cells. Players can occupy these cells with 'X' or 'O'.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional["Player"]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional["Player"]:
        """Retrieve the player occupying the specified cell.

        This method requires that row and col are in bounds.
        Call `in_bounds` before calling this method if uncertain.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            Player occupying the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if the specified cell is currently unoccupied.

        This method requires that row and col are in bounds.
        Call `in_bounds` before calling this method if uncertain.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell contains None, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """Place a player's mark on the specified cell.

        This method requires that row and col are in bounds,
        and that the cell is currently empty.
        The calling code must ensure validity before calling this.

        Args:
            row: The row index where the player wants to place a mark.
            col: The column index where the player wants to place a mark.
            player: Either Player.X or Player.O.

        Raises:
            ValueError: If the cell is already occupied.
        """
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is occupied by players' marks.

        Returns:
            True if no cell in the grid is None, False if any cell is None.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional["Player"]]]:
        """Obtain a deep copy of the internal grid structure.

        Returns:
            A new list of lists representing the current state of the grid.
        """
        # Perform a deep copy of the grid
        return [row[:] for row in self.grid]