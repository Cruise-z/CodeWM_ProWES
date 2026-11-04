"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initialized with
    None values to indicate empty cells. Cells are addressed using
    zero-based indices for rows and columns.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the specified size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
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
            True if both row and col are within valid bounds; False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player occupying a specified cell.

        Args:
            row: The row of the cell to retrieve.
            col: The column of the cell to retrieve.

        Returns:
            The player who occupies the cell, or None if the cell is empty.
            Requires that (row, col) are in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specified cell is empty.

        Args:
            row: The row of the cell to check.
            col: The column of the cell to check.

        Returns:
            True if the specified cell is None; False otherwise.
            Requires that (row, col) are in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in a specified cell.

        Args:
            row: The row of the cell to set.
            col: The column of the cell to set.
            player: The player placing their stone.

        Raises:
            IndexError: If (row, col) are out of bounds.
            ValueError: If the specified cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for a {self.size}x{self.size} board")
        if not self.is_empty(row, col):
            raise ValueError(f"Cannot place player {player.value} at ({row}, {col}): cell is not empty")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells on the board are occupied; False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid for external access.

        Returns:
            A new list of lists representing the board's current state.
        """
        return [row[:] for row in self.grid]