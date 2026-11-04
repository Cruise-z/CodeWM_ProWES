"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid structure,
cell positioning, and related operations such as bounds checking, occupancy
determination, and full-board detection.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size (default 15x15) where each cell
    can either be empty (None) or contain a player's mark (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                  Must be greater than or equal to 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position (row, col) is within the board dimensions,
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player occupying a specific cell.

        This method assumes that the caller has verified the position is valid
        (i.e., in_bounds returns True). Calling this method with out-of-bounds
        coordinates results in undefined behavior.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The Player who occupies the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if a cell at a given position is empty.

        This method assumes that the caller has verified the position is valid
        (i.e., in_bounds returns True). Calling this method with out-of-bounds
        coordinates results in undefined behavior.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's mark on a cell.

        This method assumes that the caller has verified:
        1. The position is within bounds (using in_bounds)
        2. The cell is currently empty (using is_empty)

        Calling this method with invalid parameters results in undefined behavior.

        Args:
            row: The row index where the mark is to be placed.
            col: The column index where the mark is to be placed.
            player: The Player whose mark is being placed.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the board is completely filled with marks.

        Returns:
            True if all cells in the grid contain a player's mark (no None values),
            False if there is at least one empty cell.
        """
        # Check if any cell is None (empty)
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy of the board's grid.

        Returns:
            A new 2D list representing the current state of the board,
            where each element is either a Player or None.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]