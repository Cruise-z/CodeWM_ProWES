"""Board representation and operations for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None values
    indicating empty cells. Players can place stones on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values
        self.grid: List[List[Optional['Player']]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying the specified cell.

        This method assumes that the cell indices are in bounds.
        Call `in_bounds` before calling this method to ensure validity.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The Player who occupies the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        This method assumes that the cell indices are in bounds.
        Call `in_bounds` before calling this method to ensure validity.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell contains None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set the specified cell to be occupied by the given player.

        This method assumes that the cell indices are in bounds and the cell is empty.
        Call `in_bounds` and `is_empty` before calling this method to ensure validity.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: The Player who will occupy the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine whether all cells on the board are occupied.

        Returns:
            True if no cell contains None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Provide a deep copy of the board's grid as a nested list.

        Returns:
            A new nested list representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]