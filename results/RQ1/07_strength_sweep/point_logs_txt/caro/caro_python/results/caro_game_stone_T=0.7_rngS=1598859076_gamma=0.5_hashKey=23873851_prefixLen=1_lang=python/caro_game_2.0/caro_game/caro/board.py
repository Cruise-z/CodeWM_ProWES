"""Board representation and operations for the Caro game.

This module provides the Board class which represents the game board
and contains all necessary methods for board operations such as
setting/getting cells, checking bounds, and determining if the board is full.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default 15x15) where
    each cell can either be empty (None) or contain a player's stone.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The size of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid bounds (0 to size-1),
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified cell position.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The Player object if the cell is occupied, None if empty.

        Note:
            This method assumes the coordinates are valid (in bounds).
            Call in_bounds() first if uncertainty exists.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            This method assumes the coordinates are valid (in bounds).
            Call in_bounds() first if uncertainty exists.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to contain the given player's stone.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player whose stone will occupy the cell.

        Note:
            This method assumes the coordinates are valid (in bounds)
            and the cell is currently empty.
            Call in_bounds() and is_empty() first if uncertainty exists.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board as a 2D list.

        Returns:
            A new 2D list representing the current state of the board.
            Modifications to the returned list do not affect the original board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]