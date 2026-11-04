"""Board representation and operations for the Caro game.

This module provides the Board class which manages the game grid,
including cell placement, bounds checking, and game state determination.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board for a Caro (Gomoku) game.

    The board is a square grid of configurable size (default 15x15) where
    players place stones alternately. The board tracks cell occupancies
    and provides methods for game state operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new game board.

        Args:
            size: The dimension of the square board (default 15).
                  Must be a positive integer.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Requires that the cell coordinates are in bounds.
        This method does not perform bounds checking for performance reasons.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The Player who occupies the cell, or None if empty.

        Raises:
            IndexError: If the cell coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")

        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Requires that the cell coordinates are in bounds.
        This method does not perform bounds checking for performance reasons.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Raises:
            IndexError: If the cell coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")

        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in the specified cell.

        Requires that the cell coordinates are in bounds and the cell is empty.
        This method does not perform any validation for performance reasons.

        Args:
            row: Row index of the cell to fill.
            col: Column index of the cell to fill.
            player: The player whose stone to place.

        Raises:
            IndexError: If the cell coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")

        if not self.is_empty(row, col):
            raise ValueError(f"Cannot place stone at ({row}, {col}): cell is not empty")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if all cells on the board are occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid as a nested list.

        Returns:
            A new nested list representing the current board state.
        """
        # Create a deep copy of the grid
        matrix: List[List[Optional[Player]]] = []
        for row in self.grid:
            matrix.append(row[:])  # Shallow copy of each row
        return matrix