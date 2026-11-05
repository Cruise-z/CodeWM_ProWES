"""Board representation and operations for Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with helper methods for bounds checking,
    occupancy queries, and full-board detection.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Args:
            size: Number of rows/columns in square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be positive")
        self.size: int = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Args:
            row: Row index
            col: Column index

        Returns:
            True if (row, col) is valid board coordinates, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Args:
            row: Row index
            col: Column index

        Returns:
            Cell contents (Player or None) if in bounds; assumes in bounds.

        Raises:
            IndexError: If row or col is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for board of size {self.size}")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Args:
            row: Row index
            col: Column index

        Returns:
            True if cell is None (unplayed), False otherwise.

        Raises:
            IndexError: If row or col is not in bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Sets the specified board cell to given player.

        Args:
            row: Row index
            col: Column index
            player: Player to place on board (either X or O)

        Raises:
            IndexError: If cell is not in bounds.
            ValueError: If cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for board of size {self.size}")
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Returns:
            True if all cells are occupied (a draw condition), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Create and return an independent copy (deep copy) of the board grid.

        This allows external entities to query board content without
        modifying internal state.

        Returns:
            Deep copy of the internal grid.
        """
        return [row[:] for row in self.grid]