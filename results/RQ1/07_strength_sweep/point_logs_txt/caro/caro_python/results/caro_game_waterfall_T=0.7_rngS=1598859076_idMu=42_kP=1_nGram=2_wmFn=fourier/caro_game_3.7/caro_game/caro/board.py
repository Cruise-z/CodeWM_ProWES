"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of a fixed size (default 15x15) where players
    take turns placing stones. Each cell can either be empty or occupied by
    a player's stone ('X' or 'O').

    Attributes:
        size: The dimension of the square board (size x size).
        grid: A 2D list representing the board state with None for empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Caro board of given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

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
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player ('X' or 'O') occupying the cell, or None if the cell is empty.
            Precondition: The caller ensures that (row, col) are in bounds.

        Raises:
            AssertionError: If (row, col) are out of bounds.
        """
        assert self.in_bounds(row, col), "Coordinates must be in bounds"
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
            Precondition: The caller ensures that (row, col) are in bounds.

        Raises:
            AssertionError: If (row, col) are out of bounds.
        """
        assert self.in_bounds(row, col), "Coordinates must be in bounds"
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone on the specified cell.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player ('X' or 'O') to place on the cell.

        Raises:
            AssertionError: If (row, col) are out of bounds or cell is not empty.
        """
        assert self.in_bounds(row, col), "Coordinates must be in bounds"
        assert self.is_empty(row, col), "Cell must be empty"
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board grid for external observation.

        Returns:
            A new 2D list with the same content as the internal board grid.
        """
        return [row[:] for row in self.grid]