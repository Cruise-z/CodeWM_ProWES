"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size (default 15x15),
    initialized with empty cells represented by None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (size x size).
                  Must be at least 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified cell.

        Assumes the coordinates are valid (within board boundaries).
        This method does not validate bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the cell (Player.X or Player.O), or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Assumes the coordinates are valid (within board boundaries).
        This method does not validate bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell contains None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to the given player.

        Assumes the coordinates are valid and the cell is currently empty.
        This method does not validate bounds or emptiness.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place at the cell (Player.X or Player.O).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are filled.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid.

        Returns:
            A new list of lists representing the current state of the board.
        """
        return [row[:] for row in self.grid]