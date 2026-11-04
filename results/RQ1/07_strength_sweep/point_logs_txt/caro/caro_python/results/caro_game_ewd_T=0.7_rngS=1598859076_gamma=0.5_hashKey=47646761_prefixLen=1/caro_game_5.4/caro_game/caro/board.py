"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board logic
including grid management, cell operations, boundary checking, and game state detection.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    Represents the game board for a Caro game.

    The board is implemented as a 2D grid of Player instances or None,
    where None represents an empty cell. The board has fixed dimensions
    and supports operations for checking cell validity and game completion state.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.

        Args:
            size: The dimension of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List["Player | None"]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check whether the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid bounds (0 <= row < size and 0 <= col < size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Get the player occupying a specific cell on the board.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell or None if the cell is empty.

        Note:
            Caller ensures that (row, col) are valid coordinates (in bounds).
            Violation leads to unspecified behavior.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check whether a specific cell on the board is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (None) otherwise False.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
        Set a player to occupy a specific cell on the board.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on the cell.

        Note:
            Caller ensures that (row, col) are valid coordinates (in bounds and empty).
            Violation leads to unspecified behavior.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check whether all cells on the board have been occupied.

        Returns:
            True if none of the cells contain None, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List["Player | None"]]:
        """
        Return a deep copy of the internal grid representation.

        This method provides a snapshot of the current game board state,
        suitable for external observation.

        Returns:
            A new 2D list containing copies of the current game board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]