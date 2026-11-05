"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells. Each cell can either be empty (None) or occupied
by a player (Player.X or Player.O).

The Board class offers methods for checking cell validity, placing stones,
and determining if the board is full.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of configurable size (default 15x15).
    Each cell can be occupied by a player or remain empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The size of the square board. Defaults to 15.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")

        self._size = size
        # Initialize an empty grid with None values
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are within valid range, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the occupant of a cell.

        Pre-condition: The caller ensures (row, col) are in bounds.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently empty.

        Pre-condition: The caller ensures (row, col) are in bounds.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell's occupant to a player.

        Pre-condition: The caller ensures (row, col) are in bounds and the cell is empty.

        Args:
            row: The row coordinate of the cell to set.
            col: The column coordinate of the cell to set.
            player: The player to set the cell to.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if the board is full, False otherwise.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self._grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This method returns a snapshot of the board state suitable for
        external viewing or serialization, ensuring the original state
        cannot be inadvertently modified through reference sharing.

        Returns:
            A new 2D list representing the board grid.
        """
        # Shallow copying the list of lists is safe here since each element
        # is a single Player object or None, both being immutable.
        return [row.copy() for row in self._grid]