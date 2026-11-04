"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and state queries.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of the specified size, initialized with
    None values to indicate empty cells. Cells are addressed by zero-based
    row and column indices.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the specified size.

        Args:
            size: The size of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column coordinates are within board bounds.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid bounds (0 <= row < size and 0 <= col < size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently occupying a specified cell.

        This method requires that the provided indices are within bounds;
        callers must ensure bounds checking using ``in_bounds`` before
        invoking this method.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.

        Returns:
            The Player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if a specified cell is empty.

        This method requires that the provided indices are within bounds;
        callers must ensure bounds checking using ``in_bounds`` before
        invoking this method.

        Args:
            row: Row index of the cell to check.
            col: Column index of the cell to check.

        Returns:
            True if the specified cell is None (empty), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's mark on a specified cell.

        This method requires that the provided indices are within bounds
        and that the specified cell is empty; callers must enforce these
        validations prior to invocation.

        Args:
            row: Row index of the cell to set.
            col: Column index of the cell to set.
            player: Player whose mark should be set at the specified coordinates.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are non-empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        This is typically used for inspecting or serializing the board state
        without modifying the underlying data structure.

        Returns:
            A new list of lists representing the current board state.
        """
        return [row[:] for row in self.grid]