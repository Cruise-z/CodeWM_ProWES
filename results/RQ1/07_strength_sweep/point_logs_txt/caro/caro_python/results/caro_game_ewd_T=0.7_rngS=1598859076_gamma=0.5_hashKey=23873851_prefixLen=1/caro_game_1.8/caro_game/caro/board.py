"""Board representation and operations for the Caro game.

This module provides the Board class which manages the game grid,
including cell access, bounds checking, and occupancy state.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size, initially filled
    with None values representing empty cells. Players can occupy
    cells with their markers (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default is 15)

        Raises:
            ValueError: If size is less than 1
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
            row: The row coordinate to check
            col: The column coordinate to check

        Returns:
            True if both coordinates are within valid range, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a specific cell.

        Args:
            row: The row coordinate of the cell
            col: The column coordinate of the cell

        Returns:
            The Player who occupies the cell, or None if empty

        Raises:
            ValueError: If coordinates are out of bounds
        """
        if not self.in_bounds(row, col):
            raise ValueError("Cell coordinates are out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Args:
            row: The row coordinate of the cell
            col: The column coordinate of the cell

        Returns:
            True if the cell is empty (contains None), False otherwise

        Raises:
            ValueError: If coordinates are out of bounds
        """
        if not self.in_bounds(row, col):
            raise ValueError("Cell coordinates are out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: The row coordinate of the cell
            col: The column coordinate of the cell
            player: The player who will occupy the cell

        Raises:
            ValueError: If coordinates are out of bounds or cell is not empty
        """
        if not self.in_bounds(row, col):
            raise ValueError("Cell coordinates are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set a cell that is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cells are empty, False otherwise
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid as a 2D list.

        Returns:
            A new 2D list representing the current state of the board
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]