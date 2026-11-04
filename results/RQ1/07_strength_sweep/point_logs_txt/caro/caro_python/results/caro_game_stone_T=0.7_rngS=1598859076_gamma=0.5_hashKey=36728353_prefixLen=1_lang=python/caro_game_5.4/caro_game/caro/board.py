"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state queries.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size where each cell can be
    occupied by a Player (X or O) or remain empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new empty board of the specified size.

        Args:
            size: The width and height of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")

        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid bounds (0 to size-1),
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently occupying a given cell.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The Player occupying the cell, or None if the cell is empty.
            Requires that the position is in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the specified cell is None (empty),
            False if the specified cell is occupied by a Player.
            Requires that the position is in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in a given cell.

        Args:
            row: The row coordinate of the cell to set.
            col: The column coordinate of the cell to set.
            player: The Player to place in this cell.

        Raises:
            ValueError: If the specified coordinates are out of bounds or
                        if the specified cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise ValueError("Coordinates are out of bounds.")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell that is already occupied.")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell on the board contains a Player,
            False if any cell is None (empty).
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        Returns:
            A new 2D list representing the current state of the board.
            Modifications to this copy will not affect the original Board.
        """
        return [row[:] for row in self.grid]