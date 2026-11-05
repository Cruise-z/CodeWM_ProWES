"""Board representation and operations for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None values
    indicating empty cells. Players can place their stones on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional['Player']]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying the specified cell.

        Assumes the position is valid (in bounds).
        Call `in_bounds` first if uncertain.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The Player who occupies this cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is currently unoccupied.

        Assumes the position is valid (in bounds).
        Call `in_bounds` first if uncertain.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set the specified cell to be occupied by the given player.

        Assumes the position is valid (in bounds) and the cell is currently empty.
        Call `in_bounds` and `is_empty` first if uncertain.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on this cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the entire board is occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Provide a deep copy of the internal grid as a list of lists.

        This is useful for external observation without exposing
        the mutable internal grid directly.

        Returns:
            A new list of lists representing the current state of the board.
        """
        # Perform a deep copy of the grid
        return [row[:] for row in self.grid]