"""Board representation and operations for the Caro game.

This module implements the board logic for the Caro game, providing
methods to manage the grid, check bounds, and determine game state.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for Caro.

    A board is a square grid (default 15x15) that stores player information
    and provides methods for board operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board with the specified size.

        Args:
            size: The size of the square board (default 15).
        """
        if size < 1:
            raise ValueError("Board size must be positive")
        self.size = size
        # Initialize an empty board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player at the specified coordinates.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            The player who owns the cell, or None if unoccupied.

        Raises:
            IndexError: If the row or col is not in valid bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified coordinates.

        Args:
            row: Row index.
            col: Column index.
            player: Player to set at the position.

        Raises:
            IndexError: If the row or col is not in valid bounds.
            ValueError: If the position is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell: it is already occupied")
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within the board.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if both indices are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are empty.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the position is None, False otherwise.

        Raises:
            IndexError: If the row or col is not in valid bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This returns a two-dimensional list representing the current state
        of the board, making it suitable for inspection without modifying
        the internal state.

        Returns:
            A new list of lists representing the board grid.
        """
        return [row[:] for row in self.grid]