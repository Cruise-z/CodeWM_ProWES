"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size with cells that can be
    occupied by a Player or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if empty.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Position ({row}, {col}) is out of bounds for board of size {self.size}"
            )
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified position.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place at the position.

        Raises:
            IndexError: If the position is out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Position ({row}, {col}) is out of bounds for board of size {self.size}"
            )
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot set cell ({row}, {col}) to {player.name} because it is not empty"
            )
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the position is within the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the given position is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the position is empty (None), False otherwise.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Position ({row}, {col}) is out of bounds for board of size {self.size}"
            )
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board as a 2D list.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]