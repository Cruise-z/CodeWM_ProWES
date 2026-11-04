"""Board representation and operations for the Caro game."""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: Final[int] = size
        # Create an empty grid filled with None values
        self.grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both coordinates are within the valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player occupying a cell at the given coordinates.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the given coordinates is empty.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone on the cell at the given coordinates.

        Args:
            row: The row coordinate where the stone is placed.
            col: The column coordinate where the stone is placed.
            player: The player placing the stone.

        Raises:
            AssertionError: If the cell is not empty or not within the bounds.
        """
        assert self.in_bounds(row, col), "Coordinates must be within the board"
        assert self.is_empty(row, col), "Cell must be empty to set a player"
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Create and return a deep copy of the internal grid representation.

        Returns:
            A new 2D list containing the same values as the internal grid.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]