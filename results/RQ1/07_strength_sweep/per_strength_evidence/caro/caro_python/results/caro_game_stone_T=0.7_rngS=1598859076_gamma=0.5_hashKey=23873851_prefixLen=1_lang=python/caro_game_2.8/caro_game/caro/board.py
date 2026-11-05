"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell access, bounds checking, and occupancy
detection.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of configurable size (default 15x15) where
    each cell can contain a Player (X or O) or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size (int): The number of rows and columns in the square board.
                        Must be positive. Defaults to 15.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row (int): The row coordinate to check.
            col (int): The column coordinate to check.

        Returns:
            bool: True if both coordinates are within the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Requires that the coordinates are in bounds. Callers are responsible
        for ensuring bounds checking.

        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.

        Returns:
            Optional[Player]: The player occupying the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Requires that the coordinates are in bounds. Callers are responsible
        for ensuring bounds checking.

        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.

        Returns:
            bool: True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to contain the given player.

        Requires that the coordinates are in bounds and the cell is empty.
        Callers are responsible for enforcing these preconditions.

        Args:
            row (int): The row coordinate of the cell to set.
            col (int): The column coordinate of the cell to set.
            player (Player): The player to place in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            bool: True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid.

        Returns:
            List[List[Optional[Player]]]: A new 2D list representing the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]