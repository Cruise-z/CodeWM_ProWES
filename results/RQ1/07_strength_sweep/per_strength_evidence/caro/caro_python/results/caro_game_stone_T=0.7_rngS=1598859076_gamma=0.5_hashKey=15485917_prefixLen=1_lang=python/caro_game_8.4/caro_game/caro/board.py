"""Board representation and operations for the Caro game.

This module provides the Board class which manages the state of the game
board, including checking bounds,cell occupancy, and detecting when the
board is full.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a rectangular grid (15x15 by default) where players place
    stones. It tracks cell occupancy and provides utility methods for
    game validation and visualization.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with empty cells.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if a position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if row and col are valid indices for the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at a specific board cell.

        Assumes the cell is within bounds. Callers should ensure coordinates
        are valid before invoking.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specific board cell is currently unoccupied.

        Assumes the cell is within bounds. Callers should ensure coordinates
        are valid before invoking.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if cell is None (empty), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """_places a stone of the specified player at a position.

         Assumed preconditions:
         - (row, col) is within bounds.
         - (row, col) is currently empty.

         Args:
             row: The row index to place the stone.
             col: The column index to place the stone.
             player: The player placing the stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells in the grid are filled.

         Returns:
             True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

         This provides a read-only view of the current board state.

         Returns:
             A nested list representing the current board layout.
        """
        return [row[:] for row in self.grid]