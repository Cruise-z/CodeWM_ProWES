"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells. Each cell can either be empty (None) or occupied
by a player (Player.X or Player.O).

The Board class offers methods for checking cell validity, placing stones,
and determining if the board is full.
"""

from typing import List, Optional, Any
from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of configurable size (default 15x15).
    Each cell can be occupied by a player or remain empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The size of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self._size: int = size
        # Initialize a grid with None values
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the cell at the given coordinates.

        This method assumes the coordinates are within bounds.
        If they are not, behavior is undefined.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        This method assumes the coordinates are within bounds.
        If they are not, behavior is undefined.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to be occupied by a player.

        This method assumes the coordinates are within bounds and the cell is empty.
        If these assumptions are not met, behavior is undefined.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.
            player: The player who occupies the cell.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if the board is full, False otherwise.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self._grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board grid as a matrix.

        This provides a snapshot of the board state suitable for external viewing
        without exposing internal mutable state.

        Returns:
            A new nested list representing the board grid.
        """
        # Perform a deep copy of the grid
        return [row.copy() for row in self._grid]