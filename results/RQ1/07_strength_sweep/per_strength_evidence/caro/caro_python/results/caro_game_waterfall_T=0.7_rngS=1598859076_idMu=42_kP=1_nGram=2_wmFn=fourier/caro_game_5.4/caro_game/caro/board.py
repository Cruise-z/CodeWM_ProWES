"""Board representation and operations for the Caro game."""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size, initialized with empty cells.
    Each cell can contain either None (empty), Player.X, or Player.O.

    Attributes:
        size: The dimension of the square board (size x size).
        grid: The 2D list representing the board grid.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board of given size.

        Args:
            size: The dimension of the square board. Defaults to 15.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within board bounds.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are valid indices (0 to size - 1), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the content of the specified cell.

        Args:
            row: The row index of the cell to retrieve.
            col: The column index of the cell to retrieve.

        Returns:
            The player occupying the cell (Player.X or Player.O) or None if the cell is empty.
            Precondition: The row and col indices should be validated via in_bounds().
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the specified cell is None (empty), False otherwise.
            Precondition: The row and col indices should be validated via in_bounds().
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to contain the given player's stone.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player to place on the board (Player.X or Player.O).

        Raises:
            AssertionError: If cell is out of bounds or not empty.
        """
        assert self.in_bounds(row, col), f"Coordinates ({row}, {col}) are out of bounds"
        assert self.is_empty(row, col), f"Position ({row}, {col}) is already occupied"

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells left.

        Returns:
            True if the board contains no empty cells, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a copy of the internal board grid.

        Returns:
            A new two-dimensional list containing copies of the current board state.
        """
        return [row[:] for row in self.grid]