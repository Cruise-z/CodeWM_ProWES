"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state
detection including full-board checks.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size, initialized with None
    values to indicate empty cells. Cells can be set to either Player.X
    or Player.O to indicate occupied positions.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new square board of the specified size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")

        self.size = size
        # Initialize board with None values to indicate empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player occupying a given cell.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player who owns the cell, or None if the cell is empty.

        Raises:
            IndexError: If the row or col is out of the board's boundaries.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in a given cell.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.
            player: The player (Player.X or Player.O) to set in the cell.

        Raises:
            IndexError: If the row or col is out of the board's boundaries.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell; already occupied.")

        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the provided coordinates are within the board.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both coords are within valid board indices, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the specified cell contains None, False otherwise.

        Raises:
            IndexError: If the row or col is out of the board's boundaries.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell contains a Player value, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This allows external consumers to query the board state without
        risking accidental mutation of internal state.

        Returns:
            A new 2D list representing the current board grid.
        """
        return [row[:] for row in self.grid]