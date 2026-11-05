"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods to check bounds, query cell occupancy, and manage
the game state.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size, initialized with
    None values to indicate empty cells. Cells are addressed using
    zero-based row and column indices.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the specified size.

        Args:
            size: The width and height of the square board (default is 15).
                  Must be a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size = size
        # Initialize grid with None values to represent empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player occupying a given cell.

        Args:
            row: The row index of the cell to query.
            col: The column index of the cell to query.

        Returns:
            The Player occupying the cell, or None if the cell is empty.

        Raises:
            IndexError: If the row or col is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player occupying a given cell.

        Args:
            row: The row index of the cell to update.
            col: The column index of the cell to update.
            player: The player to place on the board.

        Raises:
            IndexError: If the row or col is out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell that is already occupied.")

        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check whether a given position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both indices are within valid range; False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if a given cell is unoccupied.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the specified cell contains None; False otherwise.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board contains no empty cells.

        Returns:
            True if all cells on the board are occupied; False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new list of lists containing the current state of the board.
        """
        return [row[:] for row in self.grid]