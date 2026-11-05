"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state
detection.
"""

from typing import List, Optional, Tuple
from .types import Player


class Board:
    """Represents the game board for Caro.

    A square board of size x size, initialized with None values
    representing empty cells. Provides operations for cell manipulation
    and board state detection.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size with all cells empty.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size = size
        # Initialize board with None values (empty cells)
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board dimensions.

        Args:
            row: Row index to check
            col: Column index to check

        Returns:
            True if both indices are within valid bounds, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board position.

        Args:
            row: Row index
            col: Column index

        Returns:
            The player (Player.X or Player.O) at the position, or None if
                the position is empty. Caller must ensure position is in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified board position is empty.

        Args:
            row: Row index
            col: Column index

        Returns:
            True if the position is None (empty), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player marker at the specified board position.

        Args:
            row: Row index
            col: Column index
            player: Player to place (Player.X or Player.O)

        Raises:
            IndexError: If the position is not in bounds
            ValueError: If the position is not empty
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Position ({row}, {col}) is out of bounds for a {self.size}x{self.size} board")
        if not self.is_empty(row, col):
            raise ValueError(f"Cell at ({row}, {col}) is already occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board contains no empty cells.

        Returns:
            True if all cells are occupied, False otherwise
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        Returns:
            A new 2D list representing the current state of the board
        """
        return [row[:] for row in self.grid]