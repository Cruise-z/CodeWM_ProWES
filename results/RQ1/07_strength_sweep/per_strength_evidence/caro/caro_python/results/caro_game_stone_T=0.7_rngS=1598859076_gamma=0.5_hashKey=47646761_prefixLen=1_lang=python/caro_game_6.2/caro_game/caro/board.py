"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board,
providing methods for board manipulation and querying.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the game board for a Caro (Gomoku) game.

    The board is implemented as a 2D grid of Player objects or None,
    where None represents an empty cell. The board has fixed dimensions
    and supports operations like setting/getting cell values, checking
    boundaries, and determining if the board is full.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize the board with the specified size.

        Args:
            size: The dimension of the square board (defaults to 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Create an empty grid of the specified size
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are valid indices for the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if it's empty.

        Note:
            Caller ensures that (row, col) is within board bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (None), False otherwise.

        Note:
            Caller ensures that (row, col) is within board bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set a cell to be occupied by the specified player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to set the cell to.

        Note:
            Caller ensures that (row, col) is within board bounds and
            that the cell is currently empty (is_empty returns True).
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

    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a deep copy of the board's grid as a 2D list.

        This provides read-only access to the board's state.

        Returns:
            A new 2D list containing copies of the board's state.
        """
        # Create a shallow copy of rows, then create shallow copies of the rows
        # This is safe as we are copying a list of list, which is what the
        # to_matrix is meant to provide
        return [row[:] for row in self.grid]