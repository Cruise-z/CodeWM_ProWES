"""Board representation and operations for the Caro game."""

from typing import List, Optional, overload

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initialized with None values
    representing empty cells.

    Attributes:
        size: The dimensions of the square board (size x size).
        grid: The underlying 2D list representing the board state.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the specified size.

        Args:
            size: The size of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player occupying a given cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if the cell is empty.

        Raises:
            IndexError: If the row or column indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in a given cell.

        Args:
            row: The row index of the cell to update.
            col: The column index of the cell to update.
            player: The player placing their stone.

        Raises:
            IndexError: If the row or column indices are out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both indices are within valid ranges, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the specified cell contains None (is empty), False otherwise.

        Raises:
            IndexError: If the row or column indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if the board contains no empty cells, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new list of lists containing the current board state.
        """
        return [row[:] for row in self.grid]