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
            size: The dimension of the square board. Must be at least 1.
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
        """Get the player occupying a cell at the specified coordinates.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified coordinates is empty.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell is empty (contains None).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell at the specified coordinates to be occupied by a player.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player to place on the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cell is empty, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]