"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initialized with None values
    representing empty cells. Players can occupy cells with their stones.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the specified size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player who occupies the cell, or None if the cell is empty.
            Assumes that the coordinates are valid (in-bounds).
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
            Assumes that the coordinates are valid (in-bounds).
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row coordinate of the cell to set.
            col: The column coordinate of the cell to set.
            player: The player who will occupy the cell.

        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cell is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players' stones.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid.

        Returns:
            A new list of lists representing the current state of the board.
        """
        return [row[:] for row in self.grid]