"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state
detection including full-board check.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for Caro.

    A square board of size x size, initialized with None values
    representing empty cells. Provides operations for cell manipulation
    and state checking.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board with the specified size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size = size
        # Initialize board with None values to represent empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within board limits.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid ranges [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.

        Returns:
            The Player occupying the cell, or None if the cell is empty.
            Caller must ensure the position is in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified board cell is empty.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.

        Returns:
            True if the specified cell is None, False otherwise.
            Caller must ensure the position is in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified board cell to the provided player.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.
            player: Player to place on this cell.

        Raises:
            AssertionError: If the specified coordinates are invalid or cell is not empty.
        """
        assert self.in_bounds(row, col), f"Invalid coordinate: ({row}, {col}) is not in bounds"
        assert self.is_empty(row, col), f"Cell at ({row}, {col}) is not empty"

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell contains a Player, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        This is meant for inspection or external processing without
        exposing internal state directly.

        Returns:
            A new nested list representing the board grid.
        """
        return [row[:] for row in self.grid]