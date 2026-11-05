"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Create a grid of size x size initialized with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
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
        """Get the player occupying a cell, if any.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player occupying the cell, or None if it's empty.
            Requires that the coordinates are valid (checked by caller).
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty, False otherwise.
            Requires that the coordinates are valid (checked by caller).
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.
            player: The player who will occupy the cell.

        Raises:
            ValueError: If the cell is not empty or coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Coordinates ({row}, {col}) are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.get_cell(row, col) is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new list of lists representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]