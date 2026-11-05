"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, defaulting to 15x15.
    Each cell can be empty (None) or occupied by a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be at least 1.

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
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a specific cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if the cell is empty.
            Precondition: The coordinates must be in bounds.

        Raises:
            IndexError: If the row or column is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Coordinates ({row}, {col}) out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
            Precondition: The coordinates must be in bounds.

        Raises:
            IndexError: If the row or column is out of bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific cell to be occupied by a player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on the cell.

        Precondition: The coordinates must be in bounds and the cell must be empty.
        Postcondition: The cell is updated to be occupied by the player.

        Raises:
            IndexError: If the row or column is out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Coordinates ({row}, {col}) out of bounds")
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are filled.

        Returns:
            True if no cells are empty, False otherwise.
        """
        return all(
            self.get_cell(row, col) is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid for external observation.

        Returns:
            A new 2D list representing the board state.
        """
        return [row[:] for row in self.grid]