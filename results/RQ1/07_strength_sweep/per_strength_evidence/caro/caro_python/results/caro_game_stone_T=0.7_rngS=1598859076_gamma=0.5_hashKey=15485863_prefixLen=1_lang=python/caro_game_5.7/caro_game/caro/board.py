"""Board representation and operations for the Caro game."""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    Cells are represented as Player or None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The width and height of the square board.
                  Must be positive (>= 1).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: Final[int] = size
        # Create empty grid filled with None
        self.grid: Final[List[List[Player | None]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a cell position is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if (row, col) is within the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the occupant of a cell.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The player occupying the cell, or None if it's empty.
            Requires that (row, col) is within bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is None, False otherwise.
            Requires that (row, col) is within bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player token on the board.

        Args:
            row: Row index to set.
            col: Column index to set.
            player: Player to place on the cell.

        Raises:
            ValueError: If the cell is out of bounds or not empty.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Coordinates ({row}, {col}) out of board bounds")
        if not self.is_empty(row, col):
            raise ValueError(f"Cannot place {player} on already occupied cell ({row}, {col})")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new 2D list representing the board state.
        """
        # Create new matrix with the same dimensions
        result: List[List[Player | None]] = [
            [None for _ in range(self.size)] for _ in range(self.size)
        ]
        # Fill with values from the original grid
        for row in range(self.size):
            for col in range(self.size):
                result[row][col] = self.get_cell(row, col)
        return result