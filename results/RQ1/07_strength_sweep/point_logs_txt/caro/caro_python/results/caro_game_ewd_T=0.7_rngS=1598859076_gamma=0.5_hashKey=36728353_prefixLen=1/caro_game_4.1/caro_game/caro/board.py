"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initialized with empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a Board with the specified size.

        Args:
            size: The size of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize the grid with None values, representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player at the specified position.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if the cell is empty.

        Raises:
            IndexError: If the row or col is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone at the specified position.

        Args:
            row: The row index.
            col: The column index.
            player: The player placing the stone.

        Raises:
            IndexError: If the row or col is out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place stone on an occupied cell")
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified position is within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if the board is full, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        Returns:
            A new list of lists containing the current state of the board.
        """
        return [row[:] for row in self.grid]