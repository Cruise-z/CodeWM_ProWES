"""Board representation and operations for the Caro game.

This module provides the Board class which manages the game grid,
including cell placement, bounds checking, and game state determination.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size (default 15x15) where
    players take turns placing stones. The board tracks cell occupancy
    and provides methods for game state determination.

    Attributes:
        size: The dimension of the square board (number of rows/columns).
        grid: A 2D list representing the board state, where each cell
              contains either a Player (X or O) or None if empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid board indices,
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        This method assumes the coordinates are in bounds; calling code
        must ensure this through in_bounds() prior to calling get_cell().

        Args:
            row: The row index of the cell to query.
            col: The column index of the cell to query.

        Returns:
            The Player who occupies the cell, or None if the cell is empty.

        Raises:
            IndexError: If the specified coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        This method assumes the coordinates are in bounds; calling code
        must ensure this through in_bounds() prior to calling is_empty().

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Raises:
            IndexError: If the specified coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in the specified cell.

        This method assumes the coordinates are in bounds and the cell is
        currently empty; calling code must ensure these preconditions.

        Args:
            row: The row index where the stone will be placed.
            col: The column index where the stone will be placed.
            player: The player (X or O) whose stone is being placed.

        Raises:
            IndexError: If the specified coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place stone in occupied cell")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if all cells on the board are occupied.

        Returns:
            True if no cells contain None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's current state.

        Returns:
            A new 2D list identical to the internal grid representation,
            allowing external access without risking modification of internal state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]