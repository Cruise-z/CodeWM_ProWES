"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the
game grid, including methods for checking cell validity,
setting and getting cell values, and determining if the
board is full.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    Represents the game board for a Caro match.

    The board is implemented as a 2D grid of Player or None values,
    where None indicates an empty cell. The default size is 15x15.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.

        Args:
            size: The dimension of the square board (defaults to 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List["Player | None"]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board's boundaries.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if both row and col are valid indices, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Retrieve the player at the specified position.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            The player at the specified position, or None if empty.

        Note:
            Caller ensures coordinates are in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the cell at the specified position is empty.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if the cell is empty (None), False otherwise.

        Note:
            Caller ensures coordinates are in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
        Assign a player to the specified position.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            player: The player to place at the specified position.

        Note:
            Caller ensures coordinates are in bounds and cell is empty.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if all cells on the board have been occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List["Player | None"]]:
        """
        Return a deep copy of the board's grid.

        This provides an immutable snapshot of the board's current state.

        Returns:
            A new 2D list containing copies of the board's contents.
        """
        # Create a shallow copy of rows, then create shallow copies of the lists
        return [list(row) for row in self.grid]