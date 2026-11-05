"""Board representation and operations for the Caro game.

This module implements the Board class which manages the 15x15 grid
and provides methods for checking cell occupancy, bounds, and full state.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for Caro.

    A square board of size x size, initialized with None values
    representing empty cells. Provides operations for cell manipulation
    and board state queries.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board with the specified size.

        Args:
            size: The size of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within board limits.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified position.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.

        Returns:
            The player who owns the cell or None if the cell is empty.
            Assumes that row and col are within valid bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.

        Returns:
            True if the specified cell is None, False otherwise.
            Assumes that row and col are within valid bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player marker at the specified coordinates.

        Args:
            row: Row index where to place the player.
            col: Column index where to place the player.
            player: Player to place on this cell.

        Raises:
            IndexError: If the row or col are invalid indices.
            ValueError: If the specified cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds for board")
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot set cell ({row}, {col}) because it is not empty"
            )
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on this board are occupied.

        Returns:
            True if all cells on this board are no longer empty, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) of the board matrix.

        This allows external components to access board state without
        risking accidental mutation due to reference sharing.

        Returns:
            A new list of lists representing the current board grid.
        """
        return [row[:] for row in self.grid]