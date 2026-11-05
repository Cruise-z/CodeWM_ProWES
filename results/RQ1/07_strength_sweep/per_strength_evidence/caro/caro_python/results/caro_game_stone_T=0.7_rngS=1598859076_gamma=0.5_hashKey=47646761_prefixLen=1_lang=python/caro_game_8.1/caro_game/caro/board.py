"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates the
game board logic including storage, bounds checking, cell
occupancy, and full-board detection.
"""

from typing import List, Optional
from .types import Player


class Board:
    """
    Represents the Caro (Gomoku) game board.

    A square grid of fixed size where players place stones.
    Coordinates are zero-based with (0, 0) at the top-left.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize the board with the specified size.

        Args:
            size: The dimension of the square board (defaults to 15)

        Raises:
            ValueError: If size is less than 1
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board dimensions.

        Args:
            row: The zero-based row index
            col: The zero-based column index

        Returns:
            True if both row and col are valid indices, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Retrieve the player at the specified position.

        Requires the cell coordinates are valid (bounds-checked).

        Args:
            row: The zero-based row index
            col: The zero-based column index

        Returns:
            Player if cell is occupied, None if unoccupied

        Note:
            Caller ensures coordinates are in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the specified position is empty.

        Requires the cell coordinates are valid (bounds-checked).

        Args:
            row: The zero-based row index
            col: The zero-based column index

        Returns:
            True if the cell is None, False if already occupied

        Note:
            Caller ensures coordinates are in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Place a player's stone on the board.

        Requires the cell coordinates are valid and unoccupied.

        Args:
            row: The zero-based row index
            col: The zero-based column index
            player: The player to place a stone for

        Note:
            Caller ensures coordinates are in bounds and unoccupied.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if all positions on the board have stones.

        Returns:
            True if board has no empty spaces, False if any cell is None
        """
        return all(
            self.grid[r][c] is not None 
            for r in range(self.size) 
            for c in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Return a deep copy of the internal grid representation.

        This provides an immutable snapshot of the board for external observation.

        Returns:
            New 2D list containing copies of the board's state
        """
        return [row[:] for row in self.grid]