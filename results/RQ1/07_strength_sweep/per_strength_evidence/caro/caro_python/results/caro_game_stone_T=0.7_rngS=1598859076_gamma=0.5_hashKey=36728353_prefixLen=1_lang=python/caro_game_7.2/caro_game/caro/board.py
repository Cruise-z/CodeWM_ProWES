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
            size: Width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size = size
        # Initialize board with None (empty) cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within board limits.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if both indices are within valid ranges [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently in the specified cell.

        This assumes row and col are valid (within bounds), otherwise behavior is undefined.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            The player (Player.X or Player.O) occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        This assumes row and col are valid (within bounds), otherwise behavior is undefined.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if the specified cell is None (unoccupied); False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player marker in the specified cell.

        This assumes row and col are valid and empty, otherwise behavior is undefined.

        Args:
            row: Row index (0-based) to place the player.
            col: Column index (0-based) to place the player.
            player: Player (Player.X or Player.O) to place in this cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        This iterates through each cell to determine if none are None.

        Returns:
             True if all cells are populated; False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy of the board grid.

        This returns a deep copy of the internal grid so changes made to
        the returned matrix don't affect internal state.

        Returns:
             Deep copy (new list of lists) representing the current board grid.
        """
        # Create a deep copy
        return [row[:] for row in self.grid]