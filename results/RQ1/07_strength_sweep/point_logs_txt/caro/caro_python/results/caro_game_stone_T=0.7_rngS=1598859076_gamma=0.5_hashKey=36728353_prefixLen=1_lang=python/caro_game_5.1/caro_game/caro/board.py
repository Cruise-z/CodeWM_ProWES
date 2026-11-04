"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state queries.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default 15x15) with
    cells that can be empty or occupied by a Player.

    Attributes:
        size: The width and height of the square board.
        grid: A 2D list representing the board state, where each cell
              contains either a Player (if occupied) or None (if empty).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board instance.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid bounds (0 to size-1),
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        This method assumes the caller ensures the coordinates are valid
        (within bounds) through a preceding in_bounds() check.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The Player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        This method assumes the caller ensures the coordinates are valid
        (within bounds) through a preceding in_bounds() check.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the specified cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        This method assumes the caller ensures the coordinates are valid
        (within bounds) and the cell is empty.

        Args:
            row: The row coordinate of the cell to set.
            col: The column coordinate of the cell to set.
            player: The player who will occupy the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell on the board contains a Player, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This provides read-only access to the current board state without
        exposing internal mutable references.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]