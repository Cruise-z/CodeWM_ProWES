"""
Board representation and operations for a Caro game.

This module provides the Board class which encapsulates a square grid
of players and manages board-specific operations including
cell access, boundary checking, and game status determination.
"""

from typing import List, Optional
from .types import Player


class Board:
    """
    A square game board for a Caro game.

    This class provides methods to interact with the board,
    including accessing and setting cell values, checking
    boundaries, and determining if the board is full.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of the specified size.

        Args:
            size: The dimension of the square board (defaults to 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize grid with None for each cell
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col indices are within the board dimensions.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if both row and col are valid indices, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Return the player at the specified position or None if unoccupied.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            Player if occupied, None if unoccupied.

        Note:
            Caller ensures row and col are valid (within board bounds)
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the cell at the specified position is empty.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            Caller ensures row and col are valid (within board bounds)
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Assign player to cell at the specified position.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            player: The player to assign.

        Note:
            Caller ensures row and col are valid and cell is empty
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if all positions on the board have been occupied.

        Returns:
            True if board is completely full, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Return a shallow copy of the board's grid.

        This provides a snapshot of the current game board for inspection
        and external use.

        Returns:
            A new list-of-list representing current game board.
        """
        # Create shallow copy of grid
        return [row[:] for row in self.grid]