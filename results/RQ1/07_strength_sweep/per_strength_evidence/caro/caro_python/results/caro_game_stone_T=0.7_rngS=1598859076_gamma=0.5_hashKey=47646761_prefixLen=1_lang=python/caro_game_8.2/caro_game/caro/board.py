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
            True if both row and col are valid, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Get the player occupying a cell, if any.

        Requires the cell coordinates to be in bounds.
        Call ``in_bounds()`` before this method if uncertainty exists.

        Args:
            row: The zero-based row index
            col: The zero-based column index

        Returns:
            Player if cell is occupied, None if empty
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if a cell is empty.

        Requires the cell coordinates to be in bounds.
        Call ``in_bounds()`` before this method if uncertainty exists.

        Args:
            row: The zero-based row index
            col: The zero-based column index

        Returns:
            True if cell is unoccupied, False if already occupied
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Assign a player to an empty cell.

        Requires the cell coordinates to be in bounds and
        not already occupied. The board's internal integrity
        depends entirely upon these checks.

        Args:
            row: The zero-based row index
            col: The zero-based column index
            player: The player placing the stone
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if all board cells are occupied.

        Returns:
            True if board has no empty spaces, False if any cell is free
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Return a shallow deep-copy of the board's internal grid.

        This allows external inspection or serialization of the board's state
        while keeping internal grid access controlled.

        Returns:
            New list-of-lists structure identical to current internal grid
        """
        return [row[:] for row in self.grid]