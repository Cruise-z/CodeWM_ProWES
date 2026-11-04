"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state
detection including full-board checks.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size, initialized with None values
    representing empty cells. Each cell can be occupied by a Player or remain empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of given size.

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
        """Check if the given position is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid bounds (0 <= row < size and 0 <= col < size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player occupying a specified cell.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.

        Returns:
            The Player occupying the specified cell, or None if the cell is empty.

        Raises:
            IndexError: If the provided indices are outside the board dimensions.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check whether a specified cell is currently unoccupied.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.

        Returns:
            True if the specified cell contains None, False otherwise.

        Raises:
            IndexError: If the provided indices are outside the board dimensions.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in a specified cell.

        Args:
            row: Row index of the desired cell.
            col: Column index of the desired cell.
            player: Player whose stone will fill this cell.

        Raises:
            IndexError: If the provided indices are outside the board dimensions.
            ValueError: If the specified cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell; already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine whether all cells on the board are occupied.

        Returns:
            True if every cell on the board contains a Player, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        This allows external access to the board state without modifying the actual
        game board directly.

        Returns:
            A new list of lists representing the current board state.
        """
        return [row[:] for row in self.grid]