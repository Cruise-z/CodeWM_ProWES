"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size (default 15x15),
    initialized with empty cells represented as None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (must be >= 1).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific cell location.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at the cell, or None if empty.

        Note:
            This method assumes the coordinates are valid (within bounds).
            Callers should ensure coordinates are valid before calling.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            This method assumes the coordinates are valid (within bounds).
            Callers should ensure coordinates are valid before calling.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player at a specific cell location.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to set at the cell.

        Note:
            This method assumes the coordinates are valid (within bounds)
            and the cell is currently empty. Callers should validate these
            preconditions before calling.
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
        """Return a deep copy of the internal board representation.

        Returns:
            A new list of lists representing the current board state.
        """
        return [row[:] for row in self.grid]