"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initialized with
    empty cells represented as None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific position.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if empty.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at a specific position.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place on the board.

        Raises:
            IndexError: If the position is out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell that is already occupied")
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col] is None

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
        """Create a deep copy of the board's grid.

        Returns:
            A new 2D list representing the current state of the board.
        """
        return [row[:] for row in self.grid]