"""Board representation and operations for the Caro game.

This module implements the board logic for the Caro game, providing
methods to manage the grid, check bounds, and determine game state.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for Caro.

    A board is a square grid (default 15x15) that stores player information
    and provides methods for board operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board with the specified size.

        Args:
            size: The size of the square board (default 15x15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize an empty board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within the board.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player in the specified cell.

        Args:
            row: The row of the cell.
            col: The column of the cell.

        Returns:
            The player in this cell or None if the cell is empty.

        Raises:
            IndexError: If the specified coordinates are invalid.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row of the cell.
            col: The column of the cell.

        Returns:
            True if the specified cell is None, False otherwise.

        Raises:
            IndexError: If the specified coordinates are invalid.
        """
        return self.get_cell(row, col) is None
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in the specified cell.

        Args:
            row: The row of the cell.
            col: The column of the cell.
            player: Player to place in this cell.

        Raises:
            IndexError: If the specified coordinates are invalid.
            ValueError: If the specified cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell that is not empty")
        
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """Check if the board has no free space.

        Returns:
            True if all cells are populated, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True
    
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy of the board.

        This returns a deep copy (matrix) representation for observation.

        Returns:
             Deep copy of internal grid.
        """
        return [row[:] for row in self.grid]