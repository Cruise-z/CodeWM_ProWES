"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initialized with empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of the given size.

        Args:
            size: The width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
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
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified cell.

        Args:
            row: The row of the cell.
            col: The column of the cell.

        Returns:
            The player who occupies the cell, or None if the cell is empty.
            Assumes coordinates are valid (in_bounds check not performed here).
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row of the cell.
            col: The column of the cell.

        Returns:
            True if the cell is empty, False otherwise.
            Assumes coordinates are valid (in_bounds check not performed here).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in the specified cell.

        Args:
            row: The row of the cell.
            col: The column of the cell.
            player: The player placing their stone.

        Raises:
            ValueError: If the cell is already occupied or outside the board.
        """
        if not self.in_bounds(row, col):
            raise ValueError("Coordinates are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place stone on an occupied cell")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if the board is full, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        Returns:
            A new 2D list representing the current state of the board.
        """
        return [row[:] for row in self.grid]