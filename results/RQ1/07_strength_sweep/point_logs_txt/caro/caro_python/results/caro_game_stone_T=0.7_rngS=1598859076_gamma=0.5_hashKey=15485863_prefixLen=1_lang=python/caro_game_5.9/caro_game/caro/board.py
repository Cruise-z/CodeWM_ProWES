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
        self.grid: Final[List[List[Player | None]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within the bounds of the board.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if (row, col) is within the bounds [0, size) x [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the occupant of a cell at position (row, col).

        Requires the position to be in bounds.

        Args:
            row: The row coordinate to query.
            col: The column coordinate to query.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at position (row, col) is empty.

        Requires the position to be in bounds.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the cell at (row, col) is None.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player token at position (row, col).

        Requires the position to be in bounds and empty.

        Args:
            row: The row coordinate to set.
            col: The column coordinate to set.
            player: The player whose token will be placed.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells in the board are occupied.

        Returns:
            True if there are no empty cells, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new 2D list representing the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]