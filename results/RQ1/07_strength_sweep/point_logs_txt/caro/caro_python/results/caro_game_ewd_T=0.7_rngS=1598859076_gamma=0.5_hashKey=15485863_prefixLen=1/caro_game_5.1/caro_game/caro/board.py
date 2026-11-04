"""Board representation and operations for the Caro game."""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Create an empty grid filled with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if (row, col) is within the board boundaries, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell, or None if it's empty.

        Requires that (row, col) be within the board boundaries.
        This method assumes the caller has verified the coordinates,
        e.g., via `in_bounds()`.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Requires that (row, col) be within the board boundaries.
        This method assumes the caller has verified the coordinates,
        e.g., via `in_bounds()`.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in the specified cell.

        Requires that (row, col) be within the board boundaries
        and that the cell is currently empty.
        This method assumes the caller has verified the conditions,
        e.g., via `in_bounds()` and `is_empty()`.

        Args:
            row: The row coordinate where the stone is placed.
            col: The column coordinate where the stone is placed.
            player: The player placing the stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell contains a player stone, False otherwise.
        """
        return all(
            self.grid[i][j] is not None
            for i in range(self.size)
            for j in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal grid representation.

        Returns:
            A new list of lists representing the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]