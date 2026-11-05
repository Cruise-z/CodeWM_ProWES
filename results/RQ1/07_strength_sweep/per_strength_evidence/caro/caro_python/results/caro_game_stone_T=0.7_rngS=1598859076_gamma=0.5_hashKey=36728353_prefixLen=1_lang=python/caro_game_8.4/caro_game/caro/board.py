"""Board representation and operations for Caro game."""

from typing import List, Optional, Tuple
from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with helper methods for bounds checking,
    occupancy queries, and full-board detection.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Args:
            size: Number of rows/columns in square board; must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size: int = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Args:
            row: Vertical coordinate.
            col: Horizontal coordinate.

        Returns:
            True if (row, col) is within valid board indices.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Args:
            row: Vertical coordinate.
            col: Horizontal coordinate.

        Returns:
            Player occupying the specified cell, or None if unoccupied.

        Raises:
            IndexError: If (row, col) is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Args:
            row: Vertical coordinate.
            col: Horizontal coordinate.

        Returns:
            True if the specified cell is None (unoccupied).

        Raises:
            IndexError: If (row, col) is not in bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Sets the specified cell to occupied by the given player.

        Args:
            row: Vertical coordinate.
            col: Horizontal coordinate.
            player: Player to place on board.

        Raises:
            IndexError: If (row, col) is not in bounds.
            ValueError: If cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place player in occupied cell")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Returns:
            True if all cells on board are occupied.
        """
        return all(
            cell is not None for row in self.grid for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Provides a deep copy snapshot of the board grid.

        This is meant for observers to query the board content without
        risking accidental mutation. The returned structure mirrors the
        actual internal grid representation.

        Returns:
             Deep copy (new list objects) with same nested lists of players or None.
        """
        return [row[:] for row in self.grid]