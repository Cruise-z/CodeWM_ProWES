"""Board representation and operations for Caro game.

The Board class manages the 15x15 grid (by default) and provides methods
for checking boundaries, occupancies, and detecting when the board is full.
"""

from typing import List, Optional, cast, Any

from .types import Player


class Board:
    """Board representation for the Caro game.

    A mutable grid that stores player positions and provides helper
    functions for game logic operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size.

        Args:
            size: Width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size: int = size
        # Initialize an empty board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within the board.

        Args:
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Returns:
            True if both indices are within valid ranges [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        Args:
            row: Row index (0-based) to query.
            col: Column index (0-based) to query.

        Returns:
            The Player occupying the position or None if unoccupied.

        Raises:
            ValueError: If the row or col indices are invalid.
        """
        if not self.in_bounds(row, col):
            raise ValueError(
                f"Cell coordinates [{row}, {col}] out of bounds for board of size {self.size}"
            )
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified board cell is empty.

        Args:
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Returns:
            True if the specified board cell is None, False otherwise.

        Raises:
            ValueError: If the row or col indices are invalid.
        """
        if not self.in_bounds(row, col):
            raise ValueError(
                f"Cell coordinates [{row}, {col}] out of bounds for board of size {self.size}"
            )
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified board cell to indicate a player occupies it.

        Args:
            row: Row index (0-based) to update.
            col: Column index (0-based) to update.
            player: Player to place on this cell.

        Raises:
            ValueError: If the row or col are invalid or the position is already occupied.
        """
        if not self.in_bounds(row, col):
            raise ValueError(
                f"Cell coordinates [{row}, {col}] out of bounds for board of size {self.size}"
            )
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot set cell [{row}, {col}] because it's already occupied by {self.grid[row][col]}",
            )
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine whether all cells on this board are occupied.

        This is typically used to detect draw condition.

        Returns:
             True if all cells are non-empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) of the internal grid.

        This allows for safe external access to current board states.

        Returns:
             Deep copy (list) representing the board matrix.
        """
        return [row[:] for row in self.grid]