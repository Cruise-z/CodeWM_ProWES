"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells. Each cell can either be empty (None) or occupied
by a player (Player.X or Player.O).

The Board class offers methods for checking cell validity, placing pieces,
and determining if the board is full.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of configurable size (default 15x15).
    Each cell can be occupied by a player or remain empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size (int): The number of rows and columns in the board.
                Must be a positive integer. Defaults to 15.

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize an empty grid filled with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row (int): The row coordinate to check.
            col (int): The column coordinate to check.

        Returns:
            bool: True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the occupant of a cell at the given coordinates.

        This method assumes the coordinates are within bounds.
        If out-of-bounds access is attempted, it will raise an IndexError
        through direct list indexing.

        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.

        Returns:
            Player | None: The player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the given coordinates is empty.

        This method assumes the coordinates are within bounds.

        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.

        Returns:
            bool: True if the cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the occupant of a cell at the given coordinates.

        This method assumes the coordinates are within bounds and the cell is currently empty.
        If these assumptions are not met, it may silently overwrite or fail.

        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.
            player (Player): The player to set in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            bool: True if every cell on the board is occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid.

        This provides a snapshot of the board state suitable for external viewing
        without exposing internal mutable state.

        Returns:
            list[list[Player | None]]: A new 2D list representing the board.
        """
        # Perform a deep copy of the grid
        return [row.copy() for row in self.grid]