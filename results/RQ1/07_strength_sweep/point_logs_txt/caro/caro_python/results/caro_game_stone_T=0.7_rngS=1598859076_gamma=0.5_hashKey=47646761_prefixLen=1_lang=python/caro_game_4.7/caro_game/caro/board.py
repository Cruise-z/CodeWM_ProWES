"""
Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell operations, boundary checks, and
detection of full board conditions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .types import Player


class Board:
    """
    Represents the game board for a Caro game.

    The board is a square grid of a given size (default 15x15) where
    each cell can be empty (None) or occupied by a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize the board with a given size.

        Args:
            size: The size of the square board (defaults to 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List["Player | None"]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid boundaries, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Get the player occupying a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if empty.

        Note:
            Caller must ensure that (row, col) are valid coordinates.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            Caller must ensure that (row, col) are valid coordinates.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
        Set a player in a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place in the cell.

        Note:
            Caller must ensure that (row, col) are valid and empty coordinates.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if the board has no empty cells left.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List["Player | None"]]:
        """
        Return a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list containing copies of the board's state.
        """
        return [row[:] for row in self.grid]