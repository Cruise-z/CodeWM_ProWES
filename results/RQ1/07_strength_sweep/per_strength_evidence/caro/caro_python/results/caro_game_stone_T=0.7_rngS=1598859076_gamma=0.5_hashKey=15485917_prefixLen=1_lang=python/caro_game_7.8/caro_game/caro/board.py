"""Board representation and operations for the Caro game.

This module provides the Board class which manages the game grid, including
bounds checking,cell occupancy, and win condition verification.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default 15x15) where
    players place stones. It tracks cell occupancy and provides utility
    methods for board operations.
    """

    def __init__(self, size: int = 15):
        """Initialize a new Board with the specified size.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if coordinates are valid (within the grid), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific cell location.

        Assumes the coordinates are valid (within board boundaries).
        Should not be called with invalid indices.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player at that position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Assumes the coordinates are valid (within board boundaries).
        Should not be called with invalid indices.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific cell to a player.

        Assumes the coordinates and player are valid.
        Should not attempt to set a non-empty position.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player (Player.X or Player.O) to set.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty spaces.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal board representation.

        Returns:
            A deep copy of the grid as a list of lists.
        """
        return [row[:] for row in self.grid]