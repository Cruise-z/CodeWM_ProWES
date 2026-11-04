"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initialized with empty cells.
    Cells can be queried for occupancy and updated with player tokens.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a specific cell.

        This method assumes the coordinates are valid (in-bounds).
        Call `in_bounds` first if unsure.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        This method assumes the coordinates are valid (in-bounds).
        Call `in_bounds` first if unsure.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player to occupy a specific cell.

        This method assumes the coordinates are valid (in-bounds) and the cell is empty.
        Call `in_bounds` and `is_empty` first if unsure.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player who will occupy the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal grid representation.

        This provides a snapshot of the board state for external observation
        without allowing modification of the original board.

        Returns:
            A new 2D list representing the current state of the board.
        """
        return [row[:] for row in self.grid]