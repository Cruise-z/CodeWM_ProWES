"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates a square grid
for the Caro game, including operations for checking cell validity,
setting and getting cell values, and determining board status.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    A square grid representation for the Caro game.

    The board is represented as a 2D list where each element is either
    a Player (X or O) or None, indicating an empty cell.
    """

    def __init__(self, size: int = 15):
        """
        Initialize a square board of given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
                  Defaults to 15 for a standard game board.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Initialize grid with None for all cells
        self.grid: List[List["Player | None"]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and column coordinates are within board bounds.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if both row and col are valid indices, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Get the player occupying a specific cell.

        Requires the cell coordinates to be in bounds.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            Player enum (Player.X or Player.O) if occupied, None if empty.

        Note:
            Caller ensures coordinates are in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a specific cell is empty.

        Requires the cell coordinates to be in bounds.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if the cell is None, False if occupied.

        Note:
            Caller ensures coordinates are in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
        Assign a player to a specific cell.

        Requires the cell coordinates to be in bounds and empty.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            player: The player to assign (Player.X or Player.O).

        Note:
            Caller ensures coordinates are in bounds and cell is empty.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if board has no empty spaces remaining.

        Returns:
            True if board is completely full, False if any cell is empty.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List["Player | None"]]:
        """
        Return a shallow copy of the internal grid representation.

        This provides read-only access to board state for external observation.

        Returns:
            A new 2D list containing current board configuration.
        """
        # Create and return a shallow copy of the grid
        return [row[:] for row in self.grid]