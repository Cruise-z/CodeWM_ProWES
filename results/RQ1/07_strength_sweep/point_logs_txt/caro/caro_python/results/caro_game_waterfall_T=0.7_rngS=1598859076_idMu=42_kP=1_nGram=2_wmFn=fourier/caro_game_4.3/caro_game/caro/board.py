"""Board representation and operations for the Caro game."""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size (default 15x15) where
    players take turns placing stones. Each cell can be empty (None) or
    contain a player's stone (Player.X or Player.O).

    Attributes:
        size: The dimension of the square board (size x size).
        grid: The underlying 2D list representing the board state.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board of the specified size.

        Args:
            size: The dimension of the square board. Must be >= 1.
                  Defaults to 15 for standard Caro games.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are valid indices (0 to size - 1), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell to query.
            col: The column index of the cell to query.

        Returns:
            The player occupying the cell if occupied, None otherwise.
            Precondition: The caller ensures that (row, col) are in bounds.

        Raises:
            AssertionError: If row or col are out of bounds.
        """
        assert self.in_bounds(row, col), f"Coordinates ({row}, {col}) are out of bounds"

        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is currently unoccupied.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the specified cell is None (empty), False otherwise.
            Precondition: The caller ensures that (row, col) are in bounds.

        Raises:
            AssertionError: If row or col are out of bounds.
        """
        assert self.in_bounds(row, col), f"Coordinates ({row}, {col}) are out of bounds"

        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in the specified cell.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player whose stone is being placed.

        Raises:
            AssertionError: If row or col are out of bounds.
            AssertionError: If cell is not empty.
        """
        assert self.in_bounds(row, col), f"Coordinates ({row}, {col}) are out of bounds"
        assert self.is_empty(row, col), f"Cell ({row}, {col}) is not empty"

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if the board contains no empty cells, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state as a 2D list.

        Returns:
            A deep copy of the internal board grid for external observation.
        """
        return [row[:] for row in self.grid]