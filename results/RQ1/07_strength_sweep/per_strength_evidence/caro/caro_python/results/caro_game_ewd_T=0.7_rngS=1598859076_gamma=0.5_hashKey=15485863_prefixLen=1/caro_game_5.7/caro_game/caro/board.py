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
        This method assumes the coordinates are valid.

        Args:
            row: The row coordinate to query.
            col: The column coordinate to query.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Requires that (row, col) be within the board boundaries.
        This method assumes the coordinates are valid.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player token at the specified cell.

        Requires that (row, col) be within the board boundaries and that
        the cell is currently empty.
        This method assumes the coordinates are valid.

        Args:
            row: The row coordinate to set.
            col: The column coordinate to set.
            player: The player whose token will be placed.

        Raises:
            ValueError: If the cell is not empty.
        """
        if not self.is_empty(row, col):
            raise ValueError(f"Cannot place {player} at ({row}, {col}): cell is not empty")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells in the board are occupied.

        Returns:
            True if every cell contains a player token (no None values),
            False otherwise.
        """
        return all(
            self.get_cell(row, col) is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal grid representation.

        Returns:
            A new list of lists representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]