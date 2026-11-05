"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state
detection including full-board check.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for Caro.

    A square board of size x size, initialized with None values
    representing empty cells. Provides operations for cell manipulation
    and state checking.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the specified size.

        Args:
            size: The size of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize board with None values to represent empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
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
        """Get the player occupying a specified cell.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The Player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specified cell is empty.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the specified cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in a specified cell.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: Player to place in the cell.

        Raises:
            IndexError: If the row or col is not in bounds.
            ValueError: If the specified cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of board bounds.")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell that is already occupied.")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            cell is not None for row in self.grid for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This is useful for safe inspection without modifying internal state.

        Returns:
            A new 2D list with the current board state.
        """
        return [row[:] for row in self.grid]