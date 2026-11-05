"""Board representation and operations for Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with bounds checking and cell state queries.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Args:
            size: Width and height of the square board; must be >= 1.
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
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Returns:
            True if the position is valid (within bounds), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Args:
            row: Row index (0-based) to query.
            col: Column index (0-based) to query.

        Returns:
            The player who owns the cell, or None if unoccupied.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Args:
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Returns:
            True if the specified cell is None (unoccupied); False otherwise.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Sets the specified cell to given player.

        Args:
            row: Row index (0-based) to update.
            col: Column index (0-based) to update.
            player: Player to place in cell.

        Raises:
            IndexError: If the position is not in bounds.
            ValueError: If the position is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place player in non-empty cell")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Determine if all cells on board are occupied.

        Returns:
             True if board is full, False otherwise.
        """
        return all(
            cell is not None
            for row in self.grid
            for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Create and return an independent copy (deep copy) of the board.

        This allows external access to current board without modifying internal state.

        Returns:
             New list of list of players or None (deep copy).
        """
        return [row[:] for row in self.grid]