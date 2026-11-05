"""Board representation and operations for the Caro game."""

from typing import List, NoReturn

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a fixed size (default 15x15) where
    each cell can either be empty (None) or occupied by a player.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Player | None]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player occupying a specific cell.

        Requires that the given coordinates are within bounds.
        Callers must ensure in_bounds() returns True before calling this method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Requires that the given coordinates are within bounds.
        Callers must ensure in_bounds() returns True before calling this method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player to occupy a specific cell.

        Requires that the given coordinates are within bounds and the cell is empty.
        Callers must ensure in_bounds() and is_empty() return True before calling this method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player who will occupy the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cell is empty, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Get a deep copy of the board's grid.

        Returns:
            A new 2D list representing the board's state.
        """
        return [row[:] for row in self.grid]