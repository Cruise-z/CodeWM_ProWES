"""
Board representation and operations for the Caro game.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro."""

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The dimension of the square board (default 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size 
            for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified location.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player who owns the cell, or None if it is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified location is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified location.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        Returns:
            A new two-dimensional list representing the board state.
        """
        return [row.copy() for row in self.grid]