"""Board representation and operations for Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with bounds checking, occupancy queries,
    and full-board detection.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Args:
            size: Width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size: int = size
        # Initialize board with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if (row, col) is within valid board dimensions.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Args:
            row: Row index (0-based) to query.
            col: Column index (0-based) to query.

        Returns:
            Player occupying the specified coordinate, or None if unoccupied.
            Assumes coordinates are in bounds; callers must check with in_bounds().
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Args:
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Returns:
            True if the specified coordinate is None (unoccupied),
            False otherwise. Caller must check in_bounds() first.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Sets the specified coordinate to given player.

        Args:
            row: Row index (0-based) to set.
            col: Column index (0-based) to set.
            player: Player to place on board.

        Raises:
            AssertionError: If cell is not in bounds or not empty.
        """
        assert self.in_bounds(row, col), f"Cell at ({row}, {col}) is not in bounds"
        assert self.is_empty(row, col), f"Cell at ({row}, {col}) is not empty"

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Returns:
            True if all cells on board are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Provides snapshot of internal grid state.

        Returns:
            Deep copy (as a list of lists) representing current board occupancy.
        """
        return [row[:] for row in self.grid]