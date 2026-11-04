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
        """Get the player occupying a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if the cell is empty.

        Raises:
            IndexError: If the row or column indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in a specific cell.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player placing their stone in this cell.

        Raises:
            IndexError: If the row or column indices are out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place stone on an occupied cell")
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given position is within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: The row coordinate of the cell to check.
            col: The column coordinate of the cell to check.

        Returns:
            True if the specified cell contains None, indicating it's empty.

        Raises:
            IndexError: If the row or column indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell on the board contains a Player (i.e., the board
            has no empty cells left), False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        This is typically used for inspecting or serializing the board state
        without modifying the actual game board.

        Returns:
            A new list of lists representing the current board state.
        """
        return [row[:] for row in self.grid]